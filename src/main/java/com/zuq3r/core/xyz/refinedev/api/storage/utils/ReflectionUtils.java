package com.zuq3r.core.xyz.refinedev.api.storage.utils;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class ReflectionUtils {
   private static final Logger LOGGER = LogManager.getLogger(ReflectionUtils.class);
   private static Field LOOKUP_FIELD;
   private static Field MODIFIERS_FIELD;

   public static Field getField(String[] var0, Object var1) {
      try {
         Field var2 = var1.getClass().getField(toFieldName(var0[var0.length - 1]));
         setAccessible(var2);
         return var2;
      } catch (Exception var3) {
         return null;
      }
   }

   public static String toFieldName(String var0) {
      return var0.toUpperCase().replaceAll("-", "_");
   }

   public static String toNodeName(String var0) {
      return var0.toUpperCase().replace("_", "-");
   }

   public static void setAccessible(Field var0) {
      setAccessibleNonFinal(var0);
   }

   public static void setAccessibleNonFinal(Field var0) {
      var0.setAccessible(true);
      if (Modifier.isFinal(var0.getModifiers())) {
         try {
            if (getVersion() > 11) {
               ((MethodHandles.Lookup)LOOKUP_FIELD.get((Object)null)).findSetter(Field.class, "modifiers", Integer.TYPE).invokeExact(var0, var0.getModifiers() & -17);
            } else {
               MODIFIERS_FIELD.setInt(var0, var0.getModifiers() & -17);
            }
         } catch (Throwable var2) {
            LOGGER.error(var2.getMessage(), var2);
         }
      }

   }

   public static int getVersion() {
      String var0 = System.getProperty("java.version");
      if (var0.startsWith("1.")) {
         var0 = var0.substring(2, 3);
      } else {
         int var1 = var0.indexOf(".");
         if (var1 != -1) {
            var0 = var0.substring(0, var1);
         }
      }

      return Integer.parseInt(var0);
   }

   private ReflectionUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   static {
      if (getVersion() > 11) {
         try {
            LOOKUP_FIELD = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
            LOOKUP_FIELD.setAccessible(true);
         } catch (Throwable var2) {
            System.out.println("Failed to find trusted lookup field.");
            var2.printStackTrace();
         }
      } else {
         try {
            MODIFIERS_FIELD = Field.class.getDeclaredField("modifiers");
            MODIFIERS_FIELD.setAccessible(true);
         } catch (Throwable var1) {
            System.out.println("Failed to find modifiers field.");
            var1.printStackTrace();
         }
      }

   }
}
