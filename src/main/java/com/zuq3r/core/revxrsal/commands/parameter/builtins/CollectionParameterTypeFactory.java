package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Delimiter;
import com.zuq3r.core.revxrsal.commands.annotation.Sized;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.InputParseException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidListSizeException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Classes;
import com.zuq3r.core.revxrsal.commands.util.Collections;

@Internal
abstract class CollectionParameterTypeFactory implements ParameterType.Factory<CommandActor> {
   protected abstract boolean matchType(@NotNull Type var1, @NotNull Class<?> var2);

   protected abstract Type getElementType(@NotNull Type var1);

   protected abstract Object convert(List<Object> var1, Type var2);

   protected boolean preventsDuplicates() {
      return false;
   }

   @Nullable
   public <T> ParameterType<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (!this.matchType(var1, var4)) {
         return null;
      } else {
         Type var5 = this.getElementType(var1);
         if (var5 == null) {
            return null;
         } else {
            ParameterType var6 = var3.resolver(var5).requireParameterType(var5);
            Sized var7 = (Sized)var2.get(Sized.class);
            int var8 = 0;
            int var9 = Integer.MAX_VALUE;
            if (var7 != null) {
               var8 = var7.min();
               var9 = var7.max();
               if (var8 < 0 || var9 < 0 || var9 < var8) {
                  throw new IllegalArgumentException("Illegal range input in @Sized");
               }
            }

            char var10 = (Character)var2.mapOr(Delimiter.class, Delimiter::value, ' ');
            return new CollectionParameterType(var10, var8, var9, var6, var5);
         }
      }
   }

   private final class CollectionParameterType implements ParameterType<CommandActor, Object> {
      private final char delimiter;
      private final int minSize;
      private final int maxSize;
      private final ParameterType<CommandActor, Object> componentType;
      private final PrioritySpec priority;
      private final Type elementType;

      public CollectionParameterType(char var2, int var3, int var4, ParameterType<CommandActor, Object> var5, Type var6) {
         this.delimiter = var2;
         this.minSize = var3;
         this.maxSize = var4;
         this.componentType = var5;
         this.elementType = var6;
         this.priority = var5.parsePriority().toBuilder().lowerThan(var5.getClass()).build();
      }

      private List<Object> parseList(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
         ArrayList var3 = new ArrayList();

         while(var1.hasRemaining()) {
            Object var4 = this.componentType.parse(var1, var2);
            var3.add(var4);
            if (var1.hasRemaining()) {
               if (var1.peek() != this.delimiter) {
                  throw new InputParseException(InputParseException.Cause.EXPECTED_WHITESPACE);
               }

               var1.skipWhitespace();
            }
         }

         if (var3.size() <= this.maxSize && var3.size() >= this.minSize) {
            return var3;
         } else {
            throw new InvalidListSizeException(this.minSize, this.maxSize, var3.size(), var3);
         }
      }

      public Object parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
         List var3 = this.parseList(var1, var2);
         return CollectionParameterTypeFactory.this.convert(var3, this.elementType);
      }

      public @NotNull SuggestionProvider<CommandActor> defaultSuggestions() {
         SuggestionProvider var1 = this.componentType.defaultSuggestions();
         return var1.equals(SuggestionProvider.empty()) ? SuggestionProvider.empty() : (var2) -> {
            List var3 = Arrays.asList(var2.input().peekRemaining().split(Character.toString(this.delimiter)));
            return (Collection)(CollectionParameterTypeFactory.this.preventsDuplicates() ? Collections.filter(var1.getSuggestions(var2), (var1x) -> !var3.contains(var1x)) : var1.getSuggestions(var2));
         };
      }

      public @NotNull PrioritySpec parsePriority() {
         return this.priority;
      }

      public boolean isGreedy() {
         return this.maxSize == Integer.MAX_VALUE;
      }
   }
}
