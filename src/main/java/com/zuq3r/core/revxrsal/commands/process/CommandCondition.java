package com.zuq3r.core.revxrsal.commands.process;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

public interface CommandCondition<A extends CommandActor> {
   void test(@NotNull ExecutionContext<A> var1);
}
