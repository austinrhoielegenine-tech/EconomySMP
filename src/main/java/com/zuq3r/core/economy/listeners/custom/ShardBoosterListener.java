package com.zuq3r.core.economy.listeners.custom;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DrillUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/custom/ShardBoosterListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onConsume", "", "event", "Lorg/bukkit/event/player/PlayerItemConsumeEvent;", "Economy"}
)
public final class ShardBoosterListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ShardBoosterListener::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onConsume(@NotNull PlayerItemConsumeEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ItemStack var6 = event.getItem();
         Intrinsics.checkNotNullExpressionValue(var6, "getItem(...)");
         ItemStack item = var6;
         if (item.getType() == Material.POTION) {
            if (DrillUtils.INSTANCE.isSpecificAmethystTool(item, "booster")) {
               if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                  event.setCancelled(true);
               } else if (!DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                  event.setCancelled(true);
               } else {
                  BoosterManager boosterManager = this.getPlugin().getManagerHandler().getBoosterManager();
                  UUID var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  Booster booster = boosterManager.getBooster(var10001);
                  if (booster != null && booster.getActive()) {
                     CC var10 = CC.INSTANCE;
                     String var11 = this.getPlugin().getMessagesConfig().getConfig().getString("SHARD-BOOSTER.ALREADY-ACTIVATED");
                     if (var11 == null) {
                        var11 = "&cYou already have an active Shard Booster.";
                     }

                     player.sendMessage(var10.translate(var11));
                     SoundUtils.INSTANCE.playSound(player, "booster.error", Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
                     event.setCancelled(true);
                  } else {
                     boosterManager.createBooster(player);
                     Utilities var7 = Utilities.INSTANCE;
                     Block var8 = player.getLocation().getBlock();
                     Intrinsics.checkNotNullExpressionValue(var8, "getBlock(...)");
                     var7.sendBlockParticles(var8, "booster");
                     CC var9 = CC.INSTANCE;
                     String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("SHARD-BOOSTER.ACTIVATED");
                     if (var10002 == null) {
                        var10002 = "&aYou have activated your &5Shard Booster &afor 24h.";
                     }

                     player.sendMessage(var9.translate(var10002));
                     SoundUtils.INSTANCE.playSound(player, "booster.success", Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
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
