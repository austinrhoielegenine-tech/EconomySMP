package com.zuq3r.core.economy.placeholder;

import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.databases.LeaderboardEntry;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.managers.BountyManager;
import com.zuq3r.core.economy.managers.LeaderboardManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.services.BillfordService;
import com.zuq3r.core.economy.services.KeyAllService;
import com.zuq3r.core.economy.services.RTPZoneService;
import com.zuq3r.core.economy.utils.NumberUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/zuq3r/core/economy/placeholder/EconomyPlaceholder;", "Lme/clip/placeholderapi/expansion/PlaceholderExpansion;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "getIdentifier", "", "getAuthor", "getVersion", "canRegister", "", "persist", "leaderboardFields", "", "onPlaceholderRequest", "player", "Lorg/bukkit/entity/Player;", "params", "Economy"}
)
public final class EconomyPlaceholder extends PlaceholderExpansion {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(EconomyPlaceholder::plugin_delegate$lambda$0);
   @NotNull
   private final List<String> leaderboardFields;

   public EconomyPlaceholder() {
      String[] var1 = new String[]{"shards", "money", "playtime", "kills", "deaths", "killStreak", "highestKillStreak", "blocksPlaced", "blocksBroken", "mobsKilled", "moneySpent", "moneyMade"};
      this.leaderboardFields = CollectionsKt.listOf(var1);
   }

   private final EconomyPlugin economyPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public String getIdentifier() {
      return "economy";
   }

   @NotNull
   public String getAuthor() {
      return "hugster";
   }

   @NotNull
   public String getVersion() {
      return "1.0";
   }

   public boolean canRegister() {
      return true;
   }

   public boolean persist() {
      return true;
   }

