package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;

public interface SelfHandledException<A extends CommandActor> {
   void handle(@NotNull ErrorContext<A> var1);
}
