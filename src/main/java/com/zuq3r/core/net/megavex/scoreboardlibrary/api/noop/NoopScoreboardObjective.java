package com.zuq3r.core.net.megavex.scoreboardlibrary.api.noop;

import java.util.HashMap;
import java.util.Map;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NoopScoreboardObjective implements ScoreboardObjective {
   private final Map<String, ObjectiveScore> scores = new HashMap();
   private Component value = Component.empty();
   private ObjectiveRenderType renderType;
   private ScoreFormat defaultScoreFormat;

   public @NotNull Component value() {
      return this.value;
   }

   public @NotNull ScoreboardObjective value(@NotNull ComponentLike var1) {
      this.value = var1.asComponent();
      return this;
   }

   public @NotNull ObjectiveRenderType renderType() {
      return this.renderType;
   }

   public @NotNull ScoreboardObjective renderType(@NotNull ObjectiveRenderType var1) {
      this.renderType = var1;
      return this;
   }

   public @Nullable ScoreFormat defaultScoreFormat() {
      return this.defaultScoreFormat;
   }

   public void defaultScoreFormat(@Nullable ScoreFormat var1) {
      this.defaultScoreFormat = var1;
   }

   public void refreshProperties() {
   }

   public @Nullable ObjectiveScore scoreInfo(@NotNull String var1) {
      return (ObjectiveScore)this.scores.get(var1);
   }

   public @NotNull ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2) {
      this.scores.put(var1, var2);
      return this;
   }

   public @NotNull ScoreboardObjective removeScore(@NotNull String var1) {
      this.scores.remove(var1);
      return this;
   }

   public void refreshScore(@NotNull String var1) {
   }
}
