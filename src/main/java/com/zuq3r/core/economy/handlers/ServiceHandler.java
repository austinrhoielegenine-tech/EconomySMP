package com.zuq3r.core.economy.handlers;

import com.cjcrafter.foliascheduler.util.ServerVersions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.services.AFKService;
import com.zuq3r.core.economy.services.BillfordService;
import com.zuq3r.core.economy.services.BoosterService;
import com.zuq3r.core.economy.services.ClearLagService;
import com.zuq3r.core.economy.services.KeyAllService;
import com.zuq3r.core.economy.services.LeaderboardService;
import com.zuq3r.core.economy.services.RTPZoneService;
import com.zuq3r.core.economy.services.RichPresenceService;
import com.zuq3r.core.economy.services.SaveProfileService;
import com.zuq3r.core.economy.services.ShardsEverywhereService;
import com.zuq3r.core.economy.services.ShardsService;
import com.zuq3r.core.economy.services.TeamViewService;
import com.zuq3r.core.economy.services.TpAutoService;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"},
   d2 = {"Lcom/zuq3r/core/economy/handlers/ServiceHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "Economy"}
)
public final class ServiceHandler {
   public ServiceHandler(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      boolean isFolia = ServerVersions.isFolia();
      String apolloPluginName = isFolia ? "Apollo-Folia" : "Apollo-Bukkit";
      Plugin apolloPlugin = plugin.getCUY().getServer().getPluginManager().getPlugin(apolloPluginName);
      if (apolloPlugin != null) {
         if (plugin.getMainConfig().getConfig().getBoolean("LUNAR-CLIENT.RICH-PRESENCE.ENABLED")) {
            (new RichPresenceService(plugin)).init();
         }

         if (plugin.getMainConfig().getConfig().getBoolean("LUNAR-CLIENT.TEAM-VIEW.ENABLED")) {
            (new TeamViewService(plugin)).init();
         }
      } else {
         CC.INSTANCE.console("&b[Economy] &cLunar-Client modules disabled. Requires '" + apolloPluginName + "' plugin.");
      }

      if (plugin.getMainConfig().getConfig().getBoolean("KEY-ALL.ENABLED")) {
         KeyAllService.INSTANCE.init();
      }

      if (plugin.getMainConfig().getConfig().getBoolean("RTP-ZONE.ENABLED", false)) {
         RTPZoneService.INSTANCE.init();
      }

      if (plugin.getMainConfig().getConfig().getBoolean("CLEAR-LAG.ENABLED")) {
         (new ClearLagService(plugin)).init();
      }

      if (plugin.getMainConfig().getConfig().getBoolean("SHARDS.EVERYWHERE.ENABLED")) {
         (new ShardsEverywhereService(plugin)).init();
      }

      if (plugin.getMainConfig().getConfig().getBoolean("PROFILE.ENABLED", false)) {
         (new SaveProfileService(plugin)).init();
      }

      (new LeaderboardService(plugin)).init();
      (new ShardsService(plugin)).init();
      (new TpAutoService(plugin)).init();
      (new BoosterService(plugin)).init();
      (new AFKService(plugin)).init();
      BillfordService.INSTANCE.init();
   }
}
