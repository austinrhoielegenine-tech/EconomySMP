package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;

public class CommandErrorException extends SendableException {
   public CommandErrorException() {
   }

   public CommandErrorException(String var1, Object... var2) {
      super(var1);
   }

   public void sendTo(@NotNull CommandActor var1) {
      if (!this.getMessage().isEmpty()) {
         var1.error(this.getMessage());
      }
   }
}
