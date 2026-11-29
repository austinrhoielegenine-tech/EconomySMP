package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line;

import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GlobalLineInfo {
   private final String player;
   private final int line;
   private final TeamsPacketAdapter packetAdapter;
   private Component value;
   private ScoreFormat scoreFormat;
   private int objectiveScore;
   private boolean updateScore;

   public GlobalLineInfo(@NotNull AbstractSidebar var1, @NotNull String var2, int var3) {
      this.player = var2;
      this.line = var3;
      this.packetAdapter = var1.scoreboardLibrary().packetAdapter().createTeamPacketAdapter("sidebar_line_" + var3);
   }

   public @NotNull String player() {
      return this.player;
   }

   public int line() {
      return this.line;
   }

   public @NotNull TeamsPacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   public @Nullable Component value() {
      return this.value;
   }

   public void value(@Nullable Component var1) {
      this.value = var1;
   }

   public @Nullable ScoreFormat scoreFormat() {
      return this.scoreFormat;
   }

   public void scoreFormat(@Nullable ScoreFormat var1) {
      this.scoreFormat = var1;
   }

   public int objectiveScore() {
      return this.objectiveScore;
   }

   public void objectiveScore(int var1) {
      this.objectiveScore = var1;
   }

   public boolean updateScore() {
      return this.updateScore;
   }

   public void updateScore(boolean var1) {
      this.updateScore = var1;
   }
}
