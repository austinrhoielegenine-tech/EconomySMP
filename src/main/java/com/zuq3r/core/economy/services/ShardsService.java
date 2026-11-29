package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/services/ShardsService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "countdownMax", "", "countdown", "shards", "countdownMessage", "", "Lorg/jetbrains/annotations/Nullable;", "receivedMessage", "init", "", "update", "Economy"}
)
@SourceDebugExtension({"SMAP\nShardsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShardsService.kt\ncom/zuq3r/core/economy/services/ShardsService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1869#2:71\n1869#2,2:72\n1870#2:74\n1869#2:75\n1869#2,2:76\n1870#2:78\n*S KotlinDebug\n*F\n+ 1 ShardsService.kt\ncom/zuq3r/core/economy/services/ShardsService\n*L\n30#1:71\n31#1:72,2\n30#1:74\n57#1:75\n58#1:76,2\n57#1:78\n*E\n"})
public final class ShardsService {
   @NotNull
   private final EconomyPlugin plugin;
   private final int countdownMax;
   private int countdown;
   private final int shards;
   @NotNull
   private final String countdownMessage;
   @NotNull
   private final String receivedMessage;

   public ShardsService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.countdownMax = this.plugin.getMainConfig().getConfig().getInt("SHARDS.EVERY", 1);
      this.countdown = this.countdownMax;
      this.shards = this.plugin.getMainConfig().getConfig().getInt("SHARDS.AMOUNT", 1);
      String var10001 = this.plugin.getMainConfig().getConfig().getString("SHARDS.COUNTDOWN");
      if (var10001 == null) {
         var10001 = "&7Next shard in &#A303F9%time%s";
      }

      this.countdownMessage = var10001;
      var10001 = this.plugin.getMainConfig().getConfig().getString("SHARDS.RECEIVED");
      if (var10001 == null) {
         var10001 = "&#A303F9+%amount% Shard";
      }

      this.receivedMessage = var10001;
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { ShardsService.init$lambda$0(this, a0); }, 20L, 20L);
   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (this.countdown <= 0) {
            Collection var10000 = this.plugin.getCUY().getServer().getOnlinePlayers();
            Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
            Iterable $this$forEach$iv = (Iterable)var10000;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               Player player = (Player)element$iv;
               int var6 = 0;
               Iterable $this$forEach$iv_78 = (Iterable)this.plugin.getManagerHandler().getCuboidManager().getAllCuboids();
               int $i$f$forEach_79 = 0;

               for(Object element$iv_81 : $this$forEach$iv_78) {
                  Cuboid cuboid = (Cuboid)element$iv_81;
                  int var12 = 0;
                  if (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"afk", true)) {
                     CuboidUtils var34 = this.plugin.getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                     Location var10001 = player.getLocation();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
                     if (var34.contains(var10001)) {
                        ProfileManager var35 = this.plugin.getManagerHandler().getProfileManager();
                        UUID var41 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var41, "getUniqueId(...)");
                        Profile var36 = var35.getProfile(var41);
                        if (var36 != null) {
                           Profile profile = var36;
                           BoosterManager boosterManager = this.plugin.getManagerHandler().getBoosterManager();
                           var41 = player.getUniqueId();
                           Intrinsics.checkNotNullExpressionValue(var41, "getUniqueId(...)");
                           Booster booster = boosterManager.getBooster(var41);
                           boolean isBoosted = booster != null && booster.getActive();
                           int increase = booster != null ? booster.getMultiplier() : this.plugin.getMainConfig().getConfig().getInt("SHARDS.BOOSTER-MULTIPLIER", 4);
                           int finalAmount = isBoosted ? this.shards * increase : this.shards;
                           profile.setShards(profile.getShards() + finalAmount);
                           String message = com.zuq3r.core.economy.utils.KtDefaults.replace$default(this.receivedMessage, "%amount%", String.valueOf(finalAmount), false, 4, (Object)null);
                           PlayerUtils var37 = PlayerUtils.INSTANCE;
                           Intrinsics.checkNotNull(player);
                           var37.sendActionBar(player, message);
                        }
                     }
                  }
               }
            }

            this.countdown = this.countdownMax * 60;
         } else {
            int $this$forEach$iv = this.countdown;
            this.countdown = $this$forEach$iv + -1;
         }

         Collection var38 = this.plugin.getCUY().getServer().getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var38, "getOnlinePlayers(...)");
         Iterable $this$forEach$iv = (Iterable)var38;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Player player = (Player)element$iv;
            int var26 = 0;
            Iterable $this$forEach$iv_127 = (Iterable)this.plugin.getManagerHandler().getCuboidManager().getAllCuboids();
            int $i$f$forEach_128 = 0;

            for(Object element$iv_130 : $this$forEach$iv_127) {
               Cuboid cuboid = (Cuboid)element$iv_130;
               int var32 = 0;
               if (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"afk", true)) {
                  CuboidUtils var39 = this.plugin.getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                  Location var43 = player.getLocation();
                  Intrinsics.checkNotNullExpressionValue(var43, "getLocation(...)");
                  if (var39.contains(var43)) {
                     String message = com.zuq3r.core.economy.utils.KtDefaults.replace$default(this.countdownMessage, "%time%", String.valueOf(this.countdown), false, 4, (Object)null);
                     PlayerUtils var40 = PlayerUtils.INSTANCE;
                     Intrinsics.checkNotNull(player);
                     var40.sendActionBar(player, message);
                  }
               }
            }
         }

      }
   }

   private static final void init$lambda$0(ShardsService this$0, TaskImplementation it) {
      this$0.update();
   }
}
