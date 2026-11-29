package com.zuq3r.core.economy.managers;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/zuq3r/core/economy/managers/CombatManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "combatCooldowns", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "tasks", "Lcom/cjcrafter/foliascheduler/TaskImplementation;", "isExcludedWorld", "", "player", "Lorg/bukkit/entity/Player;", "addCombat", "", "isInCombat", "removePlayer", "playerDisconnected", "updateCombatBar", "endTime", "cancelBar", "uuid", "Economy"}
)
@SourceDebugExtension({"SMAP\nCombatManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombatManager.kt\ncom/zuq3r/core/economy/managers/CombatManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1761#2,3:107\n*S KotlinDebug\n*F\n+ 1 CombatManager.kt\ncom/zuq3r/core/economy/managers/CombatManager\n*L\n22#1:107,3\n*E\n"})
public final class CombatManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(CombatManager::plugin_delegate$lambda$0);
   @NotNull
   private final ConcurrentHashMap<UUID, Long> combatCooldowns = new ConcurrentHashMap();
   @NotNull
   private final ConcurrentHashMap<UUID, TaskImplementation<?>> tasks = new ConcurrentHashMap();

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final boolean isExcludedWorld(Player player) {
      List var10000 = this.getPlugin().getMainConfig().getConfig().getStringList("COMBAT-MANAGER.EXCLUDED-WORLDS");
      Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      List excluded = var10000;
      Iterable $this$any$iv = (Iterable)excluded;
      int $i$f$any = 0;
      boolean var9;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var9 = false;
      } else {
         Iterator var5 = $this$any$iv.iterator();

         while(true) {
            if (!var5.hasNext()) {
               var9 = false;
               break;
            }

            Object element$iv = var5.next();
            String it = (String)element$iv;
            int var8 = 0;
            if (StringsKt.equals(it, player.getWorld().getName(), true)) {
               var9 = true;
               break;
            }
         }
      }

      return var9;
   }

   public final void addCombat(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (!this.isExcludedWorld(player)) {
         long cooldown = (long)this.getPlugin().getMainConfig().getConfig().getInt("COMBAT-MANAGER.COOLDOWN", 16);
         UUID var10000 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
         UUID uuid = var10000;
         long var7 = System.currentTimeMillis();
         Duration.Companion var10001 = Duration.Companion;
         long endTime = var7 + Duration.getInWholeMilliseconds-impl(DurationKt.toDuration(cooldown, DurationUnit.SECONDS));
         ((Map)this.combatCooldowns).put(uuid, endTime);
         this.updateCombatBar(player, endTime);
      }
   }

   public final boolean isInCombat(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (this.isExcludedWorld(player)) {
         this.removePlayer(player);
         return false;
      } else {
         UUID var10000 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
         UUID uuid = var10000;
         Long var5 = (Long)this.combatCooldowns.get(uuid);
         if (var5 != null) {
            long endTime = var5;
            boolean var6;
            if (endTime > System.currentTimeMillis()) {
               var6 = true;
            } else {
               this.combatCooldowns.remove(uuid);
               var6 = false;
            }

            return var6;
         } else {
            return false;
         }
      }
   }

   public final void removePlayer(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      UUID var10000 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
      UUID uuid = var10000;
      this.combatCooldowns.remove(uuid);
      this.cancelBar(uuid);
   }

   public final void playerDisconnected(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (!this.isExcludedWorld(player) && this.isInCombat(player)) {
         player.setHealth((double)0.0F);
      }

      this.removePlayer(player);
   }

   private final void updateCombatBar(Player player, long endTime) {
      UUID var10000 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
      UUID uuid = var10000;
      this.cancelBar(uuid);
      TaskImplementation var6 = this.getPlugin().getFoliaScheduler().global().runAtFixedRate((a0) -> { CombatManager.updateCombatBar$lambda$0(player, this, uuid, endTime, a0); }, 1L, 20L);
      Intrinsics.checkNotNullExpressionValue(var6, "runAtFixedRate(...)");
      TaskImplementation task = var6;
      ((Map)this.tasks).put(uuid, task);
   }

   private final void cancelBar(UUID uuid) {
      TaskImplementation var10000 = (TaskImplementation)this.tasks.remove(uuid);
      if (var10000 != null) {
         var10000.cancel();
      }

   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void updateCombatBar$lambda$0(Player $player, CombatManager this$0, UUID $uuid, long $endTime, TaskImplementation it) {
      if (!$player.isOnline()) {
         this$0.cancelBar($uuid);
      } else if (this$0.isExcludedWorld($player)) {
         this$0.combatCooldowns.remove($uuid);
         this$0.cancelBar($uuid);
      } else {
         long remainingTime = ($endTime - System.currentTimeMillis()) / (long)1000;
         if (remainingTime <= 0L) {
            this$0.combatCooldowns.remove($uuid);
            this$0.cancelBar($uuid);
         } else {
            String var10000;
            label20: {
               String var9 = this$0.getPlugin().getMainConfig().getConfig().getString("COMBAT-MANAGER.ACTION-BAR");
               if (var9 != null) {
                  String var10 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var9, "{time}", String.valueOf(remainingTime), false, 4, (Object)null);
                  if (var10 != null) {
                     var10000 = var10;
                     break label20;
                  }
               }

               var10000 = "&fCombat: &b" + remainingTime + "s";
            }

            String msg = var10000;
            PlayerUtils.INSTANCE.sendActionBar($player, msg);
         }

      }
   }
}
