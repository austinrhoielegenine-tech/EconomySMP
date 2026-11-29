package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.EnumNotFoundException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Classes;

@Internal
public enum EnumParameterTypeFactory implements ParameterType.Factory<CommandActor> {
   INSTANCE;

   public <T> ParameterType<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (!var4.isEnum()) {
         return null;
      } else {
         Enum[] var5 = (Enum[])var4.getEnumConstants();
         HashMap var6 = new HashMap();
         ArrayList var7 = new ArrayList();

         for(Enum var11 : var5) {
            String var12 = var11.name().toLowerCase();
            var6.put(var12, var11);
            var7.add(var12);
         }

         return new EnumParameterType(var4, var6, var7);
      }
   }

   private static final class EnumParameterType<E extends Enum<E>> implements ParameterType<CommandActor, E> {
      private final Class<E> enumType;
      private final Map<String, E> byKeys;
      private final List<String> suggestions;

      private EnumParameterType(Class<E> var1, Map<String, E> var2, List<String> var3) {
         this.enumType = var1;
         this.byKeys = var2;
         this.suggestions = var3;
      }

      public E parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
         String var3 = var1.readUnquotedString();
         Enum var4 = (Enum)this.byKeys.get(var3.toLowerCase());
         if (var4 != null) {
            return (E)var4;
         } else {
            throw new EnumNotFoundException(var3, this.enumType);
         }
      }

      public @NotNull SuggestionProvider<CommandActor> defaultSuggestions() {
         return SuggestionProvider.of(this.suggestions);
      }

      public @NotNull PrioritySpec parsePriority() {
         return PrioritySpec.highest();
      }

      public Map<String, E> byKeys() {
         return this.byKeys;
      }

      public List<String> suggestions() {
         return this.suggestions;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 != null && var1.getClass() == this.getClass()) {
            EnumParameterType var2 = (EnumParameterType)var1;
            return Objects.equals(this.byKeys, var2.byKeys) && Objects.equals(this.suggestions, var2.suggestions);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return Objects.hash(new Object[]{this.byKeys, this.suggestions});
      }

      public String toString() {
         return "EnumParameterType[byKeys=" + this.byKeys + ", suggestions=" + this.suggestions + ']';
      }
   }
}
