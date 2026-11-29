package com.zuq3r.core.economy.commands.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Optional;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.WorthItem;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.sell.SellHistoryMenu;
import com.zuq3r.core.economy.ui.sell.SellMenu;
import com.zuq3r.core.economy.ui.worth.ItemButton;
import com.zuq3r.core.economy.ui.worth.WorthMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.worth.WorthCache;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001c\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/SellCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onDefault", "", "player", "Lorg/bukkit/entity/Player;", "onSellHistory", "onWorth", "itemName", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellCommand.kt\ncom/zuq3r/core/economy/commands/player/SellCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n808#2,11:99\n295#2,2:110\n*S KotlinDebug\n*F\n+ 1 SellCommand.kt\ncom/zuq3r/core/economy/commands/player/SellCommand\n*L\n51#1:99,11\n52#1:110,2\n*E\n"})
public final class SellCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SellCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"sell"})
   public final void onDefault(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         (new SellMenu()).openMenu(player);
      }
   }

   @Command({"sellhistory"})
   public final void onSellHistory(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         (new SellHistoryMenu((Profile)null, 1, (DefaultConstructorMarker)null)).openMenu(player);
      }
   }

   @Command({"worth"})
   public final void onWorth(@NotNull Player player, @Optional @WorthItem @Nullable String itemName) {
      Object var22 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (itemName == null) {
            (new WorthMenu()).openMenu(player);
         } else {
            ItemStack var10000 = player.getInventory().getItemInMainHand();
            Intrinsics.checkNotNullExpressionValue(var10000, "getItemInMainHand(...)");
            ItemStack itemInHand = var10000;
            Iterable $this$filterIsInstance$iv = (Iterable)WorthCache.INSTANCE.getAllButtons();
            int $i$f$filterIsInstance = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList());
            int $i$f$filterIsInstanceTo = 0;

            for(Object element$iv$iv : $this$filterIsInstance$iv) {
               if (element$iv$iv instanceof ItemButton) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
            $i$f$filterIsInstance = 0;
            Iterator $this$filterIsInstanceTo$iv$iv = $this$filterIsInstance$iv.iterator();

            while(true) {
               if (!$this$filterIsInstanceTo$iv$iv.hasNext()) {
                var22 = null;
                  break;
               }

               Object element$iv = $this$filterIsInstanceTo$iv$iv.next();
               ItemButton it = (ItemButton)element$iv;
               int handItemMessage = 0;
               if (StringsKt.equals(it.getCachedName(), itemName, true)) {
                var22 = element$iv;
                  break;
               }
            }

            ItemButton cachedItem = (ItemButton)var22;
            if (cachedItem != null) {
               String var23 = this.getPlugin().getMessagesConfig().getConfig().getString("WORTH.DEFAULT");
               if (var23 == null) {
                  var23 = "&b1 " + cachedItem.getCachedName() + " &7is now &a$" + cachedItem.getPrice();
               }

               String itemMessage = var23;
               player.sendMessage(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(itemMessage, "{item}", cachedItem.getCachedName(), false, 4, (Object)null), "{price}", PlayerUtils.INSTANCE.getNicestInteger(cachedItem.getPrice()), false, 4, (Object)null)));
            } else if (itemInHand.getType() != Material.AIR) {
               double handItemPrice = WorthCache.INSTANCE.getPrice(itemInHand.getType().name());
               int totalAmount = itemInHand.getAmount();
               double totalWorth = handItemPrice * (double)totalAmount;
               String var24 = this.getPlugin().getMessagesConfig().getConfig().getString("WORTH.HAND-ITEM");
               if (var24 == null) {
                  var24 = "&b" + totalAmount + " " + Utilities.INSTANCE.formatItemName(itemInHand.getType().name()) + " &7is now &a$" + totalWorth;
               }

               String handItemMessage = var24;
               player.sendMessage(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(handItemMessage, "{amount}", String.valueOf(totalAmount), false, 4, (Object)null), "{item}", Utilities.INSTANCE.formatItemName(itemInHand.getType().name()), false, 4, (Object)null), "{total}", PlayerUtils.INSTANCE.getNicestInteger(totalWorth), false, 4, (Object)null)));
            } else {
               CC var10001 = CC.INSTANCE;
               String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("WORTH.NO-SELLABLE");
               if (var10002 == null) {
                  var10002 = "&cThis item is not sellable.";
               }

               player.sendMessage(var10001.translate(var10002));
            }
         }

      }
   }

   // $FF: synthetic method
   public static void onWorth$default(SellCommand var0, Player var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.onWorth(var1, var2);
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
