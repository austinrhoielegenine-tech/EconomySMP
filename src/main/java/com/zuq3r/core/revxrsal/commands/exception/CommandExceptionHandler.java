package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;

@FunctionalInterface
public interface CommandExceptionHandler<A extends CommandActor> {
   void handleException(@NotNull Throwable var1, @NotNull ErrorContext<A> var2);
}
