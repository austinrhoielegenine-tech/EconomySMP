package com.zuq3r.core.economy.ui.profile.home;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.ui.profile.ProfileHomeMenu;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/home/CancelButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
public final class CancelButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = new ItemBuilder;
      String var10002 = this.getPlugin().getMenusConfig().getConfig().getString("CONFIRM-MENU.CANCEL-BUTTON.MATERIAL");
      if (var10002 == null) {
         var10002 = "RED_STAINED_GLASS_PANE";
      }

      var10000.<init>(Material.valueOf(var10002));
      String var10001 = this.getPlugin().getMenusConfig().getConfig().getString("CONFIRM-MENU.CANCEL-BUTTON.DISPLAY-NAME");
      if (var10001 == null) {
         var10001 = "&cᴄᴀɴᴄᴇʟ";
      }

      var10000 = var10000.name(var10001);
      List var3 = this.getPlugin().getMenusConfig().getConfig().getStringList("CONFIRM-MENU.CANCEL-BUTTON.LORE");
      Intrinsics.checkNotNullExpressionValue(var3, "getStringList(...)");
      return var10000.lore(var3).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var4 = var10000.getProfile(var10001);
      if (var4 != null) {
         Profile profile = var4;
         (new ProfileHomeMenu(profile)).openMenu(player);
      }
   }
}
