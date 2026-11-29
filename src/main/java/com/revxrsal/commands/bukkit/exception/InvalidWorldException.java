package com.revxrsal.commands.bukkit.exception;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.exception.InvalidValueException;

public class InvalidWorldException extends InvalidValueException {
   public InvalidWorldException(@NotNull String var1) {
      super(var1);
   }
}
