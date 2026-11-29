package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line.locale;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line.SidebarLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ModernLocaleLine implements LocaleLine, ImmutableTeamProperties<Component> {
   private final GlobalLineInfo info;
   private final SidebarLineHandler handler;
   private final Collection<String> entries;
   private final TeamDisplayPacketAdapter packetAdapter;

   public ModernLocaleLine(GlobalLineInfo var1, SidebarLineHandler var2) {
      this.info = var1;
      this.handler = var2;
      this.entries = ImmutableList.of(var1.player());
      this.packetAdapter = var1.packetAdapter().createTeamDisplayAdapter(this);
      this.packetAdapter.updateTeamPackets();
   }

   public @NotNull GlobalLineInfo info() {
      return this.info;
   }

   public void value(@NotNull Component var1) {
   }

   public void updateTeam() {
      this.packetAdapter.updateTeamPackets();
      this.packetAdapter.sendProperties(PropertiesPacketType.UPDATE, this.handler.players());
   }

   public void sendScore(@NotNull Collection<Player> var1) {
      this.handler.localeLineHandler().sidebar().packetAdapter().sendScore(var1, this.info.player(), this.info.objectiveScore(), (Component)null, this.info.scoreFormat());
   }

   public void show(@NotNull Collection<Player> var1) {
      this.sendScore(var1);
      this.packetAdapter.sendProperties(PropertiesPacketType.CREATE, var1);
   }

   public void hide(@NotNull Collection<Player> var1) {
      this.handler.localeLineHandler().sidebar().packetAdapter().removeScore(var1, this.info.player());
      this.packetAdapter.removeTeam(var1);
   }

   public @NotNull Collection<String> syncedEntries() {
      return this.entries;
   }

   public @NotNull Component displayName() {
      return Component.empty();
   }

   public @NotNull Component prefix() {
      Component var1 = this.info.value();
      return (Component)(var1 == null ? Component.empty() : var1);
   }

   public @NotNull Component suffix() {
      return Component.empty();
   }
}
