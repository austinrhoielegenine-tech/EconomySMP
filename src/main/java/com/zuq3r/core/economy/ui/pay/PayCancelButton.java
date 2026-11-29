package com.zuq3r.core.economy.ui.pay;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/pay/PayCancelButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPayConfirmMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayConfirmMenu.kt\ncom/zuq3r/core/economy/ui/pay/PayCancelButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,198:1\n1#2:199\n37#3,2:200\n*S KotlinDebug\n*F\n+ 1 PayConfirmMenu.kt\ncom/zuq3r/core/economy/ui/pay/PayCancelButton\n*L\n191#1:200,2\n*E\n"})
public final class PayCancelButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.CANCEL-BUTTON.MATERIAL");
      if (var10000 == null) {
         var10000 = "RED_STAINED_GLASS_PANE";
      }

      Material var11 = Material.matchMaterial(var10000);
      Intrinsics.checkNotNull(var11);
      Material material = var11;
      String var12 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.CANCEL-BUTTON.TITLE");
      if (var12 == null) {
         var12 = "&cᴄᴀɴᴄᴇʟ";
      }

      String name = var12;
      Collection var5 = (Collection)this.getPlugin().getMenusConfig().getConfig().getStringList("PAY-CONFIRM-MENU.CANCEL-BUTTON.LORE");
      Object var13;
      if (var5.isEmpty()) {
         int thisCollection$iv = 0;
         var13 = CollectionsKt.listOf("&fᴄʟɪᴄᴋ ᴛᴏ ᴄᴀɴᴄᴇʟ");
      } else {
         var13 = var5;
      }

      List lore = (List)var13;
      ItemBuilder var14 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var9 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var14.addLore((String[])Arrays.copyOf(var9, var9.length)).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      player.closeInventory();
   }
}
