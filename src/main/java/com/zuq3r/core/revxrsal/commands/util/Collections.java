package com.zuq3r.core.revxrsal.commands.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;

public final class Collections {
   private Collections() {
      Preconditions.cannotInstantiate(Collections.class);
   }

   @Contract(
      pure = true
   )
   @CheckReturnValue
   public static <L, K, V> Map<L, V> mapKeys(Map<K, V> var0, Function<K, L> var1) {
      HashMap var2 = new HashMap();

      for(Map.Entry var4 : var0.entrySet()) {
         if (var2.put(var1.apply(var4.getKey()), var4.getValue()) != null) {
            throw new IllegalStateException("Duplicate key");
         }
      }

      return var2;
   }

   public static <T> T getOrNull(T[] var0, int var1) {
      return (T)(var1 >= 0 && var1 <= lastIndex(var0) ? var0[var1] : null);
   }

   public static <T> T getOrNull(List<T> var0, int var1) {
      return (T)(var1 >= 0 && var1 <= var0.size() - 1 ? var0.get(var1) : null);
   }

   private static int lastIndex(Object[] var0) {
      return var0.length - 1;
   }

   @Contract(
      pure = true,
      value = "null, _ -> fail; _, _ -> new"
   )
   @CheckReturnValue
   public static <T> Object[] insertAtBeginning(@NotNull T[] var0, @Nullable T var1) {
      Preconditions.notNull(var0, "original array");
      int var2 = var0.length + 1;
      Object[] var3 = new Object[var2];
      var3[0] = var1;
      System.arraycopy(var0, 0, var3, 1, var0.length);
      return var3;
   }

   public static <T> @NotNull T first(@NotNull Iterable<T> var0, @NotNull Predicate<T> var1) {
      for(Object var3 : var0) {
         if (var1.test(var3)) {
            return (T)var3;
         }
      }

      throw new IllegalStateException("No element found matching the predicate");
   }

   @Contract(
      pure = true
   )
   @CheckReturnValue
   public static <T> @NotNull List<T> filter(@NotNull Iterable<T> var0, @NotNull Predicate<T> var1) {
      ArrayList var2 = new ArrayList();

      for(Object var4 : var0) {
         if (var1.test(var4)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   @Contract(
      pure = true
   )
   @CheckReturnValue
   public static <U, T> @NotNull List<T> map(@NotNull Iterable<U> var0, @NotNull Function<U, T> var1) {
      ArrayList var2 = new ArrayList();

      for(Object var4 : var0) {
         var2.add(var1.apply(var4));
      }

      return var2;
   }

   @Contract(
      pure = true
   )
   @CheckReturnValue
   public static <U, T> @NotNull List<T> map(@NotNull U[] var0, @NotNull Function<U, T> var1) {
      ArrayList var2 = new ArrayList();

      for(Object var6 : var0) {
         var2.add(var1.apply(var6));
      }

      return var2;
   }

   public static <T> boolean any(@NotNull Iterable<T> var0, Predicate<T> var1) {
      for(Object var3 : var0) {
         if (var1.test(var3)) {
            return true;
         }
      }

      return false;
   }

   public static <T> int count(@NotNull Iterable<T> var0, Predicate<T> var1) {
      int var2 = 0;

      for(Object var4 : var0) {
         if (var1.test(var4)) {
            ++var2;
         }
      }

      return var2;
   }

   public static <U, T> @NotNull LinkedList<T> mapToLinkedList(@NotNull Iterable<U> var0, @NotNull Function<U, T> var1) {
      LinkedList var2 = new LinkedList();

      for(Object var4 : var0) {
         var2.add(var1.apply(var4));
      }

      return var2;
   }

   public static <E> @NotNull @UnmodifiableView Iterator<E> unmodifiableIterator(@NotNull Iterator<E> var0) {
      return new UnmodifiableIterator<E>(var0);
   }

   @Contract("_ -> new")
   @CheckReturnValue
   public static <K, V> @Unmodifiable @NotNull Map<K, V> copyMap(@NotNull Map<K, V> var0) {
      return var0 instanceof LinkedHashMap ? java.util.Collections.unmodifiableMap(new LinkedHashMap(var0)) : java.util.Collections.unmodifiableMap(new HashMap(var0));
   }

   @Contract("_ -> new")
   @CheckReturnValue
   public static <T> @Unmodifiable @NotNull List<T> copyList(@NotNull Collection<T> var0) {
      return java.util.Collections.unmodifiableList(new ArrayList(var0));
   }

   static final class UnmodifiableIterator<E> implements Iterator<E> {
      private final Iterator<? extends E> iterator;

      private UnmodifiableIterator(Iterator<? extends E> var1) {
         this.iterator = var1;
      }

      public static <E> Iterator<E> create(Iterator<? extends E> var0) {
         if (var0 == null) {
            throw new NullPointerException("The iterator can not be null.");
         } else {
            return new UnmodifiableIterator<E>(var0);
         }
      }

      public boolean hasNext() {
         return this.iterator.hasNext();
      }

      public E next() {
         return (E)this.iterator.next();
      }

      public void remove() {
         throw new UnsupportedOperationException("Iterator.remove() is disabled.");
      }
   }
}
