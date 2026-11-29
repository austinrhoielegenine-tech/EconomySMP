package com.zuq3r.core.xyz.refinedev.api.tablist.util;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.manager.player.PlayerManager;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import lombok.Generated;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;

public final class PacketUtils {
   public static boolean isLegacyClient(Player var0) {
      ClientVersion var1 = PacketEvents.getAPI().getPlayerManager().getClientVersion(var0);
      return var1.isOlderThan(ClientVersion.V_1_8);
   }

   public static boolean isModernClient(Player var0) {
      ClientVersion var1 = PacketEvents.getAPI().getPlayerManager().getClientVersion(var0);
      return var1.isNewerThanOrEquals(ClientVersion.V_1_16);
   }

   public static boolean isBrokenClient(Player var0) {
      ClientVersion var1 = PacketEvents.getAPI().getPlayerManager().getClientVersion(var0);
      return var1.isNewerThanOrEquals(ClientVersion.V_1_18);
   }

   public static void sendPacket(Player var0, PacketWrapper<?> var1) {
      PacketEventsAPI var2 = TablistHandler.getInstance().getPacketEvents();
      PlayerManager var3 = var2.getPlayerManager();
      var3.sendPacket(var0, var1);
   }

   @Generated
   private PacketUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
