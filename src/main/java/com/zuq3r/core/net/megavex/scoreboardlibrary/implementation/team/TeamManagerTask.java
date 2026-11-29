package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TeamManagerTask {
   private TeamManagerTask() {
   }

   public static final class Close extends TeamManagerTask {
      public static final Close INSTANCE = new Close();

      private Close() {
      }
   }

   public static final class AddPlayer extends TeamManagerTask {
      private final Player player;

      public AddPlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class RemovePlayer extends TeamManagerTask {
      private final Player player;
      private final CompletableFuture<Void> future;

      public RemovePlayer(@NotNull Player var1, @Nullable CompletableFuture<Void> var2) {
         this.player = var1;
         this.future = var2;
      }

      public @NotNull Player player() {
         return this.player;
      }

      public @Nullable CompletableFuture<Void> future() {
         return this.future;
      }
   }

   public static final class ReloadPlayer extends TeamManagerTask {
      private final Player player;

      public ReloadPlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class AddTeam extends TeamManagerTask {
      private final ScoreboardTeamImpl team;

      public AddTeam(@NotNull ScoreboardTeamImpl var1) {
         this.team = var1;
      }

      public @NotNull ScoreboardTeamImpl team() {
         return this.team;
      }
   }

   public static final class RemoveTeam extends TeamManagerTask {
      private final ScoreboardTeamImpl team;

      public RemoveTeam(@NotNull ScoreboardTeamImpl var1) {
         this.team = var1;
      }

      public @NotNull ScoreboardTeamImpl team() {
         return this.team;
      }
   }

   public static final class UpdateTeamDisplay extends TeamManagerTask {
      private final TeamDisplayImpl teamDisplay;

      public UpdateTeamDisplay(@NotNull TeamDisplayImpl var1) {
         this.teamDisplay = var1;
      }

      public @NotNull TeamDisplayImpl teamDisplay() {
         return this.teamDisplay;
      }
   }

   public static final class AddEntries extends TeamManagerTask {
      private final TeamDisplayImpl teamDisplay;
      private final Collection<String> entry;

      public AddEntries(@NotNull TeamDisplayImpl var1, @NotNull Collection<String> var2) {
         this.teamDisplay = var1;
         this.entry = var2;
      }

      public @NotNull TeamDisplayImpl teamDisplay() {
         return this.teamDisplay;
      }

      public @NotNull Collection<String> entries() {
         return this.entry;
      }
   }

   public static final class RemoveEntries extends TeamManagerTask {
      private final TeamDisplayImpl teamDisplay;
      private final Collection<String> entry;

      public RemoveEntries(@NotNull TeamDisplayImpl var1, @NotNull Collection<String> var2) {
         this.teamDisplay = var1;
         this.entry = var2;
      }

      public @NotNull TeamDisplayImpl teamDisplay() {
         return this.teamDisplay;
      }

      public @NotNull Collection<String> entries() {
         return this.entry;
      }
   }

   public static final class ChangeTeamDisplay extends TeamManagerTask {
      private final Player player;
      private final ScoreboardTeamImpl team;
      private final TeamDisplayImpl oldTeamDisplay;
      private final TeamDisplayImpl newTeamDisplay;

      public ChangeTeamDisplay(@NotNull Player var1, @NotNull ScoreboardTeamImpl var2, @NotNull TeamDisplayImpl var3, @NotNull TeamDisplayImpl var4) {
         this.player = var1;
         this.team = var2;
         this.oldTeamDisplay = var3;
         this.newTeamDisplay = var4;
      }

      public @NotNull Player player() {
         return this.player;
      }

      public @NotNull ScoreboardTeamImpl team() {
         return this.team;
      }

      public @NotNull TeamDisplayImpl oldTeamDisplay() {
         return this.oldTeamDisplay;
      }

      public @NotNull TeamDisplayImpl newTeamDisplay() {
         return this.newTeamDisplay;
      }
   }
}
