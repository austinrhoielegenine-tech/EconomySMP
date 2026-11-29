package com.zuq3r.core.economy.utils;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\u0006¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/utils/ServerUtils;", "", "<init>", "()V", "isCanvas", "", "()Z", "isCanvas$delegate", "Lkotlin/Lazy;", "Economy"}
)
public final class ServerUtils {
   @NotNull
   public static final ServerUtils INSTANCE = new ServerUtils();
   @NotNull
   private static final Lazy isCanvas$delegate = LazyKt.lazy(ServerUtils::isCanvas_delegate$lambda$0);

   private ServerUtils() {
   }

   public final boolean isCanvas() {
      Lazy var1 = isCanvas$delegate;
      return (Boolean)var1.getValue();
   }

   private static final boolean isCanvas_delegate$lambda$0() {
      boolean var0;
      try {
         Class.forName("io.canvasmc.canvas.CanvasConfig");
         var0 = true;
      } catch (ClassNotFoundException var4) {
         String var10000 = Bukkit.getVersion();
         Intrinsics.checkNotNullExpressionValue(var10000, "getVersion(...)");
         String version = var10000;
         var10000 = Bukkit.getServer().getName();
         Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
         String name = var10000;
         var0 = StringsKt.contains((CharSequence)name, (CharSequence)"Canvas", true) || StringsKt.contains((CharSequence)version, (CharSequence)"Canvas", true);
      }

      return var0;
   }
}
