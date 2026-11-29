package com.zuq3r.core.economy.utils.menu.pagination;

import java.util.ArrayList;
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
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J(\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/utils/menu/pagination/PageButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "mod", "", "menu", "Lcom/zuq3r/core/economy/utils/menu/pagination/PaginatedMenu;", "<init>", "(ILcom/zuq3r/core/economy/utils/menu/pagination/PaginatedMenu;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "i", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hb", "hasNext", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nPageButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageButton.kt\ncom/zuq3r/core/economy/utils/menu/pagination/PageButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1#2:87\n1563#3:88\n1634#3,3:89\n*S KotlinDebug\n*F\n+ 1 PageButton.kt\ncom/zuq3r/core/economy/utils/menu/pagination/PageButton\n*L\n54#1:88\n54#1:89,3\n*E\n"})
public final class PageButton extends Button {
   private final int mod;
   @NotNull
   private final PaginatedMenu menu;

   public PageButton(int mod, @NotNull PaginatedMenu menu) {
      super();
      Intrinsics.checkNotNullParameter(menu, "menu");
      this.mod = mod;
      this.menu = menu;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("GLOBAL.PAGE-MENU.MATERIAL");
      if (var10000 == null) {
         var10000 = "ARROW";
      }

      Material var35 = Material.getMaterial(var10000);
      if (var35 == null) {
         var35 = Material.ARROW;
      }

      Material material = var35;
      ItemStack itemStack = new ItemStack(material);
      ItemMeta itemMeta = itemStack.getItemMeta();
      String var36 = this.getPlugin().getMenusConfig().getConfig().getString("GLOBAL.PAGE-MENU.NEXT-BUTTON");
      if (var36 == null) {
         var36 = "&aɴᴇxᴛ";
      }

      String nextButton = var36;
      var36 = this.getPlugin().getMenusConfig().getConfig().getString("GLOBAL.PAGE-MENU.BACK-BUTTON");
      if (var36 == null) {
         var36 = "&aʙᴀᴄᴋ";
      }

      String backButton = var36;
      var36 = this.getPlugin().getMenusConfig().getConfig().getString("GLOBAL.PAGE-MENU.FIRST-PAGE-BUTTON");
      if (var36 == null) {
         var36 = "&aꜰɪʀѕᴛ ᴘᴀɢᴇ";
      }

      String firstPageButton = var36;
      var36 = this.getPlugin().getMenusConfig().getConfig().getString("GLOBAL.PAGE-MENU.LAST-PAGE-BUTTON");
      if (var36 == null) {
         var36 = "&aʟᴀѕᴛ ᴘᴀɢᴇ";
      }

      String lastPageButton = var36;
      List nextLoreRaw = this.getPlugin().getMenusConfig().getConfig().getStringList("GLOBAL.PAGE-MENU.NEXT-LORE");
      int var12 = 0;
      List var40;
      if (nextLoreRaw.isEmpty()) {
         var40 = CollectionsKt.listOf("&fClick to go to the next page");
      } else {
         Intrinsics.checkNotNull(nextLoreRaw);
         var40 = nextLoreRaw;
      }

      List nextLore = var40;
      List backLoreRaw = this.getPlugin().getMenusConfig().getConfig().getStringList("GLOBAL.PAGE-MENU.BACK-LORE");
      int var13 = 0;
      if (backLoreRaw.isEmpty()) {
         var40 = CollectionsKt.listOf("&fClick to go to the previous page");
      } else {
         Intrinsics.checkNotNull(backLoreRaw);
         var40 = backLoreRaw;
      }

      List backLore = var40;
      List firstLoreRaw = this.getPlugin().getMenusConfig().getConfig().getStringList("GLOBAL.PAGE-MENU.FIRST-PAGE-LORE");
      int var14 = 0;
      if (firstLoreRaw.isEmpty()) {
         var40 = CollectionsKt.listOf("&fJump to the first page");
      } else {
         Intrinsics.checkNotNull(firstLoreRaw);
         var40 = firstLoreRaw;
      }

      List firstPageLore = var40;
      List lastLoreRaw = this.getPlugin().getMenusConfig().getConfig().getStringList("GLOBAL.PAGE-MENU.LAST-PAGE-LORE");
      int var15 = 0;
      if (lastLoreRaw.isEmpty()) {
         var40 = CollectionsKt.listOf("&fJump to the last page");
      } else {
         Intrinsics.checkNotNull(lastLoreRaw);
         var40 = lastLoreRaw;
      }

      List lastPageLore = var40;
      if (itemMeta != null) {
         var15 = 0;
         String displayName = this.hasNext(player) ? (this.mod > 0 ? CC.INSTANCE.translate(nextButton) : CC.INSTANCE.translate(backButton)) : (this.mod > 0 ? CC.INSTANCE.translate(lastPageButton) : CC.INSTANCE.translate(firstPageButton));
         itemMeta.setDisplayName(displayName);
         List loreSource = this.hasNext(player) ? (this.mod > 0 ? nextLore : backLore) : (this.mod > 0 ? lastPageLore : firstPageLore);
         if (!((Collection)loreSource).isEmpty()) {
            Iterable $this$map$iv = (Iterable)loreSource;
            int $i$f$map = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            int $i$f$mapTo = 0;

            for(Object item$iv$iv : $this$map$iv) {
               String line = (String)item$iv$iv;
               int var28 = 0;
               destination$iv$iv.add(CC.INSTANCE.translate(line));
            }

            itemMeta.setLore((List)destination$iv$iv);
         }

         itemStack.setItemMeta(itemMeta);
      }

      itemStack.setDurability((short)7);
      return itemStack;
   }

   public void clicked(@NotNull Player player, int i, @NotNull ClickType clickType, int hb) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      if (clickType == ClickType.RIGHT) {
         Button.Companion.playNeutral(player);
      } else if (this.hasNext(player)) {
         this.menu.modPage(player, this.mod);
         Button.Companion.playNeutral(player);
      } else {
         Button.Companion.playFail(player);
      }

   }

   private final boolean hasNext(Player player) {
      int pg = this.menu.getPage() + this.mod;
      return pg > 0 && this.menu.getPages(player) >= pg;
   }
}
