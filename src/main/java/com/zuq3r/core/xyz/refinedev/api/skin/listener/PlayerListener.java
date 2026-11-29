package com.zuq3r.core.xyz.refinedev.api.skin.listener;

import lombok.Generated;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import com.zuq3r.core.xyz.refinedev.api.skin.SkinAPI;

public class PlayerListener implements Listener {
   private final SkinAPI api;

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      this.api.clear(var1.getPlayer());
   }

   @Generated
   public PlayerListener(SkinAPI var1) {
      this.api = var1;
   }
}
