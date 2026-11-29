package com.zuq3r.core.economy.listeners;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.wand.Wand;
import com.zuq3r.core.economy.managers.WandManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/WandListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "wandManager", "Lcom/zuq3r/core/economy/managers/WandManager;", "onWandClick", "", "event", "Lorg/bukkit/event/player/PlayerInteractEvent;", "Economy"}
)
public final class WandListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(WandListener::plugin_delegate$lambda$0);
   @NotNull
   private final WandManager wandManager = this.getPlugin().getManagerHandler().getWandManager();

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onWandClick(@NotNull PlayerInteractEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Action var6 = event.getAction();
         Intrinsics.checkNotNullExpressionValue(var6, "getAction(...)");
         Action action = var6;
         ItemStack var7 = player.getItemInHand();
         Intrinsics.checkNotNullExpressionValue(var7, "getItemInHand(...)");
         ItemStack itemInHand = var7;
         Wand var8 = this.wandManager.getWand(player);
         if (var8 != null) {
            Wand wand = var8;
            if (itemInHand.isSimilar(this.wandManager.getItem())) {
               switch (WandListener.WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
                  case 1:
                     Block var9 = event.getClickedBlock();
                     wand.setFirstLocation(var9 != null ? var9.getLocation() : null);
                     player.sendMessage(CC.INSTANCE.translate("&eYou have selected &afirst location&e."));
                     event.setCancelled(true);
                     break;
                  case 2:
                     Block var10001 = event.getClickedBlock();
                     wand.setSecondLocation(var10001 != null ? var10001.getLocation() : null);
                     player.sendMessage(CC.INSTANCE.translate("&eYou have selected &asecond location&e."));
                     event.setCancelled(true);
               }
            }

         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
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
         int[] var0 = new int[Action.values().length];

         try {
            var0[Action.LEFT_CLICK_BLOCK.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[Action.RIGHT_CLICK_BLOCK.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
