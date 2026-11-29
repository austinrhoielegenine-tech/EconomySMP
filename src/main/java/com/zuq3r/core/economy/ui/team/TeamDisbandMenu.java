package com.zuq3r.core.economy.ui.team;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\nH\u0016J$\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamDisbandMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "createButton", "key", "onClick", "Lkotlin/Function1;", "", "Economy"}
)
public final class TeamDisbandMenu extends Menu {
   public TeamDisbandMenu() {
      this.setPlaceholder(this.getPlugin().getMenusConfig().getConfig().getBoolean("TEAM-MENUS.TEAM-DISBAND.PLACEHOLDER", false));
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM-DISBAND.TITLE");
      if (var10000 == null) {
         var10000 = "Default Title";
      }

      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      int cancelSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM-DISBAND.CANCEL-BUTTON.SLOT", 11);
      buttons.put(cancelSlot, this.createButton("CANCEL-BUTTON", (a0) -> TeamDisbandMenu.getButtons$lambda$0(player, a0)));
      int confirmSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM-DISBAND.CONFIRM-BUTTON.SLOT", 15);
      buttons.put(confirmSlot, this.createButton("CONFIRM-BUTTON", (a0) -> TeamDisbandMenu.getButtons$lambda$1(this, player, a0)));
      return buttons;
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM-DISBAND.SIZE", 27);
   }

   private final Button createButton(final String key, final Function1<? super Player, Unit> onClick) {
      return new Button() {
         public ItemStack getButtonItem(Player player) {
            Intrinsics.checkNotNullParameter(player, "player");
            String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM-DISBAND." + key + ".MATERIAL");
            if (var10000 == null) {
               var10000 = "BARRIER";
            }

            String materialName = var10000;
            Material var9 = Material.matchMaterial(materialName);
            if (var9 == null) {
               var9 = Material.BARRIER;
            }

            Material material = var9;
            String var10 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM-DISBAND." + key + ".TITLE");
            if (var10 == null) {
               var10 = "&cDefault Title";
            }

            String title = var10;
            FileConfiguration var11 = this.getPlugin().getMenusConfig().getConfig();
            String var10001 = key;
            List it = var11.getStringList("TEAM-MENUS.TEAM-DISBAND." + var10001 + ".LORE");
            int var8 = 0;
            Intrinsics.checkNotNull(it);
            List var12 = !((Collection)it).isEmpty() ? it : null;
            if (var12 == null) {
               var12 = CollectionsKt.listOf("&7Default lore line");
            }

            List lore = var12;
            return (new ItemBuilder(material)).name(title).addLore(lore).removeFlags().build();
         }

         public void clicked(Player player, ClickType clickType) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            onClick.invoke(player);
         }
      };
   }

   private static final Unit getButtons$lambda$0(Player $player, Player it) {
      Intrinsics.checkNotNullParameter(it, "it");
      $player.closeInventory();
      return Unit.INSTANCE;
   }

   private static final Unit getButtons$lambda$1(TeamDisbandMenu this$0, Player $player, Player it) {
      Intrinsics.checkNotNullParameter(it, "it");
      TeamManager var10000 = this$0.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = $player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team team = var10000.getTeam(var10001);
      if (team != null) {
         int var5 = 0;
         this$0.getPlugin().getManagerHandler().getTeamManager().disband(team);
         CC var6 = CC.INSTANCE;
         String var10002 = this$0.getPlugin().getMainConfig().getConfig().getString("MESSAGES.TEAM-DISBANDED");
         if (var10002 == null) {
            var10002 = "&cTeam disbanded.";
         }

         $player.sendMessage(var6.translate(var10002));
         $player.closeInventory();
      }

      return Unit.INSTANCE;
   }
}
