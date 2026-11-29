package com.zuq3r.core.economy.handlers;

import com.github.retrooper.packetevents.PacketEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.packets.FastCrystalsPacket;
import com.zuq3r.core.economy.packets.RandomizedCoordsPacket;
import com.zuq3r.core.economy.packets.TotemParticlePacket;
import com.zuq3r.core.economy.packets.WorthPacket;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"},
   d2 = {"Lcom/zuq3r/core/economy/handlers/PacketHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "Economy"}
)
public final class PacketHandler {
   public PacketHandler(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      if (plugin.getMainConfig().getConfig().getBoolean("WORTH-LORE.ENABLED", false)) {
         new WorthPacket();
      }

      new TotemParticlePacket();
      new FastCrystalsPacket();
      new RandomizedCoordsPacket();
      PacketEvents.getAPI().init();
   }
}
