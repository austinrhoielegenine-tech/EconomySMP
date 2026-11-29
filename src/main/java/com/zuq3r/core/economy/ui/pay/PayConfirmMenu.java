package com.zuq3r.core.economy.ui.pay;

import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/pay/PayConfirmMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "targetName", "", "targetUuid", "Ljava/util/UUID;", "amount", "", "<init>", "(Ljava/lang/String;Ljava/util/UUID;D)V", "getTitle", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
public final class PayConfirmMenu extends Menu {
   @NotNull
   private final String targetName;
   @NotNull
   private final UUID targetUuid;
   private final double amount;

   public PayConfirmMenu(@NotNull String targetName, @NotNull UUID targetUuid, double amount) {
      Intrinsics.checkNotNullParameter(targetName, "targetName");
      Intrinsics.checkNotNullParameter(targetUuid, "targetUuid");
      super();
      this.targetName = targetName;
      this.targetUuid = targetUuid;
      this.amount = amount;
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.TITLE");
      if (var10000 == null) {
         var10000 = "";
      }

      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Pair[] var2 = new Pair[]{TuplesKt.to(11, new PayCancelButton()), TuplesKt.to(13, new PayPlayerButton(this.targetName)), TuplesKt.to(15, new PayConfirmButton(this.targetName, this.targetUuid, this.amount))};
      return MapsKt.mapOf(var2);
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("PAY-CONFIRM-MENU.SIZE", 27);
   }
}
