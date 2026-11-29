package com.zuq3r.core.revxrsal.commands.bukkit.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.exception.InvalidValueException;

public class MalformedEntitySelectorException extends InvalidValueException {
   private final @NotNull String errorMessage;

   public MalformedEntitySelectorException(String var1, @NotNull String var2) {
      super(var1);
      this.errorMessage = var2;
   }

   public @NotNull String errorMessage() {
      return this.errorMessage;
   }
}
