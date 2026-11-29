package com.zuq3r.core.economy.ui.leaderboard.type;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.databases.LeaderboardEntry;
import com.zuq3r.core.economy.managers.LeaderboardManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardOwnButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "type", "", "<init>", "(Ljava/lang/String;)V", "menusConfig", "Lorg/bukkit/configuration/file/FileConfiguration;", "getMenusConfig", "()Lorg/bukkit/configuration/file/FileConfiguration;", "menusConfig$delegate", "Lkotlin/Lazy;", "leaderboardManager", "Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "getLeaderboardManager", "()Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "leaderboardManager$delegate", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nLeaderboardTypeMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeaderboardTypeMenu.kt\ncom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardOwnButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n360#2,7:161\n*S KotlinDebug\n*F\n+ 1 LeaderboardTypeMenu.kt\ncom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardOwnButton\n*L\n142#1:161,7\n*E\n"})
final class LeaderboardOwnButton extends Button {
   @NotNull
   private final String type;
   @NotNull
   private final Lazy menusConfig$delegate;
   @NotNull
   private final Lazy leaderboardManager$delegate;

   public LeaderboardOwnButton(@NotNull String type) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      this.type = type;
      this.menusConfig$delegate = LazyKt.lazy(() -> LeaderboardOwnButton.menusConfig_delegate$lambda$0(this));
      this.leaderboardManager$delegate = LazyKt.lazy(() -> LeaderboardOwnButton.leaderboardManager_delegate$lambda$0(this));
   }

   private final FileConfiguration getMenusConfig() {
      Lazy var1 = this.menusConfig$delegate;
      return (FileConfiguration)var1.getValue();
   }

   private final LeaderboardManager getLeaderboardManager() {
      Lazy var1 = this.leaderboardManager$delegate;
      return (LeaderboardManager)var1.getValue();
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Object var22 = null;
      String var21 = null;
      String var24 = null;
      Object displayType = null;
      Intrinsics.checkNotNullParameter(player, "player");
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var20 = var10000.getProfile(var10001);
      if (var20 == null) {
         return (new ItemBuilder(Material.AIR)).build();
      } else {
         ConfigurationSection buttonSection;
         label103: {
            Profile profile = var20;
            buttonSection = this.getMenusConfig().getConfigurationSection("LEADERBOARDS-MENU.TYPE-MENU.BUTTON");
            switch ($this$indexOfFirst$iv) {
               case "moneyMade":
                var21 = PlayerUtils.INSTANCE.getNicestInteger(profile.getMoneyMade());
                  break label103;
               case "moneySpent":
                var21 = PlayerUtils.INSTANCE.getNicestInteger(profile.getMoneySpent());
                  break label103;
               case "killStreak":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getKillStreak());
                  break label103;
               case "blocksBroken":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getBlocksBroken());
                  break label103;
               case "deaths":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getDeaths());
                  break label103;
               case "blocksPlaced":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getBlocksPlaced());
                  break label103;
               case "shards":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getShards());
                  break label103;
               case "kills":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getKills());
                  break label103;
               case "money":
                var21 = PlayerUtils.INSTANCE.getNicestInteger(profile.getMoney());
                  break label103;
               case "highestKillStreak":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getHighestKillStreak());
                  break label103;
               case "mobsKilled":
                var21 = PlayerUtils.INSTANCE.getNicestInteger((double)profile.getMobsKilled());
                  break label103;
               case "playtime":
                var21 = PlayerUtils.INSTANCE.getPlaytime(profile.getPlayer());
                  break label103;
            }

          var21 = "0";
         }

         String value = var21;
         List leaderboard = this.getLeaderboardManager().getLeaderboardByField(this.type);
         int $i$f$indexOfFirst = 0;
         int index$iv = 0;
         Iterator var10 = leaderboard.iterator();

         while(true) {
            if (!var10.hasNext()) {
             var22 = -1;
               break;
            }

            Object item$iv = var10.next();
            LeaderboardEntry it = (LeaderboardEntry)item$iv;
            int var13 = 0;
            if (Intrinsics.areEqual(it.getUsername(), player.getName())) {
             var22 = index$iv;
               break;
            }

            ++index$iv;
         }

         String positionText;
         label76: {
            int position = var22 + 1;
            positionText = position > 0 ? String.valueOf(position) : "N/A";
            if (buttonSection != null) {
               String var23 = buttonSection.getString("DISPLAY-NAME");
               if (var23 != null) {
                  String var10002 = player.getName();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                var24 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var23, "{player}", var10002, false, 4, (Object)null);
                  if (var24 != null) {
                     break label76;
                  }
               }
            }

          var24 = "&#6BF18D" + player.getName();
         }

         String displayName = var24;
         String var25 = this.getMenusConfig().getString("LEADERBOARDS-MENU.TYPE-NAMES." + this.type);
         if (var25 == null) {
            var25 = this.type;
         }

         label69: {
          displayType = var25;
            if (buttonSection != null) {
               var25 = buttonSection.getString("LORE");
               if (var25 != null) {
                  break label69;
               }
            }

            var25 = "&f" + displayType + ": &7{value} &#6BF18D(#{position})";
         }

         String loreFormat = var25;
         String lore = com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(loreFormat, "{value}", value, false, 4, (Object)null), "{position}", positionText, false, 4, (Object)null), "{type}", displayType, false, 4, (Object)null);
         ItemBuilder var27 = (new ItemBuilder(Material.PLAYER_HEAD)).name(displayName);
         String[] var19 = new String[]{lore};
         return var27.lore(var19).owner(player).data(3).build();
      }
   }

   private static final FileConfiguration menusConfig_delegate$lambda$0(LeaderboardOwnButton this$0) {
      return this$0.getPlugin().getMenusConfig().getConfig();
   }

   private static final LeaderboardManager leaderboardManager_delegate$lambda$0(LeaderboardOwnButton this$0) {
      return this$0.getPlugin().getManagerHandler().getLeaderboardManager();
   }
}
