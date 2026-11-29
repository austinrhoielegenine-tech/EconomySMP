package com.zuq3r.core.economy.ui.profile.view;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/view/ProfileViewMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
public final class ProfileViewMenu extends Menu {
   @NotNull
   private final Profile profile;

   public ProfileViewMenu(@NotNull Profile profile) {
      super();
      Intrinsics.checkNotNullParameter(profile, "profile");
      this.profile = profile;
      this.setPlaceholder(true);
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return "&8" + this.profile.getUsername() + "'s Profile";
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Pair[] var2 = new Pair[]{TuplesKt.to(11, new ProfileStatsButton(this.profile)), TuplesKt.to(13, new ProfilePvPButton(this.profile)), TuplesKt.to(15, new ProfileWorldButton(this.profile)), TuplesKt.to(29, new ProfileHomeButton(1, this.profile)), TuplesKt.to(30, new ProfileHomeButton(2, this.profile)), TuplesKt.to(31, new ProfileHomeButton(3, this.profile)), TuplesKt.to(32, new ProfileHomeButton(4, this.profile)), TuplesKt.to(33, new ProfileHomeButton(5, this.profile)), TuplesKt.to(38, new ProfileHomeButton(6, this.profile)), TuplesKt.to(39, new ProfileHomeButton(7, this.profile)), TuplesKt.to(40, new ProfileHomeButton(8, this.profile)), TuplesKt.to(41, new ProfileHomeButton(9, this.profile)), TuplesKt.to(42, new ProfileHomeButton(10, this.profile)), TuplesKt.to(49, new ProfileTeamHomeButton(this.profile))};
      return MapsKt.mapOf(var2);
   }

   public int getSize() {
      return 54;
   }
}
