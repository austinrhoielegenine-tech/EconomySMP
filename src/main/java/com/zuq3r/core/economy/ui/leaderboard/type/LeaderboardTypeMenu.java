package com.zuq3r.core.economy.ui.leaderboard.type;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.databases.LeaderboardEntry;
import com.zuq3r.core.economy.managers.LeaderboardManager;
import com.zuq3r.core.economy.utils.NumberUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.pagination.PaginatedMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardTypeMenu;", "Lcom/zuq3r/core/economy/utils/menu/pagination/PaginatedMenu;", "type", "", "<init>", "(Ljava/lang/String;)V", "leaderboardManager", "Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "getLeaderboardManager", "()Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "leaderboardManager$delegate", "Lkotlin/Lazy;", "menusConfig", "Lorg/bukkit/configuration/file/FileConfiguration;", "getMenusConfig", "()Lorg/bukkit/configuration/file/FileConfiguration;", "menusConfig$delegate", "getPrePaginatedTitle", "player", "Lorg/bukkit/entity/Player;", "getDisplayTypeName", "getAllPagesButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getGlobalButtons", "formatValue", "value", "", "getMaxItemsPerPage", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nLeaderboardTypeMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeaderboardTypeMenu.kt\ncom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardTypeMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1878#2,3:161\n*S KotlinDebug\n*F\n+ 1 LeaderboardTypeMenu.kt\ncom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardTypeMenu\n*L\n38#1:161,3\n*E\n"})
public final class LeaderboardTypeMenu extends PaginatedMenu {
   @NotNull
   private final String type;
   @NotNull
   private final Lazy leaderboardManager$delegate;
   @NotNull
   private final Lazy menusConfig$delegate;

   public LeaderboardTypeMenu(@NotNull String type) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      this.type = type;
      this.leaderboardManager$delegate = LazyKt.lazy(() -> LeaderboardTypeMenu.leaderboardManager_delegate$lambda$0(this));
      this.menusConfig$delegate = LazyKt.lazy(() -> LeaderboardTypeMenu.menusConfig_delegate$lambda$0(this));
   }

   private final LeaderboardManager getLeaderboardManager() {
      Lazy var1 = this.leaderboardManager$delegate;
      return (LeaderboardManager)var1.getValue();
   }

   private final FileConfiguration getMenusConfig() {
      Lazy var1 = this.menusConfig$delegate;
      return (FileConfiguration)var1.getValue();
   }

   @NotNull
   public String getPrePaginatedTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String configTitle = this.getMenusConfig().getString("LEADERBOARDS-MENU.TYPE-MENU.TITLE");
      String displayType = this.getDisplayTypeName(this.type);
      String var10000;
      if (configTitle != null) {
         var10000 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(configTitle, "{type}", displayType, false, 4, (Object)null);
         if (var10000 != null) {
            return var10000;
         }
      }

      var10000 = "&8Most " + displayType;
      return var10000;
   }

   private final String getDisplayTypeName(String type) {
      String var10000 = this.getMenusConfig().getString("LEADERBOARDS-MENU.TYPE-NAMES." + type);
      if (var10000 == null) {
         var10000 = type;
      }

      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getAllPagesButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      int index = 0;
      List leaderboard = this.getLeaderboardManager().getLeaderboardByField(this.type);
      Iterable $this$forEachIndexed$iv = (Iterable)leaderboard;
      int $i$f$forEachIndexed = 0;
      int index$iv = 0;

      for(Object item$iv : $this$forEachIndexed$iv) {
         int position = index$iv++;
         if (position < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         LeaderboardEntry entry = (LeaderboardEntry)item$iv;
         int var13 = 0;
         int var15 = index++;
         Integer var17 = var15;
         LeaderboardHeadButton var16 = new LeaderboardHeadButton(entry.getUuid(), entry.getUsername(), this.formatValue(entry.getValue()), position + 1, this.type);
         buttons.put(var17, var16);
      }

      return buttons;
   }

   @NotNull
   public Map<Integer, Button> getGlobalButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return MapsKt.mapOf(TuplesKt.to(49, new LeaderboardOwnButton(this.type)));
   }

   private final String formatValue(Object value) {
      String var2 = null;
      String var10000;
      label35: {
         switch (var2) {
            case "moneyMade":
            case "moneySpent":
            case "shards":
               var10000 = PlayerUtils.INSTANCE.getNicestInteger(NumberUtils.INSTANCE.toSafeDouble(value));
               return var10000;
            case "money":
         }

         var10000 = value.toString();
         return var10000;
      }

      var10000 = PlayerUtils.INSTANCE.getNicestInteger(NumberUtils.INSTANCE.toSafeDouble(value));
      return var10000;
   }

   public int getMaxItemsPerPage(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return 45;
   }

   public int getSize() {
      return this.getMenusConfig().getInt("LEADERBOARDS-MENU.TYPE-MENU.SIZE", 54);
   }

   private static final LeaderboardManager leaderboardManager_delegate$lambda$0(LeaderboardTypeMenu this$0) {
      return this$0.getPlugin().getManagerHandler().getLeaderboardManager();
   }

   private static final FileConfiguration menusConfig_delegate$lambda$0(LeaderboardTypeMenu this$0) {
      return this$0.getPlugin().getMenusConfig().getConfig();
   }
}
