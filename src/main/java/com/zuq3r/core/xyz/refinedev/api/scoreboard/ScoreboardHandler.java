package com.zuq3r.core.xyz.refinedev.api.scoreboard;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.adapter.ScoreboardAdapter;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.component.ScoreboardComponent;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.thread.ScoreboardTickThread;

public class ScoreboardHandler {
   private final Map<UUID, ScoreboardComponent> boards = new ConcurrentHashMap();
   private final JavaPlugin plugin;
   private final ScoreboardAdapter adapter;
   private boolean debug;
   private ScoreboardLibrary scoreboardLibrary;
   private ScoreboardTickThread thread;

   public void init() {
      this.scoreboardLibrary = (ScoreboardLibrary)Bukkit.getServicesManager().load(ScoreboardLibrary.class);
      Preconditions.checkArgument(this.scoreboardLibrary != null, "ScoreboardLibrary is not registered!");
      this.setup();
   }

   private void setup() {
      if (this.thread != null) {
         this.thread.stopExecuting();
         this.thread = null;
         this.boards.forEach((var0, var1x) -> var1x.getSidebar().close());
         this.boards.clear();
      }

      for(Player var1 : Bukkit.getOnlinePlayers()) {
         this.getBoards().putIfAbsent(var1.getUniqueId(), new ScoreboardComponent(this.adapter, this.scoreboardLibrary.createSidebar(), var1));
      }

      this.thread = new ScoreboardTickThread(this);
   }

   public void reload() {
      for(ScoreboardComponent var1 : this.boards.values()) {
         var1.reload();
      }

   }

   public void unload() {
      if (this.scoreboardLibrary != null) {
         this.scoreboardLibrary.close();
      }
   }

   public void registerScoreboard(Player var1, ScoreboardComponent var2) {
      this.boards.put(var1.getUniqueId(), var2);
   }

   public ScoreboardComponent unregisterScoreboard(Player var1) {
      return (ScoreboardComponent)this.boards.remove(var1.getUniqueId());
   }

   @Generated
   public void setDebug(boolean var1) {
      this.debug = var1;
   }

   @Generated
   public Map<UUID, ScoreboardComponent> getBoards() {
      return this.boards;
   }

   @Generated
   public JavaPlugin getPlugin() {
      return this.plugin;
   }

   @Generated
   public ScoreboardAdapter getAdapter() {
      return this.adapter;
   }

   @Generated
   public boolean isDebug() {
      return this.debug;
   }

   @Generated
   public ScoreboardLibrary getScoreboardLibrary() {
      return this.scoreboardLibrary;
   }

   @Generated
   public ScoreboardTickThread getThread() {
      return this.thread;
   }

   @Generated
   public ScoreboardHandler(JavaPlugin var1, ScoreboardAdapter var2) {
      this.plugin = var1;
      this.adapter = var2;
   }
}
