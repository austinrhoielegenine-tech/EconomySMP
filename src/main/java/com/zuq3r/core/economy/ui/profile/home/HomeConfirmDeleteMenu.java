package com.zuq3r.core.economy.ui.profile.home;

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
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00070\t¢\u0006\u0002\b\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/home/HomeConfirmDeleteMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "home", "", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;I)V", "getTitle", "", "Lorg/jetbrains/annotations/Nullable;", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
public final class HomeConfirmDeleteMenu extends Menu {
   @NotNull
   private final Profile profile;
   private final int home;

   public HomeConfirmDeleteMenu(@NotNull Profile profile, int home) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      super();
      this.profile = profile;
      this.home = home;
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("CONFIRM-MENU.TITLE");
      Intrinsics.checkNotNull(var10000);
      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Pair[] var2 = new Pair[]{TuplesKt.to(11, new CancelButton()), TuplesKt.to(13, new MainButton(this.home)), TuplesKt.to(15, new ConfirmButton(this.profile, this.home))};
      return MapsKt.mapOf(var2);
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("CONFIRM-MENU.SIZE");
   }
}
