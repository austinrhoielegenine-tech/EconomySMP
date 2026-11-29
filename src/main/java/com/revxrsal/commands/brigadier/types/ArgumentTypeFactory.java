package com.revxrsal.commands.brigadier.types;

import com.mojang.brigadier.arguments.ArgumentType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ParameterNode;
import com.revxrsal.commands.util.Classes;

@FunctionalInterface
public interface ArgumentTypeFactory<A extends CommandActor> {
   static <A extends CommandActor> @NotNull ArgumentTypeFactory<A> forType(Class<?> var0, ArgumentType<?> var1) {
      Class var2 = Classes.wrap(var0);
      return (var2x) -> Classes.wrap(var2x.type()) == var2 ? var1 : null;
   }

   static <A extends CommandActor> @NotNull ArgumentTypeFactory<A> forTypeAndSubclasses(Class<?> var0, ArgumentType<?> var1) {
      Class var2 = Classes.wrap(var0);
      return (var2x) -> var2.isAssignableFrom(Classes.wrap(var2x.type())) ? var1 : null;
   }

   @Nullable ArgumentType<?> getArgumentType(@NotNull ParameterNode<A, ?> var1);
}
