package com.zuq3r.core.economy.utils.ttl;

import kotlin.Metadata;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"},
   d2 = {"Lcom/zuq3r/core/economy/utils/ttl/TtlHandler;", "E", "", "onExpire", "", "element", "(Ljava/lang/Object;)V", "getTimestamp", "", "(Ljava/lang/Object;)J", "Economy"}
)
public interface TtlHandler<E> {
   void onExpire(E element);

   long getTimestamp(E element);
}
