package com.zuq3r.core.economy.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000eJH\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000eJ\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J<\u0010\u0016\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u0019"},
   d2 = {"Lcom/zuq3r/core/economy/utils/InventoryUtils;", "", "<init>", "()V", "canAddItemToInventory", "", "player", "Lorg/bukkit/entity/Player;", "material", "Lorg/bukkit/Material;", "quantity", "", "enchantments", "", "", "potionEffects", "potionType", "addItemToInventory", "areItemsSimilar", "item1", "Lorg/bukkit/inventory/ItemStack;", "item2", "createTestItem", "amount", "isPotionItem", "Economy"}
)
@SourceDebugExtension({"SMAP\nInventoryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryUtils.kt\ncom/zuq3r/core/economy/utils/InventoryUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n13130#2,3:175\n1869#3,2:178\n1869#3,2:180\n*S KotlinDebug\n*F\n+ 1 InventoryUtils.kt\ncom/zuq3r/core/economy/utils/InventoryUtils\n*L\n41#1:175,3\n114#1:178,2\n142#1:180,2\n*E\n"})
public final class InventoryUtils {
   @NotNull
   public static final InventoryUtils INSTANCE = new InventoryUtils();

   private InventoryUtils() {
   }

   public final boolean canAddItemToInventory(@NotNull Player player, @NotNull Material material, int quantity, @NotNull List<String> enchantments, @NotNull List<String> potionEffects, @NotNull String potionType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(enchantments, "enchantments");
      Intrinsics.checkNotNullParameter(potionEffects, "potionEffects");
      Intrinsics.checkNotNullParameter(potionType, "potionType");
      PlayerInventory var10000 = player.getInventory();
      Intrinsics.checkNotNullExpressionValue(var10000, "getInventory(...)");
      PlayerInventory inventory = var10000;
      ItemStack testItem = this.createTestItem(material, 1, enchantments, potionEffects, potionType);
      int maxStackSize = testItem.getMaxStackSize();
      int remainingQuantity = quantity;
      int i = 0;

      for(int var12 = inventory.getSize(); i < var12; ++i) {
         ItemStack var24 = inventory.getItem(i);
         if (var24 != null) {
            ItemStack currentItem = var24;
            if (this.areItemsSimilar(testItem, currentItem)) {
               int spaceInStack = maxStackSize - currentItem.getAmount();
               if (spaceInStack > 0) {
                  remainingQuantity -= spaceInStack;
                  if (remainingQuantity <= 0) {
                     return true;
                  }
               }
            }
         }
      }

      ItemStack[] var25 = inventory.getStorageContents();
      Intrinsics.checkNotNullExpressionValue(var25, "getStorageContents(...)");
      Object[] $this$count$iv = var25;
      int $i$f$count = 0;
      int count$iv = 0;
      int var15 = 0;

      for(int var16 = $this$count$iv.length; var15 < var16; ++var15) {
         Object element$iv = $this$count$iv[var15];
         ItemStack it = (ItemStack)element$iv;
         int var19 = 0;
         if (it == null) {
            ++count$iv;
         }
      }

      int stacksNeeded = (remainingQuantity + maxStackSize - 1) / maxStackSize;
      return count$iv >= stacksNeeded;
   }

   // $FF: synthetic method
   public static boolean canAddItemToInventory$default(InventoryUtils var0, Player var1, Material var2, int var3, List var4, List var5, String var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = CollectionsKt.emptyList();
      }

      if ((var7 & 16) != 0) {
         var5 = CollectionsKt.emptyList();
      }

      if ((var7 & 32) != 0) {
         var6 = "";
      }

