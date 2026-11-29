package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils;

public final class NumberConversions {
   private NumberConversions() {
   }

   public static int floor(double var0) {
      int var2 = (int)var0;
      return (double)var2 == var0 ? var2 : var2 - (int)(Double.doubleToRawLongBits(var0) >>> 63);
   }

   public static int ceil(double var0) {
      int var2 = (int)var0;
      return (double)var2 == var0 ? var2 : var2 + (int)(~Double.doubleToRawLongBits(var0) >>> 63);
   }

   public static int round(double var0) {
      return floor(var0 + (double)0.5F);
   }

   public static double square(double var0) {
      return var0 * var0;
   }

   public static int toInt(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).intValue();
      } else {
         try {
            return Integer.parseInt(var0.toString());
         } catch (NullPointerException | NumberFormatException var2) {
            return 0;
         }
      }
   }

   public static float toFloat(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).floatValue();
      } else {
         try {
            return Float.parseFloat(var0.toString());
         } catch (NullPointerException | NumberFormatException var2) {
            return 0.0F;
         }
      }
   }

   public static double toDouble(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).doubleValue();
      } else {
         try {
            return Double.parseDouble(var0.toString());
         } catch (NullPointerException | NumberFormatException var2) {
            return (double)0.0F;
         }
      }
   }

   public static long toLong(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).longValue();
      } else {
         try {
            return Long.parseLong(var0.toString());
         } catch (NullPointerException | NumberFormatException var2) {
            return 0L;
         }
      }
   }

   public static short toShort(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).shortValue();
      } else {
         try {
            return Short.parseShort(var0.toString());
         } catch (NullPointerException | NumberFormatException var2) {
            return 0;
         }
      }
   }

   public static byte toByte(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).byteValue();
      } else {
         try {
            return Byte.parseByte(var0.toString());
         } catch (NullPointerException | NumberFormatException var2) {
            return 0;
         }
      }
   }
}
