package com.zuq3r.core.net.megavex.scoreboardlibrary.api.noop;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.TeamDisplay;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.TeamManager;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class NoopTeamManager implements TeamManager {
   private final Set<Player> players = new HashSet();
   private final Map<String, NoopScoreboardTeam> teams = new HashMap();
   private boolean closed;

   public void close() {
      this.closed = true;
   }

   public boolean closed() {
      return this.closed;
   }

   public @NotNull Collection<Player> players() {
      return this.closed ? Collections.emptySet() : Collections.unmodifiableSet(this.players);
   }

   public boolean removePlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.remove(var1)) {
         return false;
      } else {
         for(NoopScoreboardTeam var3 : this.teams.values()) {
            var3.displayMap().remove(var1);
         }

         return true;
      }
   }

   public CompletableFuture<Void> removePlayerFuture(@NotNull Player var1) {
      this.removePlayer(var1);
      return CompletableFuture.completedFuture((Object)null);
   }

   public @NotNull Collection<ScoreboardTeam> teams() {
      return (Collection<ScoreboardTeam>)(this.closed ? Collections.emptySet() : Collections.unmodifiableCollection(this.teams.values()));
   }

   public @Nullable ScoreboardTeam team(@NotNull String var1) {
      return (ScoreboardTeam)this.teams.get(var1.toLowerCase());
   }

   public boolean teamExists(@NotNull String var1) {
      return this.teams.containsKey(var1.toLowerCase());
   }

   public @NotNull ScoreboardTeam createIfAbsent(@NotNull String var1, @Nullable BiFunction<Player, ScoreboardTeam, TeamDisplay> var2) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      var1 = var1.toLowerCase();
      NoopScoreboardTeam var3 = (NoopScoreboardTeam)this.teams.get(var1);
      if (var3 != null) {
         return var3;
      } else {
         var3 = new NoopScoreboardTeam(this, var1);

         for(Player var5 : this.players) {
            Object var6 = var2 == null ? var3.defaultDisplay() : (TeamDisplay)var2.apply(var5, var3);
            this.validateTeamDisplay(var3, (TeamDisplay)var6);
            var3.displayMap().put(var5, var6);
         }

         this.teams.put(var1, var3);
         return var3;
      }
   }

   public boolean removeTeam(@NotNull String var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      return this.teams.remove(var1.toLowerCase()) != null;
   }

   public void removeTeam(@NotNull ScoreboardTeam var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(var1.teamManager() == this);
      this.checkClosed();
      this.teams.remove(var1.name(), (NoopScoreboardTeam)var1);
   }

   public boolean addPlayer(@NotNull Player var1, @Nullable Function<ScoreboardTeam, TeamDisplay> var2) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.add(var1)) {
         return false;
      } else {
         for(NoopScoreboardTeam var4 : this.teams.values()) {
            Object var5 = var2 == null ? var4.defaultDisplay() : (TeamDisplay)var2.apply(var4);
            this.validateTeamDisplay(var4, (TeamDisplay)var5);
            var4.displayMap().put(var1, var5);
         }

         return true;
      }
   }

   private void validateTeamDisplay(@NotNull ScoreboardTeam var1, @Nullable TeamDisplay var2) {
      if (var2 != null && var2.team() == var1) {
         if (!(var2 instanceof NoopTeamDisplay)) {
            throw new IllegalArgumentException("must be TeamDisplayImpl");
         }
      } else {
         throw new IllegalArgumentException("invalid TeamDisplay");
      }
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("NoopTeamManager is closed");
      }
   }
}
