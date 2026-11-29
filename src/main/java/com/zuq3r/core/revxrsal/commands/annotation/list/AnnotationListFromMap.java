package com.zuq3r.core.revxrsal.commands.annotation.list;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;
import com.zuq3r.core.revxrsal.commands.annotation.DistributeOnMethods;
import com.zuq3r.core.revxrsal.commands.annotation.dynamic.AnnotationReplacer;
import com.zuq3r.core.revxrsal.commands.util.Classes;

final class AnnotationListFromMap implements AnnotationList {
   private final Map<Class<? extends Annotation>, Annotation> annotations;

   public AnnotationListFromMap(Map<Class<? extends Annotation>, Annotation> var1) {
      this.annotations = var1;
   }

   public static @NotNull AnnotationList createFrom(@NotNull Collection<Annotation> var0) {
      return (AnnotationList)(var0.isEmpty() ? AnnotationList.empty() : new AnnotationListFromMap(toMap(var0)));
   }

   public static @NotNull AnnotationList createFor(@NotNull AnnotatedElement var0) {
      Map var1 = toMap(var0.getAnnotations());
      return (AnnotationList)(var1.isEmpty() ? AnnotationList.empty() : new AnnotationListFromMap(var1));
   }

   public static @NotNull Map<Class<? extends Annotation>, Annotation> toMap(@NotNull Iterable<Annotation> var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for(Annotation var3 : var0) {
         var1.put(var3.annotationType(), var3);
      }

      return var1;
   }

   public static @NotNull Map<Class<? extends Annotation>, Annotation> toMap(@NotNull Annotation[] var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for(Annotation var5 : var0) {
         var1.put(var5.annotationType(), var5);
      }

      return var1;
   }

   private static void distributeAnnotations(@NotNull Map<Class<? extends Annotation>, Annotation> var0, @NotNull Method var1, @NotNull Map<Class<? extends Annotation>, Set<AnnotationReplacer<?>>> var2) {
      for(Class var3 = var1.getDeclaringClass(); var3 != null; var3 = var3.getDeclaringClass()) {
         for(Annotation var6 : AnnotationList.create(var3).replaceAnnotations(var3, var2)) {
            if (var6.annotationType().isAnnotationPresent(DistributeOnMethods.class)) {
               var0.putIfAbsent(var6.annotationType(), var6);
            }
         }
      }

   }

   public <T extends Annotation> @Nullable T get(@NotNull Class<T> var1) {
      Classes.checkRetention(var1);
      return (T)(this.annotations.get(var1));
   }

   public <R, T extends Annotation> @Nullable R map(@NotNull Class<T> var1, Function<T, R> var2) {
      Annotation var3 = this.get(var1);
      return (R)(var3 != null ? var2.apply(var3) : null);
   }

   public <R, T extends Annotation> R mapOr(@NotNull Class<T> var1, Function<T, R> var2, R var3) {
      Annotation var4 = this.get(var1);
      return var4 != null ? var2.apply(var4) : var3;
   }

   public <R, T extends Annotation> R mapOrGet(@NotNull Class<T> var1, @NotNull Function<T, R> var2, @NotNull Supplier<R> var3) {
      Annotation var4 = this.get(var1);
      return (R)(var4 != null ? var2.apply(var4) : var3.get());
   }

   public <T extends Annotation> @NotNull T require(@NotNull Class<T> var1, @NotNull String var2) {
      Annotation var3 = this.get(var1);
      return (T)var3;
   }

   public <T extends Annotation> boolean contains(@NotNull Class<T> var1) {
      Classes.checkRetention(var1);
      return this.annotations.containsKey(var1);
   }

   public @NotNull AnnotationList replaceAnnotations(@NotNull AnnotatedElement var1, @NotNull Map<Class<? extends Annotation>, Set<AnnotationReplacer<?>>> var2) {
      LinkedHashMap var3 = new LinkedHashMap(this.annotations);

      for(Annotation var5 : this.annotations.values()) {
         for(AnnotationReplacer var7 : (Set)var2.getOrDefault(var5.annotationType(), Collections.emptySet())) {
            Collection var8 = var7.replaceAnnotation(var1, var5);
            if (var8 != null) {
               var3.putAll(toMap(var8));
            }
         }
      }

      if (var1 instanceof Method) {
         Method var9 = (Method)var1;
         distributeAnnotations(var3, var9, var2);
      }

      return new AnnotationListFromMap(var3);
   }

   public @NotNull Map<Class<?>, Annotation> toMutableMap() {
      return new LinkedHashMap(this.annotations);
   }

   public boolean isEmpty() {
      return this.annotations.isEmpty();
   }

   public @NotNull @UnmodifiableView Iterator<Annotation> iterator() {
      return com.zuq3r.core.revxrsal.commands.util.Collections.<Annotation>unmodifiableIterator(this.annotations.values().iterator());
   }

   public boolean any(@NotNull Predicate<Annotation> var1) {
      for(Annotation var3 : this.annotations.values()) {
         if (var1.test(var3)) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   public AnnotationList withAnnotations(boolean var1, @NotNull Annotation... var2) {
      LinkedHashMap var3 = new LinkedHashMap(this.annotations);

      for(Annotation var7 : var2) {
         if (var1) {
            var3.put(var7.annotationType(), var7);
         } else {
            var3.putIfAbsent(var7.annotationType(), var7);
         }
      }

      return new AnnotationListFromMap(var3);
   }
}
