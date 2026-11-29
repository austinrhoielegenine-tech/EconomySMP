package com.zuq3r.core.economy.ui.team.sub;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/sub/ConfirmKickMemberMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "member", "Lorg/bukkit/OfflinePlayer;", "<init>", "(Lorg/bukkit/OfflinePlayer;)V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
public final class ConfirmKickMemberMenu extends Menu {
   @NotNull
   private final OfflinePlayer member;

   public ConfirmKickMemberMenu(@NotNull OfflinePlayer member) {
      super();
      Intrinsics.checkNotNullParameter(member, "member");
      this.member = member;
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      CC var10000 = CC.INSTANCE;
      String var10001 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM-KICK-MEMBER.TITLE");
      Intrinsics.checkNotNull(var10001);
      String var10003 = this.member.getName();
      if (var10003 == null) {
         var10003 = "Unknown";
      }

      return var10000.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10001, "{player}", var10003, false, 4, (Object)null));
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Pair[] var2 = new Pair[]{TuplesKt.to(this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM-KICK-MEMBER.CANCEL-BUTTON.SLOT"), new CancelButton(this.member)), TuplesKt.to(this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM-KICK-MEMBER.CONFIRM-BUTTON.SLOT"), new ConfirmButton(this.member))};
      return MapsKt.mapOf(var2);
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM-KICK-MEMBER.SIZE");
   }
}
