package com.zuq3r.core.economy.handlers;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProviders;
import com.zuq3r.core.revxrsal.commands.bukkit.BukkitLamp;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.EconomyCommand;
import com.zuq3r.core.economy.commands.admin.BountyManagerCommand;
import com.zuq3r.core.economy.commands.admin.MoneyManagerCommand;
import com.zuq3r.core.economy.commands.admin.ProfileManagerCommand;
import com.zuq3r.core.economy.commands.admin.ShardManagerCommand;
import com.zuq3r.core.economy.commands.admin.TeamManagerCommand;
import com.zuq3r.core.economy.commands.admin.WarpManagerCommand;
import com.zuq3r.core.economy.commands.bounty.BountyCommand;
import com.zuq3r.core.economy.commands.cuboid.CuboidCommand;
import com.zuq3r.core.economy.commands.player.AfkCommand;
import com.zuq3r.core.economy.commands.player.BalanceCommand;
import com.zuq3r.core.economy.commands.player.BillfordCommand;
import com.zuq3r.core.economy.commands.player.EnderChestSeeCommand;
import com.zuq3r.core.economy.commands.player.FindPlayerCommand;
import com.zuq3r.core.economy.commands.player.HomeCommand;
import com.zuq3r.core.economy.commands.player.LeaderboardCommand;
import com.zuq3r.core.economy.commands.player.NightVisionCommand;
import com.zuq3r.core.economy.commands.player.PhantomCommand;
import com.zuq3r.core.economy.commands.player.RtpCommand;
import com.zuq3r.core.economy.commands.player.RulesCommand;
import com.zuq3r.core.economy.commands.player.SellCommand;
import com.zuq3r.core.economy.commands.player.SellMultiplierCommand;
import com.zuq3r.core.economy.commands.player.ServerInfoCommand;
import com.zuq3r.core.economy.commands.player.SettingsCommand;
import com.zuq3r.core.economy.commands.player.ShardPayCommand;
import com.zuq3r.core.economy.commands.player.ShardsCommand;
import com.zuq3r.core.economy.commands.player.ShopCommand;
import com.zuq3r.core.economy.commands.player.SocialCommand;
import com.zuq3r.core.economy.commands.player.SpawnCommand;
import com.zuq3r.core.economy.commands.player.StatsCommand;
import com.zuq3r.core.economy.commands.player.TpAutoCommand;
import com.zuq3r.core.economy.commands.player.TpaCommand;
import com.zuq3r.core.economy.commands.portal.PortalCommand;
import com.zuq3r.core.economy.commands.staff.SpawnStashCommand;
import com.zuq3r.core.economy.commands.suggestions.AvailableHomeSuggestions;
import com.zuq3r.core.economy.commands.suggestions.AvailableToolsSuggestions;
import com.zuq3r.core.economy.commands.suggestions.AvailableWarpSuggestions;
import com.zuq3r.core.economy.commands.suggestions.OnlinePlayerSuggestions;
import com.zuq3r.core.economy.commands.suggestions.ProfileStatsSuggestions;
import com.zuq3r.core.economy.commands.suggestions.WorthItemSuggestions;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableHomes;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableTools;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableWarp;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.commands.suggestions.annotations.ProfileStats;
import com.zuq3r.core.economy.commands.suggestions.annotations.WorthItem;
import com.zuq3r.core.economy.commands.team.TeamCommand;
import com.zuq3r.core.economy.commands.warp.WarpCommand;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/handlers/CommandHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "lamp", "Lcom/zuq3r/core/revxrsal/commands/Lamp;", "Lcom/zuq3r/core/revxrsal/commands/bukkit/actor/BukkitCommandActor;", "Economy"}
)
@SourceDebugExtension({"SMAP\nCommandHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandHandler.kt\ncom/zuq3r/core/economy/handlers/CommandHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1869#2,2:206\n*S KotlinDebug\n*F\n+ 1 CommandHandler.kt\ncom/zuq3r/core/economy/handlers/CommandHandler\n*L\n202#1:206,2\n*E\n"})
public final class CommandHandler {
   @NotNull
   private final Lamp<BukkitCommandActor> lamp;

