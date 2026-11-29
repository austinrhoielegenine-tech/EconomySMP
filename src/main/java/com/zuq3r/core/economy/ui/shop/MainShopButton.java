package com.zuq3r.core.economy.ui.shop;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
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
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016JR\u0010\u0019\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u001c\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u00070\u0013¢\u0006\u0002\b\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/MainShopButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "title", "", "price", "", "quantitySupplier", "Lkotlin/Function0;", "", "material", "Lorg/bukkit/Material;", "currency", "enchantments", "", "potionEffects", "potionType", "<init>", "(Ljava/lang/String;DLkotlin/jvm/functions/Function0;Lorg/bukkit/Material;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "createItemWithEffects", "name", "lore", "amount", "isPotionItem", "", "shouldUpdate", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPurchaseShopMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseShopMenu.kt\ncom/zuq3r/core/economy/ui/shop/MainShopButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,481:1\n1563#2:482\n1634#2,3:483\n1869#2,2:486\n1869#2,2:488\n*S KotlinDebug\n*F\n+ 1 PurchaseShopMenu.kt\ncom/zuq3r/core/economy/ui/shop/MainShopButton\n*L\n148#1:482\n148#1:483,3\n168#1:486,2\n198#1:488,2\n*E\n"})
public final class MainShopButton extends Button {
   @NotNull
   private final String title;
   private final double price;
   @NotNull
   private final Function0<Integer> quantitySupplier;
   @NotNull
   private final Material material;
   @NotNull
   private final String currency;
   @NotNull
   private final List<String> enchantments;
   @NotNull
   private final List<String> potionEffects;
   @NotNull
   private final String potionType;
   @NotNull
   private final ConfigurationSection config;

   public MainShopButton(@NotNull String title, double price, @NotNull Function0<Integer> quantitySupplier, @NotNull Material material, @NotNull String currency, @NotNull List<String> enchantments, @NotNull List<String> potionEffects, @NotNull String potionType) {
      super();
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(quantitySupplier, "quantitySupplier");
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(currency, "currency");
      Intrinsics.checkNotNullParameter(enchantments, "enchantments");
      Intrinsics.checkNotNullParameter(potionEffects, "potionEffects");
      Intrinsics.checkNotNullParameter(potionType, "potionType");
      this.title = title;
      this.price = price;
      this.quantitySupplier = quantitySupplier;
      this.material = material;
      this.currency = currency;
      this.enchantments = enchantments;
      this.potionEffects = potionEffects;
      this.potionType = potionType;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU.BUTTONS.MAIN");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      double currentPrice = this.price * ((Number)this.quantitySupplier.invoke()).doubleValue();
      String formattedPrice = PurchaseShopMenuKt.access$formatShopPrice(currentPrice);
      String var6 = this.currency;
      Iterable var16 = (Iterable)(Intrinsics.areEqual(var6, "MONEY") ? PurchaseShopMenuKt.access$getLore(this.config, "LORE.MONEY", "&fʙᴜʏ ᴘʀɪᴄᴇ: &a$" + formattedPrice) : (Intrinsics.areEqual(var6, "SHARD") ? PurchaseShopMenuKt.access$getLore(this.config, "LORE.SHARD", "&fʙᴜʏ ᴘʀɪᴄᴇ: &5" + formattedPrice + "x &lShards") : PurchaseShopMenuKt.access$getLore(this.config, "LORE.DEFAULT", "&fʙᴜʏ ᴘʀɪᴄᴇ: &a$" + formattedPrice)));
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : var16) {
         String it = (String)item$iv$iv;
         int var14 = 0;
         destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{price}", formattedPrice, false, 4, (Object)null), "${price}", formattedPrice, false, 4, (Object)null));
      }

