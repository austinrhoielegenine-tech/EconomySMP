package com.zuq3r.core.economy.ui.shop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KMutableProperty0;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u00070\r¢\u0006\u0002\b\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u00070\r¢\u0006\u0002\b\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/RemoveShopButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "title", "", "decrement", "", "quantityReference", "Lkotlin/reflect/KMutableProperty0;", "material", "Lorg/bukkit/Material;", "<init>", "(Ljava/lang/String;ILkotlin/reflect/KMutableProperty0;Lorg/bukkit/Material;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "buttonConfig", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "shouldUpdate", "", "Economy"}
)
public final class RemoveShopButton extends Button {
   @NotNull
   private final String title;
   private final int decrement;
   @NotNull
   private final KMutableProperty0<Integer> quantityReference;
   @NotNull
   private final Material material;
   @NotNull
   private final ConfigurationSection config;
   @NotNull
   private final ConfigurationSection buttonConfig;

   public RemoveShopButton(@NotNull String title, int decrement, @NotNull KMutableProperty0<Integer> quantityReference, @NotNull Material material) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(quantityReference, "quantityReference");
      Intrinsics.checkNotNullParameter(material, "material");
      super();
      this.title = title;
      this.decrement = decrement;
      this.quantityReference = quantityReference;
      this.material = material;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU.RESTRICTIONS");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
      var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU.BUTTONS.QUANTITY_ADJUST.REMOVE");
      Intrinsics.checkNotNull(var10001);
      this.buttonConfig = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = new ItemBuilder;
      String var10002 = this.buttonConfig.getString("MATERIAL");
      if (var10002 == null) {
         var10002 = "RED_STAINED_GLASS_PANE";
      }

      var10000.<init>(Material.valueOf(var10002));
      return var10000.name(CC.INSTANCE.translate(this.title)).amount(RangesKt.coerceAtMost(this.decrement, 64)).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      ConfigurationSection var10000 = this.config.getConfigurationSection(this.material.name());
      if (var10000 == null) {
         var10000 = this.config.getConfigurationSection("DEFAULT");
      }

      ConfigurationSection section = var10000;
      int minQuantity = section != null ? section.getInt("MIN_QUANTITY", 1) : 1;
      this.quantityReference.set(RangesKt.coerceAtLeast(((Number)this.quantityReference.get()).intValue() - this.decrement, minQuantity));
   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }
}
