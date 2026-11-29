package com.zuq3r.core.economy.ui.shop.buttons;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.ui.shop.ShopMenu;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/buttons/BackButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
public final class BackButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getShopConfig().getConfig().getString("BACK-BUTTON.DISPLAY-NAME", "&cʙᴀᴄᴋ");
      if (var10000 == null) {
         var10000 = "&cʙᴀᴄᴋ";
      }

      String name = var10000;
      List var5 = this.getPlugin().getShopConfig().getConfig().getStringList("BACK-BUTTON.LORE");
      Intrinsics.checkNotNullExpressionValue(var5, "getStringList(...)");
      List lore = var5;
      String var6 = this.getPlugin().getShopConfig().getConfig().getString("BACK-BUTTON.MATERIAL");
      if (var6 == null) {
         var6 = "RED_STAINED_GLASS_PANE";
      }

      Material material = Material.valueOf(var6);
      return (new ItemBuilder(material)).name(name).addLore(lore).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      (new ShopMenu()).openMenu(player);
      SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
   }
}
