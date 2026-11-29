package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreboardObjectiveImpl implements ScoreboardObjective {
   private final ObjectivePacketAdapter packetAdapter;
   private final Queue<ObjectiveManagerTask> taskQueue;
   private final String name;
   private final Map<String, ObjectiveScore> scores = new HashMap();
   private Component value = Component.empty();
   private ObjectiveRenderType renderType;
   private ScoreFormat defaultScoreFormat;
   private boolean closed;
   private boolean wasDisplayed;

   public ScoreboardObjectiveImpl(@NotNull ObjectivePacketAdapter var1, @NotNull Queue<ObjectiveManagerTask> var2, @NotNull String var3) {
      this.renderType = ObjectiveRenderType.INTEGER;
      this.packetAdapter = var1;
      this.taskQueue = var2;
      this.name = var3;
   }

   public ObjectivePacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   public @NotNull Map<String, ObjectiveScore> scores() {
      return this.scores;
   }

   public @NotNull String name() {
      return this.name;
   }

   public void close() {
      this.closed = true;
   }

   public @NotNull Component value() {
      return this.value;
   }

   public @NotNull ScoreboardObjective value(@NotNull ComponentLike var1) {
      Component var2 = var1.asComponent();
      if (!this.value.equals(var2)) {
         this.value = var2;
         if (!this.closed) {
            this.taskQueue.add(new ObjectiveManagerTask.UpdateObjective(this));
         }
      }

      return this;
   }

   public @NotNull ObjectiveRenderType renderType() {
      return this.renderType;
   }

   public @NotNull ScoreboardObjective renderType(@NotNull ObjectiveRenderType var1) {
      if (this.renderType != var1) {
         this.renderType = var1;
         if (!this.closed) {
            this.taskQueue.add(new ObjectiveManagerTask.UpdateObjective(this));
         }
      }

      return this;
   }

   public @Nullable ScoreFormat defaultScoreFormat() {
      return this.defaultScoreFormat;
   }

   public void defaultScoreFormat(@Nullable ScoreFormat var1) {
      if (!Objects.equals(this.defaultScoreFormat, var1)) {
         this.defaultScoreFormat = var1;
         this.taskQueue.add(new ObjectiveManagerTask.UpdateObjective(this));
      }

   }

   public void refreshProperties() {
      if (!this.closed) {
         this.taskQueue.add(new ObjectiveManagerTask.UpdateObjective(this));
      }

   }

   public @Nullable ObjectiveScore scoreInfo(@NotNull String var1) {
      return (ObjectiveScore)this.scores.get(var1);
   }

   public @NotNull ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2) {
      ObjectiveScore var3 = (ObjectiveScore)this.scores.put(var1, var2);
      if (!Objects.equals(var3, var2)) {
         this.taskQueue.add(new ObjectiveManagerTask.UpdateScore(this, var1, var2));
      }

      return this;
   }

   public @NotNull ScoreboardObjective removeScore(@NotNull String var1) {
      if (this.scores.remove(var1) != null) {
         this.taskQueue.add(new ObjectiveManagerTask.UpdateScore(this, var1, (ObjectiveScore)null));
      }

      return this;
   }

   public void refreshScore(@NotNull String var1) {
      ObjectiveScore var2 = (ObjectiveScore)this.scores.get(var1);
      if (var2 != null) {
         this.taskQueue.add(new ObjectiveManagerTask.UpdateScore(this, var1, var2));
      }

   }

   public void sendProperties(@NotNull Collection<Player> var1, @NotNull PropertiesPacketType var2) {
      this.packetAdapter.sendProperties(var1, var2, this.value, this.renderType, this.defaultScoreFormat);
   }

   public boolean wasDisplayed() {
      return this.wasDisplayed;
   }

   public void wasDisplayed(boolean var1) {
      this.wasDisplayed = var1;
   }
}
