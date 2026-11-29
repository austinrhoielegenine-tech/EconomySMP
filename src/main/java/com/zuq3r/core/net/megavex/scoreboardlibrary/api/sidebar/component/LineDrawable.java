package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component;

import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface LineDrawable {
   default void drawLine(@NotNull ComponentLike var1) {
      this.drawLine(var1, (ScoreFormat)null);
   }

   void drawLine(@NotNull ComponentLike var1, @Nullable ScoreFormat var2);
}
