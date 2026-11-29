package com.zuq3r.core.economy.utils;

import java.lang.reflect.Field;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/**
 * Re-binds a cloned suspend-lambda to a new completion continuation.
 * Replaces the decompiler-lost "create" constructor call of Kotlin suspend lambdas.
 */
final class CoroutineFields {
   private static final Field COMPLETION = field(BaseContinuationImpl.class, "completion");
   private static final Field CONTEXT = field(ContinuationImpl.class, "_context");
   private static final Field INTERCEPTED = field(ContinuationImpl.class, "intercepted");

   private CoroutineFields() {
   }

   private static Field field(Class<?> owner, String name) {
      try {
         Field f = owner.getDeclaredField(name);
         f.setAccessible(true);
         return f;
      } catch (ReflectiveOperationException e) {
         throw new ExceptionInInitializerError(e);
      }
   }

   static void rebind(Object copy, Continuation<?> completion) {
      try {
         COMPLETION.set(copy, completion);
         CONTEXT.set(copy, completion == null ? null : completion.getContext());
         INTERCEPTED.set(copy, null);
      } catch (IllegalAccessException e) {
         throw new IllegalStateException(e);
      }
   }
}
