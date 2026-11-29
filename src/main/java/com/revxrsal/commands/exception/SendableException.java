package com.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;

@ThrowableFromCommand
public abstract class SendableException extends RuntimeException {
   public SendableException() {
      this("");
   }

   public SendableException(String var1) {
      super(var1);
   }

   public abstract void sendTo(@NotNull CommandActor var1);
}
