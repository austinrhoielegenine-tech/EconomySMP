package com.zuq3r.core.economy.ui.profile.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/view/ProfileStatsButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class ProfileStatsButton extends Button {
   @NotNull
   private final Profile profile;

   public ProfileStatsButton(@NotNull Profile profile) {
      super();
      Intrinsics.checkNotNullParameter(profile, "profile");
      this.profile = profile;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = (new ItemBuilder(Material.PLAYER_HEAD)).name("&b&l" + this.profile.getUsername() + "'s Profile");
      String[] var2 = new String[6];
      PlayerUtils var10003 = PlayerUtils.INSTANCE;
      var2[0] = " &fMoney: &a$" + var10003.getNicestInteger(this.profile.getMoney());
      var10003 = PlayerUtils.INSTANCE;
      var2[1] = " &fShards: &5" + var10003.getNicestInteger((double)this.profile.getShards());
      var10003 = PlayerUtils.INSTANCE;
      var2[2] = " &fPlaytime: &b" + var10003.getPlaytime(this.profile.getPlaytime());
      var2[3] = "";
      var10003 = PlayerUtils.INSTANCE;
      var2[4] = " &fMoney Spent: &a" + var10003.getNicestInteger(this.profile.getMoneySpent());
      var10003 = PlayerUtils.INSTANCE;
      var2[5] = " &fMoney Made: &a" + var10003.getNicestInteger(this.profile.getMoneyMade());
      return var10000.addLore(var2).build();
   }
}
