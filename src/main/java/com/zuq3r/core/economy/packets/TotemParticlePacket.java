package com.zuq3r.core.economy.packets;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerParticle;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/packets/TotemParticlePacket;", "Lcom/github/retrooper/packetevents/event/PacketListenerAbstract;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onPacketSend", "", "event", "Lcom/github/retrooper/packetevents/event/PacketSendEvent;", "Economy"}
)
public final class TotemParticlePacket extends PacketListenerAbstract {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TotemParticlePacket::plugin_delegate$lambda$0);

   public TotemParticlePacket() {
      PacketEvents.getAPI().getEventManager().registerListener((PacketListenerCommon)this);
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public void onPacketSend(@NotNull PacketSendEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = (Player)event.getPlayer();
      if (var10000 != null) {
         Player player = var10000;
         ProfileManager var5 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var6 = var5.getProfile(var10001);
         if (var6 != null) {
            Profile profile = var6;
            if (!profile.getSettings().getTotemParticles() && event.getPacketType() == Server.PARTICLE) {
               WrapperPlayServerParticle wrapper = new WrapperPlayServerParticle(event);
               if (wrapper.getParticle().getType().getName().equals("TOTEM") || wrapper.getParticle().getType().getName().equals("TOTEM_OF_UNDYING")) {
                  event.setCancelled(true);
               }
            }

         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
