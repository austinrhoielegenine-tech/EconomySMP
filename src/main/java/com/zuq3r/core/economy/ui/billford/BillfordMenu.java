package com.zuq3r.core.economy.ui.billford;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/billford/BillfordMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "getMenuSlot", "index", "Economy"}
)
public final class BillfordMenu extends Menu {
   public BillfordMenu() {
      this.setPlaceholder(true);
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("BILLFORD-MENU.TITLE", "&8ʙɪʟʟꜰᴏʀᴅ");
      if (var10000 == null) {
         var10000 = "&8ʙɪʟʟꜰᴏʀᴅ";
      }

      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      HashMap buttons = new HashMap();

      for(int slot = 1; slot < 10; ++slot) {
         int menuSlot = this.getMenuSlot(slot);
         if (0 <= menuSlot ? menuSlot < 54 : false) {
            ((Map)buttons).put(menuSlot, new SelectedItemButton(Material.AIR, 1));
         }
      }

      int current = this.getPlugin().getBillfordConfig().getConfig().getInt("CURRENT");
      ConfigurationSection selectedSection = this.getPlugin().getBillfordConfig().getConfig().getConfigurationSection("BILLFORD." + current);
      if (selectedSection != null) {
         for(String key : selectedSection.getKeys(false)) {
            Intrinsics.checkNotNull(key);
            if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(key, "ITEM_", false, 2, (Object)null)) {
               int slot = selectedSection.getInt(key + ".SLOT");
               String var10000 = selectedSection.getString(key + ".MATERIAL");
               if (var10000 == null) {
                  var10000 = "AIR";
               }

               String materialName = var10000;
               int quantity = selectedSection.getInt(key + ".QUANTITY", 1);
               Material var16 = Material.matchMaterial(materialName);
               if (var16 == null) {
                  var16 = Material.AIR;
               }

               Material material = var16;
               int menuSlot = this.getMenuSlot(slot);
               if (0 <= menuSlot ? menuSlot < 54 : false) {
                  ((Map)buttons).put(menuSlot, new SelectedItemButton(material, quantity));
               } else {
                  this.getPlugin().getCUY().getLogger().warning("[Billford] Slot " + menuSlot + " is out of range for BILLFORD.SELECTED." + key);
               }
            }
         }
      }

      String var17 = this.getPlugin().getBillfordConfig().getConfig().getString("BILLFORD." + current + ".REWARD.MATERIAL");
      if (var17 == null) {
         var17 = "AIR";
      }

      Material var18 = Material.matchMaterial(var17);
      if (var18 == null) {
         var18 = Material.AIR;
      }

      Material rewardMaterial = var18;
      int rewardQuantity = this.getPlugin().getBillfordConfig().getConfig().getInt("BILLFORD." + current + ".REWARD.QUANTITY", 1);
      ((Map)buttons).put(25, new RewardItemButton(rewardMaterial, rewardQuantity));
      ((Map)buttons).put(23, new ConfirmTradeButton());
      ((Map)buttons).put(49, new BillfordTradeButton());
      return (Map)buttons;
   }

   public int getSize() {
      return 54;
   }

   private final int getMenuSlot(int index) {
      byte var10000;
      switch (index) {
         case 1:
            var10000 = 10;
            break;
         case 2:
            var10000 = 11;
            break;
         case 3:
            var10000 = 12;
            break;
         case 4:
            var10000 = 19;
            break;
         case 5:
            var10000 = 20;
            break;
         case 6:
            var10000 = 21;
            break;
         case 7:
            var10000 = 28;
            break;
         case 8:
            var10000 = 29;
            break;
         case 9:
            var10000 = 30;
            break;
         default:
            this.getPlugin().getCUY().getLogger().warning("[Billford] Invalid slot index " + index + " in config");
            var10000 = -1;
      }

      return var10000;
   }
}
