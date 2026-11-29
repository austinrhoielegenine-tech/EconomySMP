package com.zuq3r.core.revxrsal.commands.stream.token;

import java.util.Objects;

public final class ParameterToken implements Token {
   private final String name;

   public ParameterToken(String var1) {
      this.name = var1;
   }

   public String name() {
      return this.name;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         ParameterToken var2 = (ParameterToken)var1;
         return Objects.equals(this.name, var2.name);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.name});
   }

   public String toString() {
      return "ParameterToken[name=" + this.name + ']';
   }
}
