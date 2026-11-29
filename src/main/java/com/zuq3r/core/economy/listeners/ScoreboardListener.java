package com.zuq3r.core.economy.listeners;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.ScoreboardHandler;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.component.ScoreboardComponent;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/ScoreboardListener;", "Lorg/bukkit/event/Listener;", "scoreboardHandler", "Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/ScoreboardHandler;", "<init>", "(Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/ScoreboardHandler;)V", "追踪标识", "", "get追踪标识", "()Ljava/lang/String;", "set追踪标识", "(Ljava/lang/String;)V", "onScoreboardJoin", "", "event", "Lorg/bukkit/event/player/PlayerJoinEvent;", "onScoreboardLeave", "Lorg/bukkit/event/player/PlayerQuitEvent;", "Economy"}
)
public final class ScoreboardListener implements Listener {
   @NotNull
   private final ScoreboardHandler scoreboardHandler;
   @NotNull
   private String 追踪标识;

   public ScoreboardListener(@NotNull ScoreboardHandler scoreboardHandler) {
      Intrinsics.checkNotNullParameter(scoreboardHandler, "scoreboardHandler");
      super();
      this.scoreboardHandler = scoreboardHandler;
      this.追踪标识 = "%%__USER__%%";
   }

   @NotNull
   public final String get追踪标识() {
      return this.追踪标识;
   }

   public final void set追踪标识(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.追踪标识 = setValue;
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onScoreboardJoin(@NotNull PlayerJoinEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Sidebar var5 = this.scoreboardHandler.getScoreboardLibrary().createSidebar();
         Intrinsics.checkNotNullExpressionValue(var5, "createSidebar(...)");
         Sidebar sidebar = var5;
         ScoreboardComponent board = new ScoreboardComponent(this.scoreboardHandler.getAdapter(), sidebar, player);
         sidebar.addPlayer(player);
         board.setup();
         this.scoreboardHandler.registerScoreboard(player, board);
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onScoreboardLeave(@NotNull PlayerQuitEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ScoreboardComponent board = this.scoreboardHandler.unregisterScoreboard(player);
         if (board != null) {
            Sidebar var4 = board.getSidebar();
            if (var4 != null) {
               var4.close();
            }
         }

      }
   }
}
