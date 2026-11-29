package com.zuq3r.core.economy.ui.profile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/ProfileStatsMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "createStatsButton", "buttonKey", "section", "Lorg/bukkit/configuration/ConfigurationSection;", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nProfileStatsMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileStatsMenu.kt\ncom/zuq3r/core/economy/ui/profile/ProfileStatsMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1869#2,2:102\n*S KotlinDebug\n*F\n+ 1 ProfileStatsMenu.kt\ncom/zuq3r/core/economy/ui/profile/ProfileStatsMenu\n*L\n38#1:102,2\n*E\n"})
public final class ProfileStatsMenu extends Menu {
   @NotNull
   private final Profile profile;
   @NotNull
   private final FileConfiguration config;

   public ProfileStatsMenu(@NotNull Profile profile) {
      super();
      Intrinsics.checkNotNullParameter(profile, "profile");
      this.profile = profile;
      this.config = this.getPlugin().getMenusConfig().getConfig();
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      String var10000;
      label12: {
         Intrinsics.checkNotNullParameter(player, "player");
         String var3 = this.config.getString("STATS-MENU.TITLE", "&8{username} ѕᴛᴀᴛѕ");
         if (var3 != null) {
            String var4 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var3, "{username}", this.profile.getUsername(), false, 4, (Object)null);
            if (var4 != null) {
               var10000 = var4;
               break label12;
            }
         }

         var10000 = "&8" + this.profile.getUsername() + " ѕᴛᴀᴛѕ";
      }

      String title = var10000;
      return CC.INSTANCE.translate(Utilities.INSTANCE.processPlaceholders(player, title));
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection var10000 = this.config.getConfigurationSection("STATS-MENU.BUTTONS");
      if (var10000 == null) {
         return buttons;
      } else {
         ConfigurationSection buttonsSection = var10000;
         Set var12 = buttonsSection.getKeys(false);
         Intrinsics.checkNotNullExpressionValue(var12, "getKeys(...)");
         Iterable $this$forEach$iv = (Iterable)var12;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String buttonKey = (String)element$iv;
            int var9 = 0;
            ConfigurationSection var13 = buttonsSection.getConfigurationSection(buttonKey);
            if (var13 != null) {
               ConfigurationSection buttonSection = var13;
               int slot = buttonSection.getInt("SLOT", -1);
               if (0 <= slot ? slot < this.getSize() : false) {
                  Integer var10001 = slot;
                  Intrinsics.checkNotNull(buttonKey);
                  buttons.put(var10001, this.createStatsButton(buttonKey, buttonSection));
               }
            }
         }

         return buttons;
      }
   }

   private final Button createStatsButton(final String buttonKey, final ConfigurationSection section) {
      return new Button() {
         public ItemStack getButtonItem(Player player) {
            Object var3 = null;
            String var10000;
            label88: {
               Intrinsics.checkNotNullParameter(player, "player");
               switch (var3) {
                  case "SHARDS":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getShards());
                     break label88;
                  case "HIGHEST_KILL_STREAK":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getHighestKillStreak());
                     break label88;
                  case "PLAYTIME":
                     Player targetPlayer = Bukkit.getPlayer(ProfileStatsMenu.this.profile.getUuid());
                     var10000 = targetPlayer != null && targetPlayer.isOnline() ? PlayerUtils.INSTANCE.getPlaytime(targetPlayer) : PlayerUtils.INSTANCE.getPlaytime(ProfileStatsMenu.this.profile.getPlaytime());
                     break label88;
                  case "MONEY_MADE":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger(ProfileStatsMenu.this.profile.getMoneyMade());
                     break label88;
                  case "BLOCKS_BROKEN":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getBlocksBroken());
                     break label88;
                  case "BLOCKS_PLACED":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getBlocksPlaced());
                     break label88;
                  case "KILLS":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getKills());
                     break label88;
                  case "MONEY":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger(ProfileStatsMenu.this.profile.getMoney());
                     break label88;
                  case "MOBS_KILLED":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getMobsKilled());
                     break label88;
                  case "KILL_STREAK":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getKillStreak());
                     break label88;
                  case "MONEY_SPENT":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger(ProfileStatsMenu.this.profile.getMoneySpent());
                     break label88;
                  case "DEATHS":
                     var10000 = PlayerUtils.INSTANCE.getNicestInteger((double)ProfileStatsMenu.this.profile.getDeaths());
                     break label88;
               }

               var10000 = "0";
            }

            String value = var10000;
            var10000 = section.getString("DISPLAY-NAME", "&7Undefined");
            Intrinsics.checkNotNull(var10000);
            String displayName = var10000;
            String processedDisplayName = com.zuq3r.core.economy.utils.KtDefaults.replace$default(Utilities.INSTANCE.processPlaceholders(player, displayName), "{value}", value, false, 4, (Object)null);
            List var28 = section.getStringList("LORE");
            Intrinsics.checkNotNullExpressionValue(var28, "getStringList(...)");
            Iterable $this$map$iv = (Iterable)var28;
            int $i$f$map = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            int $i$f$mapTo = 0;

            for(Object item$iv$iv : $this$map$iv) {
               String line = (String)item$iv$iv;
               int var14 = 0;
               Utilities var29 = Utilities.INSTANCE;
               Intrinsics.checkNotNull(line);
               destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var29.processPlaceholders(player, line), "{value}", value, false, 4, (Object)null));
            }

            List lore = (List)destination$iv$iv;
            ItemBuilder var30;
            String var10002 = section.getString("MATERIAL", "STONE");
            Intrinsics.checkNotNull(var10002);
            Material var32 = Material.matchMaterial(var10002);
            if (var32 == null) {
               var32 = Material.STONE;
            }

            var30 = new ItemBuilder(var32);
            var30 = var30.name(CC.INSTANCE.translate(processedDisplayName));
            $this$map$iv = (Iterable)lore;
            ItemBuilder var15 = var30;
            $i$f$map = 0;
            destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            $i$f$mapTo = 0;

            for(Object item$iv$iv : $this$map$iv) {
               String it = (String)item$iv$iv;
               int var26 = 0;
               destination$iv$iv.add(CC.INSTANCE.translate(it));
            }

            return var15.lore((List)destination$iv$iv).build();
         }

         public void clicked(Player player, ClickType clickType) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }
      };
   }

   public int getSize() {
      return this.config.getInt("STATS-MENU.SIZE", 36);
   }
}
