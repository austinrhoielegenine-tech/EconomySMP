package com.zuq3r.core.revxrsal.commands.exception.context;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;

final class ParsingLiteralContext<A extends CommandActor> implements ErrorContext.ParsingLiteral<A> {
   private final @NotNull ExecutionContext<A> context;
   private final @NotNull LiteralNode<A> literal;

   ParsingLiteralContext(@NotNull ExecutionContext<A> var1, @NotNull LiteralNode<A> var2) {
      this.context = var1;
      this.literal = var2;
   }

   public @NotNull A actor() {
      return (A)this.context().actor();
   }

   public @NotNull Lamp<A> lamp() {
      return this.context.lamp();
   }

   public @NotNull ExecutionContext<A> context() {
      return this.context;
   }

   public @NotNull LiteralNode<A> literal() {
      return this.literal;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         ParsingLiteralContext var2 = (ParsingLiteralContext)var1;
         return Objects.equals(this.context, var2.context) && Objects.equals(this.literal, var2.literal);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.context, this.literal});
   }

   public String toString() {
      return "ParsingLiteralContext[context=" + this.context + ", literal=" + this.literal + ']';
   }
}
