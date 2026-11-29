package com.zuq3r.core.revxrsal.commands.parameter;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.help.Help;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.ArrayParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.EnumParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.ListParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.OptionalParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.ParseWithParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.SetParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.ValuesParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.BooleanParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.ByteParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.CharParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.DoubleParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.FloatParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.IntParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.LongParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.ShortParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.primitives.UUIDParameterType;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

public final class ParameterTypes<A extends CommandActor> {
   private static final List<ParameterFactory> HIGHEST_PRIORITY_FACTORIES;
   private static final List<ParameterFactory> DEFAULT_FACTORIES;
   private final List<ParameterFactory> factories;
   private final int lastIndex;

   private ParameterTypes(@NotNull Builder<A> var1) {
      ArrayList var2 = new ArrayList(var1.factories.size() + DEFAULT_FACTORIES.size());
      var2.addAll(HIGHEST_PRIORITY_FACTORIES);
      var2.addAll(var1.factories);
      var2.addAll(DEFAULT_FACTORIES);
      this.factories = var2;
      this.lastIndex = var1.lastIndex;
   }

   private static boolean consumesInput(@NotNull ParameterFactory var0) {
      return var0 instanceof ParameterType.Factory;
   }

   private static <A extends CommandActor, T> @Nullable ParameterResolver<A, T> toParameterResolver(Type var0, AnnotationList var1, Lamp<A> var2, ParameterFactory var3) {
      if (var3 instanceof ParameterType.Factory) {
         ParameterType var4 = ((ParameterType.Factory)var3).create(var0, var1, var2);
         if (var4 != null) {
            return ParameterResolver.<A, T>parameterType(var4);
         }
      } else if (var3 instanceof ContextParameter.Factory) {
         ContextParameter var5 = ((ContextParameter.Factory)var3).create(var0, var1, var2);
         if (var5 != null) {
            return ParameterResolver.<A, T>contextParameter(var5);
         }
      }

      return null;
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public static <A extends CommandActor> @NotNull Builder<A> builder() {
      return new Builder<A>();
   }

   public <T> @NotNull ParameterResolver<A, T> resolver(Type var1, AnnotationList var2, Lamp<A> var3) {
      for(ParameterFactory var5 : this.factories) {
         ParameterResolver var6 = toParameterResolver(var1, var2, var3, var5);
         if (var6 != null) {
            return var6;
         }
      }

      throw new IllegalArgumentException("Failed to find a parameter resolver for type " + var1);
   }

   public <T> ParameterResolver<A, T> findNextResolver(Type var1, AnnotationList var2, ParameterFactory var3, Lamp<A> var4) {
      int var5 = this.factories.indexOf(var3);
      if (var5 == -1) {
         throw new IllegalArgumentException("Don't know how to skip past unknown resolver factory: " + var5 + " (it isn't registered?)");
      } else {
         int var6 = var5 + 1;

         for(int var7 = this.factories.size(); var6 < var7; ++var6) {
            ParameterFactory var8 = (ParameterFactory)this.factories.get(var6);
            if (consumesInput(var3) == consumesInput(var8)) {
               ParameterResolver var9 = toParameterResolver(var1, var2, var4, var8);
               if (var9 != null) {
                  return var9;
               }
            }
         }

         throw new IllegalArgumentException("Failed to find the next resolver for type " + var1 + " with annotations " + var2);
      }
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public @NotNull Builder<A> toBuilder() {
      Builder var1 = new Builder();

      for(int var2 = HIGHEST_PRIORITY_FACTORIES.size(); var2 < this.lastIndex; ++var2) {
         var1.addFactory((ParameterFactory)this.factories.get(var2));
      }

      int var4 = this.lastIndex;

      for(int var3 = this.factories.size() - DEFAULT_FACTORIES.size(); var4 < var3; ++var4) {
         var1.addFactoryLast((ParameterFactory)this.factories.get(var4));
      }

      return var1;
   }

   static {
      HIGHEST_PRIORITY_FACTORIES = Collections.singletonList(ParseWithParameterTypeFactory.INSTANCE);
      DEFAULT_FACTORIES = Arrays.asList(ArrayParameterTypeFactory.INSTANCE, ListParameterTypeFactory.INSTANCE, SetParameterTypeFactory.INSTANCE, EnumParameterTypeFactory.INSTANCE, ValuesParameterTypeFactory.INSTANCE, OptionalParameterTypeFactory.INSTANCE, ParameterType.Factory.forType(Integer.TYPE, new IntParameterType()), ParameterType.Factory.forType(Double.TYPE, new DoubleParameterType()), ParameterType.Factory.forType(Long.TYPE, new LongParameterType()), ParameterType.Factory.forType(Float.TYPE, new FloatParameterType()), ParameterType.Factory.forType(Byte.TYPE, new ByteParameterType()), ParameterType.Factory.forType(Short.TYPE, new ShortParameterType()), ParameterType.Factory.forType(Character.TYPE, new CharParameterType()), ParameterType.Factory.forType(Boolean.TYPE, new BooleanParameterType()), ParameterType.Factory.forType(UUID.class, new UUIDParameterType()), ParameterType.Factory.forType(String.class, StringParameterType.single()), ContextParameter.Factory.forType(StringStream.class, (var0, var1) -> var1.input()), ContextParameter.Factory.forType(ExecutableCommand.class, (var0, var1) -> var1.command()), ContextParameter.Factory.forType(Lamp.class, (var0, var1) -> var1.lamp()), ContextParameter.Factory.forType(ExecutionContext.class, (var0, var1) -> var1), ContextParameter.Factory.forTypeAndSubclasses(CommandActor.class, (var0, var1) -> var1.actor()), ContextParameter.Factory.forType(Help.RelatedCommands.class, (var0, var1) -> var1.command().relatedCommands(var1.actor())), ContextParameter.Factory.forType(Help.SiblingCommands.class, (var0, var1) -> var1.command().siblingCommands(var1.actor())), ContextParameter.Factory.forType(Help.ChildrenCommands.class, (var0, var1) -> var1.command().childrenCommands(var1.actor())));
   }

   public static class Builder<A extends CommandActor> {
      private final List<ParameterFactory> factories = new ArrayList();
      private int lastIndex = 0;

      public <T> Builder<A> addParameterType(@NotNull Class<T> var1, @NotNull ParameterType<? super A, T> var2) {
         return this.addFactory(ParameterType.Factory.forType(var1, var2));
      }

      public <T> Builder<A> addParameterTypeLast(@NotNull Class<T> var1, @NotNull ParameterType<? super A, T> var2) {
         return this.addFactoryLast(ParameterType.Factory.forType(var1, var2));
      }

      public Builder<A> addParameterTypeFactory(ParameterType.@NotNull Factory<? super A> var1) {
         return this.addFactory(var1);
      }

      public Builder<A> addParameterTypeFactoryLast(ParameterType.@NotNull Factory<? super A> var1) {
         return this.addFactoryLast(var1);
      }

      public <T> Builder<A> addContextParameter(@NotNull Class<T> var1, @NotNull ContextParameter<? super A, T> var2) {
         return this.addFactory(ContextParameter.Factory.forType(var1, var2));
      }

      public <T> Builder<A> addContextParameterLast(@NotNull Class<T> var1, @NotNull ContextParameter<? super A, T> var2) {
         return this.addFactoryLast(ContextParameter.Factory.forType(var1, var2));
      }

      public Builder<A> addContextParameterFactory(ContextParameter.@NotNull Factory<? super A> var1) {
         return this.addFactory(var1);
      }

      public Builder<A> addContextParameterFactoryLast(ContextParameter.@NotNull Factory<? super A> var1) {
         return this.addFactoryLast(var1);
      }

      private Builder<A> addFactory(@NotNull ParameterFactory var1) {
         this.factories.add(this.lastIndex++, var1);
         return this;
      }

      private Builder<A> addFactoryLast(@NotNull ParameterFactory var1) {
         this.factories.add(var1);
         return this;
      }

      @Contract(
         pure = true,
         value = "-> new"
      )
      public @NotNull ParameterTypes<A> build() {
         return new ParameterTypes<A>(this);
      }
   }
}
