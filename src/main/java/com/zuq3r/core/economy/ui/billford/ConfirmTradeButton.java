package com.zuq3r.core.economy.ui.billford;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/billford/ConfirmTradeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
@SourceDebugExtension({"SMAP\nBillfordMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillfordMenu.kt\ncom/zuq3r/core/economy/ui/billford/ConfirmTradeButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n1#2:271\n*E\n"})
public final class ConfirmTradeButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String defaultName = "&8ᴛʀᴀᴅᴇ";
      String[] var4 = new String[]{"&fClick to confirm the trade", "", "&7(you need the items in your inventory)"};
      List defaultLore = CollectionsKt.listOf(var4);

      String name;
      try {
         String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("BILLFORD-MENU.CONFIRM-TRADE-BUTTON.NAME");
         if (var10000 == null) {
            var10000 = defaultName;
         }

         name = var10000;
      } catch (Exception var9) {
         name = defaultName;
      }

      List e;
      try {
         List var10 = this.getPlugin().getMenusConfig().getConfig().getStringList("BILLFORD-MENU.CONFIRM-TRADE-BUTTON.LORE");
         if (var10 == null) {
            var10 = defaultLore;
         }

         e = var10;
      } catch (Exception var8) {
         e = defaultLore;
      }

      return (new ItemBuilder(Material.HOPPER)).name(name).lore(e).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      PlayerInventory var10000 = player.getInventory();
      Intrinsics.checkNotNullExpressionValue(var10000, "getInventory(...)");
      PlayerInventory inventory = var10000;
      int current = this.getPlugin().getBillfordConfig().getConfig().getInt("CURRENT");
      ConfigurationSection selectedSection = this.getPlugin().getBillfordConfig().getConfig().getConfigurationSection("BILLFORD." + current);
      if (selectedSection == null) {
         CC.INSTANCE.console("&c[Billford] Configuration error: No selected items found.");
      } else {
         List missingItems = (List)(new ArrayList());

         for(String key : selectedSection.getKeys(false)) {
            Intrinsics.checkNotNull(key);
            if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(key, "ITEM_", false, 2, (Object)null)) {
               String var40 = selectedSection.getString(key + ".MATERIAL");
               if (var40 == null) {
                  var40 = "AIR";
               }

               String materialName = var40;
               int quantity = selectedSection.getInt(key + ".QUANTITY", 1);
               Material var41 = Material.matchMaterial(materialName);
               if (var41 == null) {
                  var41 = Material.AIR;
               }

               Material material = var41;
               Collection var42 = inventory.all(material).values();
               Intrinsics.checkNotNullExpressionValue(var42, "<get-values>(...)");
               Iterable var15 = (Iterable)var42;
               int totalInInventory = 0;

               for(Object var18 : var15) {
                  ItemStack it = (ItemStack)var18;
                  int var20 = 0;
                  int var24 = it.getAmount();
                  totalInInventory += var24;
               }

               if (totalInInventory < quantity) {
                  String var10001 = material.name();
                  missingItems.add(var10001 + " (needed: " + quantity + ", found: " + totalInInventory + ")");
               }
            }
         }

         if (!((Collection)missingItems).isEmpty()) {
            CC var51 = CC.INSTANCE;
            String var54 = this.getPlugin().getMessagesConfig().getConfig().getString("BILLFORD.REQUIRED_CONTENTS");
            Intrinsics.checkNotNull(var54);
            player.sendMessage(var51.translate(var54));
            PlayerUtils var48 = PlayerUtils.INSTANCE;
            var54 = this.getPlugin().getMessagesConfig().getConfig().getString("BILLFORD.REQUIRED_CONTENTS");
            Intrinsics.checkNotNull(var54);
            var48.sendActionBar(player, var54);
         } else {
            String var43 = this.getPlugin().getBillfordConfig().getConfig().getString("BILLFORD." + current + ".REWARD.MATERIAL");
            if (var43 == null) {
               var43 = "AIR";
            }

            Material var44 = Material.matchMaterial(var43);
            if (var44 == null) {
               var44 = Material.AIR;
            }

            Material rewardMaterial = var44;
            int rewardQuantity = this.getPlugin().getBillfordConfig().getConfig().getInt("BILLFORD." + current + ".REWARD.QUANTITY", 1);
            boolean rewardGiveItem = this.getPlugin().getBillfordConfig().getConfig().getBoolean("BILLFORD." + current + ".REWARD.GIVE-ITEM", true);
            String rewardCommand = this.getPlugin().getBillfordConfig().getConfig().getString("BILLFORD." + current + ".REWARD.COMMAND");
            ItemStack rewardItem = new ItemStack(rewardMaterial, rewardQuantity);
            if (rewardGiveItem) {
               ItemStack[] totalInInventory = new ItemStack[]{rewardItem};
               HashMap var45 = inventory.addItem(totalInInventory);
               Intrinsics.checkNotNullExpressionValue(var45, "addItem(...)");
               HashMap remainingReward = var45;
               if (!((Map)remainingReward).isEmpty()) {
                  CC var50 = CC.INSTANCE;
                  String var53 = this.getPlugin().getMessagesConfig().getConfig().getString("BILLFORD.FULL-INVENTORY");
                  Intrinsics.checkNotNull(var53);
                  player.sendMessage(var50.translate(var53));
                  return;
               }
            }

            CharSequence remainingReward = (CharSequence)rewardCommand;
            if (remainingReward != null && remainingReward.length() != 0) {
               String var10002 = player.getName();
               Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
               String formattedCommand = com.zuq3r.core.economy.utils.KtDefaults.replace$default(rewardCommand, "{player}", var10002, false, 4, (Object)null);
               this.getPlugin().getFoliaScheduler().global().run((a0) -> { ConfirmTradeButton.clicked$lambda$1(formattedCommand, a0); });
            }

            for(String key : selectedSection.getKeys(false)) {
               Intrinsics.checkNotNull(key);
               if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(key, "ITEM_", false, 2, (Object)null)) {
                  String var46 = selectedSection.getString(key + ".MATERIAL");
                  if (var46 == null) {
                     var46 = "AIR";
                  }

                  String materialName = var46;
                  int quantity = selectedSection.getInt(key + ".QUANTITY", 1);
                  Material var47 = Material.matchMaterial(materialName);
                  if (var47 == null) {
                     var47 = Material.AIR;
                  }

                  Material material = var47;
                  int remaining = quantity;

                  for(ItemStack item : inventory.all(material).values()) {
                     if (remaining <= 0) {
                        break;
                     }

                     int toRemove = RangesKt.coerceAtMost(item.getAmount(), remaining);
                     item.setAmount(item.getAmount() - toRemove);
                     remaining -= toRemove;
                  }
               }
            }

            CC var49 = CC.INSTANCE;
            String var52 = this.getPlugin().getMessagesConfig().getConfig().getString("BILLFORD.TRADE-COMPLETED");
            Intrinsics.checkNotNull(var52);
            player.sendMessage(var49.translate(var52));
         }
      }
   }

   private static final void clicked$lambda$1(String $formattedCommand, TaskImplementation unusedVar) {
      Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), $formattedCommand);
   }
}
