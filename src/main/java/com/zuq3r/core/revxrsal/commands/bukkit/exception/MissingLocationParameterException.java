package com.zuq3r.core.revxrsal.commands.bukkit.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.exception.InvalidValueException;

public class MissingLocationParameterException extends InvalidValueException {
   private final @NotNull MissingAxis missingAxis;

   public MissingLocationParameterException(@NotNull String var1, @NotNull MissingAxis var2) {
      super(var1);
      this.missingAxis = var2;
   }

   public @NotNull MissingAxis axis() {
      return this.missingAxis;
   }

   public static enum MissingAxis {
      X,
      Y,
      Z;
   }
}
