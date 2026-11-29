package com.zuq3r.core.economy.managers;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.SoundUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ@\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010 \u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\fH\u0002JA\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182*\u0010%\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180'0&\"\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180'H\u0002¢\u0006\u0002\u0010(R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u00070\u000f¢\u0006\u0002\b\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"},
   d2 = {"Lcom/zuq3r/core/economy/managers/TeleportManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "tasks", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "Lcom/cjcrafter/foliascheduler/TaskImplementation;", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "addTeleport", "", "player", "Lorg/bukkit/entity/Player;", "location", "Lorg/bukkit/Location;", "type", "", "cooldownSeconds", "", "validator", "Lkotlin/Function0;", "", "locationProvider", "inTeleport", "deleteTeleport", "cancelTeleport", "uuid", "getMessage", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeleportManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeleportManager.kt\ncom/zuq3r/core/economy/managers/TeleportManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,170:1\n1#2:171\n1761#3,3:172\n13805#4,2:175\n*S KotlinDebug\n*F\n+ 1 TeleportManager.kt\ncom/zuq3r/core/economy/managers/TeleportManager\n*L\n58#1:172,3\n166#1:175,2\n*E\n"})
public final class TeleportManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TeleportManager::plugin_delegate$lambda$0);
   @NotNull
   private final ConcurrentHashMap<UUID, TaskImplementation<?>> tasks = new ConcurrentHashMap();
   @NotNull
   private final ConfigurationSection config;

   public TeleportManager() {
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("TELEPORT");
      if (var10001 == null) {
         throw new IllegalStateException("Teleport configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void addTeleport(@NotNull Player player, @NotNull Location location, @NotNull String type, long cooldownSeconds, @NotNull Function0<Boolean> validator) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(location, "location");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(validator, "validator");
      this.addTeleport(player, () -> TeleportManager.addTeleport$lambda$1(location), type, cooldownSeconds, validator);
   }

   // $FF: synthetic method
   public static void addTeleport$default(TeleportManager var0, Player var1, Location var2, String var3, long var4, Function0 var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = 0L;
      }

      if ((var7 & 16) != 0) {
         var6 = TeleportManager::addTeleport$lambda$0;
      }

      var0.addTeleport(var1, var2, var3, var4, var6);
   }

   public final void addTeleport(@NotNull Player player, @NotNull Function0<? extends Location> locationProvider, @NotNull String type, long cooldownSeconds, @NotNull Function0<Boolean> validator) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(validator, "validator");
      UUID var10000 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
      UUID uuid = var10000;
      Location var23 = (Location)locationProvider.invoke();
      if (var23 != null) {
         Location initialLocation = var23;
         World var24 = initialLocation.getWorld();
         if (var24 != null) {
            String var25 = var24.getName();
            if (var25 != null) {
               String initialWorldName = var25;
               if (StringsKt.contains((CharSequence)initialWorldName, (CharSequence)"duels", true)) {
                  return;
               }

               if (this.inTeleport(player)) {
                  return;
               }

               label105: {
                  label104: {
                     this.cancelTeleport(uuid);
                     switch (type) {
                        case "TEAM-HOME":
                        case "AFK":
                        case "RTP":
                        case "TPA":
                        case "HOME":
                        case "WARP":
                        case "SPAWN":
                        break label104;
                     }

                     var25 = null;
                     break label105;
                  }

                  var25 = "TELEPORT-COOLDOWN." + type;
               }

               String configPath = var25;
               Ref.IntRef countdown = new Ref.IntRef();
               Ref.IntRef var27 = countdown;
               int var10001;
               if (configPath != null) {
                  int var15 = 0;
                  int var20 = this.getPlugin().getMainConfig().getConfig().getInt(configPath, 5);
                  var27 = countdown;
                  var10001 = var20;
               } else {
                  var10001 = 5;
               }

               var27.element = var10001;
               Iterable $this$any$iv = (Iterable)this.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
               int $i$f$any = 0;
               boolean var29;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var29 = false;
               } else {
                  Iterator var22 = $this$any$iv.iterator();

                  while(true) {
                     if (!var22.hasNext()) {
                        var29 = false;
                        break;
                     }

                     label81: {
                        Object element$iv = var22.next();
                        Cuboid it = (Cuboid)element$iv;
                        int var18 = 0;
                        if (StringsKt.contains((CharSequence)it.getName(), (CharSequence)"spawn", true)) {
                           Location var31 = player.getLocation();
                           Intrinsics.checkNotNullExpressionValue(var31, "getLocation(...)");
                           if (it.isInside(var31)) {
                              var29 = true;
                              break label81;
                           }
                        }

                        var29 = false;
                     }

                     if (var29) {
                        var29 = true;
                        break;
                     }
                  }
               }

               boolean isInSpawnCuboid = var29;
               if (isInSpawnCuboid) {
                  label70: {
                     label69: {
                        switch (type) {
                           case "TEAM-HOME":
                           case "RTP":
                           case "TPA":
                           case "HOME":
                              break label69;
                        }

                        var10001 = 0;
                        break label70;
                     }

                     var10001 = 5;
                  }

                  countdown.element = var10001;
               }

               TaskImplementation var30 = this.getPlugin().getFoliaScheduler().global().runAtFixedRate((a0) -> { TeleportManager.addTeleport$lambda$5(player, this, uuid, countdown, locationProvider, validator, cooldownSeconds, type, a0); }, 1L, 20L);
               Intrinsics.checkNotNullExpressionValue(var30, "runAtFixedRate(...)");
               TaskImplementation task = var30;
               ((Map)this.tasks).put(uuid, task);
               return;
            }
         }

      }
   }

   // $FF: synthetic method
   public static void addTeleport$default(TeleportManager var0, Player var1, Function0 var2, String var3, long var4, Function0 var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = 0L;
      }

      if ((var7 & 16) != 0) {
         var6 = TeleportManager::addTeleport$lambda$2;
      }

      var0.addTeleport(var1, var2, var3, var4, var6);
   }

   public final boolean inTeleport(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.tasks.containsKey(player.getUniqueId());
   }

   public final void deleteTeleport(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      UUID var10000 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
      UUID uuid = var10000;
      this.cancelTeleport(uuid);
      player.sendMessage(CC.INSTANCE.translate(this.getMessage("CANCELED")));
      player.sendActionBar(CC.INSTANCE.translate(this.getMessage("CANCELED")));
      SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "teleport.cancelled", Sound.ENTITY_VILLAGER_NO, 0.0F, 0.0F, 24, (Object)null);
   }

   private final boolean cancelTeleport(UUID uuid) {
      return this.tasks.computeIfPresent(uuid, (a0, a1) -> TeleportManager.cancelTeleport$lambda$0(a0, a1)) != null;
   }

   private final String getMessage(String key, Pair<String, String>... replacements) {
      Object message = null;
      String var10000 = this.config.getString(key);
      if (var10000 == null) {
         return "&cMissing message for " + key;
      } else {
         String var13 = var10000;
         Object[] $this$forEach$iv = replacements;
         int $i$f$forEach = 0;
         int var6 = 0;

         for(int var7 = replacements.length; var6 < var7; ++var6) {
            Object element$iv = $this$forEach$iv[var6];
            int var10 = 0;
            String key_258 = (String)((Pair)element$iv).component1();
            String value = (String)((Pair)element$iv).component2();
            var13 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var13, key_258, value, false, 4, (Object)null);
         }

         return CC.INSTANCE.translate(var13);
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final boolean addTeleport$lambda$0() {
      return true;
   }

   private static final Location addTeleport$lambda$1(Location $location) {
      return $location;
   }

   private static final boolean addTeleport$lambda$2() {
      return true;
   }

   private static final void addTeleport$lambda$5(Player $player, TeleportManager this$0, UUID $uuid, Ref.IntRef $countdown, Function0 $locationProvider, Function0 $validator, long $cooldownSeconds, String $type, TaskImplementation it) {
      if (!$player.isOnline()) {
         this$0.cancelTeleport($uuid);
      } else {
         if ($countdown.element <= 0) {
            Location destination = (Location)$locationProvider.invoke();
            if (destination == null || !(Boolean)$validator.invoke()) {
               this$0.cancelTeleport($uuid);
               it.cancel();
               $player.sendMessage(CC.INSTANCE.translate("&cThe teleport request is no longer valid."));
               return;
            }

            this$0.getPlugin().getFoliaScheduler().entity((Entity)$player).run((a0) -> { TeleportManager.addTeleport$lambda$5$0($player, destination, this$0, $cooldownSeconds, $type, a0); });
            this$0.tasks.remove($uuid);
            it.cancel();
         } else {
            if (this$0.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.TELEPORT-COUNTDOWN-MESSAGE", true)) {
               CC var10001 = CC.INSTANCE;
               Pair[] var11 = new Pair[]{TuplesKt.to("{seconds}", String.valueOf($countdown.element))};
               $player.sendMessage(var10001.translate(this$0.getMessage("COUNTDOWN", var11)));
            }

            if (this$0.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.TELEPORT-COUNTDOWN-ACTIONBAR", true)) {
               PlayerUtils var10000 = PlayerUtils.INSTANCE;
               Pair[] var12 = new Pair[]{TuplesKt.to("{seconds}", String.valueOf($countdown.element))};
               var10000.sendActionBar($player, this$0.getMessage("COUNTDOWN", var12));
            }

            SoundUtils.playSound$default(SoundUtils.INSTANCE, $player, "teleport.countdown", Sound.ENTITY_ENDERMAN_TELEPORT, 0.0F, 0.0F, 24, (Object)null);
            int var13 = $countdown.element;
            $countdown.element = var13 + -1;
         }

      }
   }

   private static final void addTeleport$lambda$5$0(Player $player, Location $destination, TeleportManager this$0, long $cooldownSeconds, String $type, TaskImplementation it) {
      $player.teleportAsync($destination);
      $player.sendMessage(CC.INSTANCE.translate(this$0.getMessage("SUCCESS")));
      PlayerUtils.INSTANCE.sendActionBar($player, this$0.getMessage("SUCCESS"));
      SoundUtils.playSound$default(SoundUtils.INSTANCE, $player, "teleport.success", Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.0F, 0.0F, 24, (Object)null);
      if ($cooldownSeconds > 0L && Intrinsics.areEqual($type, "RTP")) {
         this$0.getPlugin().getManagerHandler().getRtpManager().setCooldown($player);
      }

   }

   private static final TaskImplementation cancelTeleport$lambda$0(UUID unusedVar, TaskImplementation task) {
      Intrinsics.checkNotNullParameter(unusedVar, "unusedVar");
      Intrinsics.checkNotNullParameter(task, "task");
      task.cancel();
      return null;
   }

   private static final TaskImplementation cancelTeleport$lambda$1(Function2 $tmp0, Object p0, Object p1) {
      return (TaskImplementation)$tmp0.invoke(p0, p1);
   }
}
