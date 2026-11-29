package com.zuq3r.core.economy.ui.tpa;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/ui/tpa/TpaConfirmMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "target", "Lorg/bukkit/entity/Player;", "isTpaHere", "", "type", "", "<init>", "(Lorg/bukkit/entity/Player;ZLjava/lang/String;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getTitle", "player", "getSize", "", "getButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "Economy"}
)
public final class TpaConfirmMenu extends Menu {
   @NotNull
   private final Player target;
   private final boolean isTpaHere;
   @NotNull
   private final String type;
   @NotNull
   private final ConfigurationSection config;

   public TpaConfirmMenu(@NotNull Player target, boolean isTpaHere, @NotNull String type) {
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(type, "type");
      super();
      this.target = target;
      this.isTpaHere = isTpaHere;
      this.type = type;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TPA-CONFIRM-MENU");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   // $FF: synthetic method
   public TpaConfirmMenu(Player var1, boolean var2, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2, var3);
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("TITLE");
      if (var10000 == null) {
         var10000 = "&8ᴄᴏɴꜰɪʀᴍ ᴛᴘᴀ {here}";
      }

      String rawTitle = var10000;
      String hereSuffix = this.isTpaHere ? "ʜᴇʀᴇ" : "";
      return com.zuq3r.core.economy.utils.KtDefaults.replace$default(rawTitle, "{here}", hereSuffix, false, 4, (Object)null);
   }

   public int getSize() {
      return this.config.getInt("SIZE", 27);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Pair[] var2 = new Pair[]{TuplesKt.to(10, new CancelButton()), TuplesKt.to(12, new LocationButton(this.target)), TuplesKt.to(13, new PlayerButton(this.target)), TuplesKt.to(14, new RegionButton(this.target)), TuplesKt.to(16, new ConfirmButton(this.target, this.isTpaHere, this.type))};
      return MapsKt.mapOf(var2);
   }
}
