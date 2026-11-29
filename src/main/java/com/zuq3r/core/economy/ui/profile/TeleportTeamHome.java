package com.zuq3r.core.economy.ui.profile;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.team.TeamPermission;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/TeleportTeamHome;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "<init>", "(Lcom/zuq3r/core/economy/data/team/Team;)V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "shouldUpdate", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nProfileHomeMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileHomeMenu.kt\ncom/zuq3r/core/economy/ui/profile/TeleportTeamHome\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,577:1\n1761#2,3:578\n*S KotlinDebug\n*F\n+ 1 ProfileHomeMenu.kt\ncom/zuq3r/core/economy/ui/profile/TeleportTeamHome\n*L\n403#1:578,3\n*E\n"})
public final class TeleportTeamHome extends Button {
   @Nullable
   private final Team team;
   @NotNull
   private final FileConfiguration config;

   public TeleportTeamHome(@Nullable Team team) {
      this.team = team;
      this.config = this.getPlugin().getMenusConfig().getConfig();
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Triple var10000;
      if (this.team == null) {
         String var10002 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.MATERIALS.NO_TEAM");
         if (var10002 == null) {
            var10002 = "RED_BANNER";
         }

         Material var9 = Material.valueOf(var10002);
         String var10003 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.DISPLAY_NAME.NO_TEAM");
         if (var10003 == null) {
            var10003 = "&cᴛᴇᴀᴍ ʜᴏᴍᴇ";
         }

         String var10004 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.LORE.NO_TEAM");
         if (var10004 == null) {
            var10004 = "&fYou don't have a team.";
         }

         var10000 = new Triple(var9, var10003, var10004);
      } else {
         CharSequence var3 = (CharSequence)this.team.getHome();
         if (var3 == null || var3.length() == 0) {
            String var10 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.MATERIALS.NO_HOME");
            if (var10 == null) {
               var10 = "WHITE_BANNER";
            }

            Material var11 = Material.valueOf(var10);
            String var14 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.DISPLAY_NAME.NO_HOME");
            if (var14 == null) {
               var14 = "&cᴛᴇᴀᴍ ʜᴏᴍᴇ";
            }

            String var16 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.LORE.NO_HOME");
            if (var16 == null) {
               var16 = "&fClick to create a team home.";
            }

            var10000 = new Triple(var11, var14, var16);
         } else {
            String var12 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.MATERIALS.HAS_HOME");
            if (var12 == null) {
               var12 = "WHITE_BANNER";
            }

            Material var13 = Material.valueOf(var12);
            String var15 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.DISPLAY_NAME.HAS_HOME");
            if (var15 == null) {
               var15 = "&bᴛᴇᴀᴍ ʜᴏᴍᴇ";
            }

            String var17 = this.config.getString("HOME-MENU.TEAM_HOME.TELEPORT.LORE.HAS_HOME");
            if (var17 == null) {
               var17 = "&fClick to teleport to your team's home.";
            }

            var10000 = new Triple(var13, var15, var17);
         }
      }

      Triple var2 = var10000;
      Material material = (Material)var2.component1();
      String name = (String)var2.component2();
      String lore = (String)var2.component3();
      ItemBuilder var8 = (new ItemBuilder(material)).name(CC.INSTANCE.translate(name));
      String[] var6 = new String[]{CC.INSTANCE.translate(lore)};
      return var8.lore(var6).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      if (this.team == null) {
         CC var10001 = CC.INSTANCE;
         String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("MESSAGES.TEAM.NO-TEAM");
         if (var10002 == null) {
            var10002 = "&cYou don't have a team. Type /team create (name) to create a team.";
         }

         player.sendMessage(var10001.translate(var10002));
      } else {
         CharSequence var3 = (CharSequence)this.team.getHome();
         if (var3 == null || var3.length() == 0) {
            if (!this.team.isLeader(player)) {
               Team var10000 = this.team;
               UUID var20 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var20, "getUniqueId(...)");
               if (!var10000.getPermission(var20, TeamPermission.EDIT_HOME)) {
                  CC var23 = CC.INSTANCE;
                  String var28 = this.getPlugin().getMessagesConfig().getConfig().getString("MESSAGES.TEAM.NO-PERMISSION");
                  if (var28 == null) {
                     var28 = "&cYou don't have permissions to do this.";
                  }

                  player.sendMessage(var23.translate(var28));
                  return;
               }
            }

            Iterable $this$any$iv = (Iterable)this.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
            int $i$f$any = 0;
            boolean var17;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               var17 = false;
            } else {
               Iterator var6 = $this$any$iv.iterator();

               while(true) {
                  if (!var6.hasNext()) {
                     var17 = false;
                     break;
                  }

                  Object element$iv = var6.next();
                  Cuboid cuboid = (Cuboid)element$iv;
                  int var9 = 0;
                  String var14 = cuboid.getName().toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var14, "toLowerCase(...)");
                  String name = var14;
                  boolean var16;
                  if (!com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"afk", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"spawn", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"rtp", false, 2, (Object)null)) {
                     var16 = false;
                  } else {
                     CuboidUtils var15 = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                     Location var21 = player.getLocation();
                     Intrinsics.checkNotNullExpressionValue(var21, "getLocation(...)");
                     var16 = var15.contains(var21);
                  }

                  if (var16) {
                     var17 = true;
                     break;
                  }
               }
            }

            boolean inRestricted = var17;
            if (inRestricted) {
               player.sendMessage(CC.INSTANCE.translate("&cYou cannot set a team home here."));
               player.closeInventory();
               return;
            }

            this.getPlugin().getManagerHandler().getTeamManager().saveHome(this.team, player.getLocation());
            CC var22 = CC.INSTANCE;
            String var27 = this.getPlugin().getMessagesConfig().getConfig().getString("MESSAGES.TEAM.TEAM-HOME-SET");
            if (var27 == null) {
               var27 = "&7Team home set";
            }

            player.sendMessage(var22.translate(var27));
         } else {
            if (!this.team.isLeader(player)) {
               Team var18 = this.team;
               UUID var24 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var24, "getUniqueId(...)");
               if (!var18.getPermission(var24, TeamPermission.EDIT_VISIT_HOME)) {
                  CC var26 = CC.INSTANCE;
                  String var29 = this.getPlugin().getMessagesConfig().getConfig().getString("MESSAGES.TEAM.NO-PERMISSION");
                  if (var29 == null) {
                     var29 = "&cYou don't have permissions to do this.";
                  }

                  player.sendMessage(var26.translate(var29));
                  return;
               }
            }

            LocationUtils var19 = LocationUtils.INSTANCE;
            String var25 = this.team.getHome();
            Intrinsics.checkNotNull(var25);
            Location location = var19.getLocation(var25);
            if (location != null) {
               int var13 = 0;
               player.closeInventory();
               TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)location, "HOME", 0L, (Function0)null, 24, (Object)null);
            }
         }
      }

   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }
}
