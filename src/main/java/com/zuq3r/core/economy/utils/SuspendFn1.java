package com.zuq3r.core.economy.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/** Base class for decompiled suspend lambdas of the form {@code suspend () -> R}. */
@SuppressWarnings({"unchecked", "rawtypes"})
public abstract class SuspendFn1<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object>, Cloneable {
   protected SuspendFn1(Continuation<?> completion) {
      super(1, (Continuation)completion);
   }

   protected final SuspendFn1<R> copy(Continuation<?> completion) {
      try {
         SuspendFn1<R> copy = (SuspendFn1<R>)super.clone();
         CoroutineFields.rebind(copy, completion);
         return copy;
      } catch (CloneNotSupportedException e) {
         throw new AssertionError(e);
      }
   }

   @Override
   public Continuation<Unit> create(Continuation<?> completion) {
      return (Continuation)this.copy(completion);
   }

   @Override
   public Object invoke(Continuation<? super R> completion) {
      return ((SuspendFn1<R>)(Object)this.create(completion)).invokeSuspend(Unit.INSTANCE);
   }
}
