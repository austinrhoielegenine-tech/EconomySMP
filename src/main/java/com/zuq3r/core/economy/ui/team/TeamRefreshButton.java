package com.zuq3r.core.economy.ui.team;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamRefreshButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "<init>", "(Lcom/zuq3r/core/economy/data/team/Team;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "defaultRefreshItem", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamRefreshButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,408:1\n1#2:409\n1869#3,2:410\n*S KotlinDebug\n*F\n+ 1 TeamMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamRefreshButton\n*L\n254#1:410,2\n*E\n"})
public final class TeamRefreshButton extends Button {
   @NotNull
   private final Team team;

   public TeamRefreshButton(@NotNull Team team) {
      super();
      Intrinsics.checkNotNullParameter(team, "team");
      this.team = team;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      String var21 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM.REFRESH-BUTTON");
      if (var10000 == null) {
         return this.defaultRefreshItem();
      } else {
         ConfigurationSection config = var10000;
         String var17 = config.getString("MATERIAL");
         if (var17 == null) {
            var17 = "IRON_HELMET";
         }

         Material var18 = Material.getMaterial(var17);
         if (var18 == null) {
            var18 = Material.IRON_HELMET;
         }

         Material material;
         label38: {
            material = var18;
            String var19 = this.team.getName();
            if (var19 != null) {
               String it = var19;
               int var9 = 0;
               var19 = config.getString("TITLE");
             var21 = var19 != null ? com.zuq3r.core.economy.utils.KtDefaults.replace$default(var19, "{team_name}", it, false, 4, (Object)null) : null;
               if (var21 != null) {
                  break label38;
               }
            }

          var21 = "&#6BF18Dᴛᴇᴀᴍ " + this.team.getName();
         }

         String title = var21;
         ItemBuilder builder = (new ItemBuilder(material)).name(title);
         List var22 = config.getStringList("LORE");
         Intrinsics.checkNotNullExpressionValue(var22, "getStringList(...)");
         List loreList = var22;
         if (loreList.isEmpty()) {
            String[] var7 = new String[]{"&fClick to refresh", null};
            FileConfiguration var10003 = this.getPlugin().getMainConfig().getConfig();
            var7[1] = "&7Add up to " + var10003.getInt("TEAM.LIMIT-MEMBERS") + " members";
            builder.addLore(var7);
         } else {
            Iterable $this$forEach$iv = (Iterable)loreList;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String line = (String)element$iv;
               int var12 = 0;
               String[] var13 = new String[1];
               Intrinsics.checkNotNull(line);
               var13[0] = com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "{max_members}", String.valueOf(this.getPlugin().getMainConfig().getConfig().getInt("TEAM.LIMIT-MEMBERS")), false, 4, (Object)null);
               builder.addLore(var13);
            }
         }

         return builder.build();
      }
   }

   private final ItemStack defaultRefreshItem() {
      ItemBuilder var10000 = (new ItemBuilder(Material.IRON_HELMET)).name("&#6BF18Dᴛᴇᴀᴍ " + this.team.getName());
      String[] var1 = new String[]{"&fClick to refresh", null};
      FileConfiguration var10003 = this.getPlugin().getMainConfig().getConfig();
      var1[1] = "&7Add up to " + var10003.getInt("TEAM.LIMIT-MEMBERS") + " members";
      return var10000.addLore(var1).build();
   }
}
