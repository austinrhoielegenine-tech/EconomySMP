package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;

@ThrowableFromCommand
public class InvalidStringSizeException extends RuntimeException {
   private final int minimum;
   private final int maximum;
   private final String input;

   public InvalidStringSizeException(int var1, int var2, @NotNull String var3) {
      this.minimum = var1;
      this.maximum = var2;
      this.input = var3;
   }

   public int minimum() {
      return this.minimum;
   }

   public int maximum() {
      return this.maximum;
   }

   public @NotNull String input() {
      return this.input;
   }
}
