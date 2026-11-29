package com.zuq3r.core.xyz.refinedev.api.tablist.util;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GlitchFixEvent extends Event implements Cancellable {
   private static final HandlerList handlers = new HandlerList();
   private final Player player;
   private boolean cancelled;

   public GlitchFixEvent(Player var1) {
      super(true);
      this.player = var1;
   }

   public static HandlerList getHandlerList() {
      return handlers;
   }

   public HandlerList getHandlers() {
      return handlers;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }

   @Generated
   public Player getPlayer() {
      return this.player;
   }
}
