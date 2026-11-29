package com.zuq3r.core.economy.ui.team;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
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
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0013"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamSortButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "defaultSortItem", "getSortLoreString", "", "type", "Lcom/zuq3r/core/economy/ui/team/TeamSortType;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "shouldUpdate", "", "Economy"}
)
public final class TeamSortButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM.SORT-BUTTON");
      if (var10000 == null) {
         return this.defaultSortItem();
      } else {
         ConfigurationSection config = var10000;
         String var13 = config.getString("MATERIAL");
         if (var13 == null) {
            var13 = "HOPPER";
         }

         Material var14 = Material.getMaterial(var13);
         if (var14 == null) {
            var14 = Material.HOPPER;
         }

         Material material = var14;
         String var15 = config.getString("TITLE");
         if (var15 == null) {
            var15 = "&aSort";
         }

         String title = var15;
         var15 = config.getString("SELECTED-PREFIX");
         if (var15 == null) {
            var15 = "&a";
         }

         String selectedPrefix = var15;
         var15 = config.getString("UNSELECTED-PREFIX");
         if (var15 == null) {
            var15 = "&f";
         }

         String unselectedPrefix = var15;
         ItemBuilder builder = (new ItemBuilder(material)).name(title);

         for(TeamSortType type : TeamSortType.getEntries()) {
            String prefix = TeamMenu.Companion.getCurrentSortType() == type ? selectedPrefix : unselectedPrefix;
            var15 = config.getString("SYMBOL");
            if (var15 == null) {
               var15 = "▪";
            }

            String symbol = var15;
            String[] var12 = new String[]{prefix + symbol + " " + type.getDisplayName()};
            builder.addLore(var12);
         }

         return builder.build();
      }
   }

   private final ItemStack defaultSortItem() {
      ItemBuilder var10000 = (new ItemBuilder(Material.HOPPER)).name("&aSort");
      String[] var1 = new String[]{this.getSortLoreString(TeamSortType.JOIN_DATE), this.getSortLoreString(TeamSortType.MONEY), this.getSortLoreString(TeamSortType.ALPHABETICALLY), this.getSortLoreString(TeamSortType.ONLINE_MEMBERS)};
      return var10000.addLore(var1).build();
   }

   private final String getSortLoreString(TeamSortType type) {
      String prefix = TeamMenu.Companion.getCurrentSortType() == type ? "&a" : "&f";
      return prefix + "▪ " + type.getDisplayName();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      TeamMenu.Companion var10000 = TeamMenu.Companion;
      TeamSortType var10001;
      switch (TeamSortButton.WhenMappings.$EnumSwitchMapping$0[TeamMenu.Companion.getCurrentSortType().ordinal()]) {
         case 1 -> var10001 = TeamSortType.MONEY;
         case 2 -> var10001 = TeamSortType.ALPHABETICALLY;
         case 3 -> var10001 = TeamSortType.ONLINE_MEMBERS;
         case 4 -> var10001 = TeamSortType.JOIN_DATE;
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
         int[] var0 = new int[TeamSortType.values().length];

         try {
            var0[TeamSortType.JOIN_DATE.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[TeamSortType.MONEY.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[TeamSortType.ALPHABETICALLY.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[TeamSortType.ONLINE_MEMBERS.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
