package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;

@ThrowableFromCommand
public class UnknownParameterException extends RuntimeException {
   private final @NotNull String name;
   private final boolean shorthand;

   public UnknownParameterException(@NotNull String var1, boolean var2) {
      this.name = var1;
      this.shorthand = var2;
   }

   public @NotNull String name() {
      return this.name;
   }

   public boolean shorthand() {
      return this.shorthand;
   }
}
