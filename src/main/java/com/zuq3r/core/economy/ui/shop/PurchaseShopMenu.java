package com.zuq3r.core.economy.ui.shop;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.reflect.KMutableProperty0;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u0011H\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\"\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0015\u001a\u00070\u0016¢\u0006\u0002\b\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u00070\u0016¢\u0006\u0002\b\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0019\u001a\u00070\u0016¢\u0006\u0002\b\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/PurchaseShopMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "displayName", "", "material", "Lorg/bukkit/Material;", "price", "", "quantity", "", "command", "currency", "enchantments", "", "potionEffects", "potionType", "giveItem", "", "back", "<init>", "(Ljava/lang/String;Lorg/bukkit/Material;DILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "buttonsConfig", "restrictionsConfig", "getTitle", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "shouldHideQuantityButtons", "getRestrictionSection", "getSize", "Economy"}
)
public final class PurchaseShopMenu extends Menu {
   @NotNull
   private final String displayName;
   @NotNull
   private final Material material;
   private final double price;
   private int quantity;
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
   @NotNull
   private final String back;
   @NotNull
   private final ConfigurationSection config;
   @NotNull
   private final ConfigurationSection buttonsConfig;
   @NotNull
   private final ConfigurationSection restrictionsConfig;

   public PurchaseShopMenu(@NotNull String displayName, @NotNull Material material, double price, int quantity, @NotNull String command, @NotNull String currency, @NotNull List<String> enchantments, @NotNull List<String> potionEffects, @NotNull String potionType, boolean giveItem, @NotNull String back) {
      super();
      Intrinsics.checkNotNullParameter(displayName, "displayName");
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(command, "command");
      Intrinsics.checkNotNullParameter(currency, "currency");
      Intrinsics.checkNotNullParameter(enchantments, "enchantments");
      Intrinsics.checkNotNullParameter(potionEffects, "potionEffects");
      Intrinsics.checkNotNullParameter(potionType, "potionType");
      Intrinsics.checkNotNullParameter(back, "back");
      this.displayName = displayName;
      this.material = material;
      this.price = price;
      this.quantity = quantity;
      this.command = command;
      this.currency = currency;
      this.enchantments = enchantments;
      this.potionEffects = potionEffects;
      this.potionType = potionType;
      this.giveItem = giveItem;
      this.back = back;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
      var10001 = this.config.getConfigurationSection("BUTTONS");
      Intrinsics.checkNotNull(var10001);
      this.buttonsConfig = var10001;
      var10001 = this.config.getConfigurationSection("RESTRICTIONS");
      Intrinsics.checkNotNull(var10001);
      this.restrictionsConfig = var10001;
   }

