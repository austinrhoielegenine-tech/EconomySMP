package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;

@ThrowableFromCommand
public class NumberNotInRangeException extends RuntimeException {
   private final @NotNull Number input;
   private final double minimum;
   private final double maximum;

   public NumberNotInRangeException(@NotNull Number var1, double var2, double var4) {
      this.input = var1;
      this.minimum = var2;
      this.maximum = var4;
   }

   public @NotNull Number input() {
      return this.input;
   }

   public double minimum() {
      return this.minimum;
   }

   public double maximum() {
      return this.maximum;
   }
}
