package com.zuq3r.core.xyz.refinedev.api.scoreboard.thread;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.ScoreboardHandler;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.component.ScoreboardComponent;

public class ScoreboardTickThread {
   private final ScoreboardHandler scoreboardHandler;
   private final ScheduledExecutorService executorService;
   private final Logger logger;

   public ScoreboardTickThread(ScoreboardHandler var1) {
      String var2 = var1.getPlugin().getName() + " - Scoreboard Thread";
      this.executorService = Executors.newSingleThreadScheduledExecutor((var1x) -> new Thread(var1x, var2));
      this.executorService.scheduleAtFixedRate(this::tick, 0L, 1L, TimeUnit.MILLISECONDS);
      this.scoreboardHandler = var1;
      this.logger = var1.getPlugin().getLogger();
   }

   public void stopExecuting() {
      this.executorService.shutdown();
   }

   private void tick() {
      for(ScoreboardComponent var1 : this.scoreboardHandler.getBoards().values()) {
         try {
            if (var1 != null && !var1.getSidebar().closed() && !var1.getClosed().get()) {
               if (var1.isHasTicked()) {
                  var1.tickAnimation();
               }

               var1.tickScoreboard();
            }
         } catch (Exception var4) {
            if (this.scoreboardHandler.isDebug()) {
               if (var4.getMessage().contains("Sidebar is closed")) {
                  return;
               }

               this.logger.log(Level.SEVERE, "There was an error updating " + var1.getPlayer().getName() + "'s scoreboard.");
               this.logger.log(Level.SEVERE, var4.getMessage(), var4);
            }
         }
      }

   }
}
