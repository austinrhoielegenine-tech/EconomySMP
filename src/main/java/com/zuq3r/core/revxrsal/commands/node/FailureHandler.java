package com.zuq3r.core.revxrsal.commands.node;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.Potential;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

@FunctionalInterface
public interface FailureHandler<A extends CommandActor> {
   void handleFailedAttempts(@NotNull A var1, @NotNull @Unmodifiable List<Potential<A>> var2, @NotNull StringStream var3);
}
