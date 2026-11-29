package com.zuq3r.core.economy.commands.player;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.leaderboard.LeaderboardMenu;
import com.zuq3r.core.economy.ui.leaderboard.type.LeaderboardTypeMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/LeaderboardCommand;", "", "<init>", "()V", "onLeaderboard", "", "player", "Lorg/bukkit/entity/Player;", "onLeaderboardBaltop", "Economy"}
)
public final class LeaderboardCommand {
   @Command({"leaderboard", "leaderboards", "lbs"})
   public final void onLeaderboard(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         (new LeaderboardMenu()).openMenu(player);
      }
   }

   @Command({"baltop"})
   public final void onLeaderboardBaltop(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         (new LeaderboardTypeMenu("money")).openMenu(player);
      }
   }
}
