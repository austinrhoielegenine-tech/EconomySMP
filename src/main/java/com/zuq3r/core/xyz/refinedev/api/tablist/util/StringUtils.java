package com.zuq3r.core.xyz.refinedev.api.tablist.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;

public final class StringUtils {
   public static final int MINOR_VERSION;
   private static final Pattern hexPattern = Pattern.compile("&#[A-Fa-f0-9]{6}");

   static {
      Matcher var0 = Pattern.compile("MC: \\d\\.(\\d+)").matcher(Bukkit.getVersion());
      if (var0.find()) {
         MINOR_VERSION = Integer.parseInt(var0.group(1));
      } else {
         MINOR_VERSION = 8;
      }

   }

   public static String[] split(String var0) {
      if (var0.length() <= 16) {
         return new String[]{var0, ""};
      } else {
         String var1 = var0.substring(0, 16);
         String var2;
         if (var1.charAt(15) != 167 && var1.charAt(15) != '&') {
            if (var1.charAt(14) != 167 && var1.charAt(14) != '&') {
               String var3 = ChatColor.getLastColors(var1);
               var2 = var3 + var0.substring(16);
            } else {
               var1 = var1.substring(0, 14);
               var2 = var0.substring(14);
            }
         } else {
            var1 = var1.substring(0, 15);
            var2 = var0.substring(15);
         }

         if (var2.length() > 16) {
            var2 = var2.substring(0, 16);
         }

         return new String[]{var1, var2};
      }
   }

   public static net.md_5.bungee.api.ChatColor getLastColors(String var0) {
      String var1 = ChatColor.getLastColors(color(var0));
      if (var1.isEmpty()) {
         return null;
      } else {
         net.md_5.bungee.api.ChatColor var2;
         if (MINOR_VERSION >= 16) {
            try {
               String var6 = var1.replace("§", "").replace("x", "#");
               var2 = net.md_5.bungee.api.ChatColor.of(var6);
            } catch (Exception var5) {
               ChatColor var4 = ChatColor.getByChar(var1.substring(var1.length() - 1).charAt(0));
               if (var4 == null) {
                  return null;
               }

               var2 = var4.asBungee();
            }
         } else {
            ChatColor var3 = ChatColor.getByChar(var1.substring(var1.length() - 1).charAt(0));
            if (var3 == null) {
               return null;
            }

            var2 = var3.asBungee();
         }

         return var2;
      }
   }

   public static String color(String var0) {
      if (var0 == null) {
         return "";
      } else {
         var0 = ChatColor.translateAlternateColorCodes('&', var0);
         if (MINOR_VERSION >= 16) {
            Matcher var1 = hexPattern.matcher(var0);

            while(var1.find()) {
               try {
                  String var2 = var1.group();
                  String var3 = var2.replace("&", "").replace("x", "#");
                  net.md_5.bungee.api.ChatColor var4 = net.md_5.bungee.api.ChatColor.of(var3);
                  var0 = var0.replace(var2, var4.toString());
               } catch (Exception var5) {
               }
            }
         }

         return var0;
      }
   }

   @Generated
   private StringUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
