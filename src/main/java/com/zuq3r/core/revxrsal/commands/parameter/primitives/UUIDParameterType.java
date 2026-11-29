package com.zuq3r.core.revxrsal.commands.parameter.primitives;

import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.InvalidUUIDException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

public final class UUIDParameterType implements ParameterType<CommandActor, UUID> {
   public UUID parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      String var3 = var1.readUnquotedString();

      try {
         return UUID.fromString(var3);
      } catch (IllegalArgumentException var5) {
         throw new InvalidUUIDException(var3);
      }
   }
}
