package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line.locale;

import java.util.Collection;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.sidebar.line.SidebarLineHandler;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class PostModernLocaleLine implements LocaleLine {
   private final GlobalLineInfo info;
   private final SidebarLineHandler handler;

   public PostModernLocaleLine(GlobalLineInfo var1, SidebarLineHandler var2) {
      this.info = var1;
      this.handler = var2;
   }

   public @NotNull GlobalLineInfo info() {
      return this.info;
   }

   public void value(@NotNull Component var1) {
   }

   public void updateTeam() {
   }

   public void sendScore(@NotNull Collection<Player> var1) {
      this.handler.localeLineHandler().sidebar().packetAdapter().sendScore(var1, this.info.player(), this.info.objectiveScore(), this.info.value(), this.info.scoreFormat());
   }

   public void show(@NotNull Collection<Player> var1) {
      this.sendScore(var1);
   }

   public void hide(@NotNull Collection<Player> var1) {
      this.handler.localeLineHandler().sidebar().packetAdapter().removeScore(var1, this.info.player());
   }
}
