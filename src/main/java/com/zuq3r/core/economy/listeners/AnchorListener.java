package com.zuq3r.core.economy.listeners;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/AnchorListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "追踪标识", "", "get追踪标识", "()Ljava/lang/String;", "set追踪标识", "(Ljava/lang/String;)V", "onAnchorDamage", "", "event", "Lorg/bukkit/event/entity/EntityDamageByBlockEvent;", "Economy"}
)
public final class AnchorListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(AnchorListener::plugin_delegate$lambda$0);
   @NotNull
   private String 追踪标识 = "%%__USER__%%";

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public final String get追踪标识() {
      return this.追踪标识;
   }

   public final void set追踪标识(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.追踪标识 = setValue;
   }

   @EventHandler
   public final void onAnchorDamage(@NotNull EntityDamageByBlockEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (event.getCause() == DamageCause.BLOCK_EXPLOSION) {
            Block var10000 = event.getDamager();
            if (var10000 != null) {
               Block block = var10000;
               if (block.getType() == Material.RESPAWN_ANCHOR) {
                  double multiplier = this.getPlugin().getMainConfig().getConfig().getDouble("RESPAWN-ANCHOR.DAMAGE", (double)1.0F);
                  if (multiplier != (double)1.0F) {
                     double originalDamage = event.getDamage();
                     double newDamage = originalDamage * multiplier;
                     event.setDamage(newDamage);
                  }
               }
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
