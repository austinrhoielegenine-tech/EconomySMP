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
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00070\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/tpa/PlayerButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "target", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Economy"}
)
@SourceDebugExtension({"SMAP\nTpaConfirmMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/PlayerButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1563#2:204\n1634#2,3:205\n1#3:208\n*S KotlinDebug\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/PlayerButton\n*L\n129#1:204\n129#1:205,3\n*E\n"})
public final class PlayerButton extends Button {
   @NotNull
   private final Player target;
   @NotNull
   private final ConfigurationSection config;

   public PlayerButton(@NotNull Player target) {
      super();
      Intrinsics.checkNotNullParameter(target, "target");
      this.target = target;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TPA-CONFIRM-MENU.BUTTONS.PLAYER");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MATERIAL");
      if (var10000 == null) {
         var10000 = "PLAYER_HEAD";
      }

      Material material;
      label32: {
         material = Material.matchMaterial(var10000);
         var10000 = this.config.getString("NAME");
         if (var10000 != null) {
            String var10002 = this.target.getName();
            Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
            var10000 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10000, "{player}", var10002, false, 4, (Object)null);
            if (var10000 != null) {
               break label32;
            }
         }

         var10000 = this.target.getName();
         Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
      }

      String name = var10000;
      List var19 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var19, "getStringList(...)");
      Iterable $this$map$iv = (Iterable)var19;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var13 = 0;
         Intrinsics.checkNotNull(it);
         String var23 = this.target.getName();
         Intrinsics.checkNotNullExpressionValue(var23, "getName(...)");
         destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{player}", var23, false, 4, (Object)null));
      }

      List loreList = (List)destination$iv$iv;
      Collection var16 = (Collection)loreList;
      Object var20;
      if (var16.isEmpty()) {
         int $this$mapTo$iv$iv = 0;
         var20 = CollectionsKt.listOf("&7" + this.target.getName());
      } else {
         var20 = var16;
      }

      List lines = (List)var20;
      ItemBuilder var21;
      Material var24 = material;
      if (material == null) {
         var24 = Material.PLAYER_HEAD;
      }

      var21 = new ItemBuilder(var24);
      var21 = var21.name(name);
      String var10001 = this.target.getName();
      Intrinsics.checkNotNullExpressionValue(var10001, "getName(...)");
      return var21.owner(var10001).addLore(lines).durability((short)3).build();
   }
}
