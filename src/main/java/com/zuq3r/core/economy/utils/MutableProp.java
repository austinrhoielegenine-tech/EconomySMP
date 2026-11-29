package com.zuq3r.core.economy.utils;

import kotlin.jvm.internal.MutablePropertyReference0Impl;

/** Bound mutable property reference; subclasses override get() and set(Object). */
public abstract class MutableProp extends MutablePropertyReference0Impl {
   protected MutableProp(Object receiver) {
      super(receiver, Object.class, "property", "property", 0);
   }
}
