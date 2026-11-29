package com.zuq3r.core.revxrsal.commands.reflect.ktx;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.util.Optional;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.util.Lazy;

public final class KotlinConstants {
   public static final Object ABSENT_VALUE = new Object();
   private static final Supplier<Class<?>> CONTINUATION = Lazy.<Class<?>>of(() -> findClass("kotlin.coroutines.Continuation"));
   private static final Supplier<Class<? extends Annotation>> METADATA = Lazy.<Class<? extends Annotation>>of(() -> {
      Class var0 = findClass("kotlin.Metadata");
      return var0 == null ? null : var0.asSubclass(Annotation.class);
   });

   private KotlinConstants() {
   }

   private static @Nullable Class<?> findClass(@NotNull String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var2) {
         return null;
      }
   }

   public static boolean isStaticFinal(int var0) {
      return Modifier.isStatic(var0) && Modifier.isFinal(var0);
   }

   public static @Nullable Object defaultPrimitiveValue(Class<?> var0) {
      if (var0 == Integer.TYPE) {
         return 0;
      } else if (var0 == Long.TYPE) {
         return 0L;
      } else if (var0 == Float.TYPE) {
         return 0.0F;
      } else if (var0 == Double.TYPE) {
         return (double)0.0F;
      } else if (var0 == Short.TYPE) {
         return 0;
      } else if (var0 == Byte.TYPE) {
         return 0;
      } else if (var0 == Boolean.TYPE) {
         return false;
      } else if (var0 == Character.TYPE) {
         return '\u0000';
      } else {
         return var0 == Optional.class ? Optional.empty() : null;
      }
   }

   public static @Nullable Class<?> continuation() {
      return (Class)CONTINUATION.get();
   }

   public static boolean isKotlinClass(@NotNull Class<?> var0) {
      return METADATA.get() != null && var0.isAnnotationPresent((Class)METADATA.get());
   }
}
