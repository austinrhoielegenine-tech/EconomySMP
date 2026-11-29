package com.zuq3r.core.revxrsal.commands.exception.context;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

final class ParsingParameterContext<A extends CommandActor> implements ErrorContext.ParsingParameter<A> {
   private final @NotNull ExecutionContext<A> context;
   private final @NotNull ParameterNode<A, ?> parameter;
   private final @NotNull StringStream input;

   ParsingParameterContext(@NotNull ExecutionContext<A> var1, @NotNull ParameterNode<A, ?> var2, @NotNull StringStream var3) {
      this.context = var1;
      this.parameter = var2;
      this.input = var3;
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

   public @NotNull ParameterNode<A, ?> parameter() {
      return this.parameter;
   }

   public @NotNull StringStream input() {
      return this.input;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         ParsingParameterContext var2 = (ParsingParameterContext)var1;
         return Objects.equals(this.context, var2.context) && Objects.equals(this.parameter, var2.parameter) && Objects.equals(this.input, var2.input);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.context, this.parameter, this.input});
   }

   public String toString() {
      return "ParsingParameterContext[context=" + this.context + ", parameter=" + this.parameter + ", input=" + this.input + ']';
   }
}
