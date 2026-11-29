package com.zuq3r.core.economy.listeners.canvas;

import com.cjcrafter.foliascheduler.TaskImplementation;
import io.canvasmc.canvas.event.PlayerRespawnAsyncEvent;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/canvas/CanvasListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onCanvasRespawn", "", "event", "Lio/canvasmc/canvas/event/PlayerRespawnAsyncEvent;", "Economy"}
)
public final class CanvasListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(CanvasListener::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onCanvasRespawn(@NotNull PlayerRespawnAsyncEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         boolean respawnOnBed = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.RESPAWN-ON-BED", false);
         Location var10;
         if (respawnOnBed) {
            Location var5;
            try {
               var5 = player.getRespawnLocation();
            } catch (Exception var8) {
               var5 = null;
            }

            var10 = var5;
         } else {
            var10 = null;
         }

         Location bedLocation = var10;
         var10 = bedLocation;
         if (bedLocation == null) {
            var10 = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.SPAWN-LOCATION");
         }

         Location spawnLoc = var10;
         if (spawnLoc == null) {
            this.getPlugin().getCUY().getLogger().warning("Spawn location is not setup.");
         } else {
            ProfileManager var12 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var13 = var12.getProfile(var10001);
            if (var13 != null) {
               Profile profile = var13;
               boolean chainmail = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.CHAINMAIL-ON-RESPAWN", true);
               if (chainmail && profile.getSettings().getChainmailOnRespawn()) {
                  PlayerUtils.INSTANCE.giveChainmailKit(player);
               }

               if (profile.getSettings().getNightVision()) {
                  this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { CanvasListener.onCanvasRespawn$lambda$0(player, a0); });
               }

               event.setRespawnLocation(spawnLoc);
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void onCanvasRespawn$lambda$0(Player $player, TaskImplementation unusedVar) {
      $player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1, false, false));
   }
}
