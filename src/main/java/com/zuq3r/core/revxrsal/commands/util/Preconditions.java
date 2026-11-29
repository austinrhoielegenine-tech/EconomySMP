package com.zuq3r.core.revxrsal.commands.util;

import java.util.Objects;
import org.jetbrains.annotations.Contract;

public final class Preconditions {
   private Preconditions() {
      cannotInstantiate(Preconditions.class);
   }

   public static <T> void notEmpty(T[] var0, String var1) {
      if (var0.length == 0) {
         throw new IllegalStateException(var1);
      }
   }

   @Contract("null, _ -> fail; !null, _ -> param1")
   public static <T> T notNull(T var0, String var1) {
      return (T)Objects.requireNonNull(var0, var1 + " cannot be null!");
   }

   @Contract("_ -> fail")
   public static void cannotInstantiate(Class<?> var0) {
      throw new UnsupportedOperationException("Cannot instantiate " + var0 + "!");
   }
}
