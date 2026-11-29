package com.zuq3r.core.economy.ui.sell;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProgressData;
import com.zuq3r.core.economy.data.profile.progress.LevelSystem;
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
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/ui/sell/SellMultiplierMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "MultiplierButton", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellMultiplierMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellMultiplierMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellMultiplierMenu\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,129:1\n216#2,2:130\n*S KotlinDebug\n*F\n+ 1 SellMultiplierMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellMultiplierMenu\n*L\n45#1:130,2\n*E\n"})
public final class SellMultiplierMenu extends Menu {
   @NotNull
   private final Profile profile;

   public SellMultiplierMenu(@NotNull Profile profile) {
      super();
      Intrinsics.checkNotNullParameter(profile, "profile");
      this.profile = profile;
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      CC var10000 = CC.INSTANCE;
      String var10001 = this.getPlugin().getMenusConfig().getConfig().getString("SELL-MENU.MULTIPLIER-TITLE");
      if (var10001 == null) {
         var10001 = "&8ѕᴇʟʟ ᴍᴜʟᴛɪᴘʟɪᴇʀѕ";
      }

      return var10000.translate(var10001);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection config = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("SELL-MENU");
      Pair[] var5 = new Pair[]{TuplesKt.to("CROPS-BUTTON", "CROPS"), TuplesKt.to("ORES-BUTTON", "ORES"), TuplesKt.to("MOBS-BUTTON", "MOBS"), TuplesKt.to("NATURAL-BUTTON", "NATURAL"), TuplesKt.to("ARMOR-AND-TOOLS-BUTTON", "ARMOR_AND_TOOLS"), TuplesKt.to("FISH-BUTTON", "FISH"), TuplesKt.to("BOOK-BUTTON", "BOOK"), TuplesKt.to("POTIONS-BUTTON", "POTIONS"), TuplesKt.to("BLOCKS-BUTTON", "BLOCKS")};
      Map buttonMapping = MapsKt.mapOf(var5);
      int slotIndex = 0;
      int $i$f$forEach = 0;

      for(Map.Entry element$iv : (Iterable<Map.Entry>)(Iterable)buttonMapping.entrySet()) {
         int var11 = 0;
         String buttonKey = (String)element$iv.getKey();
         String statType = (String)element$iv.getValue();
         ConfigurationSection buttonSection = config != null ? config.getConfigurationSection(buttonKey) : null;
         if (buttonSection != null) {
            int slot = 9 + slotIndex;
            buttons.put(slot, new MultiplierButton(statType, this.profile, buttonSection));
            ++slotIndex;
         }
      }

      return buttons;
   }

