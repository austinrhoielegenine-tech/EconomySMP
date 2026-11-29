package com.zuq3r.core.economy.listeners;

import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.entity.Phantom;
import org.bukkit.entity.Player;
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
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/PhantomListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "radius", "", "onPhantomSpawn", "", "event", "Lorg/bukkit/event/entity/CreatureSpawnEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPhantomListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhantomListener.kt\ncom/zuq3r/core/economy/listeners/PhantomListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n1761#2,3:32\n*S KotlinDebug\n*F\n+ 1 PhantomListener.kt\ncom/zuq3r/core/economy/listeners/PhantomListener\n*L\n22#1:32,3\n*E\n"})
public final class PhantomListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(PhantomListener::plugin_delegate$lambda$0);
   private final int radius = this.getPlugin().getMainConfig().getConfig().getInt("SETTINGS.PHANTOM-SPAWN-RADIUS", 40);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onPhantomSpawn(@NotNull CreatureSpawnEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            if (event.getEntity() instanceof Phantom) {
               Collection var10000 = event.getLocation().getNearbyPlayers((double)this.radius);
               Intrinsics.checkNotNullExpressionValue(var10000, "getNearbyPlayers(...)");
               Iterable $this$any$iv = (Iterable)var10000;
               int $i$f$any = 0;
               boolean var13;
               if (((Collection)$this$any$iv).isEmpty()) {
                  var13 = false;
               } else {
                  Iterator var5 = $this$any$iv.iterator();

                  while(true) {
                     if (!var5.hasNext()) {
                        var13 = false;
                        break;
                     }

                     label37: {
                        Object element$iv = var5.next();
                        Player player = (Player)element$iv;
                        int var8 = 0;
                        ProfileManager var9 = this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var10 = var9.getProfile(var10001);
                        if (var10 != null) {
                           ProfileSettings var11 = var10.getSettings();
                           if (var11 != null) {
                              var13 = var11.getDisablePhantomSpawn();
                              break label37;
                           }
                        }

                        var13 = false;
                     }

                     if (var13) {
                        var13 = true;
                        break;
                     }
                  }
               }

               boolean cancel = var13;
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
}
