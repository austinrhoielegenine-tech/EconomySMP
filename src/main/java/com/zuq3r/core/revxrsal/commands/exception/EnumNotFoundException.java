package com.zuq3r.core.revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;

public class EnumNotFoundException extends InvalidValueException {
   private final Class<? extends Enum> enumType;

   public EnumNotFoundException(@NotNull String var1, Class<? extends Enum> var2) {
      super(var1);
      this.enumType = var2;
   }

   public Class<? extends Enum> enumType() {
      return this.enumType;
   }
}
