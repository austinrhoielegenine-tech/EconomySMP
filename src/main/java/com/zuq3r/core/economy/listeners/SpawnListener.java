package com.zuq3r.core.economy.listeners;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/SpawnListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "jumpCooldown", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "onPlayerPortal", "", "event", "Lorg/bukkit/event/player/PlayerPortalEvent;", "onPlayerToggleFlight", "Lorg/bukkit/event/player/PlayerToggleFlightEvent;", "onPlayerMove", "Lorg/bukkit/event/player/PlayerMoveEvent;", "onPlayerChangedWorld", "Lorg/bukkit/event/player/PlayerChangedWorldEvent;", "isInSpawnCuboid", "", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nSpawnListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnListener.kt\ncom/zuq3r/core/economy/listeners/SpawnListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1761#2,3:112\n*S KotlinDebug\n*F\n+ 1 SpawnListener.kt\ncom/zuq3r/core/economy/listeners/SpawnListener\n*L\n102#1:112,3\n*E\n"})
public final class SpawnListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SpawnListener::plugin_delegate$lambda$0);
   @NotNull
   private final ConcurrentHashMap<UUID, Long> jumpCooldown = new ConcurrentHashMap();

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onPlayerPortal(@NotNull PlayerPortalEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.isInSpawnCuboid(player) && event.getCause() == TeleportCause.END_PORTAL) {
            event.setCancelled(true);
            Location var5 = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.AFK-LOCATION");
            if (var5 != null) {
               Location loc = var5;
               int var4 = 0;
               this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { SpawnListener.onPlayerPortal$lambda$0$0(player, loc, a0); });
            }
         }

      }
   }

   @EventHandler
   public final void onPlayerToggleFlight(@NotNull PlayerToggleFlightEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (player.getGameMode() != GameMode.CREATIVE && player.getGameMode() != GameMode.SPECTATOR) {
            if (!player.isFlying()) {
               if (this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.DOUBLE-JUMP", true)) {
                  if (this.isInSpawnCuboid(player) && player.hasMetadata("DoubleJumpFlight")) {
                     event.setCancelled(true);
                     player.setAllowFlight(false);
                     player.setFlying(false);
                     player.removeMetadata("DoubleJumpFlight", (Plugin)this.getPlugin().getCUY());
                     long now = System.currentTimeMillis();
                     Long var7 = (Long)this.jumpCooldown.get(player.getUniqueId());
                     long lastJump = var7 != null ? var7 : 0L;
                     if (now - lastJump < 1000L) {
                        return;
                     }

                     ((Map)this.jumpCooldown).put(player.getUniqueId(), now);
                     player.setVelocity(player.getLocation().getDirection().multiply(1.2).setY(0.8));
                     SoundUtils.INSTANCE.playSound(player, "spawn.slime-jump", Sound.ENTITY_SLIME_JUMP, 1.0F, 1.0F);
                  }

               }
            }
         }
      }
   }

   @EventHandler
   public final void onPlayerMove(@NotNull PlayerMoveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (player.getGameMode() != GameMode.CREATIVE && player.getGameMode() != GameMode.SPECTATOR) {
            if (!player.isFlying()) {
               boolean enabled = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.DOUBLE-JUMP", true);
               if (enabled && this.isInSpawnCuboid(player)) {
                  if (player.isOnGround() && !player.getAllowFlight()) {
                     player.setAllowFlight(true);
                     player.setMetadata("DoubleJumpFlight", (MetadataValue)(new FixedMetadataValue((Plugin)this.getPlugin().getCUY(), true)));
                  }
               } else if (player.hasMetadata("DoubleJumpFlight")) {
                  player.setAllowFlight(false);
                  player.setFlying(false);
                  player.removeMetadata("DoubleJumpFlight", (Plugin)this.getPlugin().getCUY());
               }

            }
         }
      }
   }

   @EventHandler
   public final void onPlayerChangedWorld(@NotNull PlayerChangedWorldEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (player.getGameMode() != GameMode.CREATIVE && player.getGameMode() != GameMode.SPECTATOR) {
            if (player.hasMetadata("DoubleJumpFlight")) {
               player.setAllowFlight(false);
               player.setFlying(false);
               player.removeMetadata("DoubleJumpFlight", (Plugin)this.getPlugin().getCUY());
            }

         }
      }
   }

   private final boolean isInSpawnCuboid(Player player) {
      Iterable $this$any$iv = (Iterable)this.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
      int $i$f$any = 0;
      boolean var9;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var9 = false;
      } else {
         Iterator var4 = $this$any$iv.iterator();

         while(true) {
            if (!var4.hasNext()) {
               var9 = false;
               break;
            }

            label24: {
               Object element$iv = var4.next();
               Cuboid cuboid = (Cuboid)element$iv;
               int var7 = 0;
               if (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"spawn", true)) {
                  CuboidUtils var10000 = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                  Location var10001 = player.getLocation();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
                  if (var10000.contains(var10001)) {
                     var9 = true;
                     break label24;
                  }
               }

               var9 = false;
            }

            if (var9) {
               var9 = true;
               break;
            }
         }
      }

      return var9;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void onPlayerPortal$lambda$0$0(Player $player, Location $loc, TaskImplementation unusedVar) {
      $player.teleportAsync($loc);
   }
}
