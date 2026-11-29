package com.zuq3r.core.xyz.refinedev.api.scoreboard.utils;

import lombok.Generated;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;

public final class ColorUtil {
   private static final MiniMessage mm = MiniMessage.builder().preProcessor(FastLegacyConverter::convertToMiniMessage).build();
   public static String VERSION;
   public static int MINOR_VERSION;

   static {
      try {
         String var0 = Bukkit.getServer().getClass().getPackage().getName();
         VERSION = var0.length() < 4 ? var0.split("\\.")[2] : var0.split("\\.")[3];
         MINOR_VERSION = Integer.parseInt(VERSION.split("_")[1]);
      } catch (Exception var1) {
         VERSION = "v" + Bukkit.getServer().getBukkitVersion().replace("-SNAPSHOT", "").replace("-R0.", "_R").replace(".", "_");
         MINOR_VERSION = Integer.parseInt(VERSION.split("_")[1]);
      }

   }

   public static boolean canHex() {
      return MINOR_VERSION >= 16;
   }

   public static String color(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         char[] var1 = var0.toCharArray();
         StringBuilder var2 = new StringBuilder(var1.length + 16);

         for(int var3 = 0; var3 < var1.length; ++var3) {
            char var4 = var1[var3];
            if (var4 == '&' && var3 + 1 < var1.length) {
               char var5 = var1[var3 + 1];
               if (var5 == '#' && canHex() && var3 + 7 < var1.length) {
                  boolean var6 = true;

                  for(int var7 = 2; var7 <= 7; ++var7) {
                     if (!isHexDigit(var1[var3 + var7])) {
                        var6 = false;
                        break;
                     }
                  }

                  if (var6) {
                     var2.append('§').append('x');

                     for(int var8 = 2; var8 <= 7; ++var8) {
                        var2.append('§').append(Character.toLowerCase(var1[var3 + var8]));
                     }

                     var3 += 7;
                     continue;
                  }
               }

               if (isColorCode(var5)) {
                  var2.append('§').append(Character.toLowerCase(var5));
                  ++var3;
                  continue;
               }
            }

            var2.append(var4);
         }

         return var2.toString();
      } else {
         return var0;
      }
   }

   public static Component translate(String var0) {
      return mm.deserialize(color(var0));
   }

   private static boolean isHexDigit(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'f' || var0 >= 'A' && var0 <= 'F';
   }

   private static boolean isColorCode(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'f' || var0 >= 'A' && var0 <= 'F' || var0 >= 'k' && var0 <= 'o' || var0 >= 'K' && var0 <= 'O' || var0 == 'r' || var0 == 'R' || canHex() && (var0 == 'x' || var0 == 'X');
   }

   @Generated
   private ColorUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
