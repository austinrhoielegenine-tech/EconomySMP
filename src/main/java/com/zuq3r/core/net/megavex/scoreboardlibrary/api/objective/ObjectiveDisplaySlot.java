package com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective;

import com.google.common.base.Preconditions;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ObjectiveDisplaySlot {
   static @NotNull PlayerList playerList() {
      return ObjectiveDisplaySlot.PlayerList.INSTANCE;
   }

   static @NotNull Sidebar sidebar() {
      return ObjectiveDisplaySlot.Sidebar.INSTANCE;
   }

   static @NotNull BelowName belowName() {
      return ObjectiveDisplaySlot.BelowName.INSTANCE;
   }

   static @NotNull TeamSidebar teamSidebar(@NotNull NamedTextColor var0) {
      Preconditions.checkNotNull(var0);
      return new TeamSidebar(var0);
   }

   public static class PlayerList implements ObjectiveDisplaySlot {
      private static final PlayerList INSTANCE = new PlayerList();

      private PlayerList() {
      }

      public String toString() {
         return "PlayerList";
      }
   }

   public static class Sidebar implements ObjectiveDisplaySlot {
      private static final Sidebar INSTANCE = new Sidebar();

      private Sidebar() {
      }

      public String toString() {
         return "Sidebar";
      }
   }

   public static class BelowName implements ObjectiveDisplaySlot {
      private static final BelowName INSTANCE = new BelowName();

      private BelowName() {
      }

      public String toString() {
         return "BelowName";
      }
   }

   public static class TeamSidebar implements ObjectiveDisplaySlot {
      private final NamedTextColor teamColor;

      private TeamSidebar(@NotNull NamedTextColor var1) {
         this.teamColor = var1;
      }

      public @NotNull NamedTextColor teamColor() {
         return this.teamColor;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            TeamSidebar var2 = (TeamSidebar)var1;
            return this.teamColor.equals(var2.teamColor);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.teamColor.hashCode();
      }

      public String toString() {
         return "TeamSidebar{teamColor=" + this.teamColor + "}";
      }
   }
}
