package com.zuq3r.core.revxrsal.commands.bukkit.util;

import java.util.Arrays;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.util.Classes;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class BukkitVersion {
   private static final boolean IS_PAPER;
   private static final boolean SUPPORTS_ASYNC_COMPLETION;
   private static final int MAJOR_VERSION;
   private static final int MINOR_VERSION;
   private static final int PATCH_NUMBER;
   private static final String VERSION = fetchVersion();
   private static final int UNVERSION_NMS = 17;
   private static final String CB_PACKAGE = Bukkit.getServer().getClass().getPackage().getName();

   private BukkitVersion() {
      Preconditions.cannotInstantiate(BukkitVersion.class);
   }

   private static @NotNull String fetchVersion() {
      Server var0 = Bukkit.getServer();

      try {
         String var1 = var0.getClass().getPackage().getName();
         return var1.substring(var1.lastIndexOf(46) + 1);
      } catch (Throwable var2) {
         return "";
      }
   }

   public static boolean supports(int var0, int var1) {
      return supports(var0, var1, 0);
   }

   public static boolean supports(int var0, int var1, int var2) {
      if (MAJOR_VERSION > var0) {
         return true;
      } else {
         if (MAJOR_VERSION == var0) {
            if (MINOR_VERSION > var1) {
               return true;
            }

            if (MINOR_VERSION == var1) {
               return PATCH_NUMBER >= var2;
            }
         }

         return false;
      }
   }

   public static int minorVersion() {
      return MINOR_VERSION;
   }

   public static int patchNumber() {
      return PATCH_NUMBER;
   }

   public static @NotNull String version() {
      return VERSION;
   }

   public static @NotNull Class<?> findNmsClass(String... var0) {
      for(String var4 : var0) {
         Class var5 = classOrNull("net.minecraft.server." + var4);
         if (var5 != null) {
            return var5;
         }

         var5 = classOrNull("net.minecraft.server." + VERSION + "." + var4);
         if (var5 != null) {
            return var5;
         }

         var5 = classOrNull("net.minecraft." + var4);
         if (var5 != null) {
            return var5;
         }
      }

      throw new IllegalStateException("Class not found. Names searched: " + Arrays.toString(var0) + ".");
   }

   public static @NotNull Class<?> findOcbClass(@NotNull String var0) {
      try {
         return Class.forName(CB_PACKAGE + '.' + var0);
      } catch (Throwable var2) {
         throw var2;
      }
   }

   public static boolean isPaper() {
      return IS_PAPER;
   }

   public static boolean supportsAsyncCompletion() {
      return SUPPORTS_ASYNC_COMPLETION;
   }

   public static boolean isBrigadierSupported() {
      return supports(1, 19, 1) ? isPaper() : supports(1, 13);
   }

   private static @Nullable Class<?> classOrNull(@NotNull String var0) {
      try {
         return Class.forName(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   static {
      Pattern var0 = Pattern.compile(".", 16);
      String var2 = Bukkit.getServer().getBukkitVersion();
      String[] var1;
      if (var2.indexOf(45) == -1) {
         var1 = var0.split(var2);
      } else {
         var1 = var0.split(var2.substring(0, var2.indexOf(45)));
      }

      if (var1.length == 2) {
         var1 = new String[]{var1[0], var1[1], "0"};
      }

      MAJOR_VERSION = Integer.parseInt(var1[0]);
      MINOR_VERSION = Integer.parseInt(var1[1]);
      String var3 = var1[2];
      if (var3.indexOf(45) != -1) {
         var3 = var3.substring(0, var3.indexOf(45));
      }

      int var4 = 0;
      if (var3.matches("\\d+")) {
         var4 = Integer.parseInt(var3);
      }

      PATCH_NUMBER = var4;
      IS_PAPER = Classes.isClassPresent("com.destroystokyo.paper.PaperConfig");
      SUPPORTS_ASYNC_COMPLETION = Classes.isClassPresent("com.destroystokyo.paper.event.server.AsyncTabCompleteEvent");
   }
}
