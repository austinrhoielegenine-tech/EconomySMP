package com.zuq3r.core.revxrsal.commands.exception;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public class ValueNotAllowedException extends InvalidValueException {
   private final @Unmodifiable List<String> allowedValues;
   private final boolean caseSensitive;

   public ValueNotAllowedException(@NotNull String var1, @NotNull @Unmodifiable List<String> var2, boolean var3) {
      super(var1);
      this.allowedValues = var2;
      this.caseSensitive = var3;
   }

   public boolean caseSensitive() {
      return this.caseSensitive;
   }

   public @Unmodifiable @NotNull List<String> allowedValues() {
      return this.allowedValues;
   }
}
