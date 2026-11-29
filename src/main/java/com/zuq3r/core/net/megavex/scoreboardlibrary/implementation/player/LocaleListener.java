package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.player;

import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.PlayerDependantLocaleSidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLocaleChangeEvent;
import org.jetbrains.annotations.NotNull;

public final class LocaleListener implements Listener {
   private final ScoreboardLibraryImpl scoreboardLibrary;

   public LocaleListener(@NotNull ScoreboardLibraryImpl var1) {
      this.scoreboardLibrary = var1;
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onPlayerLocaleChanged(PlayerLocaleChangeEvent var1) {
      Player var2 = var1.getPlayer();
      this.scoreboardLibrary.taskScheduler().runNextTick(() -> {
         ScoreboardLibraryPlayer var2x = this.scoreboardLibrary.getPlayer(var2);
         if (var2x != null) {
            TeamManagerImpl var3 = (TeamManagerImpl)var2x.teamManagerQueue().current();
            if (var3 != null) {
               var3.taskQueue().add(new TeamManagerTask.ReloadPlayer(var2));
            }

            ObjectiveManagerImpl var4 = (ObjectiveManagerImpl)var2x.objectiveManagerQueue().current();
            if (var4 != null) {
               var4.taskQueue().add(new ObjectiveManagerTask.ReloadPlayer(var2));
            }

            AbstractSidebar var5 = (AbstractSidebar)var2x.sidebarQueue().current();
            if (var5 instanceof PlayerDependantLocaleSidebar) {
               var5.taskQueue().add(new SidebarTask.ReloadPlayer(var2));
            }
         }

      });
   }
}
