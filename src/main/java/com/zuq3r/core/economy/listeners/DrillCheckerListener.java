package com.zuq3r.core.economy.listeners;

import com.cjcrafter.foliascheduler.TaskImplementation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.enchantment.PrepareItemEnchantEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.DrillUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0013H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/DrillCheckerListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onPlayerJoin", "", "event", "Lorg/bukkit/event/player/PlayerJoinEvent;", "onItemHeld", "Lorg/bukkit/event/player/PlayerItemHeldEvent;", "onPrepareEnchant", "Lorg/bukkit/event/enchantment/PrepareItemEnchantEvent;", "onAnvil", "Lorg/bukkit/event/inventory/PrepareAnvilEvent;", "Economy"}
)
public final class DrillCheckerListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(DrillCheckerListener::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onPlayerJoin(@NotNull PlayerJoinEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { DrillCheckerListener.onPlayerJoin$lambda$0(player, a0); });
      }
   }

   @EventHandler
   public final void onItemHeld(@NotNull PlayerItemHeldEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ItemStack var4 = player.getInventory().getItem(event.getNewSlot());
         if (var4 != null) {
            ItemStack item = var4;
            if (DrillUtils.INSTANCE.isAmethystTool(item)) {
               this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { DrillCheckerListener.onItemHeld$lambda$0(player, item, event, a0); });
            }

         }
      }
   }

   @EventHandler
   public final void onPrepareEnchant(@NotNull PrepareItemEnchantEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         ItemStack var10000 = event.getItem();
         Intrinsics.checkNotNullExpressionValue(var10000, "getItem(...)");
         ItemStack item = var10000;
         if (DrillUtils.INSTANCE.isAmethystTool(item)) {
            event.setCancelled(true);
         }

      }
   }

   @EventHandler
   public final void onAnvil(@NotNull PrepareAnvilEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         ItemStack var10000 = event.getInventory().getFirstItem();
         if (var10000 != null) {
            ItemStack item = var10000;
            if (DrillUtils.INSTANCE.isAmethystTool(item)) {
               event.setResult((ItemStack)null);
            }

         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void onPlayerJoin$lambda$0(Player $player, TaskImplementation unusedVar) {
      DrillUtils.INSTANCE.checkPlayerInventory($player);
   }

   private static final void onItemHeld$lambda$0(Player $player, ItemStack $item, PlayerItemHeldEvent $event, TaskImplementation unusedVar) {
      DrillUtils.INSTANCE.checkAndUpdateItem($player, $item, $event.getNewSlot());
   }
}
