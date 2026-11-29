package com.zuq3r.core.economy.ui.shop.buttons;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.ui.shop.PurchaseShopMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J(\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/buttons/ItemShopButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "displayName", "", "pricePerUnit", "", "quantity", "", "lore", "", "command", "currency", "enchantments", "potionEffects", "potionType", "giveItem", "", "back", "<init>", "(Lorg/bukkit/Material;Ljava/lang/String;DILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "isPotionItem", "Economy"}
)
@SourceDebugExtension({"SMAP\nItemShopButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemShopButton.kt\ncom/zuq3r/core/economy/ui/shop/buttons/ItemShopButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n1563#2:123\n1634#2,3:124\n1869#2,2:127\n1869#2,2:129\n*S KotlinDebug\n*F\n+ 1 ItemShopButton.kt\ncom/zuq3r/core/economy/ui/shop/buttons/ItemShopButton\n*L\n37#1:123\n37#1:124,3\n40#1:127,2\n74#1:129,2\n*E\n"})
public final class ItemShopButton extends Button {
   @NotNull
   private final Material material;
   @NotNull
   private final String displayName;
   private final double pricePerUnit;
   private final int quantity;
   @NotNull
   private final List<String> lore;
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

   public ItemShopButton(@NotNull Material material, @NotNull String displayName, double pricePerUnit, int quantity, @NotNull List<String> lore, @NotNull String command, @NotNull String currency, @NotNull List<String> enchantments, @NotNull List<String> potionEffects, @NotNull String potionType, boolean giveItem, @NotNull String back) {
      super();
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(displayName, "displayName");
      Intrinsics.checkNotNullParameter(lore, "lore");
      Intrinsics.checkNotNullParameter(command, "command");
      Intrinsics.checkNotNullParameter(currency, "currency");
      Intrinsics.checkNotNullParameter(enchantments, "enchantments");
      Intrinsics.checkNotNullParameter(potionEffects, "potionEffects");
      Intrinsics.checkNotNullParameter(potionType, "potionType");
      Intrinsics.checkNotNullParameter(back, "back");
      this.material = material;
      this.displayName = displayName;
      this.pricePerUnit = pricePerUnit;
      this.quantity = quantity;
      this.lore = lore;
      this.command = command;
      this.currency = currency;
      this.enchantments = enchantments;
      this.potionEffects = potionEffects;
      this.potionType = potionType;
      this.giveItem = giveItem;
      this.back = back;
   }

   // $FF: synthetic method
   public ItemShopButton(Material var1, String var2, double var3, int var5, List var6, String var7, String var8, List var9, List var10, String var11, boolean var12, String var13, int var14, DefaultConstructorMarker var15) {
      this(var1, var2, var3, (((var14 & 8) != 0) ? 1 : var5), var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = (new ItemBuilder(this.material)).name(CC.INSTANCE.translate(this.displayName));
      Iterable $this$map$iv = (Iterable)this.lore;
      ItemBuilder var26 = var10000;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var10 = 0;
         destination$iv$iv.add(CC.INSTANCE.translate(it));
      }

      ItemBuilder var29 = var26.addLore((List)destination$iv$iv).amount(this.quantity);
      ItemBuilder $this$getButtonItem_u24lambda_u241 = var29;
      int $this$mapTo$iv$iv = 0;
      Iterable $this$forEach$iv = (Iterable)this.enchantments;
      $i$f$mapTo = 0;

      for(Object element$iv : $this$forEach$iv) {
         String enchantmentEntry = (String)element$iv;
         int var41 = 0;
         CharSequence var53 = (CharSequence)enchantmentEntry;
         String[] enchantmentName_arr118 = new String[]{":"};
         String enchantmentName;
         List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var53, enchantmentName_arr118, false, 0, 6, (Object)null);
         if (parts.size() == 2) {
            String var54 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var54, "toUpperCase(...)");
            enchantmentName = var54;
            Integer var55 = StringsKt.toIntOrNull((String)parts.get(1));
            int level = var55 != null ? var55 : 1;
            Enchantment enchantment = Enchantment.getByName(enchantmentName);
            if (enchantment != null) {
               if (this.material == Material.ENCHANTED_BOOK) {
                  ItemStack item = $this$getButtonItem_u24lambda_u241.build();
                  ItemMeta it = item.getItemMeta();
                  EnchantmentStorageMeta meta = it instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)it : null;
                  if (meta != null) {
                     meta.addStoredEnchant(enchantment, level, true);
                  }

                  item.setItemMeta((ItemMeta)meta);
                  return item;
               }

               $this$getButtonItem_u24lambda_u241.enchant(enchantment, level);
            }
         }
      }

      if (this.isPotionItem(this.material)) {
         ItemStack item = $this$getButtonItem_u24lambda_u241.build();
         ItemMeta var36 = item.getItemMeta();
         PotionMeta meta = var36 instanceof PotionMeta ? (PotionMeta)var36 : null;
         if (meta != null) {
            PotionMeta potionMeta = meta;
            int var40 = 0;
            if (((CharSequence)this.potionType).length() > 0) {
               try {
                  String var56 = this.potionType.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var56, "toUpperCase(...)");
                  PotionType baseType = PotionType.valueOf(var56);
                  potionMeta.setBasePotionType(baseType);
               } catch (IllegalArgumentException var28) {
               }
            }

            Iterable $this$forEach$iv = (Iterable)this.potionEffects;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String effectEntry = (String)element$iv;
               int var49 = 0;
               CharSequence var57 = (CharSequence)effectEntry;
               String[] it = new String[]{":"};
               List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var57, it, false, 0, 6, (Object)null);
               if (parts.size() >= 3) {
                  String var58 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var58, "toUpperCase(...)");
                  PotionEffectType effectType = PotionEffectType.getByName(var58);
                  Integer var59 = StringsKt.toIntOrNull((String)parts.get(1));
                  int duration = var59 != null ? var59 : 600;
                  var59 = StringsKt.toIntOrNull((String)parts.get(2));
                  int amplifier = var59 != null ? var59 : 0;
                  boolean ambient = parts.size() > 3 ? Boolean.parseBoolean((String)parts.get(3)) : false;
                  boolean particles = parts.size() > 4 ? Boolean.parseBoolean((String)parts.get(4)) : true;
                  boolean icon = parts.size() > 5 ? Boolean.parseBoolean((String)parts.get(5)) : true;
                  if (effectType != null) {
                     int var24 = 0;
                     PotionEffect effect = new PotionEffect(effectType, duration, amplifier, ambient, particles, icon);
                     potionMeta.addCustomEffect(effect, true);
                  }
               }
            }

            item.setItemMeta((ItemMeta)potionMeta);
         }

         return item;
      } else {
         return var29.build();
      }
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      (new PurchaseShopMenu(this.displayName, this.material, this.pricePerUnit, this.quantity, this.command, this.currency, this.enchantments, this.potionEffects, this.potionType, this.giveItem, this.back)).openMenu(player);
      SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
   }

   private final boolean isPotionItem(Material material) {
      return material == Material.POTION || material == Material.SPLASH_POTION || material == Material.LINGERING_POTION || material == Material.TIPPED_ARROW;
   }
}
