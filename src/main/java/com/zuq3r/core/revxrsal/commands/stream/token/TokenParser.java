package com.zuq3r.core.revxrsal.commands.stream.token;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

@Internal
public final class TokenParser {
   @Contract(
      mutates = "param1"
   )
   public static @NotNull Token parseNextToken(@NotNull MutableStringStream var0) {
      if (var0.peek() == '<') {
         var0.moveForward();
         String var2 = var0.readUntil('>');
         if (var2.isEmpty()) {
            throw new ParseException("Cannot have <> for an argument name!");
         } else {
            return new ParameterToken(var2);
         }
      } else {
         String var1 = var0.readUnquotedString();
         return new LiteralToken(var1);
      }
   }

   public static class ParseException extends RuntimeException {
      public ParseException(String var1) {
         super(var1);
      }
   }
}
