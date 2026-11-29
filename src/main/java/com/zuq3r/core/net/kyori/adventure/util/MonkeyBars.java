package com.zuq3r.core.net.kyori.adventure.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;

public final class MonkeyBars {
   private MonkeyBars() {
   }

   @SafeVarargs
   public static <E extends Enum<E>> @NotNull Set<E> enumSet(final Class<E> type, final @NotNull E... constants) {
      EnumSet var2 = EnumSet.noneOf(type);
      Collections.addAll(var2, constants);
      return Collections.unmodifiableSet(var2);
   }

   public static <T> @NotNull List<T> addOne(final @NotNull List<T> oldList, final T newElement) {
      if (oldList.isEmpty()) {
         return Collections.singletonList(newElement);
      } else {
         ArrayList var2 = new ArrayList(oldList.size() + 1);
         var2.addAll(oldList);
         var2.add(newElement);
         return Collections.unmodifiableList(var2);
      }
   }

   @SafeVarargs
   public static <I, O> @NotNull List<O> nonEmptyArrayToList(final @NotNull Function<I, O> mapper, final @NotNull I first, final @NotNull I... others) {
      ArrayList var3 = new ArrayList(others.length + 1);
      var3.add(mapper.apply(first));

      for(Object var7 : others) {
         var3.add(Objects.requireNonNull(mapper.apply(Objects.requireNonNull(var7, "source[?]")), "mapper(source[?])"));
      }

      return Collections.unmodifiableList(var3);
   }

   public static <I, O> @NotNull List<O> toUnmodifiableList(final @NotNull Function<I, O> mapper, final @NotNull Iterable<? extends I> source) {
      ArrayList var2 = source instanceof Collection ? new ArrayList(((Collection)source).size()) : new ArrayList();

      for(Object var4 : source) {
         var2.add(Objects.requireNonNull(mapper.apply(Objects.requireNonNull(var4, "source[?]")), "mapper(source[?])"));
      }

      return Collections.unmodifiableList(var2);
   }
}
