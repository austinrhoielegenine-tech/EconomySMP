package com.zuq3r.core.economy.packets;

import com.cjcrafter.foliascheduler.TaskImplementation;
import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0017"},
   d2 = {"Lcom/zuq3r/core/economy/packets/FastCrystalsPacket;", "Lcom/github/retrooper/packetevents/event/PacketListenerAbstract;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "endCrystalType", "Lorg/bukkit/entity/EntityType;", "getEndCrystalType", "()Lorg/bukkit/entity/EntityType;", "endCrystalType$delegate", "onPacketReceive", "", "event", "Lcom/github/retrooper/packetevents/event/PacketReceiveEvent;", "isCrystalOnObsidian", "", "location", "Lorg/bukkit/Location;", "Economy"}
)
public final class FastCrystalsPacket extends PacketListenerAbstract {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(FastCrystalsPacket::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy endCrystalType$delegate = LazyKt.lazy(FastCrystalsPacket::endCrystalType_delegate$lambda$0);

   public FastCrystalsPacket() {
      PacketEvents.getAPI().getEventManager().registerListener((PacketListenerCommon)this);
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final EntityType getEndCrystalType() {
      Lazy var1 = this.endCrystalType$delegate;
      return (EntityType)var1.getValue();
   }

   public void onPacketReceive(@NotNull PacketReceiveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getPacketType() == Client.ANIMATION) {
         Player var10000 = (Player)event.getPlayer();
         if (var10000 != null) {
            Player player = var10000;
            if (player.getGameMode() != GameMode.SPECTATOR) {
               if (!player.hasPotionEffect(PotionEffectType.WEAKNESS)) {
                  ProfileManager var7 = this.getPlugin().getManagerHandler().getProfileManager();
                  UUID var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  Profile var8 = var7.getProfile(var10001);
                  if (var8 != null) {
                     Profile profile = var8;
                     if (profile.getSettings().getFastCrystals()) {
                        EntityType var9 = this.getEndCrystalType();
                        if (var9 != null) {
                           EntityType crystalType = var9;
                           Location var10 = player.getEyeLocation();
                           Intrinsics.checkNotNullExpressionValue(var10, "getEyeLocation(...)");
                           Location eyeLoc = var10;
                           Vector var11 = eyeLoc.getDirection();
                           Intrinsics.checkNotNullExpressionValue(var11, "getDirection(...)");
                           Vector direction = var11;
                           this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { FastCrystalsPacket.onPacketReceive$lambda$0(player, eyeLoc, direction, crystalType, this, a0); });
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private final boolean isCrystalOnObsidian(Location location) {
      World var10000 = location.getWorld();
      Block blockBelow = var10000 != null ? var10000.getBlockAt(location.getBlockX(), location.getBlockY() - 1, location.getBlockZ()) : null;
      return (blockBelow != null ? blockBelow.getType() : null) == Material.OBSIDIAN || (blockBelow != null ? blockBelow.getType() : null) == Material.BEDROCK;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final EntityType endCrystalType_delegate$lambda$0() {
      EntityType var0;
      try {
         var0 = EntityType.valueOf("END_CRYSTAL");
      } catch (IllegalArgumentException var5) {
         EntityType var2;
         try {
            var2 = EntityType.valueOf("ENDER_CRYSTAL");
         } catch (IllegalArgumentException var4) {
            var2 = null;
         }

         var0 = var2;
      }

      return var0;
   }

   private static final void onPacketReceive$lambda$0(Player $player, Location $eyeLoc, Vector $direction, EntityType $crystalType, FastCrystalsPacket this$0, TaskImplementation unusedVar) {
      Location var10000 = $player.getEyeLocation();
      Intrinsics.checkNotNullExpressionValue(var10000, "getEyeLocation(...)");
      Location newEyeLoc = var10000;
      if (Intrinsics.areEqual($eyeLoc.getWorld(), newEyeLoc.getWorld()) && !(newEyeLoc.distanceSquared($eyeLoc) > (double)100.0F)) {
         double interactionRange = $player.getGameMode() == GameMode.CREATIVE ? (double)5.0F : (double)4.5F;
         RayTraceResult result = $eyeLoc.getWorld().rayTraceEntities($eyeLoc, $direction, interactionRange, (double)0.0F, (a0) -> FastCrystalsPacket.onPacketReceive$lambda$0$0($crystalType, a0));
         if (result != null) {
            Entity var14 = result.getHitEntity();
            if (var14 != null) {
               Entity entity = var14;
               if (entity instanceof EnderCrystal || entity.getType() == $crystalType) {
                  if (entity.getTicksLived() != 0) {
                     if (!entity.getBoundingBox().contains($eyeLoc.toVector())) {
                        RayTraceResult blockResult = $eyeLoc.getWorld().rayTraceBlocks($eyeLoc, $direction, interactionRange);
                        if (blockResult != null) {
                           Block block = blockResult.getHitBlock();
                           Vector var15 = $eyeLoc.toVector();
                           Intrinsics.checkNotNullExpressionValue(var15, "toVector(...)");
                           Vector eyeLocV = var15;
                           if (block != null && eyeLocV.distanceSquared(blockResult.getHitPosition()) <= eyeLocV.distanceSquared(result.getHitPosition())) {
                              return;
                           }
                        }
                     }

                     Location var10001 = entity.getLocation();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
                     if (this$0.isCrystalOnObsidian(var10001)) {
                        $player.attack(entity);
                     }
                  }
               }
            }
         }
      }
   }

   private static final boolean onPacketReceive$lambda$0$0(EntityType $crystalType, Entity entity) {
      return entity instanceof EnderCrystal || entity.getType() == $crystalType;
   }

   private static final boolean onPacketReceive$lambda$0$1(Function1 $tmp0, Object p0) {
      return (Boolean)$tmp0.invoke(p0);
   }
}
