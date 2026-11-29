package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.player;

import java.util.UUID;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ScoreboardLibraryPlayer {
   private final DisplayableQueue<TeamManagerImpl> teamManagerQueue;
   private final DisplayableQueue<ObjectiveManagerImpl> objectiveManagerQueue;
   private final DisplayableQueue<AbstractSidebar> sidebarQueue;

   public ScoreboardLibraryPlayer(@NotNull Player var1) {
      UUID var2 = var1.getUniqueId();
      this.teamManagerQueue = new DisplayableQueue<TeamManagerImpl>(var2);
      this.objectiveManagerQueue = new DisplayableQueue<ObjectiveManagerImpl>(var2);
      this.sidebarQueue = new DisplayableQueue<AbstractSidebar>(var2);
   }

   public @NotNull DisplayableQueue<TeamManagerImpl> teamManagerQueue() {
      return this.teamManagerQueue;
   }

   public @NotNull DisplayableQueue<ObjectiveManagerImpl> objectiveManagerQueue() {
      return this.objectiveManagerQueue;
   }

   public @NotNull DisplayableQueue<AbstractSidebar> sidebarQueue() {
      return this.sidebarQueue;
   }
}
