package com.zuq3r.core.economy.ui.profile;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/ProfileHomeMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Companion", "Economy"}
)
public final class ProfileHomeMenu extends Menu {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final Profile profile;

   public ProfileHomeMenu(@NotNull Profile profile) {
      super();
      Intrinsics.checkNotNullParameter(profile, "profile");
      this.profile = profile;
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.TITLE");
      Intrinsics.checkNotNull(var10000);
      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team team = var10000.getTeam(var10001);
      int teamTeleportSlot = this.getPlugin().getMenusConfig().getConfig().getInt("HOME-MENU.TEAM_HOME.TELEPORT.SLOT", 10);
      buttons.put(teamTeleportSlot, new TeleportTeamHome(team));
      int teamSaveSlot = this.getPlugin().getMenusConfig().getConfig().getInt("HOME-MENU.TEAM_HOME.SAVE.SLOT", 19);
      buttons.put(teamSaveSlot, new SaveTeamHome(team));

      for(int i = 1; i < 11; ++i) {
         String teleportPath = "HOME-MENU.TELEPORT.HOME-" + i;
         String createPath = "HOME-MENU.CREATE.HOME-" + i;
         if (this.getPlugin().getMenusConfig().getConfig().contains(teleportPath)) {
            int slot = this.getPlugin().getMenusConfig().getConfig().getInt(teleportPath + ".SLOT", 11 + i);
            buttons.put(slot, new TeleportHomeButton(i, this.profile));
         }

         if (this.getPlugin().getMenusConfig().getConfig().contains(createPath)) {
            int slot = this.getPlugin().getMenusConfig().getConfig().getInt(createPath + ".SLOT", 20 + i);
            buttons.put(slot, new CreateHomeButton(i, this.profile));
         }
      }

      return buttons;
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("HOME-MENU.SIZE");
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"},
      d2 = {"Lcom/zuq3r/core/economy/ui/profile/ProfileHomeMenu$Companion;", "", "<init>", "()V", "calculateMaxHomeSlots", "", "player", "Lorg/bukkit/entity/Player;", "Economy"}
   )
   public static final class Companion {
      private Companion() {
      }

      public final int calculateMaxHomeSlots(@NotNull Player player) {
         Intrinsics.checkNotNullParameter(player, "player");
         EconomyPlugin instance = EconomyPlugin.Companion.getINSTANCE();
         int defaultMax = instance.getMainConfig().getConfig().getInt("SETTINGS.HOME-DEFAULT", 2);

         for(int i = 10; 0 < i; --i) {
            if (player.hasPermission("economy.home.slot." + i)) {
               return i;
            }
         }

         return player.hasPermission("economy.home.slot.default") ? defaultMax : defaultMax;
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
