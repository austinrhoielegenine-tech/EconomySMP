package com.zuq3r.core.revxrsal.commands.stream.token;

import java.util.Objects;

public final class LiteralToken implements Token {
   private final String value;

   public LiteralToken(String var1) {
      this.value = var1;
   }

   public String value() {
      return this.value;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         LiteralToken var2 = (LiteralToken)var1;
         return Objects.equals(this.value, var2.value);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.value});
   }

   public String toString() {
      return "LiteralToken[value=" + this.value + ']';
   }
}
