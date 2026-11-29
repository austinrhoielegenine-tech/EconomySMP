package com.zuq3r.core.economy.ui.team;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.team.TeamPermission;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamHomeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "<init>", "(Lcom/zuq3r/core/economy/data/team/Team;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "defaultHomeItem", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamHomeButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
public final class TeamHomeButton extends Button {
   @NotNull
   private final Team team;

   public TeamHomeButton(@NotNull Team team) {
      Intrinsics.checkNotNullParameter(team, "team");
      super();
      this.team = team;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM.HOME-BUTTON");
      if (var10000 == null) {
         return this.defaultHomeItem();
      } else {
         ConfigurationSection config = var10000;
         String var8 = config.getString("MATERIAL");
         if (var8 == null) {
            var8 = "WHITE_BANNER";
         }

         Material var9 = Material.getMaterial(var8);
         if (var9 == null) {
            var9 = Material.WHITE_BANNER;
         }

         Material material = var9;
         String var10 = config.getString("TITLE");
         if (var10 == null) {
            var10 = "&#6BF18Dᴛᴇᴀᴍ ʜᴏᴍᴇ";
         }

         String title = var10;
         CharSequence var6 = (CharSequence)this.team.getHome();
         if (var6 == null || var6.length() == 0) {
            var10 = config.getString("NO-HOME-LORE");
            if (var10 == null) {
               var10 = "&fSet the team home with /home";
            }
         } else {
            var10 = config.getString("HOME-LORE");
            if (var10 == null) {
               var10 = "&fClick to teleport to your team's home";
            }
         }

         String lore = var10;
         ItemBuilder var12 = (new ItemBuilder(material)).name(title);
         String[] var7 = new String[]{lore};
         return var12.lore(var7).build();
      }
   }

   private final ItemStack defaultHomeItem() {
      CharSequence var2 = (CharSequence)this.team.getHome();
      String lore = var2 == null || var2.length() == 0 ? "&fSet the team home with /home" : "&fClick to teleport to your team's home";
      ItemBuilder var10000 = (new ItemBuilder(Material.WHITE_BANNER)).name("&#6BF18Dᴛᴇᴀᴍ ʜᴏᴍᴇ");
      String[] var3 = new String[]{lore};
      return var10000.lore(var3).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team viewerTeam = var10000.getTeam(var10001);
      if (viewerTeam != null) {
         int var8 = 0;
         if (!Intrinsics.areEqual(viewerTeam, this.team)) {
            CC var17 = CC.INSTANCE;
            String var19 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.NOT-IN-TEAM");
            if (var19 == null) {
               var19 = "&cYou are not part of the team.";
            }

            player.sendMessage(var17.translate(var19));
         } else {
            if (!this.team.isLeader(player)) {
               Team var11 = this.team;
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!var11.getPermission(var10001, TeamPermission.EDIT_VISIT_HOME)) {
                  CC var16 = CC.INSTANCE;
                  String var18 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.NO-PERMISSION");
                  if (var18 == null) {
                     var18 = "&cYou don't have permissions to do this.";
                  }

                  player.sendMessage(var16.translate(var18));
                  return;
               }
            }

            String var12 = this.team.getHome();
            Location var13;
            if (var12 != null) {
               String it = var12;
               int var7 = 0;
               var13 = LocationUtils.INSTANCE.getLocation(it);
            } else {
               var13 = null;
            }

            Location location = var13;
            if (location != null) {
               var8 = 0;
               TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)location, "TEAM-HOME", 0L, (Function0)null, 24, (Object)null);
               player.closeInventory();
            }

         }
      } else {
         TeamHomeButton $this$clicked_u24lambda_u241 = this;
         int var6 = 0;
         CC var14 = CC.INSTANCE;
         String var10002 = $this$clicked_u24lambda_u241.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.MESSAGES.NOT-IN-TEAM");
         if (var10002 == null) {
            var10002 = "&cYou are not part of the team.";
         }

         player.sendMessage(var14.translate(var10002));
      }
   }
}
