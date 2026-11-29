package com.zuq3r.core.economy.ui.billford;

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
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/billford/RewardItemButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "quantity", "", "<init>", "(Lorg/bukkit/Material;I)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nBillfordMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillfordMenu.kt\ncom/zuq3r/core/economy/ui/billford/RewardItemButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1869#2,2:271\n*S KotlinDebug\n*F\n+ 1 BillfordMenu.kt\ncom/zuq3r/core/economy/ui/billford/RewardItemButton\n*L\n228#1:271,2\n*E\n"})
public final class RewardItemButton extends Button {
   @NotNull
   private final Material material;
   private final int quantity;

   public RewardItemButton(@NotNull Material material, int quantity) {
      super();
      Intrinsics.checkNotNullParameter(material, "material");
      this.material = material;
      this.quantity = quantity;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      int current = this.getPlugin().getBillfordConfig().getConfig().getInt("CURRENT");
      List var10000 = this.getPlugin().getBillfordConfig().getConfig().getStringList("BILLFORD." + current + ".REWARD.ENCHANTMENTS");
      Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      List enchantments = var10000;
      var10000 = this.getPlugin().getBillfordConfig().getConfig().getStringList("BILLFORD." + current + ".REWARD.LORE");
      Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      List lore = var10000;
      String displayName = this.getPlugin().getBillfordConfig().getConfig().getString("BILLFORD." + current + ".REWARD.TITLE");
      String var23 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(this.material.name(), "_", " ", false, 4, (Object)null).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var23, "toLowerCase(...)");
      CharSequence var24 = (CharSequence)var23;
      String[] var7 = new String[]{" "};
      String materialName = com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)com.zuq3r.core.economy.utils.KtDefaults.split$default(var24, var7, false, 0, 6, (Object)null), (CharSequence)" ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (kotlin.jvm.functions.Function1)((Object __x) -> RewardItemButton.getButtonItem$lambda$0((String)__x)), 30, (Object)null);
      ItemBuilder var25 = (new ItemBuilder(this.material)).amount(this.quantity);
      String var10001 = displayName;
      if (displayName == null) {
         var10001 = "&f" + materialName;
      }

      ItemBuilder var20 = var25.name(var10001).addLore(lore);
      ItemBuilder $this$getButtonItem_u24lambda_u241 = var20;
      int var9 = 0;
      Iterable $this$forEach$iv = (Iterable)enchantments;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         String enchantmentEntry = (String)element$iv;
         int var15 = 0;
         Intrinsics.checkNotNull(enchantmentEntry);
         CharSequence var26 = (CharSequence)enchantmentEntry;
         String[] enchantmentName_arr70 = new String[]{":"};
         String enchantmentName;
         List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var26, enchantmentName_arr70, false, 0, 6, (Object)null);
         if (parts.size() == 2) {
            String var27 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var27, "toUpperCase(...)");
            enchantmentName = var27;
            Integer var28 = StringsKt.toIntOrNull((String)parts.get(1));
            int level = var28 != null ? var28 : 1;
            Enchantment enchantment = Enchantment.getByName(enchantmentName);
            if (enchantment != null) {
               $this$getButtonItem_u24lambda_u241.enchant(enchantment, level);
            }
         }
      }

      return var20.build();
   }

   private static final CharSequence getButtonItem$lambda$0(String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (CharSequence)StringsKt.capitalize(it);
   }
}
