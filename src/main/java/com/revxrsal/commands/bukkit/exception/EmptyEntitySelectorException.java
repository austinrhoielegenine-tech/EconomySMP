package com.revxrsal.commands.bukkit.exception;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.exception.InvalidValueException;

public class EmptyEntitySelectorException extends InvalidValueException {
   public EmptyEntitySelectorException(@NotNull String var1) {
      super(var1);
   }
}
