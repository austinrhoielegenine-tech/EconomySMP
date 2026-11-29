package com.zuq3r.core.economy.ui.team;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0002¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamSearchButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "<init>", "()V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "defaultSearchItem", "Economy"}
)
public final class TeamSearchButton extends Button {
   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM.SEARCH-BUTTON");
      if (var10000 == null) {
         return this.defaultSearchItem();
      } else {
         ConfigurationSection config = var10000;
         String var8 = config.getString("MATERIAL");
         if (var8 == null) {
            var8 = "OAK_SIGN";
         }

         Material var9 = Material.getMaterial(var8);
         if (var9 == null) {
            var9 = Material.OAK_SIGN;
         }

         Material material = var9;
         String var10 = config.getString("TITLE");
         if (var10 == null) {
            var10 = "&#6BF18Dѕᴇᴀʀᴄʜ";
         }

         String title = var10;
         List var11 = config.getStringList("LORE");
         Intrinsics.checkNotNullExpressionValue(var11, "getStringList(...)");
         List loreList = var11;
         String lore = loreList.isEmpty() ? "&cIn development." : com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)loreList, (CharSequence)"\n", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
         ItemBuilder var12 = (new ItemBuilder(material)).name(title);
         String[] var7 = new String[]{lore};
         return var12.lore(var7).build();
      }
   }

   private final ItemStack defaultSearchItem() {
      ItemBuilder var10000 = (new ItemBuilder(Material.OAK_SIGN)).name("&#6BF18Dѕᴇᴀʀᴄʜ");
      String[] var1 = new String[]{"&cIn development."};
      return var10000.lore(var1).build();
   }
}
