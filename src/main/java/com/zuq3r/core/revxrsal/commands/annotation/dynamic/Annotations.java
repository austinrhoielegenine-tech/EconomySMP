package com.zuq3r.core.revxrsal.commands.annotation.dynamic;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class Annotations {
   public static <T extends Annotation> @NotNull T create(@NotNull Class<T> var0) {
      return (T)create(var0, Collections.emptyMap());
   }

   public static <T extends Annotation> @NotNull T create(@NotNull Class<T> var0, @NotNull Map<String, Object> var1) {
      Preconditions.notNull(var0, "type");
      Preconditions.notNull(var1, "members");
      return (T)(var0.cast(Proxy.newProxyInstance(var0.getClassLoader(), new Class[]{var0}, new DynamicAnnotationHandler(var0, var1))));
   }

   public static <T extends Annotation> @NotNull T create(@NotNull Class<T> var0, Object... var1) {
      Preconditions.notNull(var0, "type");
      Preconditions.notNull(var1, "members");
      if (var1.length % 2 != 0) {
         throw new IllegalArgumentException("Cannot have a non-even amount of members! Found " + var1.length);
      } else {
         HashMap var2 = new HashMap();

         for(int var3 = 0; var3 < var1.length; var3 += 2) {
            String var4 = String.valueOf(var1[var3]);
            Object var5 = var1[var3 + 1];
            var2.put(var4, var5);
         }

         return (T)(var0.cast(Proxy.newProxyInstance(var0.getClassLoader(), new Class[]{var0}, new DynamicAnnotationHandler(var0, var2))));
      }
   }

   private static int hashCode(Class<? extends Annotation> var0, Map<String, Object> var1) {
      int var2 = 0;

      for(Method var6 : var0.getDeclaredMethods()) {
         String var7 = var6.getName();
         Object var8 = var1.get(var7);
         var2 += 127 * var7.hashCode() ^ Arrays.deepHashCode(new Object[]{var8}) - 31;
      }

      return var2;
   }

   private static boolean equals(Class<? extends Annotation> var0, Map<String, Object> var1, Object var2) throws Exception {
      if (!var0.isInstance(var2)) {
         return false;
      } else {
         for(Method var6 : var0.getDeclaredMethods()) {
            String var7 = var6.getName();
            if (!Arrays.deepEquals(new Object[]{var6.invoke(var2)}, new Object[]{var1.get(var7)})) {
               return false;
            }
         }

         return true;
      }
   }

   private static String toString(Class<? extends Annotation> var0, Map<String, Object> var1) {
      StringBuilder var2 = (new StringBuilder()).append("@").append(var0.getName()).append("(");
      StringJoiner var3 = new StringJoiner(", ");

      for(Map.Entry var5 : var1.entrySet()) {
         var3.add((String)var5.getKey() + "=" + deepToString(var5.getValue()));
      }

      var2.append(var3);
      return var2.append(")").toString();
   }

   private static String deepToString(Object var0) {
      String var1 = Arrays.deepToString(new Object[]{var0});
      return var1.substring(1, var1.length() - 1);
   }

   private static final class DynamicAnnotationHandler implements InvocationHandler {
      private final Class<? extends Annotation> annotationType;
      private final Map<String, Object> annotationMembers;

      private DynamicAnnotationHandler(Class<? extends Annotation> var1, Map<String, Object> var2) {
         if (var1.isAnnotationPresent(CannotBeCreated.class)) {
            throw new IllegalArgumentException("Annotation @" + var1.getSimpleName() + " cannot be constructed using Annotations.create().");
         } else {
            this.annotationType = var1;
            this.annotationMembers = new HashMap(var2);

            for(Method var6 : var1.getDeclaredMethods()) {
               this.annotationMembers.putIfAbsent(var6.getName(), var6.getDefaultValue());
            }

         }
      }

      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         switch (var2.getName()) {
            case "toString":
               return Annotations.toString(this.annotationType, this.annotationMembers);
            case "hashCode":
               return Annotations.hashCode(this.annotationType, this.annotationMembers);
            case "equals":
               return Annotations.equals(this.annotationType, this.annotationMembers, var3[0]);
            case "annotationType":
               return this.annotationType;
            default:
               Object var6 = this.annotationMembers.get(var2.getName());
               if (var6 == null) {
                  throw new AbstractMethodError(var2.getName());
               } else {
                  Object var7 = var6 instanceof Supplier ? ((Supplier)var6).get() : var6;
                  if (var7 == null) {
                     throw new IllegalArgumentException("Received null for " + var2.getName() + "() in Annotations.create()!");
                  } else if (var2.getReturnType().isInstance(var6)) {
                     return var7;
                  } else {
                     if (var2.getReturnType().isArray()) {
                        Class var8 = var2.getReturnType().getComponentType();
                        if (var8.isInstance(var7)) {
                           Object var9 = Array.newInstance(var8, 1);
                           Array.set(var9, 0, var7);
                           return var9;
                        }
                     }

                     throw new IllegalArgumentException("Invalid value from Annotations.create(): Expected " + var2.getReturnType().getSimpleName() + ", found '" + var6 + "' of type " + var6.getClass().getSimpleName());
                  }
               }
         }
      }

      public Class<? extends Annotation> annotationType() {
         return this.annotationType;
      }

      public Map<String, Object> annotationMembers() {
         return this.annotationMembers;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 != null && var1.getClass() == this.getClass()) {
            DynamicAnnotationHandler var2 = (DynamicAnnotationHandler)var1;
            return Objects.equals(this.annotationType, var2.annotationType) && Objects.equals(this.annotationMembers, var2.annotationMembers);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return Objects.hash(new Object[]{this.annotationType, this.annotationMembers});
      }

      public String toString() {
         return "DynamicAnnotationHandler[annotationType=" + this.annotationType + ", annotationMembers=" + this.annotationMembers + ']';
      }
   }

   @Target({ElementType.ANNOTATION_TYPE})
   @Retention(RetentionPolicy.RUNTIME)
   public @interface CannotBeCreated {
   }
}
