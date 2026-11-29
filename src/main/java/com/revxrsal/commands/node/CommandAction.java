package com.revxrsal.commands.node;

import com.revxrsal.commands.command.CommandActor;

@FunctionalInterface
public interface CommandAction<A extends CommandActor> {
   void execute(ExecutionContext<A> var1);
}
