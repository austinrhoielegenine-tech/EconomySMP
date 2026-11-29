package com.zuq3r.core.revxrsal.commands;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;

@FunctionalInterface
public interface LampVisitor<A extends CommandActor> {
   static <A extends CommandActor> @NotNull LampVisitor<A> nothing() {
      return (var0) -> {
      };
   }

   void visit(@NotNull Lamp<A> var1);
}
