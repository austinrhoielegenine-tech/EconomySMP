package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/zuq3r/core/economy/services/AFKService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "lastLocations", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "Lorg/bukkit/Location;", "afkTimes", "", "init", "", "checkPlayers", "isSameLocation", "", "loc1", "loc2", "teleportToAFK", "player", "Lorg/bukkit/entity/Player;", "location", "Economy"}
)
@SourceDebugExtension({"SMAP\nAFKService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFKService.kt\ncom/zuq3r/core/economy/services/AFKService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1869#2,2:96\n*S KotlinDebug\n*F\n+ 1 AFKService.kt\ncom/zuq3r/core/economy/services/AFKService\n*L\n38#1:96,2\n*E\n"})
public final class AFKService {
   @NotNull
   private final EconomyPlugin plugin;
   @NotNull
   private final ConcurrentHashMap<UUID, Location> lastLocations;
   @NotNull
   private final ConcurrentHashMap<UUID, Integer> afkTimes;

   public AFKService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.lastLocations = new ConcurrentHashMap();
      this.afkTimes = new ConcurrentHashMap();
   }

   public final void init() {
      if (this.plugin.getMainConfig().getConfig().getBoolean("AFK-SYSTEM.ENABLED", true)) {
         long intervalSeconds = 5L;
         this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { AFKService.init$lambda$0(this, a0); }, 20L * intervalSeconds, 20L * intervalSeconds);
      }
   }

   private final void checkPlayers() {
      Object var27 = null;
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         FileConfiguration config = this.plugin.getMainConfig().getConfig();
         int maxAfkTime = config.getInt("AFK-SYSTEM.TIME", 180);
         String spawnCuboidName = config.getString("AFK-SYSTEM.SPAWN-CUBOID-NAME", "spawn");
         Location var10000 = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.AFK-LOCATION");
         if (var10000 != null) {
            Location afkLocation = var10000;
            int interval = 5;
            Collection var24 = this.plugin.getCUY().getServer().getOnlinePlayers();
            Intrinsics.checkNotNullExpressionValue(var24, "getOnlinePlayers(...)");
            Iterable $this$forEach$iv = (Iterable)var24;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               Player player = (Player)element$iv;
               int var11 = 0;
               UUID var25 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var25, "getUniqueId(...)");
               UUID uuid = var25;
               Location var26 = player.getLocation();
               Intrinsics.checkNotNullExpressionValue(var26, "getLocation(...)");
               Location currentLocation = var26;
               Collection cuboids = this.plugin.getManagerHandler().getCuboidManager().getAllCuboids();
               Iterable var15 = (Iterable)cuboids;
               Iterator var16 = var15.iterator();

               while(true) {
                  if (!var16.hasNext()) {
                   var27 = null;
                     break;
                  }

                  Object var17 = var16.next();
                  Cuboid it = (Cuboid)var17;
                  int var19 = 0;
                  if (StringsKt.equals(it.getName(), spawnCuboidName, true)) {
                   var27 = var17;
                     break;
                  }
               }

               Cuboid var28 = (Cuboid)var27;
               if (var28 != null) {
                  Cuboid spawnCuboid = var28;
                  boolean isInSpawn = this.plugin.getManagerHandler().getCuboidManager().getCuboidArea(spawnCuboid).contains(currentLocation);
                  if (!isInSpawn) {
                     this.lastLocations.remove(uuid);
                     this.afkTimes.remove(uuid);
                  } else {
                     Location lastLoc = (Location)this.lastLocations.get(uuid);
                     if (lastLoc != null && this.isSameLocation(lastLoc, currentLocation)) {
                        int currentTime = ((Number)this.afkTimes.getOrDefault(uuid, 0)).intValue() + interval;
                        ((Map)this.afkTimes).put(uuid, currentTime);
                        if (currentTime >= maxAfkTime) {
                           Intrinsics.checkNotNull(player);
                           this.teleportToAFK(player, afkLocation);
                           this.afkTimes.remove(uuid);
                           this.lastLocations.remove(uuid);
                        }
                     } else {
                        ((Map)this.afkTimes).put(uuid, 0);
                        ((Map)this.lastLocations).put(uuid, currentLocation);
                     }
                  }
               }
            }

         }
      }
   }

   private final boolean isSameLocation(Location loc1, Location loc2) {
      return Intrinsics.areEqual(loc1.getWorld(), loc2.getWorld()) && loc1.getBlockX() == loc2.getBlockX() && loc1.getBlockY() == loc2.getBlockY() && loc1.getBlockZ() == loc2.getBlockZ();
   }

   private final void teleportToAFK(Player player, Location location) {
      String message = this.plugin.getMainConfig().getConfig().getString("AFK-SYSTEM.MESSAGE");
      this.plugin.getFoliaScheduler().entity((Entity)player).run((a0) -> { AFKService.teleportToAFK$lambda$0(player, location, message, a0); });
   }

   private static final void init$lambda$0(AFKService this$0, TaskImplementation it) {
      this$0.checkPlayers();
   }

   private static final void teleportToAFK$lambda$0(Player $player, Location $location, String $message, TaskImplementation unusedVar) {
      $player.teleportAsync($location).thenAccept((a0) -> AFKService.teleportToAFK$lambda$0$0($message, $player, a0));
   }

   private static final Unit teleportToAFK$lambda$0$0(String $message, Player $player, Boolean success) {
      if (success) {
         CharSequence var3 = (CharSequence)$message;
         if (var3 != null && var3.length() != 0) {
            $player.sendMessage(CC.INSTANCE.translate($message));
         }
      }

      return Unit.INSTANCE;
   }

   private static final void teleportToAFK$lambda$0$1(Function1 $tmp0, Object p0) {
      $tmp0.invoke(p0);
   }
}
