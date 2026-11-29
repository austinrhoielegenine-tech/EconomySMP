package com.zuq3r.core.economy.ui.profile.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/view/ProfileTeamHomeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "material", "Lorg/bukkit/Material;", "displayName", "", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
public final class ProfileTeamHomeButton extends Button {
   @Nullable
   private final Team team;
   @NotNull
   private final Material material;
   @NotNull
   private final String displayName;

   public ProfileTeamHomeButton(@NotNull Profile profile) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      super();
      this.team = this.getPlugin().getManagerHandler().getTeamManager().getTeam(profile.getUuid());
      this.material = this.team == null ? Material.LIGHT_GRAY_BANNER : Material.LIGHT_BLUE_BANNER;
      this.displayName = this.team == null ? "&cᴛᴇᴀᴍ ʜᴏᴍᴇ" : "&bᴛᴇᴀᴍ ʜᴏᴍᴇ";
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
      Team var10000 = this.team;
      if (var10000 != null) {
         Team it = var10000;
         int var4 = 0;
         CharSequence loc = (CharSequence)it.getHome();
         if (loc != null && loc.length() != 0) {
            LocationUtils var9 = LocationUtils.INSTANCE;
            String var10001 = it.getHome();
            Intrinsics.checkNotNull(var10001);
            Location location = var9.getLocation(var10001);
            if (location != null) {
               int var7 = 0;
               player.teleportAsync(location);
               player.closeInventory();
            }
         }
      }

   }
}
