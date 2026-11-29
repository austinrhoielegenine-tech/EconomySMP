package com.zuq3r.core.revxrsal.commands.util;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InstanceCreator {
   private InstanceCreator() {
      Preconditions.cannotInstantiate(InstanceCreator.class);
   }

   public static <T> @NotNull T create(@NotNull Class<? extends T> var0) {
      if (var0.isAnnotation()) {
         throw new IllegalArgumentException("Cannot construct annotation types");
      } else if (var0.isArray()) {
         return (T)Array.newInstance(var0, 0);
      } else if (var0.isEnum()) {
         return (T)firstEnum(var0.asSubclass(Enum.class));
      } else {
         if (var0.isInterface()) {
            Object var1 = fromSingletonField(var0);
            if (var1 != null) {
               return (T)var1;
            }

            var1 = fromGetter(var0);
            if (var1 == null) {
               throw new IllegalArgumentException("Attempted to construct an interface that has no getInstance()-like methods or INSTANCE-like fields");
            }
         }

         Object var3 = fromNoArgConstructor(var0);
         if (var3 == null) {
            var3 = fromSingletonField(var0);
         }

         if (var3 != null) {
            return (T)var3;
         } else {
            var3 = fromGetter(var0);
            return (T)var3;
         }
      }
   }

   private static <T> @Nullable T fromNoArgConstructor(Class<? extends T> var0) {
      try {
         Constructor var1 = var0.getDeclaredConstructor();
         var1.setAccessible(true);
         return (T)var1.newInstance();
      } catch (ReflectiveOperationException var2) {
         return null;
      }
   }

   private static <T> T fromGetter(Class<? extends T> var0) {
      for(Method var4 : var0.getDeclaredMethods()) {
         if (var0.isAssignableFrom(var4.getReturnType()) && Modifier.isStatic(var4.getModifiers()) && var4.getParameterCount() == 0) {
            var4.setAccessible(true);

            try {
               return (T)var4.invoke((Object)null);
            } catch (InvocationTargetException | IllegalAccessException var6) {
               throw new RuntimeException(var6);
            }
         }
      }

      return null;
   }

   private static <T extends Enum> @NotNull T firstEnum(Class<? extends T> var0) {
      Enum[] var1 = (Enum[])var0.getEnumConstants();
      if (var1.length == 0) {
         throw new IllegalArgumentException("Attempted to construct an enum that has no fields");
      } else {
         return (T)var1[0];
      }
   }

   private static <T> @Nullable T fromSingletonField(Class<? extends T> var0) {
      for(Field var4 : var0.getDeclaredFields()) {
         if (var0.isAssignableFrom(var4.getType()) && Modifier.isStatic(var4.getModifiers())) {
            var4.setAccessible(true);

            try {
               return (T)var4.get((Object)null);
            } catch (IllegalAccessException var6) {
               throw new RuntimeException(var6);
            }
         }
      }

      return null;
   }
}