   @Nullable
   public String onPlaceholderRequest(@Nullable Player player, @NotNull String params) {
      Intrinsics.checkNotNullParameter(params, "params");
      if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(params, "players_", false, 2, (Object)null)) {
         String var26 = params.substring(8);
         Intrinsics.checkNotNullExpressionValue(var26, "substring(...)");
         String worldName = var26;
         World var27 = Bukkit.getWorld(worldName);
         if (var27 == null) {
            return "0";
         } else {
            World world = var27;
            return String.valueOf(world.getPlayers().size());
         }
      } else if (Intrinsics.areEqual(params, "keyall_countdown")) {
         return KeyAllService.INSTANCE.countdown();
      } else if (Intrinsics.areEqual(params, "rtp_countdown")) {
         return RTPZoneService.INSTANCE.countdown();
      } else if (Intrinsics.areEqual(params, "billford_countdown")) {
         return BillfordService.INSTANCE.getCountdown();
      } else if (Intrinsics.areEqual(params, "billford_current")) {
         return String.valueOf(this.economyPlugin().getBillfordConfig().getConfig().getInt("CURRENT", 1));
      } else {
         for(String field : this.leaderboardFields) {
            for(int i = 1; i < 11; ++i) {
               if (Intrinsics.areEqual(params, "lb_" + field + "_" + i + "_name")) {
                  LeaderboardEntry entry = (LeaderboardEntry)CollectionsKt.getOrNull(this.economyPlugin().getManagerHandler().getLeaderboardManager().getLeaderboardByField(field), i - 1);
                  String var16;
                  if (entry != null) {
                     var16 = entry.getUsername();
                     if (var16 != null) {
                        return var16;
                     }
                  }

                  var16 = "&cN/A";
                  return var16;
               }

               if (Intrinsics.areEqual(params, "lb_" + field + "_" + i + "_value")) {
                  Object value;
                  String var10000;
                  label296: {
                     LeaderboardEntry entry = (LeaderboardEntry)CollectionsKt.getOrNull(this.economyPlugin().getManagerHandler().getLeaderboardManager().getLeaderboardByField(field), i - 1);
                     value = entry != null ? entry.getValue() : null;
                     switch (field) {
                        case "moneyMade":
                        case "moneySpent":
                        case "shards":
                           var10000 = PlayerUtils.INSTANCE.getNicestInteger(NumberUtils.INSTANCE.toSafeDouble(value));
                           return var10000;
                        case "money":
                     }

                     if (value != null) {
                        var10000 = value.toString();
                        if (var10000 != null) {
                           return var10000;
                        }
                     }

                     var10000 = "&cN/A";
                     return var10000;
                  }

                  var10000 = PlayerUtils.INSTANCE.getNicestInteger(NumberUtils.INSTANCE.toSafeDouble(value));
                  return var10000;
               }
            }
         }

         if (player == null) {
            return "";
         } else {
            ProfileManager var17 = this.economyPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var18 = var17.getProfile(var10001);
            if (var18 == null) {
               return "";
            } else {
               Profile profile = var18;
               TeamManager var19 = this.economyPlugin().getManagerHandler().getTeamManager();
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Team team = var19.getTeam(var10001);
               String var21;
               switch (params) {
                  case "nicestShards":
                     var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getShards());
                     return var21;
                  case "moneyMade":
                     var21 = PlayerUtils.INSTANCE.getNicestInteger(profile.getMoneyMade());
                     return var21;
                  case "moneySpent":
                     var21 = PlayerUtils.INSTANCE.getNicestInteger(profile.getMoneySpent());
                     return var21;
                  case "killStreak":
                     var21 = String.valueOf(profile.getKillStreak());
                     return var21;
                  case "blocksBroken":
                     var21 = String.valueOf(profile.getBlocksBroken());
                     return var21;
                  case "bounty":
                     BountyManager var22 = this.economyPlugin().getManagerHandler().getBountyManager();
                     String var30 = player.getUniqueId().toString();
                     Intrinsics.checkNotNullExpressionValue(var30, "toString(...)");
                     Bounty bounty = var22.getBounty(var30);
                     var21 = PlayerUtils.INSTANCE.getNicestInteger(bounty != null ? bounty.getPrice() : (double)0.0F);
                     return var21;
                  case "deaths":
                     var21 = String.valueOf(profile.getDeaths());
                     return var21;
                  case "blocksPlaced":
                     var21 = String.valueOf(profile.getBlocksPlaced());
                     return var21;
                  case "shards":
                     var21 = String.valueOf(profile.getShards());
                     return var21;
                  case "username":
                     var21 = profile.getUsername();
                     return var21;
                  case "ping":
                     var21 = String.valueOf(player.getPing());
                     return var21;
                  case "team":
                     if (team != null) {
                        var21 = team.getName();
                        if (var21 != null) {
                           return var21;
                        }
                     }

                     var21 = "&cN/A";
                     return var21;
                     break;
                  case "kills":
                     var21 = String.valueOf(profile.getKills());
                     return var21;
                  case "money":
                     var21 = String.valueOf(profile.getMoney());
                     return var21;
                  case "nicestMoney":
                     var21 = PlayerUtils.INSTANCE.getNicestInteger(profile.getMoney());
                     return var21;
                  case "highestKillStreak":
                     var21 = String.valueOf(profile.getHighestKillStreak());
                     return var21;
                  case "mobsKilled":
                     var21 = String.valueOf(profile.getMobsKilled());
                     return var21;
                  case "playtime":
                     var21 = PlayerUtils.INSTANCE.getPlaytime(player);
                     return var21;
                  case "booster_countdown":
                     BoosterManager var20 = this.economyPlugin().getManagerHandler().getBoosterManager();
                     var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     var21 = var20.getCountdown(var10001);
                     return var21;
               }

               if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(params, "rank_", false, 2, (Object)null)) {
                  var21 = params.substring(5);
                  Intrinsics.checkNotNullExpressionValue(var21, "substring(...)");
                  String field = var21;
                  if (this.leaderboardFields.contains(field)) {
                     LeaderboardManager var24 = this.economyPlugin().getManagerHandler().getLeaderboardManager();
                     var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     var21 = String.valueOf(var24.getRank(var10001, field));
                  } else {
                     var21 = "?";
                  }

                  return var21;
               } else {
                  var21 = null;
                  return var21;
               }
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
