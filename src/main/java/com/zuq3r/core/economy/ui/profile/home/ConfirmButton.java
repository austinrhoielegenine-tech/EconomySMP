package com.zuq3r.core.economy.ui.profile.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.ui.profile.ProfileHomeMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/home/ConfirmButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "home", "", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;I)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
public final class ConfirmButton extends Button {
   @NotNull
   private final Profile profile;
   private final int home;

   public ConfirmButton(@NotNull Profile profile, int home) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      super();
      this.profile = profile;
      this.home = home;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = new ItemBuilder;
      String var10002 = this.getPlugin().getMenusConfig().getConfig().getString("CONFIRM-MENU.CONFIRM-BUTTON.MATERIAL");
      if (var10002 == null) {
         var10002 = "LIME_STAINED_GLASS_PANE";
      }

      var10000.<init>(Material.valueOf(var10002));
      String var10001 = this.getPlugin().getMenusConfig().getConfig().getString("CONFIRM-MENU.CONFIRM-BUTTON.DISPLAY-NAME");
      if (var10001 == null) {
         var10001 = "&aᴄᴏɴꜰɪʀᴍ";
      }

      var10000 = var10000.name(var10001);
      List var3 = this.getPlugin().getMenusConfig().getConfig().getStringList("CONFIRM-MENU.CONFIRM-BUTTON.LORE");
      Intrinsics.checkNotNullExpressionValue(var3, "getStringList(...)");
      return var10000.lore(var3).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      int var3 = this.home;
      if (1 <= var3 ? var3 < 11 : false) {
         this.getPlugin().getManagerHandler().getProfileManager().saveHome(this.profile, (Location)null, this.home);
         String var7 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.DELETED");
         boolean var6 = false;
         CC var10001 = CC.INSTANCE;
         Intrinsics.checkNotNull(var7);
         player.sendMessage(var10001.translate(var7));
         player.sendActionBar(CC.INSTANCE.translate(var7));
         (new ProfileHomeMenu(this.profile)).openMenu(player);
      }
   }
}
