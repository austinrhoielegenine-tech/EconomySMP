package com.zuq3r.core.economy.ui.shop;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/ShopMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "categories", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nShopMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShopMenu.kt\ncom/zuq3r/core/economy/ui/shop/ShopMenu\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class ShopMenu extends Menu {
   @NotNull
   private final FileConfiguration config = this.getPlugin().getShopConfig().getConfig();
   @Nullable
   private final ConfigurationSection categories;

   public ShopMenu() {
      this.categories = this.config.getConfigurationSection("CATEGORIES");
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.categories;
      Intrinsics.checkNotNull(var10000);
      String var2 = var10000.getString("MENU-TITLE");
      Intrinsics.checkNotNull(var2);
      return var2;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      HashMap buttons = new HashMap();
      ConfigurationSection var10000 = this.categories;
      Intrinsics.checkNotNull(var10000);

      for(String categoryKey : var10000.getKeys(false)) {
         var10000 = this.categories.getConfigurationSection(categoryKey);
         if (var10000 != null) {
            ConfigurationSection category = var10000;
            boolean enabled = category.getBoolean("ENABLED", true);
            if (enabled) {
               String var19 = category.getString("MATERIAL", "STONE");
               Intrinsics.checkNotNull(var19);
               Material material = Material.valueOf(var19);
               String displayName = category.getString("DISPLAY-NAME", "");
               int slot = category.getInt("SLOT", 0);
               List var20 = category.getStringList("LORE");
               Intrinsics.checkNotNullExpressionValue(var20, "getStringList(...)");
               List lore = var20;
               String openMenu = category.getString("OPEN-MENU", "");
               String permission = category.getString("PERMISSION");
               String noPermissionMessage = category.getString("NO-PERMISSION-MESSAGE");
               if (category.isList("NO-PERMISSION-LORE")) {
                  List var15 = category.getStringList("NO-PERMISSION-LORE");
                  Intrinsics.checkNotNull(var15);
                  var20 = var15;
               } else {
                  label22: {
                     String var22 = category.getString("NO-PERMISSION-LORE");
                     if (var22 != null) {
                        String it = var22;
                        int var17 = 0;
                        var20 = CollectionsKt.listOf(it);
                        if (var20 != null) {
                           break label22;
                        }
                     }

                     var20 = CollectionsKt.emptyList();
                  }
               }

               List noPermissionLore = var20;
               Map var23 = (Map)buttons;
               Integer var10001 = slot;
               Intrinsics.checkNotNull(displayName);
               Intrinsics.checkNotNull(openMenu);
               var23.put(var10001, new CategoryButton(displayName, material, lore, openMenu, permission, noPermissionMessage, noPermissionLore));
            }
         }
      }

      return (Map)buttons;
   }

   public int getSize() {
      ConfigurationSection var10000 = this.categories;
      Intrinsics.checkNotNull(var10000);
      return var10000.getInt("MENU-SIZE");
   }
}
