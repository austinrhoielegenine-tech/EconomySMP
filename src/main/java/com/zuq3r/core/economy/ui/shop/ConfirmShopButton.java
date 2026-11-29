package com.zuq3r.core.economy.ui.shop;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Server;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DebugUtils;
import com.zuq3r.core.economy.utils.InventoryUtils;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0005H\u0016J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010'\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0014\u001a\u00070\u0015¢\u0006\u0002\b\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0017\u001a\u00070\u0015¢\u0006\u0002\b\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/ConfirmShopButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "price", "", "quantity", "", "material", "Lorg/bukkit/Material;", "command", "", "currency", "enchantments", "", "potionEffects", "potionType", "giveItem", "", "displayName", "<init>", "(DILorg/bukkit/Material;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "messages", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "handleMoneyTransaction", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "handleShardTransaction", "executeCommand", "shouldUpdate", "Economy"}
)
public final class ConfirmShopButton extends Button {
   private final double price;
   private final int quantity;
   @NotNull
   private final Material material;
   @NotNull
   private final String command;
   @NotNull
   private final String currency;
   @NotNull
   private final List<String> enchantments;
   @NotNull
   private final List<String> potionEffects;
   @NotNull
   private final String potionType;
   private final boolean giveItem;
   @Nullable
   private final String displayName;
   @NotNull
   private final ConfigurationSection config;
   @NotNull
   private final ConfigurationSection messages;

   public ConfirmShopButton(double price, int quantity, @NotNull Material material, @NotNull String command, @NotNull String currency, @NotNull List<String> enchantments, @NotNull List<String> potionEffects, @NotNull String potionType, boolean giveItem, @Nullable String displayName) {
      super();
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(command, "command");
      Intrinsics.checkNotNullParameter(currency, "currency");
      Intrinsics.checkNotNullParameter(enchantments, "enchantments");
      Intrinsics.checkNotNullParameter(potionEffects, "potionEffects");
      Intrinsics.checkNotNullParameter(potionType, "potionType");
      this.price = price;
      this.quantity = quantity;
      this.material = material;
      this.command = command;
      this.currency = currency;
      this.enchantments = enchantments;
      this.potionEffects = potionEffects;
      this.potionType = potionType;
      this.giveItem = giveItem;
      this.displayName = displayName;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
      var10001 = this.config.getConfigurationSection("MESSAGES");
      Intrinsics.checkNotNull(var10001);
      this.messages = var10001;
   }

