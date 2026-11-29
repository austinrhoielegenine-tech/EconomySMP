package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation;

import com.google.common.base.Preconditions;
import com.google.common.collect.MapMaker;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.exception.NoPacketAdapterAvailableException;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.objective.ObjectiveUpdaterTask;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PacketAdapterProvider;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.player.LocaleListener;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.scheduler.TaskScheduler;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.PlayerDependantLocaleSidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.SidebarUpdaterTask;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.SingleLocaleSidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team.TeamUpdaterTask;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreboardLibraryImpl implements ScoreboardLibrary {
   private final Plugin plugin;
   private final PacketAdapterProvider packetAdapter;
   private final TaskScheduler taskScheduler;
   private final Map<Player, ScoreboardLibraryPlayer> playerMap = (new MapMaker()).weakKeys().makeMap();
   private volatile Set<TeamManagerImpl> teamManagers;
   private volatile Set<ObjectiveManagerImpl> objectiveManagers;
   private volatile Set<AbstractSidebar> sidebars;
   private final LocaleListener localeListener;
   private TeamUpdaterTask teamTask;
   private ObjectiveUpdaterTask objectiveTask;
   private SidebarUpdaterTask sidebarTask;
   private final Object lock = new Object();
   private volatile boolean closed;

   public ScoreboardLibraryImpl(@NotNull Plugin var1) throws NoPacketAdapterAvailableException {
      Preconditions.checkNotNull(var1, "plugin");

      try {
         Class.forName("com.zuq3r.core.net.kyori.adventure.Adventure");
      } catch (ClassNotFoundException var5) {
         throw new IllegalStateException("Adventure is not in the classpath");
      }

      this.plugin = var1;
      this.packetAdapter = PacketAdapterLoader.loadPacketAdapter(var1);
      this.taskScheduler = TaskScheduler.create(var1);
      boolean var2 = false;

      try {
         Class.forName("org.bukkit.event.player.PlayerLocaleChangeEvent");
         var2 = true;
      } catch (ClassNotFoundException var4) {
      }

      if (var2) {
         this.localeListener = new LocaleListener(this);
         var1.getServer().getPluginManager().registerEvents(this.localeListener, var1);
      } else {
         this.localeListener = null;
      }

   }

   public @NotNull Plugin plugin() {
      return this.plugin;
   }

   public @NotNull PacketAdapterProvider packetAdapter() {
      return this.packetAdapter;
   }

   public @NotNull TaskScheduler taskScheduler() {
      return this.taskScheduler;
   }

   public @NotNull Sidebar createSidebar(int var1, @Nullable Locale var2, @NotNull String var3) {
      this.checkClosed();
      if (var1 <= 0) {
         throw new IllegalArgumentException("invalid maxLines value: " + var1);
      } else {
         Object var4;
         if (var2 == null) {
            var4 = new PlayerDependantLocaleSidebar(this, var1, var3);
         } else {
            var4 = new SingleLocaleSidebar(this, var1, var3, var2);
         }

         this.sidebars().add(var4);
         return (Sidebar)var4;
      }
   }

   public @NotNull TeamManagerImpl createTeamManager() {
      this.checkClosed();
      TeamManagerImpl var1 = new TeamManagerImpl(this);
      this.teamManagers().add(var1);
      return var1;
   }

   public @NotNull ObjectiveManager createObjectiveManager() {
      this.checkClosed();
      ObjectiveManagerImpl var1 = new ObjectiveManagerImpl(this);
      this.objectiveManagers().add(var1);
      return var1;
   }

   public void close() {
      if (!this.closed) {
         synchronized(this.lock) {
            if (this.closed) {
               return;
            }

            this.closed = true;
         }

         HandlerList.unregisterAll(this.localeListener);
         if (this.teamManagers != null) {
            this.teamTask.task().cancel();
            synchronized(this.teamTask.lock()) {
               for(TeamManagerImpl var3 : this.teamManagers) {
                  var3.close();
                  var3.tick();
               }
            }
         }

         if (this.objectiveManagers != null) {
            this.objectiveTask.task().cancel();
            synchronized(this.objectiveTask.lock()) {
               for(ObjectiveManagerImpl var13 : this.objectiveManagers) {
                  var13.close();
                  var13.tick();
               }
            }
         }

         if (this.sidebars != null) {
            this.sidebarTask.task().cancel();
            synchronized(this.sidebarTask.lock()) {
               for(AbstractSidebar var14 : this.sidebars) {
                  var14.close();
                  var14.tick();
               }
            }
         }

      }
   }

   public boolean closed() {
      return this.closed;
   }

   public Set<TeamManagerImpl> teamManagers() {
      if (this.teamManagers == null) {
         synchronized(this.lock) {
            if (this.teamManagers == null) {
               this.teamManagers = Collections.newSetFromMap(new ConcurrentHashMap(4, 0.75F, 2));
               this.teamTask = new TeamUpdaterTask(this);
            }
         }
      }

      return this.teamManagers;
   }

   public Set<ObjectiveManagerImpl> objectiveManagers() {
      if (this.objectiveManagers == null) {
         synchronized(this.lock) {
            if (this.objectiveManagers == null) {
               this.objectiveManagers = Collections.newSetFromMap(new ConcurrentHashMap(4, 0.75F, 2));
               this.objectiveTask = new ObjectiveUpdaterTask(this);
            }
         }
      }

      return this.objectiveManagers;
   }

   public Set<AbstractSidebar> sidebars() {
      if (this.sidebars == null) {
         synchronized(this.lock) {
            if (this.sidebars == null) {
               this.sidebars = Collections.newSetFromMap(new ConcurrentHashMap(4, 0.75F, 2));
               this.sidebarTask = new SidebarUpdaterTask(this);
            }
         }
      }

      return this.sidebars;
   }

   public @NotNull ScoreboardLibraryPlayer getOrCreatePlayer(@NotNull Player var1) {
      return (ScoreboardLibraryPlayer)this.playerMap.computeIfAbsent(var1, ScoreboardLibraryPlayer::new);
   }

   public @Nullable ScoreboardLibraryPlayer getPlayer(@NotNull Player var1) {
      return (ScoreboardLibraryPlayer)this.playerMap.get(var1);
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("ScoreboardLibrary is closed");
      }
   }
}
