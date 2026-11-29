package com.zuq3r.core.revxrsal.commands.hook;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

@FunctionalInterface
public interface PostCommandExecutedHook<A extends CommandActor> extends Hook {
   void onPostExecuted(@NotNull ExecutableCommand<A> var1, @NotNull ExecutionContext<A> var2);
}
