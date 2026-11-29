package com.zuq3r.core.net.megavex.scoreboardlibrary.api.noop;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.TeamDisplay;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class NoopTeamDisplay implements TeamDisplay {
   private final NoopScoreboardTeam team;
   private final Set<String> entries = new HashSet();
   private Component displayName = Component.empty();
   private Component prefix = Component.empty();
   private Component suffix = Component.empty();
   private boolean friendlyFire;
   private boolean canSeeFriendlyInvisibles;
   private NameTagVisibility nameTagVisibility;
   private CollisionRule collisionRule;
   private NamedTextColor playerColor;

   NoopTeamDisplay(@NotNull NoopScoreboardTeam var1) {
      this.nameTagVisibility = NameTagVisibility.ALWAYS;
      this.collisionRule = CollisionRule.ALWAYS;
      this.playerColor = null;
      this.team = var1;
   }

   public @NotNull ScoreboardTeam team() {
      return this.team;
   }

   public @NotNull Collection<String> entries() {
      return Collections.unmodifiableSet(this.entries);
   }

   public boolean addEntry(@NotNull String var1) {
      return this.entries.add(var1);
   }

   public boolean addEntries(@NotNull Collection<String> var1) {
      return this.entries.addAll(var1);
   }

   public boolean removeEntry(@NotNull String var1) {
      return this.entries.remove(var1);
   }

   public boolean removeEntries(@NotNull Collection<String> var1) {
      return this.entries.removeAll(var1);
   }

   public @NotNull Component displayName() {
      return this.displayName;
   }

   public @NotNull TeamDisplay displayName(@NotNull ComponentLike var1) {
      this.displayName = var1.asComponent();
      return this;
   }

   public @NotNull Component prefix() {
      return this.prefix;
   }

   public @NotNull TeamDisplay prefix(@NotNull ComponentLike var1) {
      this.prefix = var1.asComponent();
      return this;
   }

   public @NotNull Component suffix() {
      return this.suffix;
   }

   public @NotNull TeamDisplay suffix(@NotNull ComponentLike var1) {
      this.suffix = var1.asComponent();
      return this;
   }

   public boolean friendlyFire() {
      return this.friendlyFire;
   }

   public @NotNull TeamDisplay friendlyFire(boolean var1) {
      this.friendlyFire = var1;
      return this;
   }

   public boolean canSeeFriendlyInvisibles() {
      return this.canSeeFriendlyInvisibles;
   }

   public @NotNull TeamDisplay canSeeFriendlyInvisibles(boolean var1) {
      this.canSeeFriendlyInvisibles = var1;
      return this;
   }

   public @NotNull NameTagVisibility nameTagVisibility() {
      return this.nameTagVisibility;
   }

   public @NotNull TeamDisplay nameTagVisibility(@NotNull NameTagVisibility var1) {
      this.nameTagVisibility = var1;
      return this;
   }

   public @NotNull CollisionRule collisionRule() {
      return this.collisionRule;
   }

   public @NotNull TeamDisplay collisionRule(@NotNull CollisionRule var1) {
      this.collisionRule = var1;
      return this;
   }

   public @Nullable NamedTextColor playerColor() {
      return this.playerColor;
   }

   public @NotNull TeamDisplay playerColor(@Nullable NamedTextColor var1) {
      this.playerColor = var1;
      return this;
   }

   public void refresh() {
   }
}
