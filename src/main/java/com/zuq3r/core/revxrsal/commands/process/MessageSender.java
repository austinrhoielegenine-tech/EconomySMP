package com.zuq3r.core.revxrsal.commands.process;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;

@FunctionalInterface
public interface MessageSender<A extends CommandActor, T> {
   void send(@NotNull A var1, @NotNull T var2);
}
