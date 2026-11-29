package com.zuq3r.core.economy.ui.pay;

import kotlin.Metadata;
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
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
   d2 = {"Lcom/zuq3r/core/economy/ui/pay/PayPlayerButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "targetName", "", "<init>", "(Ljava/lang/String;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class PayPlayerButton extends Button {
   @NotNull
   private final String targetName;

   public PayPlayerButton(@NotNull String targetName) {
      super();
      Intrinsics.checkNotNullParameter(targetName, "targetName");
      this.targetName = targetName;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.PLAYER-BUTTON.MATERIAL");
      if (var10000 == null) {
         var10000 = "PLAYER_HEAD";
      }

      Material material;
      label15: {
         Material var6 = Material.matchMaterial(var10000);
         Intrinsics.checkNotNull(var6);
         material = var6;
         String var4 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.PLAYER-BUTTON.TITLE");
         if (var4 != null) {
            String var5 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var4, "{player}", this.targetName, false, 4, (Object)null);
            if (var5 != null) {
               var10000 = var5;
               break label15;
            }
         }

         var10000 = this.targetName;
      }

      String name = var10000;
      return (new ItemBuilder(material)).name(name).owner(this.targetName).durability((short)3).build();
   }
}
