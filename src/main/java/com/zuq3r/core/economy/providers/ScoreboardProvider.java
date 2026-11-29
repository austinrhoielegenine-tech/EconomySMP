package com.zuq3r.core.economy.providers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.services.KeyAllService;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.adapter.ScoreboardAdapter;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.component.TitleComponent;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u0014\u0010\u001a\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001c"},
   d2 = {"Lcom/zuq3r/core/economy/providers/ScoreboardProvider;", "Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/adapter/ScoreboardAdapter;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "hasPlaceholderAPI", "", "getHasPlaceholderAPI", "()Z", "hasPlaceholderAPI$delegate", "getLineUpdateTicks", "", "player", "Lorg/bukkit/entity/Player;", "getTitle", "Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/component/TitleComponent;", "getLines", "", "", "formatLine", "line", "applyPlaceholders", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nScoreboardProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScoreboardProvider.kt\ncom/zuq3r/core/economy/providers/ScoreboardProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n1563#2:110\n1634#2,3:111\n1374#2:114\n1460#2,5:115\n1563#2:120\n1634#2,3:121\n*S KotlinDebug\n*F\n+ 1 ScoreboardProvider.kt\ncom/zuq3r/core/economy/providers/ScoreboardProvider\n*L\n30#1:110\n30#1:111,3\n71#1:114\n71#1:115,5\n108#1:120\n108#1:121,3\n*E\n"})
public final class ScoreboardProvider implements ScoreboardAdapter {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ScoreboardProvider::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy hasPlaceholderAPI$delegate = LazyKt.lazy(() -> ScoreboardProvider.hasPlaceholderAPI_delegate$lambda$0(this));

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final boolean getHasPlaceholderAPI() {
      Lazy var1 = this.hasPlaceholderAPI$delegate;
      return (Boolean)var1.getValue();
   }

   public int getLineUpdateTicks(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.getPlugin().getScoreboardConfig().getConfig().getInt("SCOREBOARD.TITLE-UPDATE-TICKS", 2);
   }

   @NotNull
   public TitleComponent getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      FileConfiguration config = this.getPlugin().getScoreboardConfig().getConfig();
      List var10000 = config.getStringList("SCOREBOARD.TITLE");
      Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      List titleLines = var10000;
      if (this.getHasPlaceholderAPI()) {
         Iterable $this$map$iv = (Iterable)titleLines;
         int $i$f$map = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
         int $i$f$mapTo = 0;

         for(Object item$iv$iv : $this$map$iv) {
            String it = (String)item$iv$iv;
            int var13 = 0;
            destination$iv$iv.add(PlaceholderAPI.setPlaceholders(player, it));
         }

         var10000 = (List)destination$iv$iv;
      } else {
         var10000 = titleLines;
      }

