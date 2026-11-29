package com.zuq3r.core.economy.ui.sell;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/ui/sell/MaterialButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "amount", "", "price", "", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "<init>", "(Lorg/bukkit/Material;IDLorg/bukkit/configuration/ConfigurationSection;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellHistoryMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/MaterialButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,115:1\n1563#2:116\n1634#2,3:117\n37#3,2:120\n*S KotlinDebug\n*F\n+ 1 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/MaterialButton\n*L\n76#1:116\n76#1:117,3\n82#1:120,2\n*E\n"})
public final class MaterialButton extends Button {
   @NotNull
   private final Material material;
   private final int amount;
   private final double price;
   @NotNull
   private final ConfigurationSection config;

   public MaterialButton(@NotNull Material material, int amount, double price, @NotNull ConfigurationSection config) {
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(config, "config");
      super();
      this.material = material;
      this.amount = amount;
      this.price = price;
      this.config = config;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      List loreTemplate = var10000;
      Iterable $this$map$iv = (Iterable)loreTemplate;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var12 = 0;
         Intrinsics.checkNotNull(it);
         destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{price}", PlayerUtils.INSTANCE.getNicestInteger(this.price), false, 4, (Object)null), "{amount}", String.valueOf(this.amount), false, 4, (Object)null));
      }

      List lore = (List)destination$iv$iv;
      ItemBuilder var16 = new ItemBuilder(this.material);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var14 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var16.addLore((String[])Arrays.copyOf(var14, var14.length)).build();
   }
}
