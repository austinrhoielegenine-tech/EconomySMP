package com.zuq3r.core.revxrsal.commands.util;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import com.zuq3r.core.revxrsal.commands.annotation.CommandPriority;

public final class Reflections {
   private Reflections() {
      Preconditions.cannotInstantiate(Reflections.class);
   }

   public static List<Method> getAllMethods(Class<?> var0) {
      return getAllMethods(var0, false);
   }

   public static List<Method> getAllMethods(Class<?> var0, boolean var1) {
      ArrayList var2 = new ArrayList();

      for(Class var3 = var0; var3 != null && var3 != Object.class; var3 = var3.getSuperclass()) {
         java.util.Collections.addAll(var2, var3.getDeclaredMethods());
      }

      if (var1) {
         var2.sort((var0x, var1x) -> {
            CommandPriority var2 = (CommandPriority)var0x.getAnnotation(CommandPriority.class);
            CommandPriority var3 = (CommandPriority)var1x.getAnnotation(CommandPriority.class);
            if (var2 != null && var3 != null) {
               return Integer.compare(var2.value(), var3.value());
            } else {
               CommandPriority.Low var4 = (CommandPriority.Low)var0x.getAnnotation(CommandPriority.Low.class);
               CommandPriority.Low var5 = (CommandPriority.Low)var1x.getAnnotation(CommandPriority.Low.class);
               if (var4 != null) {
                  return 1;
               } else {
                  return var5 != null ? -1 : 0;
               }
            }
         });
      }

      return var2;
   }

   public static List<Class<?>> getTopClasses(Class<?> var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0);

      for(Class var2 = var0.getEnclosingClass(); var2 != null; var2 = var2.getEnclosingClass()) {
         var1.add(var2);
      }

      java.util.Collections.reverse(var1);
      return var1;
   }
}
