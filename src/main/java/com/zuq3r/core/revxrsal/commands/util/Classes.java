package com.zuq3r.core.revxrsal.commands.util;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Classes {
   private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER;
   private static final Map<Class<?>, Class<?>> WRAPPER_TO_PRIMITIVE;

   private Classes() {
      Preconditions.cannotInstantiate(Classes.class);
   }

   public static Class<?> getType(@NotNull Object var0) {
      return var0 instanceof Class ? (Class)var0 : var0.getClass();
   }

   public static <T> Class<T> wrap(Class<T> var0) {
      Preconditions.notNull(var0, "type");
      Class var1 = (Class)PRIMITIVE_TO_WRAPPER.get(var0);
      return var1 == null ? var0 : var1;
   }

   public static @Nullable Type arrayComponentType(Type var0) {
      if (var0 instanceof GenericArrayType) {
         return ((GenericArrayType)var0).getGenericComponentType();
      } else {
         return var0 instanceof Class ? ((Class)var0).getComponentType() : null;
      }
   }

   public static <T> Class<T> unwrap(Class<T> var0) {
      Preconditions.notNull(var0, "type");
      Class var1 = (Class)WRAPPER_TO_PRIMITIVE.get(var0);
      return var1 == null ? var0 : var1;
   }

   public static boolean isWrapperType(Class<?> var0) {
      Preconditions.notNull(var0, "type");
      return WRAPPER_TO_PRIMITIVE.containsKey(var0);
   }

   public static Class<?> getRawType(Type var0) {
      if (var0 instanceof Class) {
         return (Class)var0;
      } else if (var0 instanceof ParameterizedType) {
         ParameterizedType var4 = (ParameterizedType)var0;
         Type var2 = var4.getRawType();
         if (!(var2 instanceof Class)) {
            throw new IllegalStateException("Expected a Class, found a " + var2);
         } else {
            return (Class)var2;
         }
      } else if (var0 instanceof GenericArrayType) {
         Type var3 = ((GenericArrayType)var0).getGenericComponentType();
         return Array.newInstance(getRawType(var3), 0).getClass();
      } else if (var0 instanceof TypeVariable) {
         return Object.class;
      } else if (var0 instanceof WildcardType) {
         return getRawType(((WildcardType)var0).getUpperBounds()[0]);
      } else {
         String var1 = var0 == null ? "null" : var0.getClass().getName();
         throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + var0 + "> is of type " + var1);
      }
   }

   /** @deprecated */
   @Deprecated
   @Contract("_,_ -> param2")
   public static Type getFirstGeneric(@NotNull Class<?> var0, @NotNull Type var1) {
      return var1;
   }

   public static Type getFirstGeneric(@NotNull Type var0, @NotNull Type var1) {
      try {
         return ((ParameterizedType)var0).getActualTypeArguments()[0];
      } catch (ClassCastException var3) {
         return var1;
      }
   }

   public static boolean isClassPresent(@NotNull String var0) {
      try {
         Class.forName(var0);
         return true;
      } catch (Throwable var2) {
         return false;
      }
   }

   private static void addPrimitive(Map<Class<?>, Class<?>> var0, Map<Class<?>, Class<?>> var1, Class<?> var2, Class<?> var3) {
      var0.put(var2, var3);
      var1.put(var3, var2);
   }

   public static void checkRetention(@NotNull Class<? extends Annotation> var0) {
      if (!var0.isAnnotationPresent(Retention.class) || ((Retention)var0.getAnnotation(Retention.class)).value() != RetentionPolicy.RUNTIME) {
         throw new IllegalArgumentException("Tried to check for annotation @" + var0.getName() + ", but it does not have @Retention(RetentionPolicy.RUNTIME)! As such, it may be present but we cannot see it.");
      }
   }

   static {
      LinkedHashMap var0 = new LinkedHashMap(16);
      LinkedHashMap var1 = new LinkedHashMap(16);
      addPrimitive(var0, var1, Boolean.TYPE, Boolean.class);
      addPrimitive(var0, var1, Byte.TYPE, Byte.class);
      addPrimitive(var0, var1, Character.TYPE, Character.class);
      addPrimitive(var0, var1, Double.TYPE, Double.class);
      addPrimitive(var0, var1, Float.TYPE, Float.class);
      addPrimitive(var0, var1, Integer.TYPE, Integer.class);
      addPrimitive(var0, var1, Long.TYPE, Long.class);
      addPrimitive(var0, var1, Short.TYPE, Short.class);
      addPrimitive(var0, var1, Void.TYPE, Void.class);
      PRIMITIVE_TO_WRAPPER = java.util.Collections.unmodifiableMap(var0);
      WRAPPER_TO_PRIMITIVE = java.util.Collections.unmodifiableMap(var1);
   }
}
