package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective;

import java.util.concurrent.CompletableFuture;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ObjectiveManagerTask {
   private ObjectiveManagerTask() {
   }

   public static final class Close extends ObjectiveManagerTask {
      public static final Close INSTANCE = new Close();

      private Close() {
      }
   }

   public static final class AddPlayer extends ObjectiveManagerTask {
      private final Player player;

      public AddPlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class RemovePlayer extends ObjectiveManagerTask {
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

   public static final class ReloadPlayer extends ObjectiveManagerTask {
      private final Player player;

      public ReloadPlayer(@NotNull Player var1) {
         this.player = var1;
      }

      public @NotNull Player player() {
         return this.player;
      }
   }

   public static final class AddObjective extends ObjectiveManagerTask {
      private final ScoreboardObjectiveImpl objective;

      public AddObjective(@NotNull ScoreboardObjectiveImpl var1) {
         this.objective = var1;
      }

      public @NotNull ScoreboardObjectiveImpl objective() {
         return this.objective;
      }
   }

   public static final class RemoveObjective extends ObjectiveManagerTask {
      private final ScoreboardObjectiveImpl objective;

      public RemoveObjective(@NotNull ScoreboardObjectiveImpl var1) {
         this.objective = var1;
      }

      public @NotNull ScoreboardObjectiveImpl objective() {
         return this.objective;
      }
   }

   public static final class UpdateObjective extends ObjectiveManagerTask {
      private final ScoreboardObjectiveImpl objective;

      public UpdateObjective(@NotNull ScoreboardObjectiveImpl var1) {
         this.objective = var1;
      }

      public @NotNull ScoreboardObjectiveImpl objective() {
         return this.objective;
      }
   }

   public static final class UpdateScore extends ObjectiveManagerTask {
      private final ScoreboardObjectiveImpl objective;
      private final String entry;
      private final ObjectiveScore score;

      public UpdateScore(@NotNull ScoreboardObjectiveImpl var1, @NotNull String var2, @Nullable ObjectiveScore var3) {
         this.objective = var1;
         this.entry = var2;
         this.score = var3;
      }

      public @NotNull ScoreboardObjectiveImpl objective() {
         return this.objective;
      }

      public @NotNull String entry() {
         return this.entry;
      }

      public @Nullable ObjectiveScore score() {
         return this.score;
      }
   }

   public static final class UpdateDisplaySlot extends ObjectiveManagerTask {
      private final ObjectiveDisplaySlot displaySlot;
      private final ScoreboardObjectiveImpl objective;

      public UpdateDisplaySlot(@NotNull ObjectiveDisplaySlot var1, @NotNull ScoreboardObjectiveImpl var2) {
         this.displaySlot = var1;
         this.objective = var2;
      }

      public @NotNull ObjectiveDisplaySlot displaySlot() {
         return this.displaySlot;
      }

      public @NotNull ScoreboardObjectiveImpl objective() {
         return this.objective;
      }
   }
}
