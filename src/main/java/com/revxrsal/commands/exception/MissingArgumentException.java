package com.revxrsal.commands.exception;

import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.command.ExecutableCommand;
import com.revxrsal.commands.node.ParameterNode;

@ThrowableFromCommand
public class MissingArgumentException extends RuntimeException {
   private final ParameterNode<CommandActor, Object> node;
   private final ExecutableCommand<CommandActor> command;

   public <A extends CommandActor> MissingArgumentException(ParameterNode<A, ?> var1, ExecutableCommand<A> var2) {
      this.node = var1;
      this.command = var2;
   }

   public <A extends CommandActor> ParameterNode<A, Object> node() {
      return this.node;
   }

   public ExecutableCommand<CommandActor> command() {
      return this.command;
   }
}
