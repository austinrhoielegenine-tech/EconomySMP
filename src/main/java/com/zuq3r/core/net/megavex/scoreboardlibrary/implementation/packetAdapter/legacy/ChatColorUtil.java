package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.jetbrains.annotations.NotNull;

public final class ChatColorUtil {
   private static final MethodHandle FROM_NAME_METHOD;
   private static final MethodHandle GET_INDEX_METHOD;

   private ChatColorUtil() {
   }

   public static int getColorIndex(@NotNull NamedTextColor var0) {
      String var1 = NamedTextColor.NAMES.key(var0);

      try {
         Object var2 = FROM_NAME_METHOD.invoke(var1);
         return GET_INDEX_METHOD.invoke(var2);
      } catch (Throwable var3) {
         throw new RuntimeException(var3);
      }
   }

   static {
      Class var0 = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("EnumChatFormat"));
      MethodHandles.Lookup var1 = MethodHandles.lookup();

      try {
         Method var2 = var0.getMethod("b", String.class);
         FROM_NAME_METHOD = var1.unreflect(var2);
         Method var3 = var0.getMethod("b");
         GET_INDEX_METHOD = var1.unreflect(var3);
      } catch (IllegalAccessException | NoSuchMethodException var4) {
         throw new ExceptionInInitializerError(var4);
      }
   }
}
