package com.zuq3r.core.revxrsal.commands.exception;

import java.util.List;
import org.jetbrains.annotations.NotNull;

@ThrowableFromCommand
public class InvalidListSizeException extends RuntimeException {
   private final int minimum;
   private final int maximum;
   private final int inputSize;
   private final @NotNull List<Object> items;

   public InvalidListSizeException(int var1, int var2, int var3, @NotNull List<Object> var4) {
      this.minimum = var1;
      this.maximum = var2;
      this.inputSize = var3;
      this.items = var4;
   }

   public int minimum() {
      return this.minimum;
   }

   public int maximum() {
      return this.maximum;
   }

   public int inputSize() {
      return this.inputSize;
   }

   public <T> @NotNull List<T> items() {
      return this.items;
   }
}
