package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;

public class ExpectedLiteralException extends InvalidValueException {
   private final @NotNull LiteralNode<CommandActor> node;

   public ExpectedLiteralException(@NotNull String var1, @NotNull LiteralNode<CommandActor> var2) {
      super(var1);
      this.node = var2;
   }

   public <A extends CommandActor> @NotNull LiteralNode<A> node() {
      return this.node;
   }
}
