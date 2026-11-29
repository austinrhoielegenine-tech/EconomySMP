package com.zuq3r.core.revxrsal.commands.bukkit.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.exception.InvalidValueException;

public class MoreThanOneEntityException extends InvalidValueException {
   public MoreThanOneEntityException(@NotNull String var1) {
      super(var1);
   }
}
