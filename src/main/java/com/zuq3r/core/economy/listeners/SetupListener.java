package com.zuq3r.core.economy.listeners;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.event.block.BlockPhysicsEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0014H\u0007R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/SetupListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "protectedWorlds", "", "", "onSpawnVoid", "", "event", "Lorg/bukkit/event/player/PlayerMoveEvent;", "onPlayerPortal", "Lorg/bukkit/event/player/PlayerPortalEvent;", "onIceMelt", "Lorg/bukkit/event/block/BlockFadeEvent;", "onBlockForm", "Lorg/bukkit/event/block/BlockFormEvent;", "onIcePhysics", "Lorg/bukkit/event/block/BlockPhysicsEvent;", "onLeafDecay", "Lorg/bukkit/event/block/LeavesDecayEvent;", "Economy"}
)
public final class SetupListener implements Listener {
   @NotNull
   private final List<String> protectedWorlds;

   public SetupListener() {
      String[] var1 = new String[]{"donut", "spawn"};
      this.protectedWorlds = CollectionsKt.listOf(var1);
   }

   @EventHandler
   public final void onSpawnVoid(@NotNull PlayerMoveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.protectedWorlds.contains(player.getWorld().getName())) {
            Location var8 = event.getFrom();
            Intrinsics.checkNotNullExpressionValue(var8, "getFrom(...)");
            Location from = var8;
            var8 = event.getTo();
            Intrinsics.checkNotNullExpressionValue(var8, "getTo(...)");
            Location to = var8;
            if (from.getBlockX() == to.getBlockX() && from.getBlockY() == to.getBlockY() && from.getBlockZ() == to.getBlockZ()) {
               return;
            }

            if (to.getY() > (double)25.0F) {
               return;
            }

            Location location = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.SPAWN-LOCATION");
            if (location != null) {
               int var7 = 0;
               EconomyPlugin.Companion.getINSTANCE().getFoliaScheduler().entity((Entity)player).run((a0) -> { SetupListener.onSpawnVoid$lambda$0$0(player, location, a0); });
            }
         }

      }
   }

   @EventHandler
   public final void onPlayerPortal(@NotNull PlayerPortalEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.protectedWorlds.contains(player.getWorld().getName())) {
            if (event.getCause() == TeleportCause.END_PORTAL) {
               event.setCancelled(true);
               Location location = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.AFK-LOCATION");
               if (location != null) {
                  int var5 = 0;
                  EconomyPlugin.Companion.getINSTANCE().getFoliaScheduler().entity((Entity)player).run((a0) -> { SetupListener.onPlayerPortal$lambda$0$0(player, location, a0); });
               }
            }

         }
      }
   }

   @EventHandler
   public final void onIceMelt(@NotNull BlockFadeEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (this.protectedWorlds.contains(event.getBlock().getWorld().getName())) {
            Material var10000 = event.getBlock().getType();
            Intrinsics.checkNotNullExpressionValue(var10000, "getType(...)");
            Material type = var10000;
            if (type == Material.ICE || type == Material.PACKED_ICE || type == Material.BLUE_ICE || type == Material.SNOW || type == Material.SNOW_BLOCK) {
               event.setCancelled(true);
            }

         }
      }
   }

   @EventHandler
   public final void onBlockForm(@NotNull BlockFormEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (this.protectedWorlds.contains(event.getBlock().getWorld().getName())) {
            Material var10000 = event.getNewState().getType();
            Intrinsics.checkNotNullExpressionValue(var10000, "getType(...)");
            Material type = var10000;
            if (type == Material.WATER || type == Material.AIR) {
               var10000 = event.getBlock().getType();
               Intrinsics.checkNotNullExpressionValue(var10000, "getType(...)");
               Material oldType = var10000;
               if (oldType == Material.ICE || oldType == Material.PACKED_ICE || oldType == Material.BLUE_ICE || oldType == Material.SNOW || oldType == Material.SNOW_BLOCK) {
                  event.setCancelled(true);
               }
            }

         }
      }
   }

   @EventHandler
   public final void onIcePhysics(@NotNull BlockPhysicsEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (this.protectedWorlds.contains(event.getBlock().getWorld().getName())) {
            Material var10000 = event.getBlock().getType();
            Intrinsics.checkNotNullExpressionValue(var10000, "getType(...)");
            Material type = var10000;
            if ((type == Material.ICE || type == Material.PACKED_ICE || type == Material.BLUE_ICE) && event.getChangedType() == Material.WATER) {
               event.setCancelled(true);
            }

         }
      }
   }

   @EventHandler
   public final void onLeafDecay(@NotNull LeavesDecayEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (this.protectedWorlds.contains(event.getBlock().getWorld().getName())) {
            event.setCancelled(true);
         }

      }
   }

   private static final void onSpawnVoid$lambda$0$0(Player $player, Location $location, TaskImplementation unusedVar) {
      $player.teleportAsync($location);
   }

   private static final void onPlayerPortal$lambda$0$0(Player $player, Location $location, TaskImplementation unusedVar) {
      $player.teleportAsync($location);
   }
}
