package com.zuq3r.core.net.megavex.scoreboardlibrary.api.noop;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

class NoopSidebar implements Sidebar {
   private final Set<Player> players = new HashSet();
   private final int maxLines;
   private final String objectiveName;
   private final Locale locale;
   private final Component[] lines;
   private Component title = Component.empty();
   private boolean closed;

   NoopSidebar(int var1, String var2, @Nullable Locale var3) {
      this.maxLines = var1;
      this.locale = var3;
      this.objectiveName = var2;
      this.lines = new Component[var1];
   }

   public void close() {
      this.closed = true;
   }

   public boolean closed() {
      return this.closed;
   }

   public @NotNull Collection<Player> players() {
      return this.closed ? Collections.emptySet() : Collections.unmodifiableSet(this.players);
   }

   public boolean addPlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      return this.players.add(var1);
   }

   public boolean removePlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      return this.players.remove(var1);
   }

   public @Range(
   from = 1L,
   to = 15L
) int maxLines() {
      return this.maxLines;
   }

   public @NotNull String objectiveName() {
      return this.objectiveName;
   }

   public @Nullable Locale locale() {
      return this.locale;
   }

   public void line(int var1, @Nullable ComponentLike var2, @Nullable ScoreFormat var3) {
      this.checkLineBounds(var1);
      this.checkClosed();
      this.lines[var1] = var2 == null ? null : var2.asComponent();
   }

   public void refreshLine(@Range(
   from = 0L,
   to = 2147483646L
) int var1) {
   }

   public @Nullable Component line(int var1) {
      this.checkLineBounds(var1);
      this.checkClosed();
      return this.lines[var1];
   }

   public @NotNull Component title() {
      return this.title;
   }

   public void title(@NotNull ComponentLike var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      this.title = var1.asComponent();
   }

   public void refreshTitle() {
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("NoopSidebar is closed");
      }
   }

   private void checkLineBounds(int var1) {
      if (var1 >= this.maxLines || var1 < 0) {
         throw new IndexOutOfBoundsException("invalid line " + var1);
      }
   }
}
