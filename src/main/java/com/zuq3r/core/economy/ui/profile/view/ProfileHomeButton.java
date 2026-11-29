package com.zuq3r.core.economy.ui.profile.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/view/ProfileHomeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "homeNumber", "", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(ILcom/zuq3r/core/economy/data/profile/Profile;)V", "home", "", "homeName", "material", "Lorg/bukkit/Material;", "displayName", "getDisplayName", "()Ljava/lang/String;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
public final class ProfileHomeButton extends Button {
   private final int homeNumber;
   @NotNull
   private final Profile profile;
   @NotNull
   private final String home;
   @NotNull
   private final String homeName;
   @NotNull
   private final Material material;
   @NotNull
   private final String displayName;

   public ProfileHomeButton(int homeNumber, @NotNull Profile profile) {
      super();
      Intrinsics.checkNotNullParameter(profile, "profile");
      this.homeNumber = homeNumber;
      this.profile = profile;
      this.home = this.profile.getHomes().getHomeCoords(this.homeNumber);
      this.homeName = this.profile.getHomes().getHomeName(this.homeNumber);
      this.material = ((CharSequence)this.home).length() == 0 ? Material.LIGHT_GRAY_BED : Material.LIGHT_BLUE_BED;
      this.displayName = ((CharSequence)this.home).length() == 0 ? "&7ɴᴏ ʜᴏᴍᴇ ѕᴇᴛ" : "&bʜᴏᴍᴇ " + this.homeNumber;
   }

   @NotNull
   public final String getDisplayName() {
      return this.displayName;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = (new ItemBuilder(this.material)).name(this.displayName);
      String[] var2 = new String[]{"&fClick to teleport"};
      return var10000.addLore(var2).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      if (((CharSequence)this.home).length() > 0) {
         Location location = LocationUtils.INSTANCE.getLocation(this.home);
         if (location != null) {
            int var5 = 0;
            player.teleportAsync(location);
            player.closeInventory();
         }
      }

   }
}
