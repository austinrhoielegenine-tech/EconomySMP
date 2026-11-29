package com.zuq3r.core;

import com.github.retrooper.packetevents.PacketEvents;
import com.zuq3r.core.utils.ResourceManager;
import org.bukkit.plugin.java.JavaPlugin;
import com.zuq3r.core.economy.EconomyPlugin;

public final class CuyPlugin extends JavaPlugin {
   public static CuyPlugin INSTANCE;
   public static final CuyPlugin$Companion Companion = new CuyPlugin$Companion();
   private CuyLoader cuyLoader;

   public void onLoad() {
      INSTANCE = this;
   }

   public void onEnable() {
      INSTANCE = this;
      this.saveDefaultConfig();
      ResourceManager.copyResources(this, "economy");
      EconomyPlugin var1 = new EconomyPlugin();
      this.cuyLoader = var1;
      var1.packetEventsAPI = PacketEvents.getAPI();
      var1.onEnable();
   }

   public void onDisable() {
      CuyLoader var10000 = this.cuyLoader;
      if (var10000 != null) {
         var10000.onDisable();
      }

   }
}
