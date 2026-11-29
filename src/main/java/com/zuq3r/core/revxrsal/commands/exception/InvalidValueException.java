package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;

@ThrowableFromCommand
public abstract class InvalidValueException extends RuntimeException {
   private final @NotNull String input;

   public InvalidValueException(@NotNull String var1) {
      this.input = var1;
   }

   public @NotNull String input() {
      return this.input;
   }
}
