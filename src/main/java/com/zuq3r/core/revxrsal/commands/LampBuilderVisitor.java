package com.zuq3r.core.revxrsal.commands;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;

@FunctionalInterface
public interface LampBuilderVisitor<A extends CommandActor> {
   static <A extends CommandActor> @NotNull LampBuilderVisitor<A> nothing() {
      return (var0) -> {
      };
   }

   void visit(Lamp.@NotNull Builder<A> var1);
}
