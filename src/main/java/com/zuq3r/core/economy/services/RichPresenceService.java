package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.utils.apollo.ApolloUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00070\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/zuq3r/core/economy/services/RichPresenceService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "time", "", "init", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nRichPresenceService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichPresenceService.kt\ncom/zuq3r/core/economy/services/RichPresenceService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1869#2,2:40\n*S KotlinDebug\n*F\n+ 1 RichPresenceService.kt\ncom/zuq3r/core/economy/services/RichPresenceService\n*L\n19#1:40,2\n*E\n"})
public final class RichPresenceService {
   @NotNull
   private final EconomyPlugin plugin;
   @NotNull
   private final ConfigurationSection config;
   private final int time;

   public RichPresenceService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      ConfigurationSection var10001 = this.plugin.getMainConfig().getConfig().getConfigurationSection("LUNAR-CLIENT.RICH-PRESENCE");
      if (var10001 == null) {
         throw new IllegalStateException("Rich Presence configuration section not found");
      } else {
         this.config = var10001;
         this.time = this.config.getInt("UPDATE", 1);
      }
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { RichPresenceService.init$lambda$0(this, a0); }, 1L, (long)(20 * this.time * 60));
   }

   private static final void init$lambda$0(RichPresenceService this$0, TaskImplementation it) {
      Collection var10000 = this$0.plugin.getCUY().getServer().getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
      Iterable $this$forEach$iv = (Iterable)var10000;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Player player = (Player)element$iv;
         int var7 = 0;
         String var11 = this$0.config.getString("VARIANT");
         if (var11 != null) {
            String variant = var11;
            String pVariant = this$0.plugin.getCUY().getServer().getPluginManager().getPlugin("PlaceholderAPI") != null ? PlaceholderAPI.setPlaceholders(player, variant) : variant;
            Intrinsics.checkNotNull(pVariant);
            ApolloUtils var12 = ApolloUtils.INSTANCE;
            Intrinsics.checkNotNull(player);
            String var10002 = this$0.config.getString("PLAYER-STATE");
            Intrinsics.checkNotNull(var10002);
            String var10003 = this$0.config.getString("GAME-STATE");
            Intrinsics.checkNotNull(var10003);
            String var10004 = this$0.config.getString("GAME-NAME");
            Intrinsics.checkNotNull(var10004);
            String var10006 = this$0.config.getString("WORLD-NAME");
            Intrinsics.checkNotNull(var10006);
            var12.serverRichPresence(player, var10002, var10003, var10004, pVariant, var10006);
         }
      }

   }
}
