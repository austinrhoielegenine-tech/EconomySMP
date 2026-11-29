package com.zuq3r.core.economy.sell.services;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bson.Document;
import org.bukkit.block.BlockState;
import org.bukkit.block.ShulkerBox;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionType;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProgressData;
import com.zuq3r.core.economy.data.profile.progress.LevelSystem;
import com.zuq3r.core.economy.sell.ItemCategoryManager;
import com.zuq3r.core.economy.sell.data.SellResult;
import com.zuq3r.core.economy.utils.worth.WorthCache;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001c\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\u0006\u0010\u0012\u001a\u00020\u0013J,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u001bH\u0002J,\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0010\u0010'\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\b\u001a.\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n \u000b*\u0015\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\r¢\u0006\u0002\b\f0\t¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("},
   d2 = {"Lcom/zuq3r/core/economy/sell/services/SellProcessingService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "categoryManager", "Lcom/zuq3r/core/economy/sell/ItemCategoryManager;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;Lcom/zuq3r/core/economy/sell/ItemCategoryManager;)V", "blockedItems", "", "", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "", "processInventoryContents", "Lcom/zuq3r/core/economy/sell/data/SellResult;", "inventory", "Lorg/bukkit/inventory/Inventory;", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "processItems", "contents", "Lorg/bukkit/inventory/ItemStack;", "processRegularItem", "", "item", "statCategoryEarnings", "", "processShulkerContents", "getMultiplierForCategory", "category", "updateSellHistory", "", "materialName", "amount", "", "worth", "isShulkerBox", "", "getWorthKey", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellProcessingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellProcessingService.kt\ncom/zuq3r/core/economy/sell/services/SellProcessingService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,197:1\n1869#2,2:198\n1869#2,2:200\n382#3,7:202\n*S KotlinDebug\n*F\n+ 1 SellProcessingService.kt\ncom/zuq3r/core/economy/sell/services/SellProcessingService\n*L\n36#1:198,2\n51#1:200,2\n140#1:202,7\n*E\n"})
public final class SellProcessingService {
   @NotNull
   private final EconomyPlugin plugin;
   @NotNull
   private final ItemCategoryManager categoryManager;
   @NotNull
   private final List<String> blockedItems;

