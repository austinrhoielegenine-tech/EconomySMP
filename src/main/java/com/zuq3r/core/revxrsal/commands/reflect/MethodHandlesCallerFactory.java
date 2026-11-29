package com.zuq3r.core.revxrsal.commands.reflect;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MethodHandlesCallerFactory implements MethodCallerFactory {
   public static final MethodHandlesCallerFactory INSTANCE = new MethodHandlesCallerFactory();

   public @NotNull MethodCaller createFor(@NotNull Method var1) throws Throwable {
      if (!var1.isAccessible()) {
         var1.setAccessible(true);
      }

      final MethodHandle var2 = MethodHandles.lookup().unreflect(var1);
      final String var3 = var1.toString();
      final boolean var4 = Modifier.isStatic(var1.getModifiers());
      return new MethodCaller() {
         public Object call(@Nullable Object var1, Object... var2x) {
            try {
               if (!var4) {
                  ArrayList var3x = new ArrayList();
                  var3x.add(var1);
                  Collections.addAll(var3x, var2x);
                  return var2.invokeWithArguments(var3x);
               } else {
                  return var2.invokeWithArguments(var2x);
               }
            } catch (Throwable var4x) {
               throw var4x;
            }
         }

         public String toString() {
            return "MethodHandlesCaller(" + var3 + ")";
         }
      };
   }

   public String toString() {
      return "MethodHandlesCallerFactory";
   }
}
