package com.revxrsal.commands.process;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;

public interface CommandCondition<A extends CommandActor> {
   void test(@NotNull ExecutionContext<A> var1);
}
