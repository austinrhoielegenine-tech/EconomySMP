package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.World.Environment;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.RTPUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0006\u0010\u000e\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/zuq3r/core/economy/services/RTPZoneService;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "running", "", "countdownMax", "", "countdown", "sharedLocation", "Lorg/bukkit/Location;", "isSearchingLocation", "init", "", "update", "", "findSharedSafeLocation", "attempt", "world", "Lorg/bukkit/World;", "Economy"}
)
@SourceDebugExtension({"SMAP\nRTPZoneService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RTPZoneService.kt\ncom/zuq3r/core/economy/services/RTPZoneService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1869#2:177\n1869#2,2:178\n1870#2:180\n1869#2,2:181\n1869#2:183\n1869#2,2:184\n1870#2:186\n*S KotlinDebug\n*F\n+ 1 RTPZoneService.kt\ncom/zuq3r/core/economy/services/RTPZoneService\n*L\n43#1:177\n44#1:178,2\n43#1:180\n56#1:181,2\n91#1:183\n92#1:184,2\n91#1:186\n*E\n"})
public final class RTPZoneService {
   @NotNull
   public static final RTPZoneService INSTANCE = new RTPZoneService();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(RTPZoneService::plugin_delegate$lambda$0);
   private static boolean running;
   private static final int countdownMax;
   private static int countdown;
   @Nullable
   private static Location sharedLocation;
   private static boolean isSearchingLocation;

   private RTPZoneService() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void init() {
      if (!running) {
         running = true;
         this.getPlugin().getFoliaScheduler().global().runAtFixedRate(RTPZoneService::init$lambda$0, 20L, 20L);
      }

   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (countdown <= 0) {
            List playersToTeleport = (List)(new ArrayList());
            Collection var10000 = this.getPlugin().getCUY().getServer().getOnlinePlayers();
            Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
            Iterable $this$forEach$iv = (Iterable)var10000;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               Player player = (Player)element$iv;
               int var7 = 0;
               Iterable $this$forEach$iv_82 = (Iterable)INSTANCE.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
               int $i$f$forEach_83 = 0;

               for(Object element$iv_85 : $this$forEach$iv_82) {
                  Cuboid cuboid = (Cuboid)element$iv_85;
                  int var13 = 0;
                  if (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"rtp", true)) {
                     CuboidUtils var43 = INSTANCE.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                     Location var10001 = player.getLocation();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
                     if (var43.contains(var10001)) {
                        Intrinsics.checkNotNull(player);
                        playersToTeleport.add(player);
                     }
                  }
               }
            }

            Location location = sharedLocation;
            if (location != null && !((Collection)playersToTeleport).isEmpty()) {
               ThreadLocalRandom random = ThreadLocalRandom.current();
               Iterable $this$forEach$iv_103 = (Iterable)playersToTeleport;
               int $i$f$forEach_104 = 0;

               for(Object element$iv : $this$forEach$iv_103) {
                  Player player = (Player)element$iv;
                  int var33 = 0;
                  double offsetX = random.nextDouble((double)-5.0F, (double)5.0F);
                  double offsetZ = random.nextDouble((double)-5.0F, (double)5.0F);
                  Location var44 = location.clone().add(offsetX, (double)0.0F, offsetZ);
                  Intrinsics.checkNotNullExpressionValue(var44, "add(...)");
                  Location targetLocation = var44;
                  INSTANCE.getPlugin().getFoliaScheduler().region(targetLocation).run((a0) -> { RTPZoneService.update$lambda$1$0(targetLocation, player, a0); });
               }
            }

