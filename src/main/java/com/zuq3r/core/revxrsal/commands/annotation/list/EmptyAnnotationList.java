package com.zuq3r.core.revxrsal.commands.annotation.list;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;
import com.zuq3r.core.revxrsal.commands.annotation.dynamic.AnnotationReplacer;
import com.zuq3r.core.revxrsal.commands.util.Classes;

final class EmptyAnnotationList implements AnnotationList {
   public static final EmptyAnnotationList INSTANCE = new EmptyAnnotationList();

   public <T extends Annotation> @Nullable T get(@NotNull Class<T> var1) {
      Classes.checkRetention(var1);
      return null;
   }

   public <R, T extends Annotation> @Nullable R map(@NotNull Class<T> var1, Function<T, R> var2) {
      Classes.checkRetention(var1);
      return null;
   }

   public <R, T extends Annotation> R mapOr(@NotNull Class<T> var1, Function<T, R> var2, R var3) {
      Classes.checkRetention(var1);
      return var3;
   }

   public <R, T extends Annotation> R mapOrGet(@NotNull Class<T> var1, @NotNull Function<T, R> var2, @NotNull Supplier<R> var3) {
      Classes.checkRetention(var1);
      return (R)var3.get();
   }

   public <T extends Annotation> @NotNull T require(@NotNull Class<T> var1, @NotNull String var2) {
      Classes.checkRetention(var1);
      throw new IllegalStateException(var2);
   }

   public <T extends Annotation> boolean contains(@NotNull Class<T> var1) {
      Classes.checkRetention(var1);
      return false;
   }

   public boolean isEmpty() {
      return true;
   }

   public @NotNull AnnotationList replaceAnnotations(@NotNull AnnotatedElement var1, @NotNull Map<Class<? extends Annotation>, Set<AnnotationReplacer<?>>> var2) {
      return this;
   }

   public @NotNull @UnmodifiableView Iterator<Annotation> iterator() {
      return Collections.emptyIterator();
   }

   public @NotNull Map<Class<?>, Annotation> toMutableMap() {
      return new HashMap();
   }

   public @NotNull AnnotationList withAnnotations(boolean var1, Annotation... var2) {
      Map var3 = AnnotationListFromMap.toMap(var2);
      return new AnnotationListFromMap(var3);
   }

   public boolean any(@NotNull Predicate<Annotation> var1) {
      return false;
   }
}
