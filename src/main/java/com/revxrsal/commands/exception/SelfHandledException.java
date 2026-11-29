package com.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.exception.context.ErrorContext;

public interface SelfHandledException<A extends CommandActor> {
   void handle(@NotNull ErrorContext<A> var1);
}