      List lines = var10000;
      if (lines.size() == 1) {
         return new TitleComponent((String)CollectionsKt.first(lines));
      } else {
         int ticks = config.getInt("SCOREBOARD.TITLE-UPDATE-TICKS", 2);
         return new TitleComponent(CollectionsKt.toList((Iterable)lines), ticks, ticks);
      }
   }

   @NotNull
   public List<String> getLines(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var25 = var10000.getProfile(var10001);
      if (var25 == null) {
         return (List)(new ArrayList());
      } else {
         Profile profile = var25;
         if (!profile.getSettings().getShowScoreboard()) {
            return (List)(new ArrayList());
         } else {
            List var26 = this.getPlugin().getScoreboardConfig().getConfig().getStringList("SCOREBOARD.LINES");
            Intrinsics.checkNotNullExpressionValue(var26, "getStringList(...)");
            List configLines = var26;
            TeamManager var27 = this.getPlugin().getManagerHandler().getTeamManager();
            var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Team team = var27.getTeam(var10001);
            BoosterManager var28 = this.getPlugin().getManagerHandler().getBoosterManager();
            var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Booster booster = var28.getBooster(var10001);
            boolean isBoosted = booster != null && booster.getActive();
            String var29;
            if (team != null) {
               int var10 = 0;
               String var11 = this.getPlugin().getScoreboardConfig().getConfig().getString("SCOREBOARD.TEAM");
               if (var11 != null) {
                  String var10002 = team.getName();
                  if (var10002 == null) {
                     var10002 = "&cN/A";
                  }

                  var29 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var11, "%economy_team%", var10002, false, 4, (Object)null);
               } else {
                  var29 = null;
               }
            } else {
               var29 = null;
            }

            String teamLine = var29;
            if (isBoosted) {
               label50: {
                  BoosterManager var30 = this.getPlugin().getManagerHandler().getBoosterManager();
                  var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  String countdown = var30.getCountdown(var10001);
                  String $i$f$flatMap = this.getPlugin().getScoreboardConfig().getConfig().getString("SCOREBOARD.SHARD-BOOSTER");
                  if ($i$f$flatMap != null) {
                     String var24 = com.zuq3r.core.economy.utils.KtDefaults.replace$default($i$f$flatMap, "%economy_booster_countdown%", countdown, false, 4, (Object)null);
                     if (var24 != null) {
                        var29 = var24;
                        break label50;
                     }
                  }

                  var29 = "&#A303F9⚡ &fBooster &#A303F9" + countdown + "     ";
               }
            } else {
               var29 = null;
            }

            String boosterLine = var29;
            Iterable countdown = (Iterable)configLines;
            int $i$f$flatMap = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList());
            int $i$f$flatMapTo = 0;

            for(Object element$iv$iv : countdown) {
               String line = (String)element$iv$iv;
               int var17 = 0;
               Intrinsics.checkNotNull(line);
               String var18 = StringsKt.trim((CharSequence)line).toString();
               Iterable list$iv$iv = (Iterable)(Intrinsics.areEqual(var18, "{team}") ? CollectionsKt.listOfNotNull(teamLine) : (Intrinsics.areEqual(var18, "{shard_booster}") ? CollectionsKt.listOfNotNull(boosterLine) : CollectionsKt.listOf(this.formatLine(player, line))));
               CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }

            return this.applyPlaceholders((List)destination$iv$iv, player);
         }
      }
   }

   private final String formatLine(Player player, String line) {
      String var9 = null;
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var6 = var10000.getProfile(var10001);
      if (var6 == null) {
         return "";
      } else {
         String var13;
         label14: {
            Profile profile = var6;
            TeamManager var7 = this.getPlugin().getManagerHandler().getTeamManager();
            var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Team team = var7.getTeam(var10001);
            var13 = player.getName();
            Intrinsics.checkNotNullExpressionValue(var13, "getName(...)");
            String var8 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "%player_name%", var13, false, 4, (Object)null);
            var13 = player.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(var13, "getDisplayName(...)");
          var9 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var8, "%player_displayname%", var13, false, 4, (Object)null), "%economy_nicestMoney%", PlayerUtils.INSTANCE.getNicestInteger(profile.getMoney()), false, 4, (Object)null), "%economy_shards%", String.valueOf(profile.getShards()), false, 4, (Object)null), "%economy_kills%", String.valueOf(profile.getKills()), false, 4, (Object)null), "%economy_deaths%", String.valueOf(profile.getDeaths()), false, 4, (Object)null), "%economy_keyall_countdown%", KeyAllService.INSTANCE.countdown(), false, 4, (Object)null), "%economy_playtime%", PlayerUtils.INSTANCE.getPlaytime(player), false, 4, (Object)null), "%economy_ping%", String.valueOf(player.getPing()), false, 4, (Object)null);
            if (team != null) {
               var13 = team.getName();
               if (var13 != null) {
                  break label14;
               }
            }

            var13 = "&cN/A";
         }

         String var10 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var9, "%economy_team%", var13, false, 4, (Object)null);
         BoosterManager var14 = this.getPlugin().getManagerHandler().getBoosterManager();
         UUID var10003 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10003, "getUniqueId(...)");
         String formatLine = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10, "%economy_booster_countdown%", var14.getCountdown(var10003), false, 4, (Object)null);
         return formatLine;
      }
   }

   private final String applyPlaceholders(String $this$applyPlaceholders, Player player) {
      String var10000;
      if (this.getHasPlaceholderAPI()) {
         var10000 = PlaceholderAPI.setPlaceholders(player, $this$applyPlaceholders);
         Intrinsics.checkNotNullExpressionValue(var10000, "setPlaceholders(...)");
      } else {
         var10000 = $this$applyPlaceholders;
      }

      return var10000;
   }

   private final List<String> applyPlaceholders(List<String> $this$applyPlaceholders, Player player) {
      Iterable $this$map$iv = (Iterable)$this$applyPlaceholders;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var11 = 0;
         destination$iv$iv.add(this.applyPlaceholders(it, player));
      }

      return CollectionsKt.toMutableList((Collection)((List)destination$iv$iv));
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final boolean hasPlaceholderAPI_delegate$lambda$0(ScoreboardProvider this$0) {
      return this$0.getPlugin().getCUY().getServer().getPluginManager().getPlugin("PlaceholderAPI") != null;
   }
}
