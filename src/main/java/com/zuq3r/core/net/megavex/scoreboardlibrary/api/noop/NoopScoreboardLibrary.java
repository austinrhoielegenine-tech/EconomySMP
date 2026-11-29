package com.zuq3r.core.net.megavex.scoreboardlibrary.api.noop;

import java.util.Locale;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.TeamManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

public final class NoopScoreboardLibrary implements ScoreboardLibrary {
   private boolean closed = false;

   public @NotNull Sidebar createSidebar(@Range(
   from = 1L,
   to = 2147483647L
) int var1, @Nullable Locale var2, @NotNull String var3) {
      this.checkClosed();
      return new NoopSidebar(var1, var3, var2);
   }

   public @NotNull TeamManager createTeamManager() {
      this.checkClosed();
      return new NoopTeamManager();
   }

   public @NotNull ObjectiveManager createObjectiveManager() {
      this.checkClosed();
      return new NoopObjectiveManager();
   }

   public void close() {
      this.closed = true;
   }

   public boolean closed() {
      return this.closed;
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("NoopScoreboardLibrary is closed");
      }
   }
}
