package com.zuq3r.core.economy.listeners;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Enemy;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileSettings;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/MobSpawnListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "radius", "", "blacklist", "", "", "getBlacklist", "()Ljava/util/Set;", "blacklist$delegate", "isBlacklisted", "", "entity", "Lorg/bukkit/entity/Entity;", "onMobSpawnEvent", "", "event", "Lorg/bukkit/event/entity/CreatureSpawnEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nMobSpawnListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobSpawnListener.kt\ncom/zuq3r/core/economy/listeners/MobSpawnListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1761#2,3:71\n1563#2:74\n1634#2,3:75\n*S KotlinDebug\n*F\n+ 1 MobSpawnListener.kt\ncom/zuq3r/core/economy/listeners/MobSpawnListener\n*L\n60#1:71,3\n24#1:74\n24#1:75,3\n*E\n"})
public final class MobSpawnListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(MobSpawnListener::plugin_delegate$lambda$0);
   private final int radius = this.getPlugin().getMainConfig().getConfig().getInt("SETTINGS.MOB-SPAWN-RADIUS", 50);
   @NotNull
   private final Lazy blacklist$delegate = LazyKt.lazy(() -> MobSpawnListener.blacklist_delegate$lambda$0(this));

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final Set<String> getBlacklist() {
      Lazy var1 = this.blacklist$delegate;
      return (Set)var1.getValue();
   }

   private final boolean isBlacklisted(Entity entity) {
      String typeName = entity.getType().name();
      if (this.getBlacklist().contains(typeName)) {
         return true;
      } else if (!(entity instanceof Wither) && !(entity instanceof EnderDragon)) {
         if (this.getBlacklist().contains("ENEMY") && entity instanceof Enemy) {
            return true;
         } else {
            return this.getBlacklist().contains("MONSTER") && entity instanceof Monster;
         }
      } else {
         return false;
      }
   }

   @EventHandler
   public final void onMobSpawnEvent(@NotNull CreatureSpawnEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            LivingEntity var10000 = event.getEntity();
            Intrinsics.checkNotNullExpressionValue(var10000, "getEntity(...)");
            LivingEntity entity = var10000;
            if (this.isBlacklisted((Entity)entity)) {
               CreatureSpawnEvent.SpawnReason var12 = event.getSpawnReason();
               Intrinsics.checkNotNullExpressionValue(var12, "getSpawnReason(...)");
               CreatureSpawnEvent.SpawnReason reason = var12;
               String rn = reason.name();
               if (Intrinsics.areEqual(rn, "TRIAL_SPAWNER") || Intrinsics.areEqual(rn, "BUILD_WITHER")) {
                  return;
               }

               Collection var13 = event.getLocation().getNearbyPlayers((double)this.radius);
               Intrinsics.checkNotNullExpressionValue(var13, "getNearbyPlayers(...)");
               Iterable $this$any$iv = (Iterable)var13;
               int $i$f$any = 0;
               boolean var18;
               if (((Collection)$this$any$iv).isEmpty()) {
                  var18 = false;
               } else {
                  Iterator var8 = $this$any$iv.iterator();

                  while(true) {
                     if (!var8.hasNext()) {
                        var18 = false;
                        break;
                     }

                     label40: {
                        Object element$iv = var8.next();
                        Player player = (Player)element$iv;
                        int var11 = 0;
                        ProfileManager var14 = this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var15 = var14.getProfile(var10001);
                        if (var15 != null) {
                           ProfileSettings var16 = var15.getSettings();
                           if (var16 != null) {
                              var18 = var16.getDisableMobSpawn();
                              break label40;
                           }
                        }

                        var18 = false;
                     }

                     if (var18) {
                        var18 = true;
                        break;
                     }
                  }
               }

               boolean cancel = var18;
               if (cancel) {
                  event.setCancelled(true);
               }
            }

         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final Set blacklist_delegate$lambda$0(MobSpawnListener this$0) {
      Set var10000;
      if (!this$0.getPlugin().getMainConfig().getConfig().contains("SETTINGS.MOB-SPAWN-BLACKLIST")) {
         String[] var1 = new String[]{"ENEMY", "MONSTER", "SLIME", "BAT"};
         var10000 = SetsKt.setOf(var1);
      } else {
         List var12 = this$0.getPlugin().getMainConfig().getConfig().getStringList("SETTINGS.MOB-SPAWN-BLACKLIST");
         Intrinsics.checkNotNullExpressionValue(var12, "getStringList(...)");
         Iterable var11 = (Iterable)var12;
         int $i$f$map = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
         int $i$f$mapTo = 0;

         for(Object item$iv$iv : var11) {
            String it = (String)item$iv$iv;
            int var9 = 0;
            Intrinsics.checkNotNull(it);
            String var13 = it.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var13, "toUpperCase(...)");
            destination$iv$iv.add(StringsKt.trim((CharSequence)var13).toString());
         }

         var10000 = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
      }

      return var10000;
   }
}
