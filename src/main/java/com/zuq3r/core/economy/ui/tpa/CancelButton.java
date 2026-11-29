package com.zuq3r.core.economy.ui.tpa;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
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
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R\u0013\u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/tpa/CancelButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
@SourceDebugExtension({"SMAP\nTpaConfirmMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/CancelButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,203:1\n1#2:204\n37#3,2:205\n*S KotlinDebug\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/CancelButton\n*L\n152#1:205,2\n*E\n"})
public final class CancelButton extends Button {
   @NotNull
   private final ConfigurationSection config;

   public CancelButton() {
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TPA-CONFIRM-MENU.BUTTONS.CANCEL");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MATERIAL");
      if (var10000 == null) {
         var10000 = "RED_STAINED_GLASS_PANE";
      }

      Material var11 = Material.matchMaterial(var10000);
      Intrinsics.checkNotNull(var11);
      Material material = var11;
      String var12 = this.config.getString("NAME");
      if (var12 == null) {
         var12 = "&cᴄᴀɴᴄᴇʟ";
      }

      String name = var12;
      Collection var5 = (Collection)this.config.getStringList("LORE");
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

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      player.closeInventory();
   }
}
