package com.revxrsal.commands.exception.context;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.Lamp;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;

final class ExecutingFunctionContext<A extends CommandActor> implements ErrorContext.ExecutingFunction<A> {
   private final ExecutionContext<A> context;

   ExecutingFunctionContext(ExecutionContext<A> var1) {
      this.context = var1;
   }

   public @NotNull A actor() {
      return this.context.actor();
   }

   public @NotNull Lamp<A> lamp() {
      return this.context.lamp();
   }

   public ExecutionContext<A> context() {
      return this.context;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         ExecutingFunctionContext var2 = (ExecutingFunctionContext)var1;
         return Objects.equals(this.context, var2.context);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.context});
   }

   public String toString() {
      return "ExecutingFunctionContext[context=" + this.context + ']';
   }
}