   public int getSize() {
      return 27;
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
      d2 = {"Lcom/zuq3r/core/economy/ui/sell/SellMultiplierMenu$MultiplierButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "type", "", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "buttonConfig", "Lorg/bukkit/configuration/ConfigurationSection;", "<init>", "(Ljava/lang/String;Lcom/zuq3r/core/economy/data/profile/Profile;Lorg/bukkit/configuration/ConfigurationSection;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarButton", "buildProgressBar", "percentage", "", "Economy"}
   )
   @SourceDebugExtension({"SMAP\nSellMultiplierMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellMultiplierMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellMultiplierMenu$MultiplierButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1563#2:130\n1634#2,3:131\n1563#2:134\n1634#2,3:135\n*S KotlinDebug\n*F\n+ 1 SellMultiplierMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellMultiplierMenu$MultiplierButton\n*L\n93#1:130\n93#1:131,3\n106#1:134\n106#1:135,3\n*E\n"})
   public static final class MultiplierButton extends Button {
      @NotNull
      private final String type;
      @NotNull
      private final Profile profile;
      @NotNull
      private final ConfigurationSection buttonConfig;

      public MultiplierButton(@NotNull String type, @NotNull Profile profile, @NotNull ConfigurationSection buttonConfig) {
         super();
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.checkNotNullParameter(profile, "profile");
         Intrinsics.checkNotNullParameter(buttonConfig, "buttonConfig");
         this.type = type;
         this.profile = profile;
         this.buttonConfig = buttonConfig;
      }

      @NotNull
      public ItemStack getButtonItem(@NotNull Player player) {
         Intrinsics.checkNotNullParameter(player, "player");
         ProgressData var10000 = (ProgressData)this.profile.getStats().get(this.type);
         if (var10000 == null) {
            var10000 = new ProgressData(0, (double)0.0F, 3, (DefaultConstructorMarker)null);
         }

         ProgressData statData = var10000;
         int currentLevel = statData.getCurrentLevel();
         double currentEarned = statData.getEarned();
         double nextLevelGoal = LevelSystem.INSTANCE.getNextLevelGoal(currentLevel);
         double progress = nextLevelGoal > (double)0.0F ? RangesKt.coerceAtMost(currentEarned / nextLevelGoal * (double)100, (double)100.0F) : (double)100.0F;
         String progressBar = this.buildProgressBar(progress);
         double multiplier = LevelSystem.INSTANCE.getMultiplierForLevel(currentLevel);
         double nextMultiplier = currentLevel >= 20 ? (double)3.0F : (double)1.0F + (double)(currentLevel + 1) * 0.1;
         String formattedPercentage = Utilities.INSTANCE.getPERCENTAGE_FORMAT().format(progress);
         String var47 = this.buttonConfig.getString("MATERIAL");
         if (var47 == null) {
            var47 = "STONE";
         }

         String materialName = var47;

         Material var18;
         try {
            var18 = Material.valueOf(materialName);
         } catch (IllegalArgumentException var34) {
            var18 = Material.STONE;
         }

         Material material = var18;
         var47 = this.buttonConfig.getString("TITLE");
         if (var47 == null) {
            var47 = "&8Unknown";
         }

         String title = var47;
         List var49 = this.buttonConfig.getStringList("LORE");
         Intrinsics.checkNotNullExpressionValue(var49, "getStringList(...)");
         List loreList = var49;
         Iterable $this$map$iv = (Iterable)loreList;
         int $i$f$map = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
         int $i$f$mapTo = 0;

         for(Object item$iv$iv : $this$map$iv) {
            String line = (String)item$iv$iv;
            int var29 = 0;
            Intrinsics.checkNotNull(line);
            String var30 = "%.1f";
            Object[] var31 = new Object[]{multiplier};
            String var10002 = String.format(var30, Arrays.copyOf(var31, var31.length));
            Intrinsics.checkNotNullExpressionValue(var10002, "format(...)");
            String var50 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "{multiplier}", "x" + var10002, false, 4, (Object)null);
            var30 = "%.1f";
            var31 = new Object[]{nextMultiplier};
            var10002 = String.format(var30, Arrays.copyOf(var31, var31.length));
            Intrinsics.checkNotNullExpressionValue(var10002, "format(...)");
            var50 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var50, "{next_multiplier}", "x" + var10002, false, 4, (Object)null), "{porcentage_level}", progressBar, false, 4, (Object)null);
            Intrinsics.checkNotNull(formattedPercentage);
            destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var50, "{porcentage}", formattedPercentage, false, 4, (Object)null), "{current_level}", String.valueOf(currentLevel), false, 4, (Object)null), "{next_level}", String.valueOf(currentLevel + 1), false, 4, (Object)null), "{current_earned}", PlayerUtils.INSTANCE.getNicestInteger(currentEarned), false, 4, (Object)null), "{next_goal}", PlayerUtils.INSTANCE.getNicestInteger(nextLevelGoal), false, 4, (Object)null));
         }

         List processedLore = (List)destination$iv$iv;
         ItemBuilder var52 = (new ItemBuilder(material)).name(CC.INSTANCE.translate(title));
         $this$map$iv = (Iterable)processedLore;
         ItemBuilder var32 = var52;
         $i$f$map = 0;
         destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
         $i$f$mapTo = 0;

         for(Object item$iv$iv : $this$map$iv) {
            String it = (String)item$iv$iv;
            int var44 = 0;
            destination$iv$iv.add(CC.INSTANCE.translate(it));
         }

         var52 = var32.lore((List)destination$iv$iv);
         ItemFlag[] var37 = new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS};
         return var52.flags(var37).build();
      }

      public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarButton) {
         Intrinsics.checkNotNullParameter(player, "player");
         Intrinsics.checkNotNullParameter(clickType, "clickType");
         (new ProgressTypeMenu(this.profile, this.type)).openMenu(player);
         SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      }

      private final String buildProgressBar(double percentage) {
         double progress = RangesKt.coerceIn(percentage, (double)0.0F, (double)100.0F);
         int filled = (int)(progress / (double)10);
         int empty = 10 - filled;
         String filledChar = LevelSystem.INSTANCE.getProgressBarChar();
         String emptyChar = "&7" + LevelSystem.INSTANCE.getProgressBarChar();
         String var10000 = StringsKt.repeat((CharSequence)filledChar, filled);
         return "&a" + var10000 + StringsKt.repeat((CharSequence)emptyChar, empty);
      }
   }
}
