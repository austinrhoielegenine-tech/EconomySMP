package io.canvasmc.canvas.event;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** Compile-only stand-in for the Canvas server API class. Excluded from the built jar. */
public class PlayerRespawnAsyncEvent extends Event {
   private static final HandlerList HANDLERS = new HandlerList();

   public Player getPlayer() {
      throw new UnsupportedOperationException("stub");
   }

   public void setRespawnLocation(Location location) {
      throw new UnsupportedOperationException("stub");
   }

   @Override
   public HandlerList getHandlers() {
      return HANDLERS;
   }

   public static HandlerList getHandlerList() {
      return HANDLERS;
   }
}
