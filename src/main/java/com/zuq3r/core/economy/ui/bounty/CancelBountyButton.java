package com.zuq3r.core.economy.ui.bounty;

import java.util.ArrayList;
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
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R\u0013\u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/CancelBountyButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
@SourceDebugExtension({"SMAP\nConfirmBountyMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmBountyMenu.kt\ncom/zuq3r/core/economy/ui/bounty/CancelBountyButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,157:1\n1563#2:158\n1634#2,3:159\n37#3,2:162\n*S KotlinDebug\n*F\n+ 1 ConfirmBountyMenu.kt\ncom/zuq3r/core/economy/ui/bounty/CancelBountyButton\n*L\n81#1:158\n81#1:159,3\n85#1:162,2\n*E\n"})
public final class CancelBountyButton extends Button {
   @NotNull
   private final ConfigurationSection config;

   public CancelBountyButton() {
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTY-CONFIRM-MENU.CANCEL-BUTTON");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MATERIAL", "RED_STAINED_GLASS_PANE");
      Intrinsics.checkNotNull(var10000);
      Material material = Material.valueOf(var10000);
      CC var17 = CC.INSTANCE;
      String var10001 = this.config.getString("NAME", "&#FC0000ᴄᴀɴᴄᴇʟ");
      Intrinsics.checkNotNull(var10001);
      String name = var17.translate(var10001);
      List var18 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var18, "getStringList(...)");
      Iterable $this$map$iv = (Iterable)var18;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var13 = 0;
         CC var19 = CC.INSTANCE;
         Intrinsics.checkNotNull(it);
         destination$iv$iv.add(var19.translate(it));
      }

      List lore = (List)destination$iv$iv;
      ItemBuilder var20 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var15 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var20.addLore((String[])Arrays.copyOf(var15, var15.length)).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      player.closeInventory();
   }
}
