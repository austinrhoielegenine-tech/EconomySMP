package com.zuq3r.core.economy.handlers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.luckperms.api.LuckPerms;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.ServicesManager;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.progress.LevelSystem;
import com.zuq3r.core.economy.metrics.bukkit.Metrics;
import com.zuq3r.core.economy.placeholder.EconomyPlaceholder;
import com.zuq3r.core.economy.providers.ScoreboardProvider;
import com.zuq3r.core.economy.providers.TablistProvider;
import com.zuq3r.core.economy.sell.SellServiceManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.menu.Menu;
import com.zuq3r.core.economy.utils.worth.WorthCache;
import com.zuq3r.core.economy.vault.MoneyCurrency;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.ScoreboardHandler;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/handlers/MiscHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "placeholder", "", "luckperms", "vault", "setupEconomy", "", "Economy"}
)
public final class MiscHandler {
   @NotNull
   private final EconomyPlugin plugin;

   public MiscHandler(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      this.plugin = plugin;
      this.placeholder();
      this.vault();
      if (Utilities.INSTANCE.isLuckPerms()) {
         this.luckperms();
      }

      if (this.plugin.getScoreboardConfig().getConfig().getBoolean("SCOREBOARD.ENABLED", true)) {
         try {
            ScoreboardLibrary var10000 = ScoreboardLibrary.loadScoreboardLibrary((Plugin)this.plugin.getCUY());
            Intrinsics.checkNotNullExpressionValue(var10000, "loadScoreboardLibrary(...)");
            ScoreboardLibrary scoreboardLibrary = var10000;
            this.plugin.getCUY().getServer().getServicesManager().register(ScoreboardLibrary.class, scoreboardLibrary, (Plugin)this.plugin.getCUY(), ServicePriority.Normal);
         } catch (Exception e) {
            CC.INSTANCE.console("&b[Economy] &cFailed to load ScoreboardLibrary: " + e.getMessage());
         }

         this.plugin.setScoreboardHandler(new ScoreboardHandler(this.plugin.getCUY(), new ScoreboardProvider()));
         this.plugin.getScoreboardHandler().init();
      }

      if (this.plugin.getMainConfig().getConfig().getBoolean("TABLIST.ENABLED")) {
         this.plugin.setTablistHandler(new TablistHandler(this.plugin.getCUY()));
         this.plugin.getTablistHandler().init(this.plugin.getPacketEventsAPI());
         this.plugin.getTablistHandler().setupSkinCache(this.plugin.getSkinAPI());
         this.plugin.getTablistHandler().registerAdapter(new TablistProvider(), 40L);
      }

      SellServiceManager.Companion.getInstance();
      Menu.Companion.init();
      WorthCache.INSTANCE.loadCache();
      LevelSystem.INSTANCE.init();
      new Metrics(this.plugin.getCUY(), 27091);
   }

   private final void placeholder() {
      if (this.plugin.getCUY().getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
         EconomyPlaceholder placeholder = new EconomyPlaceholder();
         placeholder.register();
      } else {
         CC.INSTANCE.console("&b[Economy] &cPlaceholderAPI not found.");
      }

   }

   private final void luckperms() {
      try {
         RegisteredServiceProvider provider = this.plugin.getCUY().getServer().getServicesManager().getRegistration(LuckPerms.class);
         if (provider != null) {
            EconomyPlugin var10000 = this.plugin;
            Object var10001 = provider.getProvider();
            Intrinsics.checkNotNullExpressionValue(var10001, "getProvider(...)");
            var10000.setLuckPerms((LuckPerms)var10001);
            CC.INSTANCE.console("&b[Economy] &aSuccessfully hooked into LuckPerms!");
         } else {
            CC.INSTANCE.console("&b[Economy] &cFailed to hook into LuckPerms: Service provider not found.");
         }
      } catch (Exception e) {
         CC.INSTANCE.console("&b[Economy] &cError while hooking into LuckPerms: " + e.getMessage());
      }

   }

   private final void vault() {
      this.plugin.setMoneyCurrency(new MoneyCurrency());
      ServicesManager var10000 = this.plugin.getCUY().getServer().getServicesManager();
      Intrinsics.checkNotNullExpressionValue(var10000, "getServicesManager(...)");
      ServicesManager provider = var10000;
      provider.register(Economy.class, this.plugin.getMoneyCurrency(), (Plugin)this.plugin.getCUY(), ServicePriority.Highest);
      this.setupEconomy();
   }

   private final boolean setupEconomy() {
      RegisteredServiceProvider rsp = this.plugin.getCUY().getServer().getServicesManager().getRegistration(Economy.class);
      if (rsp != null) {
         this.plugin.setEconomy((Economy)rsp.getProvider());
         return true;
      } else {
         return false;
      }
   }
}
