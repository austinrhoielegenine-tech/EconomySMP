package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public final class LegacyMinecraftClasses {
   private static final String NMS_VERSION_STRING = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];

   private LegacyMinecraftClasses() {
   }

   public static @NotNull String server(String var0) {
      return "net.minecraft.server." + NMS_VERSION_STRING + "." + var0;
   }
}
