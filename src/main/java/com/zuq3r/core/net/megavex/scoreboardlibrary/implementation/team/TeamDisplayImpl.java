package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.team;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.TeamDisplay;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamDisplayImpl implements TeamDisplay, ImmutableTeamProperties<Component> {
   private final ScoreboardTeamImpl team;
   private final TeamDisplayPacketAdapter packetAdapter;
   private final Set<Player> players = new HashSet(4);
   private final List<String> entries = new ArrayList(4);
   private final List<String> syncedEntries = new ArrayList(4);
   private Component displayName = Component.empty();
   private Component prefix = Component.empty();
   private Component suffix = Component.empty();
   private boolean friendlyFire;
   private boolean canSeeFriendlyInvisibles;
   private NameTagVisibility nameTagVisibility;
   private CollisionRule collisionRule;
   private NamedTextColor playerColor;

   public TeamDisplayImpl(@NotNull ScoreboardTeamImpl var1) {
      this.nameTagVisibility = NameTagVisibility.ALWAYS;
      this.collisionRule = CollisionRule.ALWAYS;
      this.playerColor = null;
      this.team = var1;
      this.packetAdapter = var1.packetAdapter().createTeamDisplayAdapter(this);
      this.packetAdapter.updateTeamPackets();
   }

   public @NotNull ScoreboardTeam team() {
      return this.team;
   }

   public @NotNull Collection<String> entries() {
      return Collections.unmodifiableCollection(this.entries);
   }

   public @NotNull Collection<String> syncedEntries() {
      return this.syncedEntries;
   }

   public boolean addEntry(@NotNull String var1) {
      if (!this.entries.contains(var1)) {
         this.entries.add(var1);
         this.team.teamManager().taskQueue().add(new TeamManagerTask.AddEntries(this, Collections.singleton(var1)));
         return true;
      } else {
         return false;
      }
   }

   public boolean addEntries(@NotNull Collection<String> var1) {
      HashSet var2 = new HashSet(this.entries);
      ArrayList var3 = new ArrayList(var1);
      Objects.requireNonNull(var2);
      var3.removeIf(var2::contains);
      if (!var3.isEmpty()) {
         this.entries.addAll(var3);
         this.team.teamManager().taskQueue().add(new TeamManagerTask.AddEntries(this, var3));
         return true;
      } else {
         return false;
      }
   }

   public boolean removeEntry(@NotNull String var1) {
      if (this.entries.remove(var1)) {
         this.team.teamManager().taskQueue().add(new TeamManagerTask.RemoveEntries(this, Collections.singleton(var1)));
         return true;
      } else {
         return false;
      }
   }

   public boolean removeEntries(@NotNull Collection<String> var1) {
      ArrayList var2 = new ArrayList(var1);
      var2.retainAll(this.entries);
      if (!var2.isEmpty()) {
         this.entries.removeAll(var2);
         this.team.teamManager().taskQueue().add(new TeamManagerTask.RemoveEntries(this, var2));
         return true;
      } else {
         return false;
      }
   }

   public @NotNull Component displayName() {
      return this.displayName;
   }

   public @NotNull TeamDisplay displayName(@NotNull ComponentLike var1) {
      Preconditions.checkNotNull(var1);
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.displayName, var2)) {
         this.displayName = var2;
         this.scheduleUpdate();
      }

      return this;
   }

   public @NotNull Component prefix() {
      return this.prefix;
   }

   public @NotNull TeamDisplay prefix(@NotNull ComponentLike var1) {
      Preconditions.checkNotNull(var1);
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.prefix, var2)) {
         this.prefix = var2;
         this.scheduleUpdate();
      }

      return this;
   }

   public @NotNull Component suffix() {
      return this.suffix;
   }

   public @NotNull TeamDisplay suffix(@NotNull ComponentLike var1) {
      Preconditions.checkNotNull(var1);
      Component var2 = var1.asComponent();
      if (!Objects.equals(this.suffix, var2)) {
         this.suffix = var2;
         this.scheduleUpdate();
      }

      return this;
   }

   public boolean friendlyFire() {
      return this.friendlyFire;
   }

   public @NotNull TeamDisplay friendlyFire(boolean var1) {
      if (this.friendlyFire != var1) {
         this.friendlyFire = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   public boolean canSeeFriendlyInvisibles() {
      return this.canSeeFriendlyInvisibles;
   }

   public @NotNull TeamDisplay canSeeFriendlyInvisibles(boolean var1) {
      if (this.canSeeFriendlyInvisibles != var1) {
         this.canSeeFriendlyInvisibles = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   public @NotNull NameTagVisibility nameTagVisibility() {
      return this.nameTagVisibility;
   }

   public @NotNull TeamDisplay nameTagVisibility(@NotNull NameTagVisibility var1) {
      Preconditions.checkNotNull(var1);
      if (!Objects.equals(this.nameTagVisibility, var1)) {
         this.nameTagVisibility = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   public @NotNull CollisionRule collisionRule() {
      return this.collisionRule;
   }

   public @NotNull TeamDisplay collisionRule(@NotNull CollisionRule var1) {
      Preconditions.checkNotNull(var1);
      if (!Objects.equals(this.collisionRule, var1)) {
         this.collisionRule = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   public @Nullable NamedTextColor playerColor() {
      return this.playerColor;
   }

   public @NotNull TeamDisplay playerColor(@Nullable NamedTextColor var1) {
      if (!Objects.equals(this.playerColor, var1)) {
         this.playerColor = var1;
         this.scheduleUpdate();
      }

      return this;
   }

   public void refresh() {
      this.scheduleUpdate();
   }

   public @NotNull TeamDisplayPacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   public @NotNull Set<Player> players() {
      return this.players;
   }

   public void handleUpdateDisplay() {
      this.packetAdapter.updateTeamPackets();
      this.packetAdapter().sendProperties(PropertiesPacketType.UPDATE, this.players());
   }

   public void handleAddEntries(@NotNull Collection<String> var1) {
      this.packetAdapter.sendEntries(EntriesPacketType.ADD, this.players(), var1);
      this.syncedEntries.addAll(var1);
      this.packetAdapter.updateTeamPackets();
   }

   public void handleRemoveEntries(@NotNull Collection<String> var1) {
      this.packetAdapter.sendEntries(EntriesPacketType.REMOVE, this.players(), var1);
      this.syncedEntries.removeAll(var1);
      this.packetAdapter.updateTeamPackets();
   }

   private void scheduleUpdate() {
      Queue var1 = this.team.teamManager().taskQueue();
      TeamManagerTask var2 = (TeamManagerTask)var1.peek();
      if (!(var2 instanceof TeamManagerTask.UpdateTeamDisplay) || ((TeamManagerTask.UpdateTeamDisplay)var2).teamDisplay() != this) {
         var1.add(new TeamManagerTask.UpdateTeamDisplay(this));
      }
   }
}
