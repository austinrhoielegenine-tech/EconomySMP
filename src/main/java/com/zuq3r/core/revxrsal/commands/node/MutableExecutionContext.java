package com.zuq3r.core.revxrsal.commands.node;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;

public interface MutableExecutionContext<A extends CommandActor> extends ExecutionContext<A> {
   void addResolvedArgument(@NotNull String var1, Object var2);

   void clearResolvedArguments();
}
