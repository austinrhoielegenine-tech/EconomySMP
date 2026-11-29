package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar;

import java.util.Collection;
import java.util.Locale;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface Sidebar {
   int MAX_LINES = 15;

   @Range(
   from = 1L,
   to = 2147483647L
) int maxLines();

   @NotNull String objectiveName();

   @Nullable Locale locale();

   @Nullable Component line(@Range(
   from = 0L,
   to = 2147483646L
) int var1);

   default void line(@Range(
   from = 0L,
   to = 2147483646L
) int var1, @Nullable ComponentLike var2) {
      this.line(var1, var2, (ScoreFormat)null);
   }

   void line(@Range(
   from = 0L,
   to = 2147483646L
) int var1, @Nullable ComponentLike var2, @Nullable ScoreFormat var3);

   default void clearLines() {
      for(int var1 = 0; var1 < this.maxLines(); ++var1) {
         this.line(var1, (ComponentLike)null);
      }

   }

   void refreshLine(@Range(
   from = 0L,
   to = 2147483646L
) int var1);

   default void refreshLines() {
      for(int var1 = 0; var1 < this.maxLines(); ++var1) {
         this.refreshLine(var1);
      }

   }

   @NotNull Component title();

   void title(@NotNull ComponentLike var1);

   void refreshTitle();

   @NotNull Collection<Player> players();

   boolean addPlayer(@NotNull Player var1);

   default void addPlayers(@NotNull Collection<Player> var1) {
      for(Player var3 : var1) {
         this.addPlayer(var3);
      }

   }

   boolean removePlayer(@NotNull Player var1);

   default void removePlayers(@NotNull Collection<Player> var1) {
      for(Player var3 : var1) {
         this.removePlayer(var3);
      }

   }

   void close();

   boolean closed();
}
