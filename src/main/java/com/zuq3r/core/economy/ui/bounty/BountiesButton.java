package com.zuq3r.core.economy.ui.bounty;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0013\u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/BountiesButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nBountiesMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountiesButton\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,113:1\n37#2,2:114\n*S KotlinDebug\n*F\n+ 1 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountiesButton\n*L\n104#1:114,2\n*E\n"})
public final class BountiesButton extends Button {
   @NotNull
   private final ConfigurationSection config;

   public BountiesButton() {
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTIES-MENU.REFRESH-BUTTON");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("NAME");
      Intrinsics.checkNotNull(var10000);
      String name = var10000;
      List var8 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var8, "getStringList(...)");
      List lore = var8;
      String var10002 = this.config.getString("MATERIAL");
      Intrinsics.checkNotNull(var10002);
      ItemBuilder var9 = (new ItemBuilder(Material.valueOf(var10002))).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var4 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var9.addLore((String[])Arrays.copyOf(var4, var4.length)).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      (new BountiesMenu()).openMenu(player);
      SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
   }
}
