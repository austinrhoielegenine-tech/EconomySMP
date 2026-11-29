package com.zuq3r.core.economy.ui.team;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.pagination.PaginatedMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamMenu;", "Lcom/zuq3r/core/economy/utils/menu/pagination/PaginatedMenu;", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "<init>", "(Lcom/zuq3r/core/economy/data/team/Team;)V", "getPrePaginatedTitle", "", "player", "Lorg/bukkit/entity/Player;", "getAllPagesButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getGlobalButtons", "getMaxItemsPerPage", "getSize", "Companion", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,408:1\n1056#2:409\n1068#2:410\n1869#2,2:411\n*S KotlinDebug\n*F\n+ 1 TeamMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamMenu\n*L\n41#1:409\n42#1:410\n45#1:411,2\n*E\n"})
public final class TeamMenu extends PaginatedMenu {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final Team team;
   @NotNull
   private static TeamSortType currentSortType;

   public TeamMenu(@NotNull Team team) {
      super();
      Intrinsics.checkNotNullParameter(team, "team");
      this.team = team;
   }

   @NotNull
   public String getPrePaginatedTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("TEAM-MENUS.TEAM.TITLE");
      if (var10000 == null) {
         var10000 = "&8ᴛᴇᴀᴍ";
      }

      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getAllPagesButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      int i = 0;
      List var10000;
      switch (TeamMenu.WhenMappings.$EnumSwitchMapping$0[currentSortType.ordinal()]) {
         case 1:
            var10000 = this.team.getMemberPlayers();
            break;
         case 2:
            var10000 = this.team.getMemberPlayers();
            break;
         case 3:
            Iterable $this$sortedBy$iv = (Iterable)this.team.getMemberPlayers();
            int $i$f$sortedBy = 0;
            var10000 = CollectionsKt.sortedWith($this$sortedBy$iv, new TeamMenu$getAllPagesButtons$$inlined$sortedBy$1());
            break;
         case 4:
            Iterable $this$sortedByDescending$iv = (Iterable)this.team.getMemberPlayers();
            int $i$f$sortedByDescending = 0;
            var10000 = CollectionsKt.sortedWith($this$sortedByDescending$iv, new TeamMenu$getAllPagesButtons$$inlined$sortedByDescending$1());
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      List sortedMembers = var10000;
      Iterable $this$forEach$iv = (Iterable)sortedMembers;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         OfflinePlayer member = (OfflinePlayer)element$iv;
         int var10 = 0;
         int var12 = i++;
         Integer var18 = var12;
         TeamPlayerButton var13 = new TeamPlayerButton(member, this.team);
         buttons.put(var18, var13);
      }

      return buttons;
   }

   @NotNull
   public Map<Integer, Button> getGlobalButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      int searchSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.SEARCH-BUTTON.SLOT", 45);
      int sortSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.SORT-BUTTON.SLOT", 46);
      int refreshSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.REFRESH-BUTTON.SLOT", 49);
      int homeSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.HOME-BUTTON.SLOT", 52);
      int pvpSlot = this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.PVP-BUTTON.SLOT", 53);
      buttons.put(searchSlot, new TeamSearchButton());
      buttons.put(sortSlot, new TeamSortButton());
      buttons.put(refreshSlot, new TeamRefreshButton(this.team));
      buttons.put(homeSlot, new TeamHomeButton(this.team));
      buttons.put(pvpSlot, new TeamPvPButton(this.team));
      return buttons;
   }

   public int getMaxItemsPerPage(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.MAX-ITEMS-PER-PAGE", 45);
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("TEAM-MENUS.TEAM.SIZE", 54);
   }

   static {
      currentSortType = TeamSortType.JOIN_DATE;
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"},
      d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamMenu$Companion;", "", "<init>", "()V", "currentSortType", "Lcom/zuq3r/core/economy/ui/team/TeamSortType;", "getCurrentSortType", "()Lcom/zuq3r/core/economy/ui/team/TeamSortType;", "setCurrentSortType", "(Lcom/zuq3r/core/economy/ui/team/TeamSortType;)V", "Economy"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final TeamSortType getCurrentSortType() {
         return TeamMenu.currentSortType;
      }

      public final void setCurrentSortType(@NotNull TeamSortType setValue) {
         Intrinsics.checkNotNullParameter(setValue, "setValue");
         TeamMenu.currentSortType = setValue;
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[TeamSortType.values().length];

         try {
            var0[TeamSortType.JOIN_DATE.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[TeamSortType.MONEY.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[TeamSortType.ALPHABETICALLY.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[TeamSortType.ONLINE_MEMBERS.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
