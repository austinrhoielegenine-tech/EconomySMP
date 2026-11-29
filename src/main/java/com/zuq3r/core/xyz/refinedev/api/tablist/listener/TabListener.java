package com.zuq3r.core.xyz.refinedev.api.tablist.listener;

import lombok.Generated;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scoreboard.Team;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabLayout;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.PacketUtils;

public class TabListener implements Listener {
   private final TablistHandler instance;

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onJoin(PlayerJoinEvent var1) {
      Player var2 = var1.getPlayer();
      if (!this.instance.isIgnore1_7() || !PacketUtils.isLegacyClient(var2)) {
         TabLayout var3 = new TabLayout(var2);
         var3.create();
         var3.setHeaderAndFooter();
         this.instance.getLayoutMapping().put(var2.getUniqueId(), var3);
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onQuit(PlayerQuitEvent var1) {
      Player var2 = var1.getPlayer();
      TabLayout var3 = (TabLayout)this.instance.getLayoutMapping().remove(var2.getUniqueId());
      if (var3 != null) {
         var3.cleanup();
      }

      if (!TablistHandler.isFolia()) {
         Team var4 = var2.getScoreboard().getTeam("rtab");
         if (var4 != null && var2.getScoreboard() != Bukkit.getScoreboardManager().getMainScoreboard()) {
            if (var4.hasEntry(var2.getName())) {
               var4.removeEntry(var2.getName());
            }

            var4.unregister();
         }
      }

   }

   @Generated
   public TabListener(TablistHandler var1) {
      this.instance = var1;
   }
}