      List priceLore = (List)destination$iv$iv;
      return this.createItemWithEffects(this.material, CC.INSTANCE.translate(this.title), priceLore, ((Number)this.quantitySupplier.invoke()).intValue(), this.enchantments, this.potionEffects, this.potionType);
   }

   private final ItemStack createItemWithEffects(Material material, String name, List<String> lore, int amount, List<String> enchantments, List<String> potionEffects, String potionType) {
      ItemStack item = (new ItemBuilder(material)).name(name).addLore(lore).amount(amount).build();
      Iterable $this$forEach$iv = (Iterable)enchantments;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         String enchantmentEntry = (String)element$iv;
         int var14 = 0;
         CharSequence var10000 = (CharSequence)enchantmentEntry;
         String[] enchantmentName_arr108 = new String[]{":"};
         String enchantmentName;
         List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var10000, enchantmentName_arr108, false, 0, 6, (Object)null);
         if (parts.size() == 2) {
            String var45 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var45, "toUpperCase(...)");
            enchantmentName = var45;
            Integer var46 = StringsKt.toIntOrNull((String)parts.get(1));
            int level = var46 != null ? var46 : 1;
            Enchantment enchantment = Enchantment.getByName(enchantmentName);
            if (enchantment != null) {
               if (material == Material.ENCHANTED_BOOK) {
                  ItemMeta it = item.getItemMeta();
                  EnchantmentStorageMeta meta = it instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)it : null;
                  if (meta != null) {
                     meta.addStoredEnchant(enchantment, level, true);
                  }

                  item.setItemMeta((ItemMeta)meta);
               } else {
                  item.addUnsafeEnchantment(enchantment, level);
               }
            }
         }
      }

      if (this.isPotionItem(material)) {
         ItemMeta var31 = item.getItemMeta();
         PotionMeta meta = var31 instanceof PotionMeta ? (PotionMeta)var31 : null;
         if (meta != null) {
            PotionMeta potionMeta = meta;
            int var33 = 0;
            if (((CharSequence)potionType).length() > 0) {
               try {
                  String var47 = potionType.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var47, "toUpperCase(...)");
                  PotionType baseType = PotionType.valueOf(var47);
                  potionMeta.setBasePotionType(baseType);
               } catch (IllegalArgumentException var29) {
               }
            }

            Iterable $this$forEach$iv_150 = (Iterable)potionEffects;
            int $i$f$forEach_151 = 0;

            for(Object element$iv : $this$forEach$iv_150) {
               String effectEntry = (String)element$iv;
               int var41 = 0;
               CharSequence var48 = (CharSequence)effectEntry;
               String[] it = new String[]{":"};
               List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var48, it, false, 0, 6, (Object)null);
               if (parts.size() >= 3) {
                  String var49 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var49, "toUpperCase(...)");
                  PotionEffectType effectType = PotionEffectType.getByName(var49);
                  Integer var50 = StringsKt.toIntOrNull((String)parts.get(1));
                  int duration = var50 != null ? var50 : 600;
                  var50 = StringsKt.toIntOrNull((String)parts.get(2));
                  int amplifier = var50 != null ? var50 : 0;
                  boolean ambient = parts.size() > 3 ? Boolean.parseBoolean((String)parts.get(3)) : false;
                  boolean particles = parts.size() > 4 ? Boolean.parseBoolean((String)parts.get(4)) : true;
                  boolean icon = parts.size() > 5 ? Boolean.parseBoolean((String)parts.get(5)) : true;
                  if (effectType != null) {
                     int var27 = 0;
                     PotionEffect effect = new PotionEffect(effectType, duration, amplifier, ambient, particles, icon);
                     potionMeta.addCustomEffect(effect, true);
                  }
               }
            }

            item.setItemMeta((ItemMeta)potionMeta);
         }
      }

      return item;
   }

   private final boolean isPotionItem(Material material) {
      return material == Material.POTION || material == Material.SPLASH_POTION || material == Material.LINGERING_POTION || material == Material.TIPPED_ARROW;
   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }
}