   public SellProcessingService(@NotNull EconomyPlugin plugin, @NotNull ItemCategoryManager categoryManager) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      Intrinsics.checkNotNullParameter(categoryManager, "categoryManager");
      this.plugin = plugin;
      this.categoryManager = categoryManager;
      List var10001 = this.plugin.getWorthConfig().getConfig().getStringList("BLOCK-ITEMS");
      Intrinsics.checkNotNullExpressionValue(var10001, "getStringList(...)");
      this.blockedItems = var10001;
   }

   @NotNull
   public final SellResult processInventoryContents(@NotNull Inventory inventory, @NotNull Profile profile) {
      Intrinsics.checkNotNullParameter(inventory, "inventory");
      Intrinsics.checkNotNullParameter(profile, "profile");
      ItemStack[] var10001 = inventory.getContents();
      Intrinsics.checkNotNullExpressionValue(var10001, "getContents(...)");
      return this.processItems(ArraysKt.filterNotNull(var10001), profile);
   }

   @NotNull
   public final SellResult processItems(@NotNull List<? extends ItemStack> contents, @NotNull Profile profile) {
      Intrinsics.checkNotNullParameter(contents, "contents");
      Intrinsics.checkNotNullParameter(profile, "profile");
      if (contents.isEmpty()) {
         return new SellResult((double)0.0F, MapsKt.emptyMap(), CollectionsKt.emptyList());
      } else {
         List itemsToReturn = (List)(new ArrayList());
         List validItems = (List)(new ArrayList());
         Iterable $this$forEach$iv = (Iterable)contents;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            ItemStack item = (ItemStack)element$iv;
            int var10 = 0;
            if (this.blockedItems.contains(item.getType().name())) {
               itemsToReturn.add(item);
            } else {
               validItems.add(item);
            }
         }

         if (validItems.isEmpty()) {
            return new SellResult((double)0.0F, MapsKt.emptyMap(), itemsToReturn);
         } else {
            double totalWorth = (double)0.0F;
            Map statCategoryEarnings = (Map)(new LinkedHashMap());
            Iterable $this$forEach$iv_100 = (Iterable)validItems;
            int $i$f$forEach_101 = 0;

            for(Object element$iv : $this$forEach$iv_100) {
               ItemStack item = (ItemStack)element$iv;
               int var12 = 0;
               double itemResult = this.isShulkerBox(item) ? this.processShulkerContents(item, profile, statCategoryEarnings) : this.processRegularItem(item, profile, statCategoryEarnings);
               totalWorth += itemResult;
            }

            return new SellResult(totalWorth, statCategoryEarnings, itemsToReturn);
         }
      }
   }

   private final double processRegularItem(ItemStack item, Profile profile, Map<String, Double> statCategoryEarnings) {
      String worthKey = this.getWorthKey(item);
      double worth = WorthCache.INSTANCE.getPrice(worthKey);
      if (worth <= (double)0.0F) {
         return (double)0.0F;
      } else {
         String category = this.categoryManager.getItemCategory(item.getType().name());
         double multiplier = this.getMultiplierForCategory(category, profile);
         int amount = Math.max(item.getAmount(), 0);
         double itemWorth = worth * (double)amount * multiplier;
         if (((CharSequence)category).length() > 0) {
            statCategoryEarnings.put(category, ((Number)statCategoryEarnings.getOrDefault(category, (double)0.0F)).doubleValue() + itemWorth);
         }

         this.updateSellHistory(profile, item.getType().name(), amount, itemWorth);
         return itemWorth;
      }
   }

   private final double processShulkerContents(ItemStack item, Profile profile, Map<String, Double> statCategoryEarnings) {
      if (!this.isShulkerBox(item)) {
         return (double)0.0F;
      } else {
         ItemMeta var6 = item.getItemMeta();
         BlockStateMeta var10000 = var6 instanceof BlockStateMeta ? (BlockStateMeta)var6 : null;
         if ((var6 instanceof BlockStateMeta ? (BlockStateMeta)var6 : null) == null) {
            return (double)0.0F;
         } else {
            BlockStateMeta meta = var10000;
            BlockState var7 = meta.getBlockState();
            ShulkerBox var14 = var7 instanceof ShulkerBox ? (ShulkerBox)var7 : null;
            if ((var7 instanceof ShulkerBox ? (ShulkerBox)var7 : null) == null) {
               return (double)0.0F;
            } else {
               ShulkerBox shulkerBox = var14;
               double totalShulkerContentsWorth = (double)0.0F;
               ItemStack[] var15 = shulkerBox.getInventory().getContents();
               Intrinsics.checkNotNullExpressionValue(var15, "getContents(...)");

               for(ItemStack shulkerItem : ArraysKt.filterNotNull(var15)) {
                  if (!this.blockedItems.contains(shulkerItem.getType().name())) {
                     double itemResult = this.isShulkerBox(shulkerItem) ? this.processShulkerContents(shulkerItem, profile, statCategoryEarnings) : this.processRegularItem(shulkerItem, profile, statCategoryEarnings);
                     totalShulkerContentsWorth += itemResult;
                  }
               }

               double shulkerWorth = this.processRegularItem(item, profile, statCategoryEarnings);
               return totalShulkerContentsWorth + shulkerWorth;
            }
         }
      }
   }

   private final double getMultiplierForCategory(String category, Profile profile) {
      boolean enabled = this.plugin.getMainConfig().getConfig().getBoolean("SETTINGS.SELL-MULTIPLIER", true);
      if (!enabled) {
         return (double)1.0F;
      } else {
         double var10000;
         if (((CharSequence)category).length() > 0) {
            ProgressData statData = (ProgressData)profile.getStats().get(category);
            var10000 = LevelSystem.INSTANCE.getMultiplierForLevel(statData != null ? statData.getCurrentLevel() : 0);
         } else {
            var10000 = (double)1.0F;
         }

         return var10000;
      }
   }

   private final void updateSellHistory(Profile profile, String materialName, int amount, double worth) {
      Map $this$getOrPut$iv = profile.getSellHistory().getSoldItems();
      int $i$f$getOrPut = 0;
      Object value$iv = $this$getOrPut$iv.get(materialName);
      Object var10000;
      if (value$iv == null) {
         int var11 = 0;
         Document $this$updateSellHistory_u24lambda_u240_u240 = new Document();
         int var14 = 0;
         $this$updateSellHistory_u24lambda_u240_u240.append("amount", 0);
         $this$updateSellHistory_u24lambda_u240_u240.append("price", (double)0.0F);
         $this$getOrPut$iv.put(materialName, $this$updateSellHistory_u24lambda_u240_u240);
         var10000 = $this$updateSellHistory_u24lambda_u240_u240;
      } else {
         var10000 = value$iv;
      }

      Document soldItem = (Document)var10000;
      $i$f$getOrPut = 0;
      soldItem.put("amount", soldItem.getInteger("amount") + amount);
      soldItem.put("price", soldItem.getDouble("price") + worth);
   }

   private final boolean isShulkerBox(ItemStack item) {
      return com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(item.getType().name(), "SHULKER_BOX", false, 2, (Object)null);
   }

   private final String getWorthKey(ItemStack item) {
      String materialName = item.getType().name();
      if (Intrinsics.areEqual(materialName, "ENCHANTED_BOOK")) {
         ItemMeta basePotionData = item.getItemMeta();
         EnchantmentStorageMeta var17 = basePotionData instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)basePotionData : null;
         if ((basePotionData instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)basePotionData : null) == null) {
            return materialName;
         } else {
            EnchantmentStorageMeta meta = var17;
            if (meta.getStoredEnchants().isEmpty()) {
               return materialName;
            } else {
               Map.Entry var4 = (Map.Entry)CollectionsKt.first((Iterable)meta.getStoredEnchants().entrySet());
               Enchantment enchant = (Enchantment)var4.getKey();
               Integer level = (Integer)var4.getValue();
               String var20 = enchant.getKey().getKey();
               Intrinsics.checkNotNullExpressionValue(var20, "getKey(...)");
               var20 = var20.toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var20, "toUpperCase(...)");
               return materialName + ":" + var20 + ":" + level;
            }
         }
      } else {
         switch (materialName.hashCode()) {
            case -1929101933:
               if (!materialName.equals("POTION")) {
                  return materialName;
               }
               break;
            case 647953427:
               if (!materialName.equals("LINGERING_POTION")) {
                  return materialName;
               }
               break;
            case 1854040683:
               if (!materialName.equals("SPLASH_POTION")) {
                  return materialName;
               }
               break;
            default:
               return materialName;
         }

         ItemMeta enchant = item.getItemMeta();
         PotionMeta var10000 = enchant instanceof PotionMeta ? (PotionMeta)enchant : null;
         if ((enchant instanceof PotionMeta ? (PotionMeta)enchant : null) == null) {
            return materialName;
         } else {
            PotionMeta meta = var10000;

            PotionType baseType;

            try {
               baseType = meta.getBasePotionType();
            } catch (Exception var7) {
               baseType = null;
            }

            if (baseType == null) {
               List var16 = meta.getCustomEffects();
               Intrinsics.checkNotNullExpressionValue(var16, "getCustomEffects(...)");
               List customEffects = var16;
               if (!((Collection)customEffects).isEmpty()) {
                  PotionEffect firstEffect = (PotionEffect)CollectionsKt.first(customEffects);
                  String var18 = firstEffect.getType().getName();
                  Intrinsics.checkNotNullExpressionValue(var18, "getName(...)");
                  var18 = var18.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var18, "toUpperCase(...)");
                  return materialName + ":" + var18;
               } else {
                  return materialName + ":CUSTOM";
               }
            } else {
               PotionType var15 = baseType;
               Intrinsics.checkNotNullExpressionValue(var15, "getType(...)");
               PotionType type = var15;
               String var10001 = type.name().toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
               return materialName + ":" + var10001;
            }
         }
      }
   }
}
