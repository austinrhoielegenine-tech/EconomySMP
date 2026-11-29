package com.zuq3r.core.revxrsal.commands.hook;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

@FunctionalInterface
public interface CommandExecutedHook<A extends CommandActor> extends Hook {
   void onExecuted(@NotNull ExecutableCommand<A> var1, @NotNull ExecutionContext<A> var2, @NotNull CancelHandle var3);
}
