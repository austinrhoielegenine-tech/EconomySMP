package com.zuq3r.core.economy.handlers;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.listeners.AnchorListener;
import com.zuq3r.core.economy.listeners.BountyListener;
import com.zuq3r.core.economy.listeners.ChatListener;
import com.zuq3r.core.economy.listeners.CommandListener;
import com.zuq3r.core.economy.listeners.DrillCheckerListener;
import com.zuq3r.core.economy.listeners.EndCrystalListener;
import com.zuq3r.core.economy.listeners.EnderChestListener;
import com.zuq3r.core.economy.listeners.HomeRenameListener;
import com.zuq3r.core.economy.listeners.MobSpawnListener;
import com.zuq3r.core.economy.listeners.PhantomListener;
import com.zuq3r.core.economy.listeners.PortalListener;
import com.zuq3r.core.economy.listeners.ProfileListener;
import com.zuq3r.core.economy.listeners.ScoreboardListener;
import com.zuq3r.core.economy.listeners.SetupListener;
import com.zuq3r.core.economy.listeners.SpawnListener;
import com.zuq3r.core.economy.listeners.TeamListener;
import com.zuq3r.core.economy.listeners.TeleportListener;
import com.zuq3r.core.economy.listeners.WandListener;
import com.zuq3r.core.economy.listeners.canvas.CanvasListener;
import com.zuq3r.core.economy.listeners.custom.AxeTreeChopperListener;
import com.zuq3r.core.economy.listeners.custom.BucketListener;
import com.zuq3r.core.economy.listeners.custom.PickaxeDrillListener;
import com.zuq3r.core.economy.listeners.custom.SellAxeListener;
import com.zuq3r.core.economy.listeners.custom.ShardBoosterListener;
import com.zuq3r.core.economy.listeners.custom.ShovelListener;
import com.zuq3r.core.economy.utils.ServerUtils;
import com.zuq3r.core.economy.utils.menu.ButtonListener;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"},
   d2 = {"Lcom/zuq3r/core/economy/handlers/ListenerHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "Economy"}
)
@SourceDebugExtension({"SMAP\nListenerHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenerHandler.kt\ncom/zuq3r/core/economy/handlers/ListenerHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1869#2,2:56\n*S KotlinDebug\n*F\n+ 1 ListenerHandler.kt\ncom/zuq3r/core/economy/handlers/ListenerHandler\n*L\n50#1:56,2\n*E\n"})
public final class ListenerHandler {
   public ListenerHandler(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      Listener[] var3 = new Listener[]{new ProfileListener(), new ButtonListener(plugin), new TeleportListener(), new TeamListener(), new WandListener(), new BountyListener(), new AxeTreeChopperListener(), new PickaxeDrillListener(), new ChatListener(), new HomeRenameListener(), new CommandListener(), new SellAxeListener(), new ShovelListener(), new MobSpawnListener(), new SpawnListener(), new PhantomListener(), new DrillCheckerListener(), new BucketListener(), new ShardBoosterListener(), new PortalListener()};
      List listeners = CollectionsKt.mutableListOf(var3);
      if (ServerUtils.INSTANCE.isCanvas()) {
         listeners.add(new CanvasListener());
      }

      if (plugin.getScoreboardConfig().getConfig().getBoolean("SCOREBOARD.ENABLED", true)) {
         listeners.add(new ScoreboardListener(plugin.getScoreboardHandler()));
      }

      if (plugin.getMainConfig().getConfig().getBoolean("SETTINGS.SETUP", false)) {
         listeners.add(new SetupListener());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("END-CRYSTAL.ENABLED", false)) {
         listeners.add(new EndCrystalListener());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("RESPAWN-ANCHOR.ENABLED", false)) {
         listeners.add(new AnchorListener());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("ENDER-CHEST.SIX-ROW", false)) {
         listeners.add(new EnderChestListener());
      }

      Iterable $this$forEach$iv = (Iterable)listeners;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Listener it = (Listener)element$iv;
         int var8 = 0;
         plugin.getCUY().getServer().getPluginManager().registerEvents(it, (Plugin)plugin.getCUY());
      }

   }
}