            countdown = countdownMax;
            sharedLocation = null;
            isSearchingLocation = false;
         } else {
            int targetWorld = countdown;
            countdown = targetWorld + -1;
         }

         if (countdown <= 5 && sharedLocation == null && !isSearchingLocation) {
            String var45 = this.getPlugin().getMainConfig().getConfig().getString("RTP-ZONE.WORLD.NAME");
            if (var45 == null) {
               var45 = "world";
            }

            World targetWorld = Bukkit.getWorld(var45);
            if (targetWorld != null) {
               isSearchingLocation = true;
               this.findSharedSafeLocation(1, targetWorld);
            }
         }

         Collection var46 = this.getPlugin().getCUY().getServer().getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var46, "getOnlinePlayers(...)");
         Iterable $this$forEach$iv = (Iterable)var46;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Player player = (Player)element$iv;
            int var28 = 0;
            Iterable $this$forEach$iv_147 = (Iterable)INSTANCE.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
            int $i$f$forEach_148 = 0;

            for(Object element$iv_150 : $this$forEach$iv_147) {
               Cuboid cuboid = (Cuboid)element$iv_150;
               int var39 = 0;
               if (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"rtp", true)) {
                  CuboidUtils var47 = INSTANCE.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                  Location var48 = player.getLocation();
                  Intrinsics.checkNotNullExpressionValue(var48, "getLocation(...)");
                  if (var47.contains(var48)) {
                     String subTitle = INSTANCE.getPlugin().getMainConfig().getConfig().getString("RTP-ZONE.TITLE");
                     String title = subTitle != null ? com.zuq3r.core.economy.utils.KtDefaults.replace$default(subTitle, "%countdown%", String.valueOf(countdown), false, 4, (Object)null) : null;
                     String var15 = INSTANCE.getPlugin().getMainConfig().getConfig().getString("RTP-ZONE.SUB-TITLE");
                     subTitle = var15 != null ? com.zuq3r.core.economy.utils.KtDefaults.replace$default(var15, "%countdown%", String.valueOf(countdown), false, 4, (Object)null) : null;
                     CC var49 = CC.INSTANCE;
                     String var10002 = title;
                     if (title == null) {
                        var10002 = "";
                     }

                     String var50 = var49.translate(var10002);
                     CC var51 = CC.INSTANCE;
                     String var10003 = subTitle;
                     if (subTitle == null) {
                        var10003 = "";
                     }

                     player.sendTitle(var50, var51.translate(var10003), 0, 25, 0);
                  }
               }
            }
         }

      }
   }

   @NotNull
   public final String countdown() {
      return String.valueOf(countdown);
   }

   private final void findSharedSafeLocation(int attempt, World world) {
      if (attempt > 15) {
         isSearchingLocation = false;
      } else {
         ConfigurationSection worldSettings = this.getPlugin().getMainConfig().getConfig().getConfigurationSection("RTP-ZONE.WORLD");
         int var10000;
         if (worldSettings != null) {
            var10000 = worldSettings.getInt("MIN-RADIUS");
         } else {
            switch (RTPZoneService.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
               case 1 -> var10000 = 50;
               case 2 -> var10000 = 150;
               default -> var10000 = 500;
            }
         }

         int minRange = var10000;
         if (worldSettings != null) {
            var10000 = worldSettings.getInt("MAX-RADIUS");
         } else {
            switch (RTPZoneService.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
               case 1 -> var10000 = 500;
               case 2 -> var10000 = 2000;
               default -> var10000 = 2000;
            }
         }

         int maxRange = var10000;
         int centerX = worldSettings != null ? worldSettings.getInt("CENTER-X") : 0;
         int centerZ = worldSettings != null ? worldSettings.getInt("CENTER-Z") : 0;
         ThreadLocalRandom random = ThreadLocalRandom.current();
         int x = centerX + random.nextInt(minRange, maxRange + 1) * (random.nextBoolean() ? 1 : -1);
         int z = centerZ + random.nextInt(minRange, maxRange + 1) * (random.nextBoolean() ? 1 : -1);
         Pair var15;
         switch (RTPZoneService.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
            case 1 -> var15 = new Pair(20, 100);
            case 2 -> var15 = new Pair(40, 80);
            default -> var15 = new Pair((Object)null, (Object)null);
         }

         Pair yRange = var15;
         int chunkX = x >> 4;
         int chunkZ = z >> 4;
         world.getChunkAtAsync(chunkX, chunkZ, true).thenAccept((chunk) -> { findSharedSafeLocation$lambda$0(yRange, world, x, z, attempt, chunk); });
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void init$lambda$0(TaskImplementation it) {
      INSTANCE.update();
   }

   private static final void update$lambda$1$0(Location $targetLocation, Player $player, TaskImplementation it) {
      if ($targetLocation.getBlock().getType().isSolid()) {
         $targetLocation.setY((double)$targetLocation.getWorld().getHighestBlockYAt($targetLocation) + (double)1.0F);
      }

      INSTANCE.getPlugin().getFoliaScheduler().entity((Entity)$player).run((a0) -> { RTPZoneService.update$lambda$1$0$0($player, $targetLocation, a0); });
   }

   private static final void update$lambda$1$0$0(Player $player, Location $targetLocation, TaskImplementation it) {
      $player.teleportAsync($targetLocation);
   }

   private static final Unit findSharedSafeLocation$lambda$0(Pair $yRange, World $world, int $x, int $z, int $attempt, Chunk chunk) {
      try {
         int var10000;
         if ($yRange.getFirst() != null && $yRange.getSecond() != null) {
            RTPUtils var11 = RTPUtils.INSTANCE;
            Object var10004 = $yRange.getFirst();
            Intrinsics.checkNotNull(var10004);
            int var12 = ((Number)var10004).intValue();
            Object var10005 = $yRange.getSecond();
            Intrinsics.checkNotNull(var10005);
            var10000 = var11.findSafeYInRange($world, $x, $z, var12, ((Number)var10005).intValue());
         } else {
            var10000 = $world.getHighestBlockYAt($x, $z) + 1;
         }

         int y = var10000;
         if (y == -1) {
            INSTANCE.findSharedSafeLocation($attempt + 1, $world);
            return Unit.INSTANCE;
         }

         Location location = new Location($world, (double)$x + (double)0.5F, (double)y, (double)$z + (double)0.5F);
         Pair safetyResult = RTPUtils.INSTANCE.checkSafety(location);
         if ((Boolean)safetyResult.getFirst()) {
            TaskImplementation var9 = INSTANCE.getPlugin().getFoliaScheduler().global().run((a0) -> { RTPZoneService.findSharedSafeLocation$lambda$0$0(location, a0); });
            Intrinsics.checkNotNull(var9);
         } else {
            INSTANCE.findSharedSafeLocation($attempt + 1, $world);
         }
      } catch (Exception var10) {
         INSTANCE.findSharedSafeLocation($attempt + 1, $world);
      }

      return Unit.INSTANCE;
   }

   private static final void findSharedSafeLocation$lambda$0$0(Location $location, TaskImplementation it) {
      sharedLocation = $location;
      isSearchingLocation = false;
   }

   private static final void findSharedSafeLocation$lambda$1(Function1 $tmp0, Object p0) {
      $tmp0.invoke(p0);
   }

   static {
      countdownMax = INSTANCE.getPlugin().getMainConfig().getConfig().getInt("RTP-ZONE.EVERY", 30);
      countdown = countdownMax;
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Environment.values().length];

         try {
            var0[Environment.NETHER.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[Environment.THE_END.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
