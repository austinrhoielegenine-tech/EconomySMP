package com.zuq3r.core.economy.ui.billford;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Material;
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
   d2 = {"Lcom/zuq3r/core/economy/ui/billford/SelectedItemButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "quantity", "", "<init>", "(Lorg/bukkit/Material;I)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class SelectedItemButton extends Button {
   @NotNull
   private final Material material;
   private final int quantity;

   public SelectedItemButton(@NotNull Material material, int quantity) {
      super();
      Intrinsics.checkNotNullParameter(material, "material");
      this.material = material;
      this.quantity = quantity;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(this.material.name(), "_", " ", false, 4, (Object)null).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      CharSequence var4 = (CharSequence)var10000;
      String[] var3 = new String[]{" "};
      String materialName = com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)com.zuq3r.core.economy.utils.KtDefaults.split$default(var4, var3, false, 0, 6, (Object)null), (CharSequence)" ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (kotlin.jvm.functions.Function1)((Object __x) -> SelectedItemButton.getButtonItem$lambda$0((String)__x)), 30, (Object)null);
      return (new ItemBuilder(this.material)).amount(this.quantity).name("&f" + materialName).build();
   }

   private static final CharSequence getButtonItem$lambda$0(String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (CharSequence)StringsKt.capitalize(it);
   }
}
