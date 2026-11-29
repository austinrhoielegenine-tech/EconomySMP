package com.zuq3r.core.revxrsal.commands.brigadier.types;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class ArgumentTypes<A extends CommandActor> {
   private static final List<ArgumentTypeFactory<?>> HIGHEST_PRIORITY;
   private static final List<ArgumentTypeFactory<?>> DEFAULT_FACTORIES;
   private final List<ArgumentTypeFactory<? super A>> factories;
   private final int lastIndex;

   public ArgumentTypes(@NotNull Builder<A> var1) {
      ArrayList var2 = new ArrayList(var1.factories.size() + DEFAULT_FACTORIES.size());
      var2.addAll(HIGHEST_PRIORITY);
      var2.addAll(var1.factories);
      var2.addAll(DEFAULT_FACTORIES);
      this.factories = var2;
      this.lastIndex = var1.lastIndex;
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public static <A extends CommandActor> @NotNull Builder<A> builder() {
      return new Builder<A>();
   }

   public @NotNull ArgumentType<?> type(@NotNull ParameterNode<A, ?> var1) {
      Preconditions.notNull(var1, "parameter");

      for(ArgumentTypeFactory var3 : this.factories) {
         ArgumentType var4 = var3.getArgumentType(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return var1.isGreedy() ? StringArgumentType.greedyString() : StringArgumentType.string();
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public @NotNull Builder<A> toBuilder() {
      Builder var1 = new Builder();

      for(int var2 = HIGHEST_PRIORITY.size(); var2 < this.lastIndex; ++var2) {
         var1.addTypeFactory((ArgumentTypeFactory)this.factories.get(var2));
      }

      int var4 = this.lastIndex;

      for(int var3 = this.factories.size() - DEFAULT_FACTORIES.size(); var4 < var3; ++var4) {
         var1.addTypeFactoryLast((ArgumentTypeFactory)this.factories.get(var4));
      }

      return var1;
   }

   static {
      HIGHEST_PRIORITY = Collections.singletonList(BTypeFactory.INSTANCE);
      DEFAULT_FACTORIES = Arrays.asList(DefaultTypeFactories.LONG, DefaultTypeFactories.INTEGER, DefaultTypeFactories.SHORT, DefaultTypeFactories.BYTE, DefaultTypeFactories.DOUBLE, DefaultTypeFactories.FLOAT, DefaultTypeFactories.BOOLEAN, DefaultTypeFactories.CHAR, DefaultTypeFactories.STRING);
   }

   public static class Builder<A extends CommandActor> {
      private final List<ArgumentTypeFactory<? super A>> factories = new ArrayList();
      private int lastIndex = 0;

      public @NotNull Builder<A> addType(Class<?> var1, @NotNull ArgumentType<?> var2) {
         Preconditions.notNull(var1, "type");
         this.addTypeFactory(ArgumentTypeFactory.forType(var1, var2));
         return this;
      }

      public @NotNull Builder<A> addTypeLast(Class<?> var1, @NotNull ArgumentType<?> var2) {
         Preconditions.notNull(var1, "type");
         return this.addTypeFactoryLast(ArgumentTypeFactory.forType(var1, var2));
      }

      public @NotNull Builder<A> addTypeFactory(@NotNull ArgumentTypeFactory<? super A> var1) {
         Preconditions.notNull(var1, "factory");
         this.factories.add(this.lastIndex++, var1);
         return this;
      }

      public @NotNull Builder<A> addTypeFactoryLast(@NotNull ArgumentTypeFactory<? super A> var1) {
         Preconditions.notNull(var1, "factory");
         this.factories.add(var1);
         return this;
      }

      @Contract(
         value = "-> new",
         pure = true
      )
      public @NotNull ArgumentTypes<A> build() {
         return new ArgumentTypes<A>(this);
      }
   }
}
