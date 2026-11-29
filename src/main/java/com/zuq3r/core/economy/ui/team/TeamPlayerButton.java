package com.zuq3r.core.economy.ui.team;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamPlayerButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "member", "Lorg/bukkit/OfflinePlayer;", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "<init>", "(Lorg/bukkit/OfflinePlayer;Lcom/zuq3r/core/economy/data/team/Team;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "defaultPlayerItem", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
public final class TeamPlayerButton extends Button {
   @NotNull
   private final OfflinePlayer member;
   @NotNull
   private final Team team;

   public TeamPlayerButton(@NotNull OfflinePlayer member, @NotNull Team team) {
      super();
      Intrinsics.checkNotNullParameter(member, "member");
      Intrinsics.checkNotNullParameter(team, "team");
      this.member = member;
      this.team = team;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM.PLAYER-BUTTON");
      if (var10000 == null) {
         return this.defaultPlayerItem();
      } else {
         ConfigurationSection config = var10000;
         String var8 = config.getString("ONLINE-SYMBOL");
         if (var8 == null) {
            var8 = "&a■";
         }

         String onlineSymbol = var8;
         var8 = config.getString("OFFLINE-SYMBOL");
         if (var8 == null) {
            var8 = "&4■";
         }

         String offlineSymbol = var8;
         var8 = config.getString("LORE");
         if (var8 == null) {
            var8 = "&fClick to edit";
         }

         String lore = var8;
         String name = this.member.isOnline() ? onlineSymbol + this.member.getName() : offlineSymbol + this.member.getName();
         ItemBuilder var11 = (new ItemBuilder(Material.PLAYER_HEAD)).name(name).data(3);
         String var10001 = this.member.getName();
         if (var10001 == null) {
            var10001 = "Unknown";
         }

         var11 = var11.owner(var10001);
         String[] var7 = new String[]{lore};
         return var11.lore(var7).build();
      }
   }

   private final ItemStack defaultPlayerItem() {
      String name = this.member.isOnline() ? "&a■" + this.member.getName() : "&4■" + this.member.getName();
      ItemBuilder var10000 = (new ItemBuilder(Material.PLAYER_HEAD)).name(name).data(3);
      String var10001 = this.member.getName();
      if (var10001 == null) {
         var10001 = "Unknown";
      }

      var10000 = var10000.owner(var10001);
      String[] var2 = new String[]{"&fClick to edit"};
      return var10000.lore(var2).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team team = var10000.getTeam(var10001);
      if (team == null) {
         CC var6 = CC.INSTANCE;
         String var8 = this.getPlugin().getMainConfig().getConfig().getString("MESSAGES.NO-TEAM");
         if (var8 == null) {
            var8 = "&cYou don't have a team.";
         }

         player.sendMessage(var6.translate(var8));
      } else if (!Intrinsics.areEqual(this.team, team)) {
         player.sendMessage(CC.INSTANCE.translate("&cYou're not part from this team."));
      } else if (!Intrinsics.areEqual(team.getLeader(), player.getUniqueId())) {
         CC var5 = CC.INSTANCE;
         String var7 = this.getPlugin().getMainConfig().getConfig().getString("MESSAGES.NOT-LEADER");
         if (var7 == null) {
            var7 = "&cYou must be the team leader to do this.";
         }

         player.sendMessage(var5.translate(var7));
      } else if (Intrinsics.areEqual(team.getLeader(), this.member.getUniqueId())) {
         CC var4 = CC.INSTANCE;
         String var10002 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.CANT-EDIT-SELF");
         if (var10002 == null) {
            var10002 = "&cYou can't do this yourself!";
         }

         player.sendMessage(var4.translate(var10002));
      } else {
         (new TeamEditMemberMenu(this.member)).openMenu(player);
         SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      }
   }
}
