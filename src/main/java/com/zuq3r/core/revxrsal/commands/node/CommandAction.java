package com.zuq3r.core.revxrsal.commands.node;

import com.zuq3r.core.revxrsal.commands.command.CommandActor;

@FunctionalInterface
public interface CommandAction<A extends CommandActor> {
   void execute(ExecutionContext<A> var1);
}
