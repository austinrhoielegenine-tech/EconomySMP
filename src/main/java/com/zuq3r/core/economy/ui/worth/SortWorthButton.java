package com.zuq3r.core.economy.ui.worth;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/worth/SortWorthButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "getSortLoreString", "", "type", "Lcom/zuq3r/core/economy/ui/worth/WorthSortType;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "shouldUpdate", "", "Economy"}
)
public final class SortWorthButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = new ItemBuilder;
      String var10002 = this.getPlugin().getMenusConfig().getConfig().getString("WORTH-MENU.SORT-BUTTON.MATERIAL");
      if (var10002 == null) {
         var10002 = "CAULDRON";
      }

      Material var4 = Material.getMaterial(var10002);
      if (var4 == null) {
         var4 = Material.CAULDRON;
      }

      var10000.<init>(var4);
      String var10001 = this.getPlugin().getMenusConfig().getConfig().getString("WORTH-MENU.SORT-BUTTON.TITLE");
      if (var10001 == null) {
         var10001 = "&aSort";
      }

      var10000 = var10000.name(var10001);
      String[] var2 = new String[]{this.getSortLoreString(WorthSortType.HIGHEST_PRICE), this.getSortLoreString(WorthSortType.LOWEST_PRICE), this.getSortLoreString(WorthSortType.ALPHABETICALLY)};
      return var10000.addLore(var2).build();
   }

   private final String getSortLoreString(WorthSortType type) {
      String prefix = WorthMenu.Companion.getCurrentSortType() == type ? "&a" : "&f";
      return prefix + "▪ " + type.getDisplayName();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      WorthMenu.Companion var10000 = WorthMenu.Companion;
      WorthSortType var10001;
      switch (SortWorthButton.WhenMappings.$EnumSwitchMapping$0[WorthMenu.Companion.getCurrentSortType().ordinal()]) {
         case 1 -> var10001 = WorthSortType.LOWEST_PRICE;
         case 2 -> var10001 = WorthSortType.ALPHABETICALLY;
         case 3 -> var10001 = WorthSortType.HIGHEST_PRICE;
         default -> throw new NoWhenBranchMatchedException();
      }

      var10000.setCurrentSortType(var10001);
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
         int[] var0 = new int[WorthSortType.values().length];

         try {
            var0[WorthSortType.HIGHEST_PRICE.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[WorthSortType.LOWEST_PRICE.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[WorthSortType.ALPHABETICALLY.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
