package com.zuq3r.core.economy.ui.billford;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"},
   d2 = {"Lcom/zuq3r/core/economy/ui/billford/BillfordTradeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class BillfordTradeButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List defaultLore = CollectionsKt.listOf("");

      List lore;
      try {
         List var10000 = this.getPlugin().getMenusConfig().getConfig().getStringList("BILLFORD-MENU.TRADE-BUTTON.LORE");
         if (var10000 == null) {
            var10000 = defaultLore;
         }

         lore = var10000;
      } catch (Exception var8) {
         lore = defaultLore;
      }

      String e;
      try {
         String var9 = this.getPlugin().getMenusConfig().getConfig().getString("BILLFORD-MENU.TRADE-BUTTON.NAME");
         if (var9 == null) {
            var9 = "&aTrade with Billford";
         }

         e = var9;
      } catch (Exception var7) {
         e = "&aTrade with Billford";
      }

      return (new ItemBuilder(Material.EMERALD)).name(e).lore(lore).build();
   }
}
