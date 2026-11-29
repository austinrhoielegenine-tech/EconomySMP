package com.zuq3r.core.revxrsal.commands.exception.context;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

final class UnknownParameterContext<A extends CommandActor> implements ErrorContext.UnknownParameter<A> {
   private final @NotNull ExecutionContext<A> context;

   UnknownParameterContext(@NotNull ExecutionContext<A> var1) {
      this.context = var1;
   }

   public boolean hasExecutionContext() {
      return true;
   }

   public @NotNull A actor() {
      return this.context.actor();
   }

   public @NotNull Lamp<A> lamp() {
      return this.context.lamp();
   }

   public @NotNull ExecutionContext<A> context() {
      return this.context;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         UnknownParameterContext var2 = (UnknownParameterContext)var1;
         return Objects.equals(this.context, var2.context);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.context});
   }

   public String toString() {
      return "UnknownParameterContext[context=" + this.context + ']';
   }
}
