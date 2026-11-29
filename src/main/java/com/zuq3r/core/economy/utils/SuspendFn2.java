package com.zuq3r.core.economy.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/** Base class for decompiled suspend lambdas of the form {@code suspend CoroutineScope.() -> R}. */
@SuppressWarnings({"unchecked", "rawtypes"})
public abstract class SuspendFn2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object>, Cloneable {
   protected SuspendFn2(Continuation<?> completion) {
      super(2, (Continuation)completion);
   }

   protected final SuspendFn2<R> copy(Continuation<?> completion) {
      try {
         SuspendFn2<R> copy = (SuspendFn2<R>)super.clone();
         CoroutineFields.rebind(copy, completion);
         return copy;
      } catch (CloneNotSupportedException e) {
         throw new AssertionError(e);
      }
   }

   @Override
   public Continuation<Unit> create(Object value, Continuation<?> completion) {
      return (Continuation)this.copy(completion);
   }

   @Override
   public Object invoke(CoroutineScope scope, Continuation<? super R> completion) {
      return ((SuspendFn2<R>)(Object)this.create(scope, completion)).invokeSuspend(Unit.INSTANCE);
   }
}
