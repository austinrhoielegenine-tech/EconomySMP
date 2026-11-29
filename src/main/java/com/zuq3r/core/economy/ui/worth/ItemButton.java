package com.zuq3r.core.economy.ui.worth;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"},
   d2 = {"Lcom/zuq3r/core/economy/ui/worth/ItemButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "price", "", "cachedName", "", "enchants", "", "Lorg/bukkit/enchantments/Enchantment;", "", "potionType", "Lorg/bukkit/potion/PotionType;", "<init>", "(Lorg/bukkit/Material;DLjava/lang/String;Ljava/util/Map;Lorg/bukkit/potion/PotionType;)V", "getPrice", "()D", "getCachedName", "()Ljava/lang/String;", "cachedItem", "Lorg/bukkit/inventory/ItemStack;", "getCachedItem", "()Lorg/bukkit/inventory/ItemStack;", "cachedItem$delegate", "Lkotlin/Lazy;", "getButtonItem", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nWorthMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorthMenu.kt\ncom/zuq3r/core/economy/ui/worth/ItemButton\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,161:1\n216#2,2:162\n*S KotlinDebug\n*F\n+ 1 WorthMenu.kt\ncom/zuq3r/core/economy/ui/worth/ItemButton\n*L\n89#1:162,2\n*E\n"})
public final class ItemButton extends Button {
   @NotNull
   private final Material material;
   private final double price;
   @NotNull
   private final String cachedName;
   @NotNull
   private final Map<Enchantment, Integer> enchants;
   @Nullable
   private final PotionType potionType;
   @NotNull
   private final Lazy cachedItem$delegate;

   public ItemButton(@NotNull Material material, double price, @NotNull String cachedName, @NotNull Map<Enchantment, Integer> enchants, @Nullable PotionType potionType) {
      super();
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(cachedName, "cachedName");
      Intrinsics.checkNotNullParameter(enchants, "enchants");
      this.material = material;
      this.price = price;
      this.cachedName = cachedName;
      this.enchants = enchants;
      this.potionType = potionType;
      this.cachedItem$delegate = LazyKt.lazy(() -> ItemButton.cachedItem_delegate$lambda$0(this));
   }

   // $FF: synthetic method
   public ItemButton(Material var1, double var2, String var4, Map var5, PotionType var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 8) != 0) {
         var5 = MapsKt.emptyMap();
      }

      if ((var7 & 16) != 0) {
         var6 = null;
      }

      this(var1, var2, var4, var5, var6);
   }

   public final double getPrice() {
      return this.price;
   }

   @NotNull
   public final String getCachedName() {
      return this.cachedName;
   }

   private final ItemStack getCachedItem() {
      Lazy var1 = this.cachedItem$delegate;
      return (ItemStack)var1.getValue();
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.getCachedItem();
   }

   private static final ItemStack cachedItem_delegate$lambda$0(ItemButton this$0) {
      String var10000 = this$0.getPlugin().getMenusConfig().getConfig().getString("WORTH-MENU.FORMAT");
      if (var10000 == null) {
         var10000 = "&fPrice: &a$" + this$0.price;
      }

      String format = var10000;
      String loreLine = com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(format, "{item}", this$0.cachedName, false, 4, (Object)null), "{price}", PlayerUtils.INSTANCE.getNicestInteger(this$0.price), false, 4, (Object)null);
      ItemBuilder var20 = (new ItemBuilder(this$0.material)).name("&f" + this$0.cachedName);
      String[] var4 = new String[]{loreLine};
      ItemBuilder builder = var20.lore(var4);
      ItemStack var21;
      if (this$0.material == Material.ENCHANTED_BOOK) {
         ItemStack item = builder.build();
         ItemMeta var6 = item.getItemMeta();
         EnchantmentStorageMeta meta = var6 instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)var6 : null;
         Map $this$forEach$iv = this$0.enchants;
         int $i$f$forEach = 0;

         for(Map.Entry element$iv : (Iterable<Map.Entry>)(Iterable)$this$forEach$iv.entrySet()) {
            int var11 = 0;
            Enchantment enchant = (Enchantment)element$iv.getKey();
            int level = ((Number)element$iv.getValue()).intValue();
            if (meta != null) {
               meta.addStoredEnchant(enchant, level, true);
            }
         }

         item.setItemMeta((ItemMeta)meta);
         var21 = item;
      } else if (this$0.material != Material.POTION && this$0.material != Material.SPLASH_POTION && this$0.material != Material.LINGERING_POTION) {
         var21 = builder.build();
      } else {
         ItemStack item = builder.build();
         ItemMeta var19 = item.getItemMeta();
         PotionMeta meta = var19 instanceof PotionMeta ? (PotionMeta)var19 : null;
         if (this$0.potionType != null && meta != null) {
            try {
               meta.setBasePotionData(new PotionData(this$0.potionType));
            } catch (Exception var14) {
            }
         }

         item.setItemMeta((ItemMeta)meta);
         var21 = item;
      }

      return var21;
   }
}
