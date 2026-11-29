package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.TeamDisplay;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ScoreboardTeamImpl implements ScoreboardTeam {
   private final TeamManagerImpl teamManager;
   private final String name;
   private final TeamsPacketAdapter packetAdapter;
   private final TeamDisplayImpl defaultDisplay;
   private final Map<Player, TeamDisplayImpl> displayMap = new ConcurrentHashMap();

   public ScoreboardTeamImpl(@NotNull TeamManagerImpl var1, @NotNull String var2) {
      this.teamManager = var1;
      this.name = var2;
      this.packetAdapter = var1.scoreboardLibrary().packetAdapter().createTeamPacketAdapter(var2);
      this.defaultDisplay = new TeamDisplayImpl(this);
   }

   public @NotNull TeamManagerImpl teamManager() {
      return this.teamManager;
   }

   public @NotNull String name() {
      return this.name;
   }

   public @NotNull TeamDisplayImpl defaultDisplay() {
      return this.defaultDisplay;
   }

   public @NotNull TeamDisplay display(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      if (!this.teamManager.players().contains(var1)) {
         throw new IllegalArgumentException("player not in TeamManager");
      } else {
         return (TeamDisplay)Objects.requireNonNull((TeamDisplayImpl)this.displayMap.get(var1));
      }
   }

   public void display(@NotNull Player var1, @NotNull TeamDisplay var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      if (!this.teamManager.players().contains(var1)) {
         throw new IllegalArgumentException("player not in TeamManager");
      } else if (var2.team() == this && var2 instanceof TeamDisplayImpl) {
         TeamDisplayImpl var3 = (TeamDisplayImpl)Objects.requireNonNull((TeamDisplayImpl)this.displayMap.put(var1, (TeamDisplayImpl)var2));
         if (var3 != var2) {
            this.teamManager.taskQueue().add(new TeamManagerTask.ChangeTeamDisplay(var1, this, var3, (TeamDisplayImpl)var2));
         }
      } else {
         throw new IllegalArgumentException("invalid TeamDisplay");
      }
   }

   public @NotNull TeamDisplay createDisplay() {
      return new TeamDisplayImpl(this);
   }

   public @NotNull TeamsPacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   public @NotNull Map<Player, TeamDisplayImpl> displayMap() {
      return this.displayMap;
   }

   public void addPlayer(@NotNull Player var1) {
      TeamDisplayImpl var2 = (TeamDisplayImpl)Objects.requireNonNull((TeamDisplayImpl)this.displayMap.get(var1));
      if (var2.players().add(var1)) {
         var2.packetAdapter().sendProperties(PropertiesPacketType.CREATE, Collections.singleton(var1));
      }

   }

   public void removePlayer(@NotNull Player var1) {
      TeamDisplayImpl var2 = (TeamDisplayImpl)Objects.requireNonNull((TeamDisplayImpl)this.displayMap.remove(var1));
      if (var2.players().remove(var1)) {
         var2.packetAdapter().removeTeam(Collections.singleton(var1));
      }

   }

   public void changeTeamDisplay(@NotNull Player var1, @NotNull TeamDisplayImpl var2, @NotNull TeamDisplayImpl var3) {
      if (var2.players().remove(var1)) {
         var3.players().add(var1);
         Set var4 = Collections.singleton(var1);
         var3.packetAdapter().sendProperties(PropertiesPacketType.UPDATE, var4);
         Collection var5 = var2.syncedEntries();
         Collection var6 = var3.syncedEntries();
         if (var5.isEmpty()) {
            var3.packetAdapter().sendEntries(EntriesPacketType.ADD, var4, var6);
         } else {
            ArrayList var7 = new ArrayList(var5);
            var7.removeAll(var6);
            if (!var7.isEmpty()) {
               var3.packetAdapter().sendEntries(EntriesPacketType.REMOVE, var4, var7);
            }

            var7 = new ArrayList(var6);
            var7.removeAll(var5);
            if (!var7.isEmpty()) {
               var3.packetAdapter().sendEntries(EntriesPacketType.ADD, var4, var7);
            }

         }
      }
   }
}