   // $FF: synthetic method
   public ConfirmShopButton(double var1, int var3, Material var4, String var5, String var6, List var7, List var8, String var9, boolean var10, String var11, int var12, DefaultConstructorMarker var13) {
      if ((var12 & 512) != 0) {
         var11 = null;
      }

      this(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.config.getConfigurationSection("BUTTONS.CONFIRM");
      Intrinsics.checkNotNull(var10000);
      ConfigurationSection buttonConfig = var10000;
      ItemBuilder var3;
      String var10002 = buttonConfig.getString("MATERIAL");
      if (var10002 == null) {
         var10002 = "LIME_STAINED_GLASS_PANE";
      }

      var3 = new ItemBuilder(Material.valueOf(var10002));
      CC var10001 = CC.INSTANCE;
      var10002 = buttonConfig.getString("NAME");
      if (var10002 == null) {
         var10002 = "&aᴄᴏɴꜰɪʀᴍ";
      }

      return var3.name(var10001.translate(var10002)).addLore(PurchaseShopMenuKt.access$getLore(buttonConfig, "LORE", "&fᴄʟɪᴄᴋ ᴛᴏ ʙᴜʏ")).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var8 = var10000.getProfile(var10001);
      if (var8 != null) {
         Profile profile = var8;
         if (this.giveItem && !InventoryUtils.INSTANCE.canAddItemToInventory(player, this.material, this.quantity, this.enchantments, this.potionEffects, this.potionType)) {
            CC var10 = CC.INSTANCE;
            String var11 = this.messages.getString("ERROR.FULL_INVENTORY");
            if (var11 == null) {
               var11 = "&cʏᴏᴜʀ ɪɴᴠᴇɴᴛᴏʀʏ ɪѕ ꜰᴜʟʟ.";
            }

            player.sendMessage(var10.translate(var11));
            SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.no-money", Sound.ENTITY_VILLAGER_NO, 0.0F, 0.0F, 24, (Object)null);
         } else {
            if (!this.giveItem && ((CharSequence)this.command).length() > 0) {
               boolean canReceive = InventoryUtils.INSTANCE.canAddItemToInventory(player, this.material, this.quantity, this.enchantments, this.potionEffects, this.potionType);
               if (!canReceive) {
                  CC var9 = CC.INSTANCE;
                  String var10002 = this.messages.getString("ERROR.FULL_INVENTORY");
                  if (var10002 == null) {
                     var10002 = "&cʏᴏᴜʀ ɪɴᴠᴇɴᴛᴏʀʏ ɪѕ ꜰᴜʟʟ.";
                  }

                  player.sendMessage(var9.translate(var10002));
                  SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.no-money", Sound.ENTITY_VILLAGER_NO, 0.0F, 0.0F, 24, (Object)null);
                  return;
               }
            }

            String var7 = this.currency;
            if (Intrinsics.areEqual(var7, "MONEY")) {
               this.handleMoneyTransaction(player, profile);
            } else if (Intrinsics.areEqual(var7, "SHARD")) {
               this.handleShardTransaction(player, profile);
            }

         }
      }
   }

   private final void handleMoneyTransaction(Player player, Profile profile) {
      double amount = (double)this.quantity * this.price;
      if (profile.getMoney() < amount) {
         CC var13 = CC.INSTANCE;
         String var16 = this.messages.getString("ERROR.NO_MONEY");
         if (var16 == null) {
            var16 = "&cʏᴏᴜ ᴅᴏɴ'ᴛ ʜᴀᴠᴇ ᴇɴᴏᴜɢʜ ᴍᴏɴᴇʏ.";
         }

         player.sendMessage(var13.translate(var16));
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.no-money", Sound.ENTITY_VILLAGER_NO, 0.0F, 0.0F, 24, (Object)null);
      } else {
         if (this.giveItem) {
            boolean success = InventoryUtils.INSTANCE.addItemToInventory(player, this.material, this.quantity, this.enchantments, this.potionEffects, this.potionType);
            if (!success) {
               CC var10001 = CC.INSTANCE;
               String var15 = this.messages.getString("ERROR.FULL_INVENTORY");
               if (var15 == null) {
                  var15 = "&cʏᴏᴜʀ ɪɴᴠᴇɴᴛᴏʀʏ ɪѕ ꜰᴜʟʟ.";
               }

               player.sendMessage(var10001.translate(var15));
               SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.no-money", Sound.ENTITY_VILLAGER_NO, 0.0F, 0.0F, 24, (Object)null);
               return;
            }
         }

         String var12;
         label37: {
            profile.setMoney(profile.getMoney() - amount);
            profile.setMoneySpent(profile.getMoneySpent() + amount);
            this.executeCommand(player);
            DebugUtils var10000 = DebugUtils.INSTANCE;
            String var10002 = player.getName();
            var10000.logDebug("SHOP", "Player " + var10002 + " (" + player.getUniqueId() + ") bought " + this.quantity + " " + this.material.name() + " for " + amount + " MONEY");
            String var6 = this.messages.getString("SUCCESS.MONEY");
            if (var6 != null) {
               String var7 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var6, "{quantity}", String.valueOf(this.quantity), false, 4, (Object)null);
               if (var7 != null) {
                  var10002 = this.displayName;
                  if (var10002 == null) {
                     var10002 = "";
                  }

                  String var8 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var7, "{item-displayname}", var10002, false, 4, (Object)null);
                  if (var8 != null) {
                     String var9 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var8, "{item-name}", Utilities.INSTANCE.formatItemName(this.material.name()), false, 4, (Object)null);
                     if (var9 != null) {
                        String var10 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var9, "{amount}", PlayerUtils.INSTANCE.getNicestInteger(amount), false, 4, (Object)null);
                        if (var10 != null) {
                           var12 = var10;
                           break label37;
                        }
                     }
                  }
               }
            }

