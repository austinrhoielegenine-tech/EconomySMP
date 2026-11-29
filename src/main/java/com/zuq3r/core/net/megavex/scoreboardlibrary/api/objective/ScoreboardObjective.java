package com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective;

import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScoreboardObjective {
   @NotNull Component value();

   @NotNull ScoreboardObjective value(@NotNull ComponentLike var1);

   @NotNull ObjectiveRenderType renderType();

   @NotNull ScoreboardObjective renderType(@NotNull ObjectiveRenderType var1);

   @Nullable ScoreFormat defaultScoreFormat();

   void defaultScoreFormat(@Nullable ScoreFormat var1);

   void refreshProperties();

   @Nullable ObjectiveScore scoreInfo(@NotNull String var1);

   /** @deprecated */
   @Deprecated
   default @Nullable Integer score(@NotNull String var1) {
      ObjectiveScore var2 = this.scoreInfo(var1);
      return var2 == null ? null : var2.value();
   }

   @NotNull ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2);

   default @NotNull ScoreboardObjective score(@NotNull String var1, int var2) {
      return this.score(var1, new ObjectiveScore(var2, (ComponentLike)null, (ScoreFormat)null));
   }

   default @NotNull ScoreboardObjective score(@NotNull String var1, int var2, @Nullable ComponentLike var3, @Nullable ScoreFormat var4) {
      return this.score(var1, new ObjectiveScore(var2, var3, var4));
   }

   default @NotNull ScoreboardObjective score(@NotNull String var1, int var2, @Nullable ComponentLike var3) {
      return this.score(var1, new ObjectiveScore(var2, var3, (ScoreFormat)null));
   }

   default @NotNull ScoreboardObjective score(@NotNull String var1, int var2, @Nullable ScoreFormat var3) {
      return this.score(var1, new ObjectiveScore(var2, (ComponentLike)null, var3));
   }

   @NotNull ScoreboardObjective removeScore(@NotNull String var1);

   void refreshScore(@NotNull String var1);
}
