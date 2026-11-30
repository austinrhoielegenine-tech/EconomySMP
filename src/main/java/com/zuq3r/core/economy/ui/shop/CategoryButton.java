package com.zuq3r.core.economy.ui.shop;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.ui.shop.categories.EndShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.FoodShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.GearShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.NetherShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.ShardShopMenu;
import com.zuq3r.core.economy.ui.shop.categories.extra.ExtraShopMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/CategoryButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "displayName", "", "material", "Lorg/bukkit/Material;", "lore", "", "menu", "permission", "noPermissionMessage", "noPermissionLore", "<init>", "(Ljava/lang/String;Lorg/bukkit/Material;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nShopMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShopMenu.kt\ncom/zuq3r/core/economy/ui/shop/CategoryButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class CategoryButton extends Button {
   @NotNull
   private final String displayName;
   @NotNull
   private final Material material;
   @NotNull
   private final List<String> lore;
   @NotNull
   private final String menu;
   @Nullable
   private final String permission;
   @Nullable
   private final String noPermissionMessage;
   @Nullable
   private final List<String> noPermissionLore;

   public CategoryButton(@NotNull String displayName, @NotNull Material material, @NotNull List<String> lore, @NotNull String menu, @Nullable String permission, @Nullable String noPermissionMessage, @Nullable List<String> noPermissionLore) {
      super();
      Intrinsics.checkNotNullParameter(displayName, "displayName");
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(lore, "lore");
      Intrinsics.checkNotNullParameter(menu, "menu");
      this.displayName = displayName;
      this.material = material;
      this.lore = lore;
      this.menu = menu;
      this.permission = permission;
      this.noPermissionMessage = noPermissionMessage;
      this.noPermissionLore = noPermissionLore;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      CharSequence var3 = (CharSequence)this.permission;
      List var10000;
      if (var3 != null && !StringsKt.isBlank(var3) && !player.hasPermission(this.permission)) {
         var10000 = this.noPermissionLore;
         if (var10000 == null) {
            var10000 = CollectionsKt.emptyList();
         }
      } else {
         var10000 = this.lore;
      }

      List activeLore = var10000;
      ItemBuilder builder = new ItemBuilder(this.material);\n      if (!this.displayName.isBlank()) {\n         builder.name(this.displayName);\n      }\n      return builder.addLore(activeLore).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      CharSequence var3 = (CharSequence)this.permission;
      if (var3 != null && !StringsKt.isBlank(var3) && !player.hasPermission(this.permission)) {
         String var10;
         label51: {
            var10 = this.noPermissionMessage;
            if (var10 != null) {
               String it = var10;
               int var6 = 0;
               var10 = !StringsKt.isBlank((CharSequence)it) ? it : null;
               if (var10 != null) {
                  break label51;
               }
            }

            var10 = "&cYou do not have permission to open this category.";
         }

         String msg = var10;
         player.sendMessage(CC.INSTANCE.translate(msg));
      } else {
         if (com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(this.menu, "{extra-", false, 2, (Object)null) && com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(this.menu, "-menu}", false, 2, (Object)null)) {
            Integer var10000 = StringsKt.toIntOrNull(StringsKt.removeSuffix(StringsKt.removePrefix(this.menu, (CharSequence)"{extra-"), (CharSequence)"-menu}"));
            int menuNumber = var10000 != null ? var10000 : 1;
            (new ExtraShopMenu(menuNumber)).openMenu(player);
         } else if (Intrinsics.areEqual(this.menu, "{end-menu}")) {
            (new EndShopMenu()).openMenu(player);
         } else if (Intrinsics.areEqual(this.menu, "{nether-menu}")) {
            (new NetherShopMenu()).openMenu(player);
         } else if (Intrinsics.areEqual(this.menu, "{gear-menu}")) {
            (new GearShopMenu()).openMenu(player);
         } else if (Intrinsics.areEqual(this.menu, "{food-menu}")) {
            (new FoodShopMenu()).openMenu(player);
         } else if (Intrinsics.areEqual(this.menu, "{shard-menu}")) {
            (new ShardShopMenu()).openMenu(player);
         }

         SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      }
   }
}
