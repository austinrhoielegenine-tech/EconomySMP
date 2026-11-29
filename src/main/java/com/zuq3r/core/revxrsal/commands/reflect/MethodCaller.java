package com.zuq3r.core.revxrsal.commands.reflect;

import org.jetbrains.annotations.Nullable;

public interface MethodCaller {
   Object call(@Nullable Object var1, Object... var2);

   default BoundMethodCaller bindTo(@Nullable Object var1) {
      return (var2) -> this.call(var1, var2);
   }

   public interface BoundMethodCaller {
      Object call(Object... var1);
   }
}