      return var0.canAddItemToInventory(var1, var2, var3, var4, var5, var6);
   }

   public final boolean addItemToInventory(@NotNull Player player, @NotNull Material material, int quantity, @NotNull List<String> enchantments, @NotNull List<String> potionEffects, @NotNull String potionType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(enchantments, "enchantments");
      Intrinsics.checkNotNullParameter(potionEffects, "potionEffects");
      Intrinsics.checkNotNullParameter(potionType, "potionType");
      if (!this.canAddItemToInventory(player, material, quantity, enchantments, potionEffects, potionType)) {
         return false;
      } else {
         PlayerInventory var10000 = player.getInventory();
         Intrinsics.checkNotNullExpressionValue(var10000, "getInventory(...)");
         PlayerInventory inventory = var10000;
         ItemStack itemToAdd = this.createTestItem(material, quantity, enchantments, potionEffects, potionType);
         ItemStack[] var10 = new ItemStack[]{itemToAdd};
         HashMap var11 = inventory.addItem(var10);
         Intrinsics.checkNotNullExpressionValue(var11, "addItem(...)");
         HashMap leftOver = var11;
         return leftOver.isEmpty();
      }
   }

   // $FF: synthetic method
   public static boolean addItemToInventory$default(InventoryUtils var0, Player var1, Material var2, int var3, List var4, List var5, String var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = CollectionsKt.emptyList();
      }

      if ((var7 & 16) != 0) {
         var5 = CollectionsKt.emptyList();
      }

      if ((var7 & 32) != 0) {
         var6 = "";
      }

      return var0.addItemToInventory(var1, var2, var3, var4, var5, var6);
   }

   private final boolean areItemsSimilar(ItemStack item1, ItemStack item2) {
      if (item1.getType() != item2.getType()) {
         return false;
      } else {
         ItemMeta meta1 = item1.getItemMeta();
         ItemMeta meta2 = item2.getItemMeta();
         if (meta1 == null && meta2 == null) {
            return true;
         } else if (meta1 != null && meta2 != null) {
            return meta1 instanceof PotionMeta && meta2 instanceof PotionMeta ? ((PotionMeta)meta1).getBasePotionType() == ((PotionMeta)meta2).getBasePotionType() && Intrinsics.areEqual(((PotionMeta)meta1).getCustomEffects(), ((PotionMeta)meta2).getCustomEffects()) && Intrinsics.areEqual(((PotionMeta)meta1).getDisplayName(), ((PotionMeta)meta2).getDisplayName()) && Intrinsics.areEqual(((PotionMeta)meta1).getLore(), ((PotionMeta)meta2).getLore()) : (meta1 instanceof EnchantmentStorageMeta && meta2 instanceof EnchantmentStorageMeta ? Intrinsics.areEqual(((EnchantmentStorageMeta)meta1).getStoredEnchants(), ((EnchantmentStorageMeta)meta2).getStoredEnchants()) && Intrinsics.areEqual(((EnchantmentStorageMeta)meta1).getDisplayName(), ((EnchantmentStorageMeta)meta2).getDisplayName()) && Intrinsics.areEqual(((EnchantmentStorageMeta)meta1).getLore(), ((EnchantmentStorageMeta)meta2).getLore()) : Intrinsics.areEqual(meta1.getEnchants(), meta2.getEnchants()) && Intrinsics.areEqual(meta1.getDisplayName(), meta2.getDisplayName()) && Intrinsics.areEqual(meta1.getLore(), meta2.getLore()));
         } else {
            return false;
         }
      }
   }

   private final ItemStack createTestItem(Material material, int amount, List<String> enchantments, List<String> potionEffects, String potionType) {
      ItemStack item = new ItemStack(material, amount);
      Iterable $this$forEach$iv = (Iterable)enchantments;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         String enchantmentEntry = (String)element$iv;
         int var12 = 0;
         CharSequence var10000 = (CharSequence)enchantmentEntry;
         String[] var13 = new String[]{":"};
         List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var10000, var13, false, 0, 6, (Object)null);
         if (parts.size() == 2) {
            String var42 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var42, "toUpperCase(...)");
            Enchantment enchantment = Enchantment.getByName(var42);
            Integer var43 = StringsKt.toIntOrNull((String)parts.get(1));
            int level = var43 != null ? var43 : 1;
            if (enchantment != null) {
               if (material == Material.ENCHANTED_BOOK) {
                  ItemMeta var16 = item.getItemMeta();
                  EnchantmentStorageMeta meta = var16 instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)var16 : null;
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
         ItemMeta var29 = item.getItemMeta();
         PotionMeta meta = var29 instanceof PotionMeta ? (PotionMeta)var29 : null;
         if (meta != null) {
            PotionMeta potionMeta = meta;
            int var31 = 0;
            if (((CharSequence)potionType).length() > 0) {
               try {
                  String var44 = potionType.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var44, "toUpperCase(...)");
                  PotionType baseType = PotionType.valueOf(var44);
                  potionMeta.setBasePotionType(baseType);
               } catch (IllegalArgumentException var27) {
               }
            }

            Iterable effectIterable = (Iterable)potionEffects;
            int effectForEachMarker = 0;

            for(Object effectElement : effectIterable) {
               String effectEntry = (String)effectElement;
               int var39 = 0;
               CharSequence var45 = (CharSequence)effectEntry;
               String[] effectSeparator = new String[]{":"};
               List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var45, effectSeparator, false, 0, 6, (Object)null);
               if (parts.size() >= 3) {
                  String var46 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var46, "toUpperCase(...)");
                  PotionEffectType effectType = PotionEffectType.getByName(var46);
                  Integer var47 = StringsKt.toIntOrNull((String)parts.get(1));
                  int duration = var47 != null ? var47 : 600;
                  var47 = StringsKt.toIntOrNull((String)parts.get(2));
                  int amplifier = var47 != null ? var47 : 0;
                  boolean ambient = parts.size() > 3 ? Boolean.parseBoolean((String)parts.get(3)) : false;
                  boolean particles = parts.size() > 4 ? Boolean.parseBoolean((String)parts.get(4)) : true;
                  boolean icon = parts.size() > 5 ? Boolean.parseBoolean((String)parts.get(5)) : true;
                  if (effectType != null) {
                     int var25 = 0;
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
}
