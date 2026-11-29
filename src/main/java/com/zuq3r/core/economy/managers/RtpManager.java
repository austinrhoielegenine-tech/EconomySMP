package com.zuq3r.core.economy.managers;

import com.cjcrafter.foliascheduler.AsyncSchedulerImplementation;
import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.World.Environment;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.RTPUtils;
import com.zuq3r.core.economy.utils.config.Config;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ \u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001eH\u0002J\u000e\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0018R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"},
   d2 = {"Lcom/zuq3r/core/economy/managers/RtpManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "config", "Lcom/zuq3r/core/economy/utils/config/Config;", "getConfig", "()Lcom/zuq3r/core/economy/utils/config/Config;", "config$delegate", "teleportManager", "Lcom/zuq3r/core/economy/managers/TeleportManager;", "getTeleportManager", "()Lcom/zuq3r/core/economy/managers/TeleportManager;", "teleportManager$delegate", "activeRtpCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "cooldowns", "", "Lorg/bukkit/entity/Player;", "", "rtp", "", "player", "world", "", "attemptTeleport", "attempt", "", "Lorg/bukkit/World;", "getPlayerCooldown", "worldName", "setCooldown", "Economy"}
)
public final class RtpManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(RtpManager::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy config$delegate = LazyKt.lazy(() -> RtpManager.config_delegate$lambda$0(this));
   @NotNull
   private final Lazy teleportManager$delegate = LazyKt.lazy(() -> RtpManager.teleportManager_delegate$lambda$0(this));
   @NotNull
   private final AtomicInteger activeRtpCount = new AtomicInteger(0);
   @NotNull
   private final Map<Player, Long> cooldowns = (Map)(new LinkedHashMap());

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final Config getConfig() {
      Lazy var1 = this.config$delegate;
      return (Config)var1.getValue();
   }

   private final TeleportManager getTeleportManager() {
      Lazy var1 = this.teleportManager$delegate;
      return (TeleportManager)var1.getValue();
   }

   public final void rtp(@NotNull Player player, @Nullable String world) {
      String var20 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      if (!this.getConfig().getConfig().getBoolean("ENABLED", true)) {
         CC var23 = CC.INSTANCE;
         String var27 = this.getConfig().getConfig().getString("MESSAGES.DISABLED", "&cRTP is currently disabled.");
         Intrinsics.checkNotNull(var27);
         player.sendMessage(var23.translate(var27));
      } else {
         String var10000 = world;
         if (world == null) {
            var10000 = player.getWorld().getName();
            Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
         }

         String worldName = var10000;
         long cooldown = this.getPlayerCooldown(player, worldName) * (long)1000;
         Long lastUsed = (Long)this.cooldowns.get(player);
         if (lastUsed != null && System.currentTimeMillis() - lastUsed < cooldown) {
            CC var22;
            String var26;
            label41: {
               long remaining = (cooldown - (System.currentTimeMillis() - lastUsed)) / (long)1000;
               var22 = CC.INSTANCE;
               String var14 = this.getConfig().getConfig().getString("MESSAGES.COOLDOWN", "&cYou must wait {remaining} seconds before using RTP again.");
               if (var14 != null) {
                  String var17 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var14, "{remaining}", String.valueOf(remaining), false, 4, (Object)null);
                  if (var17 != null) {
                     var26 = var17;
                     break label41;
                  }
               }

               var26 = "";
            }

            player.sendMessage(var22.translate(var26));
         } else if (this.activeRtpCount.get() >= this.getConfig().getConfig().getInt("SETTINGS.PLAYERS-IN-RTP", 3)) {
            CC var21 = CC.INSTANCE;
            String var25 = this.getConfig().getConfig().getString("MESSAGES.MAX-PLAYERS", "&cToo many players are using RTP right now. Please try again later.");
            Intrinsics.checkNotNull(var25);
            player.sendMessage(var21.translate(var25));
         } else {
            this.activeRtpCount.incrementAndGet();
            World var19;
            if (world != null) {
               var19 = Bukkit.getWorld(world);
               if (var19 == null) {
                  RtpManager $this$rtp_u24lambda_u240 = this;
                  int var11 = 0;
                  CC var10001 = CC.INSTANCE;
                  String var10002 = $this$rtp_u24lambda_u240.getConfig().getConfig().getString("MESSAGES.WORLD-NOT-EXIST", "&cThe world does not exist.");
                  Intrinsics.checkNotNull(var10002);
                  player.sendMessage(var10001.translate(var10002));
                  $this$rtp_u24lambda_u240.activeRtpCount.decrementAndGet();
                  return;
               }
            } else {
               World var8 = player.getWorld();
               Intrinsics.checkNotNull(var8);
               var19 = var8;
            }

            World targetWorld;
            label49: {
               targetWorld = var19;
               String var9 = this.getConfig().getConfig().getString("MESSAGES.SEARCHING", "&aSearching for a safe location in {world}...");
               if (var9 != null) {
                  String var24 = targetWorld.getName();
                  Intrinsics.checkNotNullExpressionValue(var24, "getName(...)");
                  String $this$rtp_u24lambda_u241 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var9, "{world}", var24, false, 4, (Object)null);
                  if ($this$rtp_u24lambda_u241 != null) {
                   var20 = $this$rtp_u24lambda_u241;
                     break label49;
                  }
               }

             var20 = "";
            }

            String searchingMessage = var20;
            if (((CharSequence)searchingMessage).length() > 0) {
               player.sendMessage(CC.INSTANCE.translate(searchingMessage));
            }

            AsyncSchedulerImplementation $this$rtp_u24lambda_u241 = this.getPlugin().getFoliaScheduler().async();
            int var18 = 0;
            this.attemptTeleport(player, 0, targetWorld);
         }
      }
   }

   // $FF: synthetic method
   public static void rtp$default(RtpManager var0, Player var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.rtp(var1, var2);
   }

   private final void attemptTeleport(Player player, int attempt, World world) {
      int maxAttempts = this.getConfig().getConfig().getInt("SETTINGS.MAX-ATTEMPTS", 16);
      if (attempt >= maxAttempts) {
         this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { RtpManager.attemptTeleport$lambda$0(player, this, maxAttempts, a0); });
      } else {
         ConfigurationSection worldSettings = this.getConfig().getConfig().getConfigurationSection("WORLD-SETTINGS." + world.getName());
         int var10000;
         if (worldSettings != null) {
            var10000 = worldSettings.getInt("MIN-RADIUS");
         } else {
            switch (RtpManager.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
               case 1 -> var10000 = 50;
               case 2 -> var10000 = 150;
               default -> var10000 = 500;
            }
         }

         int minRange = var10000;
         if (worldSettings != null) {
            var10000 = worldSettings.getInt("MAX-RADIUS");
         } else {
            switch (RtpManager.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
               case 1 -> var10000 = 500;
               case 2 -> var10000 = 2000;
               default -> var10000 = 5000;
            }
         }

         int maxRange = var10000;
         int centerX = worldSettings != null ? worldSettings.getInt("CENTER-X") : 0;
         int centerZ = worldSettings != null ? worldSettings.getInt("CENTER-Z") : 0;
         ThreadLocalRandom random = ThreadLocalRandom.current();
         int x = centerX + random.nextInt(minRange, maxRange + 1) * (random.nextBoolean() ? 1 : -1);
         int z = centerZ + random.nextInt(minRange, maxRange + 1) * (random.nextBoolean() ? 1 : -1);
         Pair var17;
         switch (RtpManager.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
            case 1 -> var17 = new Pair(20, 100);
            case 2 -> var17 = new Pair(40, 80);
            default -> var17 = new Pair((Object)null, (Object)null);
         }

         Pair yRange = var17;
         int chunkX = x >> 4;
         int chunkZ = z >> 4;
         world.getChunkAtAsync(chunkX, chunkZ, true).thenAccept((a0) -> RtpManager.attemptTeleport$lambda$1(yRange, world, x, z, this, player, attempt, a0));
      }
   }

   private final long getPlayerCooldown(Player player, String worldName) {
      long cooldown = this.getConfig().getConfig().getLong("WORLD-SETTINGS." + worldName + ".COOLDOWN", 60L);

      for(PermissionAttachmentInfo permission : player.getEffectivePermissions()) {
         String var10000 = permission.getPermission();
         Intrinsics.checkNotNullExpressionValue(var10000, "getPermission(...)");
         var10000 = var10000.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         String perm = var10000;
         if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(perm, "economy.rtp.cooldown." + worldName + ".", false, 2, (Object)null)) {
            Long value = StringsKt.toLongOrNull(StringsKt.removePrefix(perm, (CharSequence)("economy.rtp.cooldown." + worldName + ".")));
            if (value != null) {
               cooldown = Math.min(cooldown, value);
            }
         }
      }

      return cooldown;
   }

   public final void setCooldown(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      this.cooldowns.put(player, System.currentTimeMillis());
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final Config config_delegate$lambda$0(RtpManager this$0) {
      return this$0.getPlugin().getRtpConfig();
   }

   private static final TeleportManager teleportManager_delegate$lambda$0(RtpManager this$0) {
      return this$0.getPlugin().getManagerHandler().getTeleportManager();
   }

   private static final void attemptTeleport$lambda$0(Player $player, RtpManager this$0, int $maxAttempts, TaskImplementation it) {
      CC var10001;
      String var10002;
      label12: {
         var10001 = CC.INSTANCE;
         String var4 = this$0.getConfig().getConfig().getString("MESSAGES.MAX_ATTEMPTS", "&cCould not find a safe location after {attempts} attempts.");
         if (var4 != null) {
            String var5 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var4, "{attempts}", String.valueOf($maxAttempts), false, 4, (Object)null);
            if (var5 != null) {
               var10002 = var5;
               break label12;
            }
         }

         var10002 = "";
      }

      $player.sendMessage(var10001.translate(var10002));
      this$0.activeRtpCount.decrementAndGet();
   }

   private static final Unit attemptTeleport$lambda$1(Pair $yRange, World $world, int $x, int $z, RtpManager this$0, Player $player, int $attempt, Chunk chunk) {
      try {
         int var10000;
         if ($yRange.getFirst() != null && $yRange.getSecond() != null) {
            RTPUtils var12 = RTPUtils.INSTANCE;
            Object var10004 = $yRange.getFirst();
            Intrinsics.checkNotNull(var10004);
            int var13 = ((Number)var10004).intValue();
            Object var10005 = $yRange.getSecond();
            Intrinsics.checkNotNull(var10005);
            var10000 = var12.findSafeYInRange($world, $x, $z, var13, ((Number)var10005).intValue());
         } else {
            var10000 = $world.getHighestBlockYAt($x, $z) + 1;
         }

         int y = var10000;
         if (y == -1) {
            this$0.attemptTeleport($player, $attempt + 1, $world);
            return Unit.INSTANCE;
         }

         Location location = new Location($world, (double)$x + (double)0.5F, (double)y, (double)$z + (double)0.5F);
         Pair safetyResult = RTPUtils.INSTANCE.checkSafety(location);
         if ((Boolean)safetyResult.getFirst()) {
            this$0.getPlugin().getFoliaScheduler().entity((Entity)$player).run((a0) -> { RtpManager.attemptTeleport$lambda$1$0(this$0, location, $player, $world, a0); });
         } else {
            this$0.getPlugin().getCUY().getLogger().info("Location rejected (attempt " + $attempt + "): X:" + $x + " Y:" + y + " Z:" + $z + " - Reason: " + safetyResult.getSecond());
            this$0.attemptTeleport($player, $attempt + 1, $world);
         }
      } catch (Exception e) {
         this$0.getPlugin().getCUY().getLogger().warning("Error checking location: " + e.getMessage());
         this$0.attemptTeleport($player, $attempt + 1, $world);
      }

      return Unit.INSTANCE;
   }

   private static final void attemptTeleport$lambda$1$0(RtpManager this$0, Location $location, Player $player, World $world, TaskImplementation it) {
      String var10000;
      label25: {
         String var6 = this$0.getConfig().getConfig().getString("MESSAGES.SAFE-LOCATION-FOUND", "&aSafe location found at: X:{x} Y:{y} Z:{z}");
         if (var6 != null) {
            String var7 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var6, "{x}", String.valueOf($location.getBlockX()), false, 4, (Object)null);
            if (var7 != null) {
               String var8 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var7, "{y}", String.valueOf($location.getBlockY()), false, 4, (Object)null);
               if (var8 != null) {
                  String var9 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var8, "{z}", String.valueOf($location.getBlockZ()), false, 4, (Object)null);
                  if (var9 != null) {
                     var10000 = var9;
                     break label25;
                  }
               }
            }
         }

         var10000 = "";
      }

      String safeLocationFoundMessage = var10000;
      if (((CharSequence)safeLocationFoundMessage).length() > 0) {
         $player.sendMessage(CC.INSTANCE.translate(safeLocationFoundMessage));
      }

      var10000 = $world.getName();
      Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
      String worldName = var10000;
      long cooldown = this$0.getPlayerCooldown($player, worldName);
      TeleportManager.addTeleport$default(this$0.getTeleportManager(), $player, (Location)$location, "RTP", cooldown, (Function0)null, 16, (Object)null);
      this$0.activeRtpCount.decrementAndGet();
   }

   private static final void attemptTeleport$lambda$2(Function1 $tmp0, Object p0) {
      $tmp0.invoke(p0);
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
