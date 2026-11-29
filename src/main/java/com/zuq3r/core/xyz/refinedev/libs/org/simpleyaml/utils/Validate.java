package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public class Validate {
   public static void isTrue(boolean var0, String var1, Object var2) {
      if (!var0) {
         throw new IllegalArgumentException(var1 + var2);
      }
   }

   public static void isTrue(boolean var0, String var1, long var2) {
      if (!var0) {
         throw new IllegalArgumentException(var1 + var2);
      }
   }

   public static void isTrue(boolean var0, String var1, double var2) {
      if (!var0) {
         throw new IllegalArgumentException(var1 + var2);
      }
   }

   public static void isTrue(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void isTrue(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException("The validated expression is false");
      }
   }

   public static void notNull(Object var0) {
      notNull(var0, "The validated object is null");
   }

   public static void notNull(Object var0, String var1) {
      if (var0 == null) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void notEmpty(Object[] var0, String var1) {
      if (var0 == null || var0.length == 0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void notEmpty(Object[] var0) {
      notEmpty(var0, "The validated array is empty");
   }

   public static void notEmpty(Collection<?> var0, String var1) {
      if (var0 == null || var0.size() == 0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void notEmpty(Collection<?> var0) {
      notEmpty(var0, "The validated collection is empty");
   }

   public static void notEmpty(Map<?, ?> var0, String var1) {
      if (var0 == null || var0.size() == 0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void notEmpty(Map<?, ?> var0) {
      notEmpty(var0, "The validated map is empty");
   }

   public static void notEmpty(String var0, String var1) {
      if (var0 == null || var0.length() == 0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void notEmpty(String var0) {
      notEmpty(var0, "The validated string is empty");
   }

   public static void noNullElements(Object[] var0, String var1) {
      notNull(var0);

      for(Object var5 : var0) {
         if (var5 == null) {
            throw new IllegalArgumentException(var1);
         }
      }

   }

   public static void noNullElements(Object[] var0) {
      notNull(var0);

      for(int var1 = 0; var1 < var0.length; ++var1) {
         if (var0[var1] == null) {
            throw new IllegalArgumentException("The validated array contains null element at index: " + var1);
         }
      }

   }

   public static void noNullElements(Collection<?> var0, String var1) {
      notNull(var0);

      for(Object var3 : var0) {
         if (var3 == null) {
            throw new IllegalArgumentException(var1);
         }
      }

   }

   public static void noNullElements(Collection<?> var0) {
      notNull(var0);
      int var1 = 0;

      for(Iterator var2 = var0.iterator(); var2.hasNext(); ++var1) {
         if (var2.next() == null) {
            throw new IllegalArgumentException("The validated collection contains null element at index: " + var1);
         }
      }

   }

   public static void allElementsOfType(Collection<?> var0, Class<?> var1, String var2) {
      notNull(var0);
      notNull(var1);

      for(Object var4 : var0) {
         if (!var1.isInstance(var4)) {
            throw new IllegalArgumentException(var2);
         }
      }

   }

   public static void allElementsOfType(Collection<?> var0, Class<?> var1) {
      notNull(var0);
      notNull(var1);
      int var2 = 0;

      for(Iterator var3 = var0.iterator(); var3.hasNext(); ++var2) {
         if (!var1.isInstance(var3.next())) {
            throw new IllegalArgumentException("The validated collection contains an element not of type " + var1.getName() + " at index: " + var2);
         }
      }

   }
}
