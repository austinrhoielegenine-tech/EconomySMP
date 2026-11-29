package com.zuq3r.core.revxrsal.commands.reflect.ktx;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCallerFactory;
import com.zuq3r.core.revxrsal.commands.util.Collections;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class KotlinSingletons {
   private static final String COMPANION_NAME = "Companion";

   private KotlinSingletons() {
   }

   public static @NotNull MethodCaller getCallerForNonDefault(@NotNull Method var0) {
      Class[] var1 = var0.getParameterTypes();
      MethodCaller var2 = wrapMethod(var0);
      boolean var3 = Modifier.isStatic(var0.getModifiers());
      if (var3) {
         return var2;
      } else {
         return var1.length > 0 && var1[0] == var0.getDeclaringClass() ? (var1x, var2x) -> {
            Object[] var3 = Collections.insertAtBeginning(var2x, var1x);
            return var2.call(var1x, var3);
         } : var2;
      }
   }

   public static @Nullable Object findCompanion(Class<?> var0) {
      Map var1 = (Map)Arrays.stream(var0.getDeclaredFields()).filter((var0x) -> Modifier.isPublic(var0x.getModifiers()) && KotlinConstants.isStaticFinal(var0x.getModifiers())).collect(Collectors.toMap(Field::getName, (var0x) -> var0x));

      try {
         Class var2 = Class.forName(var0.getName() + "$" + "Companion");
         Field var3 = (Field)var1.get(var2.getSimpleName());
         if (var3 != null) {
            return fetch(var3);
         }
      } catch (ClassNotFoundException var9) {
      }

      for(Class var5 : var0.getDeclaredClasses()) {
         String var6 = var5.getSimpleName();
         Field var7 = (Field)var1.get(var6);
         if (var7 != null) {
            Object var8 = fetch(var7);
            if (var8 != null) {
               return var8;
            }
         }
      }

      return null;
   }

   private static void makeAccessible(@NotNull AccessibleObject var0) {
      if (!var0.isAccessible()) {
         var0.setAccessible(true);
      }

   }

   private static Object fetch(@NotNull Field var0) {
      try {
         makeAccessible(var0);
         return var0.get((Object)null);
      } catch (IllegalAccessException var2) {
         throw new IllegalStateException("Failed to access the field", var2);
      }
   }

   static MethodCaller wrapMethod(@NotNull Method var0) {
      try {
         Preconditions.notNull(var0, "method");
         return MethodCallerFactory.methodHandles().createFor(var0);
      } catch (Throwable var2) {
         throw var2;
      }
   }
}
