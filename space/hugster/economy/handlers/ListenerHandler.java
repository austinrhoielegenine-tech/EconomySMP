package space.hugster.economy.handlers;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import space.hugster.economy.EconomyPlugin;
import space.hugster.economy.listeners.AnchorListener;
import space.hugster.economy.listeners.BountyListener;
import space.hugster.economy.listeners.ChatListener;
import space.hugster.economy.listeners.CommandListener;
import space.hugster.economy.listeners.DrillCheckerListener;
import space.hugster.economy.listeners.EndCrystalListener;
import space.hugster.economy.listeners.EnderChestListener;
import space.hugster.economy.listeners.HomeRenameListener;
import space.hugster.economy.listeners.MobSpawnListener;
import space.hugster.economy.listeners.PhantomListener;
import space.hugster.economy.listeners.PortalListener;
import space.hugster.economy.listeners.ProfileListener;
import space.hugster.economy.listeners.ScoreboardListener;
import space.hugster.economy.listeners.SetupListener;
import space.hugster.economy.listeners.SpawnListener;
import space.hugster.economy.listeners.TeamListener;
import space.hugster.economy.listeners.TeleportListener;
import space.hugster.economy.listeners.WandListener;
import space.hugster.economy.listeners.canvas.CanvasListener;
import space.hugster.economy.listeners.custom.AxeTreeChopperListener;
import space.hugster.economy.listeners.custom.BucketListener;
import space.hugster.economy.listeners.custom.PickaxeDrillListener;
import space.hugster.economy.listeners.custom.SellAxeListener;
import space.hugster.economy.listeners.custom.ShardBoosterListener;
import space.hugster.economy.listeners.custom.ShovelListener;
import space.hugster.economy.utils.ServerUtils;
import space.hugster.economy.utils.menu.ButtonListener;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"},
   d2 = {"Lspace/hugster/economy/handlers/ListenerHandler;", "", "plugin", "Lspace/hugster/economy/EconomyPlugin;", "<init>", "(Lspace/hugster/economy/EconomyPlugin;)V", "Economy"}
)
@SourceDebugExtension({"SMAP\nListenerHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenerHandler.kt\nspace/hugster/economy/handlers/ListenerHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1869#2,2:56\n*S KotlinDebug\n*F\n+ 1 ListenerHandler.kt\nspace/hugster/economy/handlers/ListenerHandler\n*L\n50#1:56,2\n*E\n"})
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
