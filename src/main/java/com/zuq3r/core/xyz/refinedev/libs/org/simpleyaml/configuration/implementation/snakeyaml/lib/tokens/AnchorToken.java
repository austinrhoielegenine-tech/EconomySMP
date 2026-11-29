package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;

public final class AnchorToken extends Token {
   private final String value;

   public AnchorToken(String var1, Mark var2, Mark var3) {
      super(var2, var3);
      this.value = var1;
   }

   public String getValue() {
      return this.value;
   }

   public Token.ID getTokenId() {
      return Token.ID.Anchor;
   }
}
