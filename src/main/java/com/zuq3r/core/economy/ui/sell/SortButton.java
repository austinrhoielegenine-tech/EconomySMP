package com.zuq3r.core.economy.ui.sell;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/sell/SortButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "menu", "Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu;", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "<init>", "(Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu;Lorg/bukkit/configuration/ConfigurationSection;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "shouldUpdate", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellHistoryMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/SortButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,115:1\n1563#2:116\n1634#2,3:117\n37#3,2:120\n*S KotlinDebug\n*F\n+ 1 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/SortButton\n*L\n96#1:116\n96#1:117,3\n102#1:120,2\n*E\n"})
public final class SortButton extends Button {
   @NotNull
   private final SellHistoryMenu menu;
   @NotNull
   private final ConfigurationSection config;

   public SortButton(@NotNull SellHistoryMenu menu, @NotNull ConfigurationSection config) {
      super();
      Intrinsics.checkNotNullParameter(menu, "menu");
      Intrinsics.checkNotNullParameter(config, "config");
      this.menu = menu;
      this.config = config;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MATERIAL", "ANVIL");
      if (var10000 == null) {
         var10000 = "ANVIL";
      }

      String materialName = var10000;
      Material var19 = Material.matchMaterial(materialName);
      if (var19 == null) {
         var19 = Material.ANVIL;
      }

      Material material = var19;
      CC var20 = CC.INSTANCE;
      String var10001 = this.config.getString("NAME", "&aSort");
      Intrinsics.checkNotNull(var10001);
      String name = var20.translate(var10001);
      List var21 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var21, "getStringList(...)");
      List loreTemplate = var21;
      Iterable $this$map$iv = (Iterable)loreTemplate;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var15 = 0;
         Intrinsics.checkNotNull(it);
         String var10002 = this.menu.getSortState().name().toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10002, "toLowerCase(...)");
         destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{sort_state}", com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "_", " ", false, 4, (Object)null), false, 4, (Object)null));
      }

      List lore = (List)destination$iv$iv;
      ItemBuilder var22 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var17 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var22.addLore((String[])Arrays.copyOf(var17, var17.length)).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      SellHistoryMenu var10000 = this.menu;
      SellHistoryMenu.SortState var10001;
      switch (SortButton.WhenMappings.$EnumSwitchMapping$0[this.menu.getSortState().ordinal()]) {
         case 1 -> var10001 = SellHistoryMenu.SortState.BY_NAME;
         case 2 -> var10001 = SellHistoryMenu.SortState.BY_AMOUNT;
         default -> throw new NoWhenBranchMatchedException();
      }

      var10000.setSortState(var10001);
      SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[SellHistoryMenu.SortState.values().length];

         try {
            var0[SellHistoryMenu.SortState.BY_AMOUNT.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[SellHistoryMenu.SortState.BY_NAME.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
