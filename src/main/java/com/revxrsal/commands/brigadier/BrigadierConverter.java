package com.revxrsal.commands.brigadier;

import com.mojang.brigadier.arguments.ArgumentType;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.Lamp;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ParameterNode;

public interface BrigadierConverter<A extends CommandActor, S> {
   @NotNull ArgumentType<?> getArgumentType(@NotNull ParameterNode<A, ?> var1);

   @NotNull A createActor(@NotNull S var1, @NotNull Lamp<A> var2);
}
