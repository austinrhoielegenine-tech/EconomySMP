package com.zuq3r.core.economy.ui.shop;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 2,
   xi = 48,
   d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0002\u001a\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"shopFormatter", "Ljava/text/DecimalFormat;", "formatShopPrice", "", "price", "", "formatShopCompact", "value", "suffix", "getLore", "", "Lorg/bukkit/configuration/ConfigurationSection;", "path", "default", "Economy"}
)
public final class PurchaseShopMenuKt {
   @NotNull
   private static final DecimalFormat shopFormatter = new DecimalFormat("#,###.##");

   private static final String formatShopPrice(double price) {
      String var10000;
      if (price >= 1.0E15) {
         var10000 = formatShopCompact(price / (double)1000000000000000L, "Q");
      } else if (price >= 1.0E12) {
         var10000 = formatShopCompact(price / (double)1000000000000L, "T");
      } else if (price >= (double)1.0E9F) {
         var10000 = formatShopCompact(price / (double)1000000000, "B");
      } else if (price >= (double)1000000.0F) {
         var10000 = formatShopCompact(price / (double)1000000, "M");
      } else {
         var10000 = shopFormatter.format(price);
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      }

      return var10000;
   }

   private static final String formatShopCompact(double value, String suffix) {
      String var10000;
      if (value % (double)1 == (double)0.0F) {
         String var3 = "%.0f%s";
         Object[] var4 = new Object[]{value, suffix};
         var10000 = String.format(var3, Arrays.copyOf(var4, var4.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      } else if (value * (double)10 % (double)1 == (double)0.0F) {
         String var5 = "%.1f%s";
         Object[] var7 = new Object[]{value, suffix};
         var10000 = String.format(var5, Arrays.copyOf(var7, var7.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      } else {
         String var6 = "%.2f%s";
         Object[] var8 = new Object[]{value, suffix};
         var10000 = String.format(var6, Arrays.copyOf(var8, var8.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      }

      return var10000;
   }

   private static final List<String> getLore(ConfigurationSection $this$getLore, String path, String defaultValue) {
      List var10000;
      if ($this$getLore.isList(path)) {
         var10000 = $this$getLore.getStringList(path);
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      } else {
         String var3 = $this$getLore.getString(path, defaultValue);
         if (var3 == null) {
            var3 = defaultValue;
         }

         var10000 = CollectionsKt.listOf(var3);
      }

      return var10000;
   }

   // $FF: synthetic method
   public static final String access$formatShopPrice(double price) {
      return formatShopPrice(price);
   }

   // $FF: synthetic method
   public static final List access$getLore(ConfigurationSection $receiver, String path, String var2) {
      return getLore($receiver, path, var2);
   }
}
