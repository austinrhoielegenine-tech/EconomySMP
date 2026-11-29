package com.zuq3r.core.economy.ui.shop;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.ui.shop.categories.EndShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.FoodShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.GearShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.NetherShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.ShardShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.extra.ExtraShopMenu;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/CancelShopButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "back", "", "<init>", "(Ljava/lang/String;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
public final class CancelShopButton extends Button {
   @NotNull
   private final String back;

   public CancelShopButton(@NotNull String back) {
      super();
      Intrinsics.checkNotNullParameter(back, "back");
      this.back = back;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("PURCHASE-SHOP-MENU.BUTTONS.CANCEL.NAME", "&cᴄᴀɴᴄᴇʟ");
      if (var10000 == null) {
         var10000 = "&cᴄᴀɴᴄᴇʟ";
      }

      String name = var10000;
      List lore = PurchaseShopMenuKt.access$getLore((ConfigurationSection)this.getPlugin().getMenusConfig().getConfig(), "PURCHASE-SHOP-MENU.BUTTONS.CANCEL.LORE", "&fᴄʟɪᴄᴋ ᴛᴏ ᴄᴀɴᴄᴇʟ");
      var10000 = this.getPlugin().getMenusConfig().getConfig().getString("PURCHASE-SHOP-MENU.BUTTONS.CANCEL.MATERIAL");
      if (var10000 == null) {
         var10000 = "RED_STAINED_GLASS_PANE";
      }

      Material material = Material.valueOf(var10000);
      return (new ItemBuilder(material)).name(name).addLore(lore).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(this.back, "{extra-", false, 2, (Object)null) && com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(this.back, "-menu}", false, 2, (Object)null)) {
         Integer var10000 = StringsKt.toIntOrNull(StringsKt.removeSuffix(StringsKt.removePrefix(this.back, (CharSequence)"{extra-"), (CharSequence)"-menu}"));
         int menuNumber = var10000 != null ? var10000 : 1;
         (new ExtraShopMenu(menuNumber)).openMenu(player);
      } else if (Intrinsics.areEqual(this.back, "{end-menu}")) {
         (new EndShopMenu()).openMenu(player);
      } else if (Intrinsics.areEqual(this.back, "{nether-menu}")) {
         (new NetherShopMenu()).openMenu(player);
      } else if (Intrinsics.areEqual(this.back, "{gear-menu}")) {
         (new GearShopMenu()).openMenu(player);
      } else if (Intrinsics.areEqual(this.back, "{food-menu}")) {
         (new FoodShopMenu()).openMenu(player);
      } else if (Intrinsics.areEqual(this.back, "{shard-menu}")) {
         (new ShardShopMenu()).openMenu(player);
      }

      SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "menus.button-click", Sound.UI_BUTTON_CLICK, 0.0F, 0.0F, 24, (Object)null);
   }
}
