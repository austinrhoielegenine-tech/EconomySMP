package com.zuq3r.core.economy.packets;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerPositionAndLook;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\fJ\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R&\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/zuq3r/core/economy/packets/RandomizedCoordsPacket;", "Lcom/github/retrooper/packetevents/event/PacketListenerAbstract;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "offsets", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "Lkotlin/Pair;", "", "getOffset", "uuid", "removePlayer", "", "onPacketSend", "event", "Lcom/github/retrooper/packetevents/event/PacketSendEvent;", "onPacketReceive", "Lcom/github/retrooper/packetevents/event/PacketReceiveEvent;", "Economy"}
)
public final class RandomizedCoordsPacket extends PacketListenerAbstract {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(RandomizedCoordsPacket::plugin_delegate$lambda$0);
   @NotNull
   private final ConcurrentHashMap<UUID, Pair<Double, Double>> offsets = new ConcurrentHashMap();

   public RandomizedCoordsPacket() {
      PacketEvents.getAPI().getEventManager().registerListener((PacketListenerCommon)this);
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Nullable
   public final Pair<Double, Double> getOffset(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Profile var10000 = this.getPlugin().getManagerHandler().getProfileManager().getProfile(uuid);
      if (var10000 == null) {
         return null;
      } else {
         Profile profile = var10000;
         return !profile.getSettings().getRandomizedCoords() ? null : (Pair)this.offsets.computeIfAbsent(uuid, (a0) -> RandomizedCoordsPacket.getOffset$lambda$1(tmp0, a0));
      }
   }

   public final void removePlayer(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      this.offsets.remove(uuid);
   }

   public void onPacketSend(@NotNull PacketSendEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = (Player)event.getPlayer();
      if (var10000 != null) {
         Player player = var10000;
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Pair var5 = this.getOffset(var10001);
         if (var5 != null) {
            Pair offset = var5;
            if (event.getPacketType() == Server.PLAYER_POSITION_AND_LOOK) {
               WrapperPlayServerPlayerPositionAndLook wrapper = new WrapperPlayServerPlayerPositionAndLook(event);
               wrapper.setX(wrapper.getX() + ((Number)offset.getFirst()).doubleValue());
               wrapper.setZ(wrapper.getZ() + ((Number)offset.getSecond()).doubleValue());
            }

         }
      }
   }

   public void onPacketReceive(@NotNull PacketReceiveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = (Player)event.getPlayer();
      if (var10000 != null) {
         Player player = var10000;
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Pair var8 = this.getOffset(var10001);
         if (var8 != null) {
            Pair offset = var8;
            if (event.getPacketType() == Client.PLAYER_POSITION) {
               WrapperPlayClientPlayerPosition wrapper = new WrapperPlayClientPlayerPosition(event);
               Vector3d pos = wrapper.getPosition();
               wrapper.setPosition(new Vector3d(pos.x - ((Number)offset.getFirst()).doubleValue(), pos.y, pos.z - ((Number)offset.getSecond()).doubleValue()));
            } else if (event.getPacketType() == Client.PLAYER_POSITION_AND_ROTATION) {
               WrapperPlayClientPlayerPositionAndRotation wrapper = new WrapperPlayClientPlayerPositionAndRotation(event);
               Vector3d pos = wrapper.getPosition();
               wrapper.setPosition(new Vector3d(pos.x - ((Number)offset.getFirst()).doubleValue(), pos.y, pos.z - ((Number)offset.getSecond()).doubleValue()));
            }

         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final Pair getOffset$lambda$0(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      Random random = new Random();
      double offsetX = random.nextDouble() * (double)1000.0F + (double)1000.0F;
      double offsetZ = random.nextDouble() * (double)1000.0F + (double)1000.0F;
      return new Pair(offsetX, offsetZ);
   }

   private static final Pair getOffset$lambda$1(Function1 $tmp0, Object p0) {
      return (Pair)$tmp0.invoke(p0);
   }
}
