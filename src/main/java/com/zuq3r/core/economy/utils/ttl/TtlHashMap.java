package com.zuq3r.core.economy.utils.ttl;

import java.util.*;
import java.util.concurrent.TimeUnit;

public final class TtlHashMap<K,V> extends AbstractMap<K,V> implements TtlHandler<K> {
 private final Map<K,Long> timestamps=new HashMap<>();
 private final Map<K,V> store=new HashMap<>();
 private final long ttl;
 public TtlHashMap(TimeUnit unit,long value){this.ttl=unit.toNanos(value);}
 private boolean expired(K key){Long stamp=timestamps.get(key);return stamp==null||System.nanoTime()-stamp>ttl;}
 public void onExpire(K element){}
 public long getTimestamp(K element){Long t=timestamps.get(element);return t==null?0L:t;}
 @Override public V put(K key,V value){timestamps.put(key,System.nanoTime());return store.put(key,value);}
 @Override public V get(Object key){V v=store.get(key);if(v!=null&&expired((K)key)){store.remove(key);timestamps.remove(key);onExpire((K)key);return null;}return v;}
 @Override public boolean containsKey(Object key){return get(key)!=null;}
 @Override public V remove(Object key){timestamps.remove(key);return store.remove(key);}
 @Override public void putAll(Map<? extends K,? extends V> m){m.forEach(this::put);}
 @Override public void clear(){timestamps.clear();store.clear();}
 @Override public boolean containsValue(Object v){clearExpired();return store.containsValue(v);}
 @Override public int size(){clearExpired();return store.size();}
 @Override public Set<K> keySet(){clearExpired();return Collections.unmodifiableSet(store.keySet());}
 @Override public Collection<V> values(){clearExpired();return Collections.unmodifiableCollection(store.values());}
 @Override public Set<Map.Entry<K,V>> entrySet(){clearExpired();return Collections.unmodifiableSet(store.entrySet());}
 public Set<K> getKeys(){return keySet();}
 public Collection<V> getValues(){return values();}
 public Set<Map.Entry<K,V>> getEntries(){return entrySet();}
 public int getSize(){return size();}
 private void clearExpired(){for(K k:new ArrayList<>(store.keySet()))get(k);}
}
