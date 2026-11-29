package com.zuq3r.core.economy.ui.bounty;

import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/ConfirmBountyMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "uuid", "Ljava/util/UUID;", "username", "", "price", "", "<init>", "(Ljava/util/UUID;Ljava/lang/String;D)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getTitle", "player", "Lorg/bukkit/entity/Player;", "getSize", "", "getButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "Economy"}
)
public final class ConfirmBountyMenu extends Menu {
   @NotNull
   private final UUID uuid;
   @NotNull
   private final String username;
   private final double price;
   @NotNull
   private final ConfigurationSection config;

   public ConfirmBountyMenu(@NotNull UUID uuid, @NotNull String username, double price) {
      super();
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(username, "username");
      this.uuid = uuid;
      this.username = username;
      this.price = price;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTY-CONFIRM-MENU");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      CC var10000;
      String var10001;
      label12: {
         Intrinsics.checkNotNullParameter(player, "player");
         var10000 = CC.INSTANCE;
         String var2 = this.config.getString("TITLE", "&8ᴄᴏɴꜰɪʀᴍ ʙᴏᴜɴᴛʏ");
         if (var2 != null) {
            String var3 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var2, "{player}", this.username, false, 4, (Object)null);
            if (var3 != null) {
               var10001 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var3, "{amount}", PlayerUtils.INSTANCE.getNicestInteger(this.price), false, 4, (Object)null);
               break label12;
            }
         }

         var10001 = null;
      }

      Intrinsics.checkNotNull(var10001);
      return var10000.translate(var10001);
   }

   public int getSize() {
      return this.config.getInt("SIZE", 27);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Pair[] var2 = new Pair[]{TuplesKt.to(11, new CancelBountyButton()), TuplesKt.to(13, new PlayerBountyButton(this.uuid, this.username, this.price)), TuplesKt.to(15, new ConfirmBountyButton(this.username, this.price))};
      return MapsKt.mapOf(var2);
   }
}
