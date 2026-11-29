package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SidebarTask {
   private SidebarTask() {
   }

   public static final class Close extends SidebarTask {
      public static final Close INSTANCE = new Close();

      private Close() {
      }
   }

   public static final class AddPlayer extends SidebarTask {
      private final Player player;

      public AddPlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class RemovePlayer extends SidebarTask {
      private final Player player;

      public RemovePlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class ReloadPlayer extends SidebarTask {
      private final Player player;

      public ReloadPlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class UpdateLine extends SidebarTask {
      private final int line;
      private final boolean updateValue;
      private final boolean updateScore;

      public UpdateLine(int var1, boolean var2, boolean var3) {
         this.line = var1;
         this.updateValue = var2;
         this.updateScore = var3;
      }

      public int line() {
         return this.line;
      }

      public boolean updateValue() {
         return this.updateValue;
      }

      public boolean updateScore() {
         return this.updateScore;
      }
   }

   public static final class UpdateScores extends SidebarTask {
      public static final UpdateScores INSTANCE = new UpdateScores();

      private UpdateScores() {
      }
   }

   public static final class UpdateTitle extends SidebarTask {
      public static final UpdateTitle INSTANCE = new UpdateTitle();

      private UpdateTitle() {
      }
   }
}
