package com.zuq3r.core.revxrsal.commands.reflect.ktx;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;
import com.zuq3r.core.revxrsal.commands.util.Collections;

public final class DefaultFunctionFinder {
   private DefaultFunctionFinder() {
   }

   public static @Nullable CallableMethod findDefaultFunction(@NotNull Method var0) {
      try {
         if (var0.getParameterCount() == 0) {
            throw new IllegalArgumentException("Method has no parameters!");
         } else {
            List var1 = getSyntheticParameters(var0);
            String var2 = getDefaultMethodName(var0);
            Method var3 = getDeclaredMethodOrNull(var2, var0.getDeclaringClass(), var1);
            if (var3 != null) {
               return new CallableMethod(var3, KotlinSingletons.wrapMethod(var3));
            } else {
               var1.add(0, var0.getDeclaringClass());
               var3 = getDeclaredMethodOrNull(var2, var0.getDeclaringClass(), var1);
               if (var3 != null) {
                  MethodCaller var9 = bindInstanceParameter(var3);
                  return new CallableMethod(var3, var9);
               } else {
                  Object var4 = KotlinSingletons.findCompanion(var0.getDeclaringClass());
                  if (var4 == null) {
                     return null;
                  } else {
                     var1.set(0, var4.getClass());
                     var3 = getDeclaredMethodOrNull(var2, var4.getClass(), var1);
                     if (var3 == null) {
                        return null;
                     } else {
                        MethodCaller var5 = bindInstanceParameter(var3);
                        return new CallableMethod(var3, var5);
                     }
                  }
               }
            }
         }
      } catch (Throwable var6) {
         throw var6;
      }
   }

   private static @NotNull MethodCaller bindInstanceParameter(Method var0) {
      try {
         MethodCaller var1 = KotlinSingletons.wrapMethod(var0);
         return (var1x, var2x) -> {
            Object[] var3 = Collections.insertAtBeginning(var2x, var1x);
            return var1.call(var1x, var3);
         };
      } catch (Throwable var2) {
         throw var2;
      }
   }

   private static @Nullable Method getDeclaredMethodOrNull(@NotNull String var0, @NotNull Class<?> var1, @NotNull List<Class<?>> var2) {
      try {
         return var1.getDeclaredMethod(var0, (Class[])var2.toArray(new Class[0]));
      } catch (NoSuchMethodException var4) {
         return null;
      }
   }

   private static @NotNull String getDefaultMethodName(@NotNull Method var0) {
      return var0.getName() + "$default";
   }

   private static @NotNull List<Class<?>> getSyntheticParameters(Method var0) {
      ArrayList var1 = new ArrayList(var0.getParameterCount() + 3);
      java.util.Collections.addAll(var1, var0.getParameterTypes());
      var1.add(Integer.TYPE);
      var1.add(Object.class);
      return var1;
   }
}
