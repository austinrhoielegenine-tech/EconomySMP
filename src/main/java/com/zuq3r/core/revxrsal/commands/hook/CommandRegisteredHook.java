package com.zuq3r.core.revxrsal.commands.hook;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;

@FunctionalInterface
public interface CommandRegisteredHook<A extends CommandActor> extends Hook {
   void onRegistered(@NotNull ExecutableCommand<A> var1, @NotNull CancelHandle var2);
}
