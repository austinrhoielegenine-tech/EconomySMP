package com.zuq3r.core.economy.listeners;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0011H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/TeleportListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onTeleport", "", "event", "Lorg/bukkit/event/player/PlayerMoveEvent;", "onPlayerTeleport", "Lorg/bukkit/event/player/PlayerTeleportEvent;", "onTeleportQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "Economy"}
)
public final class TeleportListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TeleportListener::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onTeleport(@NotNull PlayerMoveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getPlugin().getManagerHandler().getTeleportManager().inTeleport(player)) {
            if (event.getFrom().getBlockX() != event.getTo().getBlockX() || event.getFrom().getBlockY() != event.getTo().getBlockY() || event.getFrom().getBlockZ() != event.getTo().getBlockZ()) {
               this.getPlugin().getManagerHandler().getTeleportManager().deleteTeleport(player);
            }

         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public final void onPlayerTeleport(@NotNull PlayerTeleportEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (event.getCause() == TeleportCause.ENDER_PEARL) {
            if (this.getPlugin().getManagerHandler().getCombatManager().isInCombat(player)) {
               FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
               boolean antiStasisEnabled = config.getBoolean("COMBAT-MANAGER.ANTI-STASIS-CHAMBER.ENABLED", true);
               if (!antiStasisEnabled) {
                  return;
               }

               Location var10 = event.getFrom();
               Intrinsics.checkNotNullExpressionValue(var10, "getFrom(...)");
               Location from = var10;
               var10 = event.getTo();
               Intrinsics.checkNotNullExpressionValue(var10, "getTo(...)");
               Location to = var10;
               double maxDistance = config.getDouble("COMBAT-MANAGER.ANTI-STASIS-CHAMBER.MAX-DISTANCE", (double)500.0F);
               boolean preventWorldChange = config.getBoolean("COMBAT-MANAGER.ANTI-STASIS-CHAMBER.PREVENT-WORLD-CHANGE", true);
               if (preventWorldChange && !Intrinsics.areEqual(from.getWorld(), to.getWorld()) || from.distance(to) > maxDistance) {
                  event.setCancelled(true);
               }
            }

         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public final void onTeleportQuit(@NotNull PlayerQuitEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getPlugin().getManagerHandler().getTeleportManager().inTeleport(player)) {
            this.getPlugin().getManagerHandler().getTeleportManager().deleteTeleport(player);
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
