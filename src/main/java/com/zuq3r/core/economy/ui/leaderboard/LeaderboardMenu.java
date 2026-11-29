package com.zuq3r.core.economy.ui.leaderboard;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/leaderboard/LeaderboardMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nLeaderboardMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeaderboardMenu.kt\ncom/zuq3r/core/economy/ui/leaderboard/LeaderboardMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1869#2,2:72\n*S KotlinDebug\n*F\n+ 1 LeaderboardMenu.kt\ncom/zuq3r/core/economy/ui/leaderboard/LeaderboardMenu\n*L\n30#1:72,2\n*E\n"})
public final class LeaderboardMenu extends Menu {
   @NotNull
   private final FileConfiguration config = this.getPlugin().getMenusConfig().getConfig();

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("LEADERBOARDS-MENU.TITLE", "&8ʟᴇᴀᴅᴇʀʙᴏᴀʀᴅѕ");
      if (var10000 == null) {
         var10000 = "&8ʟᴇᴀᴅᴇʀʙᴏᴀʀᴅѕ";
      }

      String title = var10000;
      return CC.INSTANCE.translate(Utilities.INSTANCE.processPlaceholders(player, title));
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection var10000 = this.config.getConfigurationSection("LEADERBOARDS-MENU.BUTTONS");
      if (var10000 != null) {
         ConfigurationSection buttonsSection = var10000;
         int var4 = 0;
         Set var16 = buttonsSection.getKeys(false);
         Intrinsics.checkNotNullExpressionValue(var16, "getKeys(...)");
         Iterable $this$forEach$iv = (Iterable)var16;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String buttonKey = (String)element$iv;
            int var10 = 0;
            ConfigurationSection var17 = buttonsSection.getConfigurationSection(buttonKey);
            if (var17 != null) {
               ConfigurationSection buttonSection = var17;
               int slot = buttonSection.getInt("SLOT", -1);
               if (0 <= slot ? slot < this.getSize() : false) {
                  Integer var14 = slot;
                  LeaderboardButton var18 = new LeaderboardButton;
                  Intrinsics.checkNotNull(buttonKey);
                  String var10004 = buttonKey.toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var10004, "toLowerCase(...)");
                  String var10002 = buttonSection.getString("TYPE", var10004);
                  Intrinsics.checkNotNull(var10002);
                  String var10003 = buttonSection.getString("DISPLAY-NAME", "&7Undefined");
                  Intrinsics.checkNotNull(var10003);
                  var10004 = buttonSection.getString("MATERIAL");
                  Intrinsics.checkNotNull(var10004);
                  Material var20 = Material.matchMaterial(var10004);
                  if (var20 == null) {
                     var20 = Material.STONE;
                  }

                  List var10005 = buttonSection.getStringList("LORE");
                  Intrinsics.checkNotNullExpressionValue(var10005, "getStringList(...)");
                  var18.<init>(var10002, var10003, var20, var10005);
                  LeaderboardButton var15 = var18;
                  buttons.put(var14, var15);
               }
            }
         }
      }

      return buttons;
   }

   public int getSize() {
      return this.config.getInt("LEADERBOARDS-MENU.SIZE", 36);
   }
}
