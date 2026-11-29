package com.zuq3r.core.economy.ui.shop.categories;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.ui.shop.buttons.BackButton;
import com.zuq3r.core.economy.ui.shop.buttons.ItemShopButton;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/shop/categories/NetherShopMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nNetherShopMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetherShopMenu.kt\ncom/zuq3r/core/economy/ui/shop/categories/NetherShopMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n774#2:72\n865#2,2:73\n1869#2,2:75\n*S KotlinDebug\n*F\n+ 1 NetherShopMenu.kt\ncom/zuq3r/core/economy/ui/shop/categories/NetherShopMenu\n*L\n27#1:72\n27#1:73,2\n27#1:75,2\n*E\n"})
public final class NetherShopMenu extends Menu {
   @NotNull
   private final FileConfiguration config = this.getPlugin().getShopConfig().getConfig();

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("NETHER-MENU.TITLE");
      if (var10000 == null) {
         var10000 = "Nether Shop";
      }

      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection var10000 = this.config.getConfigurationSection("NETHER-MENU");
      if (var10000 != null) {
         Set var36 = var10000.getKeys(false);
         if (var36 != null) {
            Set keys = var36;
            int backSlot = this.config.getInt("NETHER-MENU.BACK-BUTTON-SLOT", 18);
            Iterable $this$filter$iv = (Iterable)keys;
            int $i$f$filter = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList());
            int $i$f$filterTo = 0;

            for(Object element$iv$iv : $this$filter$iv) {
               String it = (String)element$iv$iv;
               int var13 = 0;
               Intrinsics.checkNotNull(it);
               if (com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(it, "-ITEM", false, 2, (Object)null)) {
                  destination$iv$iv.add(element$iv$iv);
               }
            }

            $this$filter$iv = (Iterable)((List)destination$iv$iv);
            $i$f$filter = 0;

            for(Object element$iv : $this$filter$iv) {
               String key = (String)element$iv;
               int var31 = 0;
               ConfigurationSection var37 = this.config.getConfigurationSection("NETHER-MENU." + key);
               if (var37 != null) {
                  ConfigurationSection section = var37;
                  String var38 = section.getString("MATERIAL");
                  if (var38 != null) {
                     String materialName = var38;

                     Material currency;
                     try {
                        currency = Material.valueOf(materialName);
                     } catch (IllegalArgumentException var26) {
                        currency = Material.BARRIER;
                     }

                     Material material = currency;
                     var38 = section.getString("CURRENCY");
                     if (var38 == null) {
                        var38 = "MONEY";
                     }

                     String currency_96 = var38;
                     int slot = section.getInt("SLOT");
                     var38 = section.getString("DISPLAY-NAME");
                     if (var38 == null) {
                        var38 = "";
                     }

                     String displayName = var38;
                     double pricePerUnit = section.getDouble("PRICE-PER-UNIT");
                     int quantity = section.getInt("QUANTITY", 1);
                     List var41 = section.getStringList("LORE");
                     Intrinsics.checkNotNullExpressionValue(var41, "getStringList(...)");
                     List lore = var41;
                     String var42 = section.getString("COMMAND");
                     if (var42 == null) {
                        var42 = "";
                     }

                     String command = var42;
                     List var43 = section.getStringList("ENCHANTMENTS");
                     Intrinsics.checkNotNullExpressionValue(var43, "getStringList(...)");
                     List enchantments = var43;
                     var43 = section.getStringList("POTION-EFFECTS");
                     Intrinsics.checkNotNullExpressionValue(var43, "getStringList(...)");
                     List potionEffects = var43;
                     String var45 = section.getString("POTION-TYPE");
                     if (var45 == null) {
                        var45 = "";
                     }

                     String potionType = var45;
                     boolean giveItem = section.getBoolean("GIVE-ITEM", true);
                     buttons.put(slot, new ItemShopButton(material, displayName, pricePerUnit, quantity, lore, command, currency_96, enchantments, potionEffects, potionType, giveItem, "{nether-menu}"));
                  }
               }
            }

            buttons.put(backSlot, new BackButton());
            return buttons;
         }
      }

      return buttons;
   }

   public int getSize() {
      return this.config.getInt("NETHER-MENU.SIZE");
   }
}
