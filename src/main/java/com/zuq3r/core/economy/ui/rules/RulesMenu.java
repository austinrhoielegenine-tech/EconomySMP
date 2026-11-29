package com.zuq3r.core.economy.ui.rules;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0015\u0010\u0004\u001a\t\u0018\u00010\u0005¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/ui/rules/RulesMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getSize", "", "getButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "RuleButton", "Economy"}
)
public final class RulesMenu extends Menu {
   @Nullable
   private final ConfigurationSection config = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("RULES-MENU");

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      CC var10000 = CC.INSTANCE;
      ConfigurationSection var10001 = this.config;
      String var2;
      if (var10001 != null) {
         var2 = var10001.getString("TITLE");
         if (var2 != null) {
            return var10000.translate(var2);
         }
      }

      var2 = "&8ѕᴇʀᴠᴇʀ ʀᴜʟᴇѕ";
      return var10000.translate(var2);
   }

   public int getSize() {
      ConfigurationSection var10000 = this.config;
      return var10000 != null ? var10000.getInt("SIZE") : 27;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection var10000 = this.config;
      if (var10000 != null) {
         var10000 = var10000.getConfigurationSection("BUTTONS");
         if (var10000 != null) {
            ConfigurationSection buttonsSection = var10000;

            for(String key : buttonsSection.getKeys(false)) {
               var10000 = buttonsSection.getConfigurationSection(key);
               if (var10000 != null) {
                  ConfigurationSection buttonConfig = var10000;
                  int slot = buttonConfig.getInt("SLOT");
                  String var13 = buttonConfig.getString("MATERIAL");
                  if (var13 == null) {
                     var13 = "PAPER";
                  }

                  String material = var13;
                  var13 = buttonConfig.getString("NAME");
                  if (var13 == null) {
                     var13 = "&aRule";
                  }

                  String name = var13;
                  List var15 = buttonConfig.getStringList("LORE");
                  Intrinsics.checkNotNullExpressionValue(var15, "getStringList(...)");
                  List lore = var15;
                  buttons.put(slot, new RuleButton(material, name, lore));
               }
            }

            return buttons;
         }
      }

      return buttons;
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/zuq3r/core/economy/ui/rules/RulesMenu$RuleButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "", "name", "lore", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
   )
   private static final class RuleButton extends Button {
      @NotNull
      private final String material;
      @NotNull
      private final String name;
      @NotNull
      private final List<String> lore;

      public RuleButton(@NotNull String material, @NotNull String name, @NotNull List<String> lore) {
         super();
         Intrinsics.checkNotNullParameter(material, "material");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(lore, "lore");
         this.material = material;
         this.name = name;
         this.lore = lore;
      }

      @NotNull
      public ItemStack getButtonItem(@NotNull Player player) {
         Intrinsics.checkNotNullParameter(player, "player");

         Material mat;
         try {
            String var10000 = this.material.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
            mat = Material.valueOf(var10000);
         } catch (Exception var5) {
            mat = Material.KNOWLEDGE_BOOK;
         }

         return (new ItemBuilder(mat)).name(this.name).lore(this.lore).build();
      }
   }
}
