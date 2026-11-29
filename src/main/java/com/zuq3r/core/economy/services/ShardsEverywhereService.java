package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u00070\n¢\u0006\u0002\b\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\f\u001a.\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\n0\n \u000e*\u0015\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\n0\n0\u0010¢\u0006\u0002\b\u000f0\r¢\u0006\u0002\b\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/services/ShardsEverywhereService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "time", "", "defaultShards", "receivedMessage", "", "Lorg/jetbrains/annotations/Nullable;", "excludedWorlds", "", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "", "init", "", "shards", "Economy"}
)
@SourceDebugExtension({"SMAP\nShardsEverywhereService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShardsEverywhereService.kt\ncom/zuq3r/core/economy/services/ShardsEverywhereService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1869#2:60\n1761#2,3:61\n1617#2,9:64\n1869#2:73\n1870#2:75\n1626#2:76\n1870#2:77\n1#3:74\n*S KotlinDebug\n*F\n+ 1 ShardsEverywhereService.kt\ncom/zuq3r/core/economy/services/ShardsEverywhereService\n*L\n30#1:60\n31#1:61,3\n37#1:64,9\n37#1:73\n37#1:75\n37#1:76\n30#1:77\n37#1:74\n*E\n"})
public final class ShardsEverywhereService {
   @NotNull
   private final EconomyPlugin plugin;
   private final int time;
   private final int defaultShards;
   @NotNull
   private final String receivedMessage;
   @NotNull
   private final List<String> excludedWorlds;

   public ShardsEverywhereService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.time = this.plugin.getMainConfig().getConfig().getInt("SHARDS.EVERYWHERE.EVERY", 3);
      this.defaultShards = this.plugin.getMainConfig().getConfig().getInt("SHARDS.EVERYWHERE.AMOUNT");
      String var10001 = this.plugin.getMainConfig().getConfig().getString("SHARDS.RECEIVED");
      if (var10001 == null) {
         var10001 = "&#A303F9+%amount% Shard";
      }

      this.receivedMessage = var10001;
      List var2 = this.plugin.getMainConfig().getConfig().getStringList("SHARDS.EVERYWHERE.EXCLUDED-WORLDS");
      Intrinsics.checkNotNullExpressionValue(var2, "getStringList(...)");
      this.excludedWorlds = var2;
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { ShardsEverywhereService.init$lambda$0(this, a0); }, 20L, (long)(20 * this.time * 60));
   }

   private final void shards() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         Collection var10000 = this.plugin.getCUY().getServer().getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
         Iterable $this$forEach$iv = (Iterable)var10000;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Player player = (Player)element$iv;
            int var6 = 0;
            Iterable $this$any$iv = (Iterable)this.excludedWorlds;
            int $i$f$any = 0;
            boolean var35;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               var35 = false;
            } else {
               Iterator var9 = $this$any$iv.iterator();

               while(true) {
                  if (!var9.hasNext()) {
                     var35 = false;
                     break;
                  }

                  Object element$iv_89 = var9.next();
                  String it = (String)element$iv_89;
                  int var12 = 0;
                  if (StringsKt.equals(it, player.getWorld().getName(), true)) {
                     var35 = true;
                     break;
                  }
               }
            }

            if (!var35) {
               ProfileManager var36 = this.plugin.getManagerHandler().getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile var37 = var36.getProfile(var10001);
               if (var37 != null) {
                  Profile profile = var37;
                  Set var38 = player.getEffectivePermissions();
                  Intrinsics.checkNotNullExpressionValue(var38, "getEffectivePermissions(...)");
                  Iterable $this$mapNotNull$iv = (Iterable)var38;
                  int $i$f$mapNotNull = 0;
                  Collection destination$iv$iv = (Collection)(new ArrayList());
                  int $i$f$mapNotNullTo = 0;
                  int $i$f$forEach_112 = 0;

                  for(Object element$iv$iv$iv : $this$mapNotNull$iv) {
                     int var20 = 0;
                     PermissionAttachmentInfo perm = (PermissionAttachmentInfo)element$iv$iv$iv;
                     int var22 = 0;
                     String var39 = perm.getPermission();
                     Intrinsics.checkNotNullExpressionValue(var39, "getPermission(...)");
                     Integer var41;
                     if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(var39, "economy.shards.everywhere.", false, 2, (Object)null)) {
                        String var40 = perm.getPermission();
                        Intrinsics.checkNotNullExpressionValue(var40, "getPermission(...)");
                        var41 = StringsKt.toIntOrNull(com.zuq3r.core.economy.utils.KtDefaults.substringAfterLast$default(var40, ".", (String)null, 2, (Object)null));
                     } else {
                        var41 = null;
                     }

                     if (var41 != null) {
                        Object it$iv$iv = var41;
                        int var24 = 0;
                        destination$iv$iv.add(it$iv$iv);
                     }
                  }

                  List<Integer> destList = (List<Integer>)(Object)destination$iv$iv; Integer var42 = destList.isEmpty() ? null : java.util.Collections.max(destList);
                  int maxShards = var42 != null ? var42 : this.defaultShards;
                  if (maxShards > 0) {
                     BoosterManager boosterManager = this.plugin.getManagerHandler().getBoosterManager();
                     var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     Booster booster = boosterManager.getBooster(var10001);
                     boolean boosterActive = booster != null && booster.getActive();
                     int increase = booster != null ? booster.getMultiplier() : this.plugin.getMainConfig().getConfig().getInt("SHARDS.BOOSTER-MULTIPLIER", 4);
                     int finalAmount = boosterActive ? maxShards * increase : maxShards;
                     profile.setShards(profile.getShards() + finalAmount);
                     String message = com.zuq3r.core.economy.utils.KtDefaults.replace$default(this.receivedMessage, "%amount%", String.valueOf(finalAmount), false, 4, (Object)null);
                     PlayerUtils var43 = PlayerUtils.INSTANCE;
                     Intrinsics.checkNotNull(player);
                     var43.sendActionBar(player, message);
                  }
               }
            }
         }

      }
   }

   private static final void init$lambda$0(ShardsEverywhereService this$0, TaskImplementation it) {
      this$0.shards();
   }
}