   // $FF: synthetic method
   public PurchaseShopMenu(String var1, Material var2, double var3, int var5, String var6, String var7, List var8, List var9, String var10, boolean var11, String var12, int var13, DefaultConstructorMarker var14) {
      if ((var13 & 8) != 0) {
         var5 = 1;
      }

      this(var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("TITLE");
      if (var10000 == null) {
         var10000 = "&8ᴄᴏɴꜰɪʀᴍᴀᴛɪᴏɴ ᴍᴇɴᴜ";
      }

      String rawTitle = var10000;
      String formattedTitle = com.zuq3r.core.economy.utils.KtDefaults.replace$default(rawTitle, "{item_displayname}", this.displayName, false, 4, (Object)null);
      return CC.INSTANCE.translate(formattedTitle);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      buttons.put(this.buttonsConfig.getInt("MAIN.SLOT"), new MainShopButton(this.displayName, this.price, (Function0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
         public Object get() {
            return ((PurchaseShopMenu)this.receiver).quantity;
         }

         public void set(Object value) {
            ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
         }
      }), this.material, this.currency, this.enchantments, this.potionEffects, this.potionType));
      buttons.put(this.buttonsConfig.getInt("CANCEL.SLOT"), new CancelShopButton(this.back));
      buttons.put(this.buttonsConfig.getInt("CONFIRM.SLOT"), new ConfirmShopButton(this.price, this.quantity, this.material, this.command, this.currency, this.enchantments, this.potionEffects, this.potionType, this.giveItem, this.displayName));
      if (!this.shouldHideQuantityButtons()) {
         ConfigurationSection var10000 = this.buttonsConfig.getConfigurationSection("QUANTITY_ADJUST.ADD");
         Intrinsics.checkNotNull(var10000);
         ConfigurationSection addButtons = var10000;
         Integer var10001 = addButtons.getInt("ADD_1.SLOT");
         String var10004 = addButtons.getString("ADD_1.NAME");
         Intrinsics.checkNotNull(var10004);
         buttons.put(var10001, new AddShopButton(var10004, addButtons.getInt("ADD_1.INCREMENT"), (KMutableProperty0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
            public Object get() {
               return ((PurchaseShopMenu)this.receiver).quantity;
            }

            public void set(Object value) {
               ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
            }
         }), false, this.material, 8, (DefaultConstructorMarker)null));
         var10001 = addButtons.getInt("ADD_10.SLOT");
         var10004 = addButtons.getString("ADD_10.NAME");
         Intrinsics.checkNotNull(var10004);
         buttons.put(var10001, new AddShopButton(var10004, addButtons.getInt("ADD_10.INCREMENT"), (KMutableProperty0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
            public Object get() {
               return ((PurchaseShopMenu)this.receiver).quantity;
            }

            public void set(Object value) {
               ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
            }
         }), false, this.material, 8, (DefaultConstructorMarker)null));
         var10001 = addButtons.getInt("SET_64.SLOT");
         var10004 = addButtons.getString("SET_64.NAME");
         Intrinsics.checkNotNull(var10004);
         buttons.put(var10001, new AddShopButton(var10004, addButtons.getInt("SET_64.INCREMENT"), (KMutableProperty0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
            public Object get() {
               return ((PurchaseShopMenu)this.receiver).quantity;
            }

            public void set(Object value) {
               ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
            }
         }), true, this.material));
         var10000 = this.buttonsConfig.getConfigurationSection("QUANTITY_ADJUST.REMOVE");
         Intrinsics.checkNotNull(var10000);
         ConfigurationSection removeButtons = var10000;
         if (this.quantity > 1) {
            var10001 = removeButtons.getInt("REMOVE_1.SLOT");
            var10004 = removeButtons.getString("REMOVE_1.NAME");
            Intrinsics.checkNotNull(var10004);
            buttons.put(var10001, new RemoveShopButton(var10004, removeButtons.getInt("REMOVE_1.DECREMENT"), (KMutableProperty0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
               public Object get() {
                  return ((PurchaseShopMenu)this.receiver).quantity;
               }

               public void set(Object value) {
                  ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
               }
            }), this.material));
         }

         if (this.quantity > 10) {
            var10001 = removeButtons.getInt("REMOVE_10.SLOT");
            var10004 = removeButtons.getString("REMOVE_10.NAME");
            Intrinsics.checkNotNull(var10004);
            buttons.put(var10001, new RemoveShopButton(var10004, removeButtons.getInt("REMOVE_10.DECREMENT"), (KMutableProperty0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
               public Object get() {
                  return ((PurchaseShopMenu)this.receiver).quantity;
               }

               public void set(Object value) {
                  ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
               }
            }), this.material));
         }

         if (this.quantity > 1) {
            var10001 = removeButtons.getInt("REMOVE_64.SLOT");
            var10004 = removeButtons.getString("REMOVE_64.NAME");
            Intrinsics.checkNotNull(var10004);
            buttons.put(var10001, new RemoveShopButton(var10004, removeButtons.getInt("REMOVE_64.DECREMENT"), (KMutableProperty0)(new com.zuq3r.core.economy.utils.MutableProp(this) {
               public Object get() {
                  return ((PurchaseShopMenu)this.receiver).quantity;
               }

               public void set(Object value) {
                  ((PurchaseShopMenu)this.receiver).quantity = ((Number)value).intValue();
               }
            }), this.material));
         }
      }

      return buttons;
   }

   private final boolean shouldHideQuantityButtons() {
      ConfigurationSection var10000 = this.getRestrictionSection(this.material);
      return var10000 != null ? var10000.getBoolean("HIDE_QUANTITY_BUTTONS", false) : false;
   }

   private final ConfigurationSection getRestrictionSection(Material material) {
      ConfigurationSection var10000 = this.restrictionsConfig.getConfigurationSection(material.name());
      if (var10000 == null) {
         var10000 = this.restrictionsConfig.getConfigurationSection("DEFAULT");
      }

      return var10000;
   }

   public int getSize() {
      return this.config.getInt("SIZE", 27);
   }
}
