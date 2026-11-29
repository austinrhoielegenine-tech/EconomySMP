package com.zuq3r.core.revxrsal.commands.process;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;

@FunctionalInterface
public interface ParameterValidator<A extends CommandActor, T> {
   void validate(@NotNull A var1, T var2, @NotNull ParameterNode<A, T> var3, @NotNull Lamp<A> var4);
}
