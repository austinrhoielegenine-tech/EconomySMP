package com.zuq3r.core.revxrsal.commands.bukkit.util;

import org.bukkit.ChatColor;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class BukkitUtils {
   private static final boolean BRIGADIER = brigadierAvailable();

   private BukkitUtils() {
      Preconditions.cannotInstantiate(BukkitUtils.class);
   }

   private static boolean brigadierAvailable() {
      try {
         Class.forName("com.mojang.brigadier.arguments.StringArgumentType");
         return true;
      } catch (ClassNotFoundException var1) {
         return false;
      }
   }

   public static boolean isBrigadierAvailable() {
      return BRIGADIER;
   }

   public static @NotNull String legacyColorize(@NotNull String var0) {
      return ChatColor.translateAlternateColorCodes('&', var0);
   }
}
