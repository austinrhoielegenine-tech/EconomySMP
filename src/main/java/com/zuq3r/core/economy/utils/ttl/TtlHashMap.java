package com.zuq3r.core.economy.utils.ttl;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\u001f\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001dJ\b\u0010\"\u001a\u00020\u0011H\u0016J\u0017\u0010#\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\u00172\u0014\u0010&\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010'H\u0016J\b\u0010(\u001a\u00020\u0017H\u0016J\u0018\u0010)\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010$J\u0015\u0010*\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010+J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010+J\b\u00108\u001a\u00020\u0017H\u0002R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b`\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00028\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R&\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001060.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00100¨\u00069"},
   d2 = {"Lcom/zuq3r/core/economy/utils/ttl/TtlHashMap;", "K", "V", "", "Lcom/zuq3r/core/economy/utils/ttl/TtlHandler;", "ttlUnit", "Ljava/util/concurrent/TimeUnit;", "ttlValue", "", "<init>", "(Ljava/util/concurrent/TimeUnit;J)V", "timestamps", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "store", "ttl", "expired", "", "key", "", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "onExpire", "", "element", "(Ljava/lang/Object;)V", "getTimestamp", "(Ljava/lang/Object;)J", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "size", "", "getSize", "()I", "isEmpty", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "", "clear", "get", "containsValue", "(Ljava/lang/Object;)Z", "containsKey", "keys", "", "getKeys", "()Ljava/util/Set;", "values", "", "getValues", "()Ljava/util/Collection;", "entries", "", "getEntries", "clearExpired", "Economy"}
)
public final class TtlHashMap<K, V> implements Map<K, V>, TtlHandler<K>, KMutableMap {
   @NotNull
   private final HashMap<K, Long> timestamps;
   @NotNull
   private final HashMap<K, V> store;
   private final long ttl;

   public TtlHashMap(@NotNull TimeUnit ttlUnit, long ttlValue) {
      super();
      Intrinsics.checkNotNullParameter(ttlUnit, "ttlUnit");
      this.timestamps = new HashMap();
      this.store = new HashMap();
      this.ttl = ttlUnit.toNanos(ttlValue);
   }

   private final boolean expired(Object key, V value) {
      long var10000 = System.nanoTime();
      Object var10001 = ((Map)this.timestamps).get(key);
      Intrinsics.checkNotNull(var10001);
      return var10000 - ((Number)var10001).longValue() > this.ttl;
   }

   public void onExpire(K element) {
   }

   public long getTimestamp(K element) {
      Object var10000 = this.timestamps.get(element);
      Intrinsics.checkNotNull(var10000);
      return ((Number)var10000).longValue();
   }

   @Nullable
   public V put(K key, V value) {
      ((Map)this.timestamps).put(key, System.nanoTime());
      return (V)this.store.put(key, value);
   }

   public int getSize() {
      return this.store.size();
   }

   public boolean isEmpty() {
      return this.store.isEmpty();
   }

   @Nullable
   public V remove(Object key) {
      this.timestamps.remove(key);
      return (V)this.store.remove(key);
   }

   public void putAll(@NotNull Map<? extends K, ? extends V> from) {
      Intrinsics.checkNotNullParameter(from, "from");

      for(Map.Entry var3 : (Iterable<Map.Entry>)(Iterable)from.entrySet()) {
         Object key = var3.getKey();
         Object value = var3.getValue();
         this.put(key, value);
      }

   }

   public void clear() {
      this.timestamps.clear();
      this.store.clear();
   }

   @Nullable
   public V get(Object key) {
      Object value = this.store.get(key);
      Object var10000;
      if (value != null && this.expired(key, value)) {
         this.store.remove(key);
         this.timestamps.remove(key);
         var10000 = null;
      } else {
         var10000 = value;
      }

      return (V)var10000;
   }

   public boolean containsValue(Object value) {
      return this.store.containsValue(value);
   }

   public boolean containsKey(Object key) {
      Object value = this.store.get(key);
      boolean var10000;
      if (value != null && this.expired(key, value)) {
         this.store.remove(key);
         this.timestamps.remove(key);
         var10000 = false;
      } else {
         var10000 = this.store.containsKey(key);
      }

      return var10000;
   }

   @NotNull
   public Set<K> getKeys() {
      this.clearExpired();
      Set var10000 = Collections.unmodifiableSet(this.store.keySet());
      Intrinsics.checkNotNullExpressionValue(var10000, "unmodifiableSet(...)");
      return var10000;
   }

   @NotNull
   public Collection<V> getValues() {
      this.clearExpired();
      Collection var10000 = Collections.unmodifiableCollection(this.store.values());
      Intrinsics.checkNotNullExpressionValue(var10000, "unmodifiableCollection(...)");
      return var10000;
   }

   @NotNull
   public Set<Map.Entry<K, V>> getEntries() {
      this.clearExpired();
      Set var10000 = Collections.unmodifiableSet(this.store.entrySet());
      Intrinsics.checkNotNullExpressionValue(var10000, "unmodifiableSet(...)");
      return var10000;
   }

   private final void clearExpired() {
      for(Object key : this.store.keySet()) {
         this.get(key);
      }

   }
}
