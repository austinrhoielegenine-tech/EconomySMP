package com.zuq3r.core.economy.ui.tpa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/tpa/RegionButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "target", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Economy"}
)
@SourceDebugExtension({"SMAP\nTpaConfirmMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/RegionButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1563#2:204\n1634#2,3:205\n1#3:208\n*S KotlinDebug\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/RegionButton\n*L\n103#1:204\n103#1:205,3\n*E\n"})
public final class RegionButton extends Button {
   @NotNull
   private final Player target;
   @Nullable
   private final ConfigurationSection config;

   public RegionButton(@NotNull Player target) {
      super();
      Intrinsics.checkNotNullParameter(target, "target");
      this.target = target;
      this.config = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TPA-CONFIRM-MENU.BUTTONS.REGION");
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Object var26 = null;
      Object var28 = null;
      Object var23 = null;
      String var19;
      label61: {
         Intrinsics.checkNotNullParameter(player, "player");
         ConfigurationSection var10000 = this.config;
         if (var10000 != null) {
            var19 = var10000.getString("MATERIAL");
            if (var19 != null) {
               break label61;
            }
         }

         var19 = "FEATHER";
      }

      String materialName = var19;
      Material var20 = Material.matchMaterial(materialName);
      if (var20 == null) {
         var20 = Material.FEATHER;
      }

      Material material;
      label55: {
         material = var20;
         ConfigurationSection var21 = this.config;
         if (var21 != null) {
            String var22 = var21.getString("NAME");
            if (var22 != null) {
               String var10002 = this.target.getName();
               Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
             var23 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var22, "{player}", var10002, false, 4, (Object)null);
               if (var23 != null) {
                  break label55;
               }
            }
         }

       var23 = "&#6BF18Dʀᴇɢɪᴏɴ";
      }

      String name;
      label49: {
         name = var23;
         ConfigurationSection var24 = this.config;
         if (var24 != null) {
            List var25 = var24.getStringList("LORE");
            if (var25 != null) {
               Iterable $this$map$iv = (Iterable)var25;
               int $i$f$map = 0;
               Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
               int $i$f$mapTo = 0;

               for(Object item$iv$iv : $this$map$iv) {
                  String it = (String)item$iv$iv;
                  int var16 = 0;
                  Intrinsics.checkNotNull(it);
                  String var29 = this.target.getName();
                  Intrinsics.checkNotNullExpressionValue(var29, "getName(...)");
                  destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{player}", var29, false, 4, (Object)null), "{ping}", String.valueOf(player.getPing()), false, 4, (Object)null));
               }

             var26 = (List)destination$iv$iv;
               break label49;
            }
         }

       var26 = null;
      }

      ItemBuilder builder;
      label38: {
         List loreList = var26;
         ItemBuilder var27 = (new ItemBuilder(material)).name(name);
         String var10001 = this.target.getName();
         Intrinsics.checkNotNullExpressionValue(var10001, "getName(...)");
         builder = var27.owner(var10001);
         if (loreList != null) {
            int var18 = 0;
          var28 = !((Collection)loreList).isEmpty() ? loreList : null;
            if (var28 != null) {
               break label38;
            }
         }

       var28 = CollectionsKt.listOf("&7NA East (&#0069D6" + player.getPing() + "ms&7)");
      }

      List lines = var28;
      builder.addLore(lines);
      return builder.build();
   }
}
