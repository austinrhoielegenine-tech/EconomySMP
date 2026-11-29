package com.zuq3r.core.revxrsal.commands.util;

import org.jetbrains.annotations.NotNull;

public final class Numbers {
   private Numbers() {
      Preconditions.cannotInstantiate(Numbers.class);
   }

   public static @NotNull Number getMinValue(@NotNull Class<?> var0) {
      var0 = Classes.wrap(var0);
      if (var0 == Byte.class) {
         return -128;
      } else if (var0 == Short.class) {
         return Short.MIN_VALUE;
      } else if (var0 == Integer.class) {
         return Integer.MIN_VALUE;
      } else if (var0 == Long.class) {
         return Long.MIN_VALUE;
      } else if (var0 == Float.class) {
         return Float.MIN_VALUE;
      } else if (var0 == Double.class) {
         return Double.MIN_VALUE;
      } else {
         throw new IllegalArgumentException("Unsupported type: " + var0.getName());
      }
   }

   public static @NotNull Number getMaxValue(@NotNull Class<?> var0) {
      var0 = Classes.wrap(var0);
      if (var0 == Byte.class) {
         return 127;
      } else if (var0 == Short.class) {
         return 32767;
      } else if (var0 == Integer.class) {
         return Integer.MAX_VALUE;
      } else if (var0 == Long.class) {
         return Long.MAX_VALUE;
      } else if (var0 == Float.class) {
         return Float.MAX_VALUE;
      } else if (var0 == Double.class) {
         return Double.MAX_VALUE;
      } else {
         throw new IllegalArgumentException("Unsupported type: " + var0.getName());
      }
   }

   public static boolean isDecimal(@NotNull Class<?> var0) {
      var0 = Classes.wrap(var0);
      return var0 == Float.class || var0 == Double.class;
   }
}