   public CommandHandler(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      Lamp var10001 = BukkitLamp.builder(plugin.getCUY()).suggestionProviders(CommandHandler::lamp$lambda$0).build();
      Intrinsics.checkNotNullExpressionValue(var10001, "build(...)");
      this.lamp = var10001;
      Iterable $this$forEach$iv = new Object[]{new EconomyCommand(), new MoneyManagerCommand(), new BalanceCommand(), new ShardManagerCommand(), new ProfileManagerCommand(), new TeamManagerCommand(), new WarpManagerCommand(), new BountyManagerCommand()};
      List commands = CollectionsKt.mutableListOf($this$forEach$iv);
      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.BOUNTY", true)) {
         commands.add(new BountyCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.WARP", true)) {
         commands.add(new WarpCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.TEAM", true)) {
         commands.add(new TeamCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.CUBOID", true)) {
         commands.add(new CuboidCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.PORTAL", true)) {
         commands.add(new PortalCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.AFK", true)) {
         commands.add(new AfkCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SHARDS", true)) {
         commands.add(new ShardsCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.BILLFORD", true)) {
         commands.add(new BillfordCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.HOME", true)) {
         commands.add(new HomeCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.LEADERBOARDS", true)) {
         commands.add(new LeaderboardCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SHARDPAY", false)) {
         commands.add(new ShardPayCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.NIGHT-VISION", true)) {
         commands.add(new NightVisionCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.PHANTOM", true)) {
         commands.add(new PhantomCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.RTP", true)) {
         commands.add(new RtpCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SELL", true)) {
         commands.add(new SellCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SETTINGS", true)) {
         commands.add(new SettingsCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SHOP", true)) {
         commands.add(new ShopCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SOCIAL", true)) {
         commands.add(new SocialCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SPAWN", true)) {
         commands.add(new SpawnCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.STATS", true)) {
         commands.add(new StatsCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.TPA", true)) {
         commands.add(new TpaCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.TPAUTO", true)) {
         commands.add(new TpAutoCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.RULES", true)) {
         commands.add(new RulesCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.HELP", true)) {
         commands.add(new ServerInfoCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.FINDPLAYER", true)) {
         commands.add(new FindPlayerCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.ENDERCHEST-SEE", true)) {
         commands.add(new EnderChestSeeCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("COMMANDS.SPAWN-STASH", true)) {
         commands.add(new SpawnStashCommand());
      }

      if (plugin.getMainConfig().getConfig().getBoolean("SETTINGS.SELL-MULTIPLIER", true)) {
         commands.add(new SellMultiplierCommand());
      }

      if (plugin.getRtpConfig().getConfig().getBoolean("ENABLED", false)) {
         commands.add(new RtpCommand());
      }

      $this$forEach$iv = (Iterable)commands;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         int var8 = 0;
         Lamp var10000 = this.lamp;
         Object[] var9 = new Object[]{element$iv};
         var10000.register(var9);
      }

   }

   private static final void lamp$lambda$0(SuggestionProviders.Builder providers) {
      providers.addProviderFactory(SuggestionProvider.Factory.forAnnotation(OnlinePlayers.class, CommandHandler::lamp$lambda$0$0));
      providers.addProviderFactory(SuggestionProvider.Factory.forAnnotation(AvailableHomes.class, CommandHandler::lamp$lambda$0$1));
      providers.addProviderFactory(SuggestionProvider.Factory.forAnnotation(AvailableWarp.class, CommandHandler::lamp$lambda$0$2));
      providers.addProviderFactory(SuggestionProvider.Factory.forAnnotation(WorthItem.class, CommandHandler::lamp$lambda$0$3));
      providers.addProviderFactory(SuggestionProvider.Factory.forAnnotation(AvailableTools.class, CommandHandler::lamp$lambda$0$4));
      providers.addProviderFactory(SuggestionProvider.Factory.forAnnotation(ProfileStats.class, CommandHandler::lamp$lambda$0$5));
   }

   private static final SuggestionProvider lamp$lambda$0$0(OnlinePlayers it) {
      return OnlinePlayerSuggestions.INSTANCE.getProvider();
   }

   private static final SuggestionProvider lamp$lambda$0$1(AvailableHomes it) {
      return AvailableHomeSuggestions.INSTANCE.getProvider();
   }

   private static final SuggestionProvider lamp$lambda$0$2(AvailableWarp it) {
      return AvailableWarpSuggestions.INSTANCE.getProvider();
   }

   private static final SuggestionProvider lamp$lambda$0$3(WorthItem it) {
      return WorthItemSuggestions.INSTANCE.getProvider();
   }

   private static final SuggestionProvider lamp$lambda$0$4(AvailableTools it) {
      return AvailableToolsSuggestions.INSTANCE.getProvider();
   }

   private static final SuggestionProvider lamp$lambda$0$5(ProfileStats it) {
      return ProfileStatsSuggestions.INSTANCE.getProvider();
   }
}
