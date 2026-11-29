package com.zuq3r.core.economy.ui.tpa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World.Environment;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/tpa/LocationButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "target", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Economy"}
)
@SourceDebugExtension({"SMAP\nTpaConfirmMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/LocationButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1563#2:204\n1634#2,3:205\n1#3:208\n*S KotlinDebug\n*F\n+ 1 TpaConfirmMenu.kt\ncom/zuq3r/core/economy/ui/tpa/LocationButton\n*L\n75#1:204\n75#1:205,3\n*E\n"})
public final class LocationButton extends Button {
   @NotNull
   private final Player target;
   @Nullable
   private final ConfigurationSection config;

   public LocationButton(@NotNull Player target) {
      super();
      Intrinsics.checkNotNullParameter(target, "target");
      this.target = target;
      this.config = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TPA-CONFIRM-MENU.BUTTONS.LOCATION");
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      ItemBuilder builder = null;
      Material var29 = null;
      List var34 = null;
      List var32 = null;
      String it = null;
      String var25;
      label109: {
         Intrinsics.checkNotNullParameter(player, "player");
         ConfigurationSection var10000 = this.config;
         if (var10000 != null) {
            String var24 = var10000.getString("NAME");
            if (var24 != null) {
               String var10002 = this.target.getName();
               Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
               var25 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var24, "{player}", var10002, false, 4, (Object)null);
               if (var25 != null) {
                  break label109;
               }
            }
         }

         var25 = "&#6BF18Dʟᴏᴄᴀᴛɪᴏɴ";
      }

      String name = var25;
      Iterator var6 = ((Iterable)this.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids()).iterator();

      while(true) {
         if (var6.hasNext()) {
            Cuboid cuboid = (Cuboid)var6.next();
            int var8 = 0;
            CuboidUtils var27 = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
            Location var10001 = this.target.getLocation();
            Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
            String lines = var27.contains(var10001) ? (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"afk", true) ? "AFK" : (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"spawn", true) ? "Spawn" : null)) : null;
            if (lines == null) {
               continue;
            }

            var25 = lines;
            break;
         }

         var25 = null;
         break;
      }

      if (var25 == null) {
         switch (LocationButton.WhenMappings.$EnumSwitchMapping$0[this.target.getWorld().getEnvironment().ordinal()]) {
            case 1 -> var25 = "Overworld";
            case 2 -> var25 = "Nether";
            case 3 -> var25 = "The End";
            default -> var25 = "Unknown";
         }
      }

      String worldDisplay;
      label93: {
         worldDisplay = var25;
         var25 = worldDisplay.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var25, "toLowerCase(...)");
         switch (it) {
            case "the end":
             var29 = Material.END_STONE;
               break label93;
            case "nether":
             var29 = Material.NETHERRACK;
               break label93;
            case "overworld":
             var29 = Material.GRASS_BLOCK;
               break label93;
            case "afk":
             var29 = Material.AMETHYST_BLOCK;
               break label93;
            case "spawn":
             var29 = Material.LIGHT_BLUE_GLAZED_TERRACOTTA;
               break label93;
         }

       var29 = Material.GRASS_BLOCK;
      }

      Material material;
      label82: {
         material = var29;
         ConfigurationSection var30 = this.config;
         if (var30 != null) {
            List var31 = var30.getStringList("LORE");
            if (var31 != null) {
               Iterable $this$map$iv = (Iterable)var31;
               int $i$f$map = 0;
               Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
               int $i$f$mapTo = 0;

               for(Object item$iv$iv : $this$map$iv) {
                  it = (String)item$iv$iv;
                  int var16 = 0;
                  Intrinsics.checkNotNull(it);
                  String var36 = this.target.getName();
                  Intrinsics.checkNotNullExpressionValue(var36, "getName(...)");
                  destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{player}", var36, false, 4, (Object)null), "{world}", worldDisplay, false, 4, (Object)null));
               }

             var32 = (List)destination$iv$iv;
               break label82;
            }
         }

       var32 = null;
      }

      label71: {
         List loreList = var32;
         ItemBuilder var33 = (new ItemBuilder(material)).name(name);
         String var35 = this.target.getName();
         Intrinsics.checkNotNullExpressionValue(var35, "getName(...)");
       builder = var33.owner(var35);
         if (loreList != null) {
            int var23 = 0;
          var34 = !((Collection)loreList).isEmpty() ? loreList : null;
            if (var34 != null) {
               break label71;
            }
         }

       var34 = CollectionsKt.listOf("&7" + worldDisplay);
      }

      List lines = var34;
      builder.addLore(lines);
      return builder.build();
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Environment.values().length];

         try {
            var0[Environment.NORMAL.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[Environment.NETHER.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[Environment.THE_END.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