            var12 = "&7You bought &e" + this.quantity + " " + Utilities.INSTANCE.formatItemName(this.material.name()) + "&7 for &a$" + PlayerUtils.INSTANCE.getNicestInteger(amount);
         }

         String successMsg = var12;
         player.sendMessage(CC.INSTANCE.translate(successMsg));
         PlayerUtils.INSTANCE.sendActionBar(player, CC.INSTANCE.translate(successMsg));
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.buy-success", Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.0F, 0.0F, 24, (Object)null);
      }
   }

   private final void handleShardTransaction(Player player, Profile profile) {
      int amount = this.quantity * (int)this.price;
      if (profile.getShards() < amount) {
         CC var11 = CC.INSTANCE;
         String var14 = this.messages.getString("ERROR.NO_SHARDS");
         if (var14 == null) {
            var14 = "&cʏᴏᴜ ᴅᴏɴ'ᴛ ʜᴀᴠᴇ ᴇɴᴏᴜɢʜ ѕʜᴀʀᴅѕ.";
         }

         player.sendMessage(var11.translate(var14));
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.no-money", Sound.ENTITY_VILLAGER_NO, 0.0F, 0.0F, 24, (Object)null);
      } else {
         if (this.giveItem) {
            boolean success = InventoryUtils.INSTANCE.addItemToInventory(player, this.material, this.quantity, this.enchantments, this.potionEffects, this.potionType);
            if (!success) {
               CC var10001 = CC.INSTANCE;
               String var13 = this.messages.getString("ERROR.FULL_INVENTORY");
               if (var13 == null) {
                  var13 = "&cʏᴏᴜʀ ɪɴᴠᴇɴᴛᴏʀʏ ɪѕ ꜰᴜʟʟ.";
               }

               player.sendMessage(var10001.translate(var13));
               return;
            }
         }

         String var10;
         label35: {
            profile.setShards(profile.getShards() - amount);
            this.executeCommand(player);
            DebugUtils var10000 = DebugUtils.INSTANCE;
            String var10002 = player.getName();
            var10000.logDebug("SHOP", "Player " + var10002 + " (" + player.getUniqueId() + ") bought " + this.quantity + " " + this.material.name() + " for " + amount + " SHARDS");
            String var5 = this.messages.getString("SUCCESS.SHARDS");
            if (var5 != null) {
               var10002 = this.displayName;
               if (var10002 == null) {
                  var10002 = "";
               }

               String var6 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var5, "{item-displayname}", var10002, false, 4, (Object)null);
               if (var6 != null) {
                  String var7 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var6, "{item-name}", Utilities.INSTANCE.formatItemName(this.material.name()), false, 4, (Object)null);
                  if (var7 != null) {
                     String var8 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var7, "{amount}", String.valueOf(amount), false, 4, (Object)null);
                     if (var8 != null) {
                        var10 = var8;
                        break label35;
                     }
                  }
               }
            }

            var10 = "&7You bought " + Utilities.INSTANCE.formatItemName(this.material.name()) + "&7 for &5" + amount + " shards";
         }

         String successMsg = var10;
         player.sendMessage(CC.INSTANCE.translate(successMsg));
         PlayerUtils.INSTANCE.sendActionBar(player, CC.INSTANCE.translate(successMsg));
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "shop.buy-success", Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.0F, 0.0F, 24, (Object)null);
      }
   }

   private final void executeCommand(Player player) {
      if (((CharSequence)this.command).length() > 0) {
         this.getPlugin().getFoliaScheduler().global().run((a0) -> ConfirmShopButton.executeCommand$lambda$0(this, player, a0));
      }

   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }

   private static final void executeCommand$lambda$0(ConfirmShopButton this$0, Player $player, TaskImplementation unusedVar) {
      Server var10000 = this$0.getPlugin().getCUY().getServer();
      CommandSender var10001 = (CommandSender)this$0.getPlugin().getCUY().getServer().getConsoleSender();
      String var10002 = this$0.command;
      String var10004 = $player.getName();
      Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
      var10000.dispatchCommand(var10001, com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{username}", var10004, false, 4, (Object)null), "{amount}", String.valueOf(this$0.quantity), false, 4, (Object)null));
   }
}
