package com.revxrsal.commands.hook;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.command.ExecutableCommand;

@FunctionalInterface
public interface CommandRegisteredHook<A extends CommandActor> extends Hook {
   void onRegistered(@NotNull ExecutableCommand<A> var1, @NotNull CancelHandle var2);
}
