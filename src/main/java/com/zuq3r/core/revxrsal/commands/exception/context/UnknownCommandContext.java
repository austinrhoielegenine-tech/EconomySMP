package com.zuq3r.core.revxrsal.commands.exception.context;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

final class UnknownCommandContext<A extends CommandActor> implements ErrorContext.UnknownCommand<A> {
   private final @NotNull A actor;

   UnknownCommandContext(@NotNull A var1) {
      this.actor = var1;
   }

   public boolean hasExecutionContext() {
      return false;
   }

   public ExecutionContext<A> context() {
      return null;
   }

   public @NotNull A actor() {
      return this.actor;
   }

   public @NotNull Lamp<A> lamp() {
      return this.actor.lamp();
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         UnknownCommandContext var2 = (UnknownCommandContext)var1;
         return Objects.equals(this.actor, var2.actor);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.actor});
   }

   public String toString() {
      return "UnknownCommandContext[actor=" + this.actor + ']';
   }
}
