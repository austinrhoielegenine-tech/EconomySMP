package com.zuq3r.core.net.kyori.adventure.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.IntFunction;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Index<K, V> {
   private final Map<K, V> keyToValue;
   private final Map<V, K> valueToKey;

   private Index(final Map<K, V> keyToValue, final Map<V, K> valueToKey) {
      this.keyToValue = keyToValue;
      this.valueToKey = valueToKey;
   }

   public static <K, V extends Enum<V>> @NotNull Index<K, V> create(final Class<V> type, final @NotNull Function<? super V, ? extends K> keyFunction) {
      return create(type, keyFunction, (Enum[])type.getEnumConstants());
   }

   @SafeVarargs
   public static <K, V extends Enum<V>> @NotNull Index<K, V> create(final Class<V> type, final @NotNull Function<? super V, ? extends K> keyFunction, final @NotNull V... values) {
      return create(values, (IntFunction)((var1) -> new EnumMap(type)), keyFunction);
   }

   @SafeVarargs
   public static <K, V> @NotNull Index<K, V> create(final @NotNull Function<? super V, ? extends K> keyFunction, final @NotNull V... values) {
      return create(values, HashMap::new, keyFunction);
   }

   public static <K, V> @NotNull Index<K, V> create(final @NotNull Function<? super V, ? extends K> keyFunction, final @NotNull List<V> constants) {
      return create(constants, HashMap::new, keyFunction);
   }

   private static <K, V> @NotNull Index<K, V> create(final V[] values, final IntFunction<Map<V, K>> valueToKeyFactory, final @NotNull Function<? super V, ? extends K> keyFunction) {
      return create(Arrays.asList(values), valueToKeyFactory, keyFunction);
   }

   private static <K, V> @NotNull Index<K, V> create(final List<V> values, final IntFunction<Map<V, K>> valueToKeyFactory, final @NotNull Function<? super V, ? extends K> keyFunction) {
      int var3 = values.size();
      HashMap var4 = new HashMap(var3);
      Map var5 = (Map)valueToKeyFactory.apply(var3);

      for(int var6 = 0; var6 < var3; ++var6) {
         Object var7 = values.get(var6);
         Object var8 = keyFunction.apply(var7);
         if (var4.putIfAbsent(var8, var7) != null) {
            throw new IllegalStateException(String.format("Key %s already mapped to value %s", var8, var4.get(var8)));
         }

         if (var5.putIfAbsent(var7, var8) != null) {
            throw new IllegalStateException(String.format("Value %s already mapped to key %s", var7, var5.get(var7)));
         }
      }

      return new Index<K, V>(Collections.unmodifiableMap(var4), Collections.unmodifiableMap(var5));
   }

   public @NotNull Set<K> keys() {
      return Collections.unmodifiableSet(this.keyToValue.keySet());
   }

   public @Nullable K key(final @NotNull V value) {
      return (K)this.valueToKey.get(value);
   }

   public @NotNull K keyOrThrow(final @NotNull V value) {
      Object var2 = this.key(value);
      return (K)var2;
   }

   @Contract("_, null -> null; _, !null -> !null")
   public K keyOr(final @NotNull V value, final @Nullable K defaultKey) {
      Object var3 = this.key(value);
      return var3 == null ? defaultKey : var3;
   }

   public @NotNull Set<V> values() {
      return Collections.unmodifiableSet(this.valueToKey.keySet());
   }

   public @Nullable V value(final @NotNull K key) {
      return (V)this.keyToValue.get(key);
   }

   public @NotNull V valueOrThrow(final @NotNull K key) {
      Object var2 = this.value(key);
      return (V)var2;
   }

   @Contract("_, null -> null; _, !null -> !null")
   public V valueOr(final @NotNull K key, final @Nullable V defaultValue) {
      Object var3 = this.value(key);
      return var3 == null ? defaultValue : var3;
   }

   public @NotNull Map<K, V> keyToValue() {
      return Collections.unmodifiableMap(this.keyToValue);
   }

   public @NotNull Map<V, K> valueToKey() {
      return Collections.unmodifiableMap(this.valueToKey);
   }
}
