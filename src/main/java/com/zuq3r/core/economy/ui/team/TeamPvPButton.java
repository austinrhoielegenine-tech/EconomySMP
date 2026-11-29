package com.zuq3r.core.economy.ui.team;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.team.TeamPermission;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamPvPButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "<init>", "(Lcom/zuq3r/core/economy/data/team/Team;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "defaultPvPItem", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "shouldUpdate", "", "Economy"}
)
public final class TeamPvPButton extends Button {
   @NotNull
   private final Team team;

   public TeamPvPButton(@NotNull Team team) {
      Intrinsics.checkNotNullParameter(team, "team");
      super();
      this.team = team;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM.PVP-BUTTON");
      if (var10000 == null) {
         return this.defaultPvPItem();
      } else {
         ConfigurationSection config = var10000;
         String var11 = config.getString("MATERIAL");
         if (var11 == null) {
            var11 = "IRON_SWORD";
         }

         Material var12 = Material.getMaterial(var11);
         if (var12 == null) {
            var12 = Material.IRON_SWORD;
         }

         Material material = var12;
         String var13 = config.getString("TITLE");
         if (var13 == null) {
            var13 = "&#6BF18Dᴘᴠᴘ";
         }

         String title = var13;
         var13 = config.getString("ON-STATE");
         if (var13 == null) {
            var13 = "&a&lON";
         }

         String onState = var13;
         var13 = config.getString("OFF-STATE");
         if (var13 == null) {
            var13 = "&c&lOFF";
         }

         String offState = var13;
         String state = this.team.getPvp() ? onState : offState;
         var13 = config.getString("LORE");
         if (var13 == null) {
            var13 = "&fCurrently: {state}";
         }

         String loreFormat = var13;
         String lore = com.zuq3r.core.economy.utils.KtDefaults.replace$default(loreFormat, "{state}", state, false, 4, (Object)null);
         ItemBuilder var17 = (new ItemBuilder(material)).name(title);
         String[] var10 = new String[]{lore};
         return var17.lore(var10).build();
      }
   }

   private final ItemStack defaultPvPItem() {
      String state = this.team.getPvp() ? "&a&lON" : "&c&lOFF";
      ItemBuilder var10000 = (new ItemBuilder(Material.IRON_SWORD)).name("&#6BF18Dᴘᴠᴘ");
      String[] var2 = new String[]{"&fCurrently: " + state};
      return var10000.lore(var2).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team viewerTeam = var10000.getTeam(var10001);
      if (viewerTeam != null) {
         int var6 = 0;
         if (!Intrinsics.areEqual(viewerTeam, this.team)) {
            CC var11 = CC.INSTANCE;
            String var13 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.NOT-IN-TEAM");
            if (var13 == null) {
               var13 = "&cYou are not part of the team.";
            }

            player.sendMessage(var11.translate(var13));
         } else {
            if (!this.team.isLeader(player)) {
               Team var7 = this.team;
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!var7.getPermission(var10001, TeamPermission.EDIT_PVP)) {
                  CC var10 = CC.INSTANCE;
                  String var12 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.NO-PERMISSION");
                  if (var12 == null) {
                     var12 = "&cYou don't have permissions to do this.";
                  }

                  player.sendMessage(var10.translate(var12));
                  return;
               }
            }

            this.team.setPvp(!this.team.getPvp());
            SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }
      } else {
         TeamPvPButton $this$clicked_u24lambda_u241 = this;
         int var5 = 0;
         CC var8 = CC.INSTANCE;
         String var10002 = $this$clicked_u24lambda_u241.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.NOT-IN-TEAM");
         if (var10002 == null) {
            var10002 = "&cYou are not part of the team.";
         }

         player.sendMessage(var8.translate(var10002));
      }
   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }
}
