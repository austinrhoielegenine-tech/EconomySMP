package com.zuq3r.core.economy.ui.shop;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0016J\u0018\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u00070\u000f¢\u0006\u0002\b\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0011\u001a\u00070\u000f¢\u0006\u0002\b\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/AddShopButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "title", "", "increment", "", "quantityReference", "Lkotlin/reflect/KMutableProperty0;", "override", "", "material", "Lorg/bukkit/Material;", "<init>", "(Ljava/lang/String;ILkotlin/reflect/KMutableProperty0;ZLorg/bukkit/Material;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "buttonConfig", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "shouldUpdate", "Economy"}
)
public final class AddShopButton extends Button {
   @NotNull
   private final String title;
   private final int increment;
   @NotNull
   private final KMutableProperty0<Integer> quantityReference;
   private final boolean override;
   @NotNull
   private final Material material;
   @NotNull
   private final ConfigurationSection config;
   @NotNull
   private final ConfigurationSection buttonConfig;

   public AddShopButton(@NotNull String title, int increment, @NotNull KMutableProperty0<Integer> quantityReference, boolean override, @NotNull Material material) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(quantityReference, "quantityReference");
      Intrinsics.checkNotNullParameter(material, "material");
      super();
      this.title = title;
      this.increment = increment;
      this.quantityReference = quantityReference;
      this.override = override;
      this.material = material;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU.RESTRICTIONS");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
      var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("PURCHASE-SHOP-MENU.BUTTONS.QUANTITY_ADJUST.ADD");
      Intrinsics.checkNotNull(var10001);
      this.buttonConfig = var10001;
   }

   // $FF: synthetic method
   public AddShopButton(String var1, int var2, KMutableProperty0 var3, boolean var4, Material var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 8) != 0) {
         var4 = false;
      }

      this(var1, var2, var3, var4, var5);
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.buttonConfig.getString("MATERIAL");
      if (var10000 == null) {
         var10000 = "LIME_STAINED_GLASS_PANE";
      }

      Material buttonMaterial = Material.valueOf(var10000);
      int displayAmount = this.override ? 64 : (this.increment > 64 ? 64 : this.increment);
      return (new ItemBuilder(buttonMaterial)).name(CC.INSTANCE.translate(this.title)).amount(displayAmount).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      ConfigurationSection var10000 = this.config.getConfigurationSection(this.material.name());
      if (var10000 == null) {
         var10000 = this.config.getConfigurationSection("DEFAULT");
      }

      ConfigurationSection section = var10000;
      int maxQuantity = section != null ? section.getInt("MAX_QUANTITY", 64) : 64;
      if (this.override) {
         this.quantityReference.set(maxQuantity);
      } else {
         this.quantityReference.set(RangesKt.coerceAtMost(((Number)this.quantityReference.get()).intValue() + this.increment, maxQuantity));
      }

   }

   public boolean shouldUpdate(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      return true;
   }
}
