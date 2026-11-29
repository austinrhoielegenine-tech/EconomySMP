package com.zuq3r.core.economy.ui.spawn;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"},
   d2 = {"Lcom/zuq3r/core/economy/ui/spawn/SpawnMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getConfig", "()Lorg/bukkit/configuration/file/FileConfiguration;", "config$delegate", "Lkotlin/Lazy;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nSpawnMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnMenu.kt\ncom/zuq3r/core/economy/ui/spawn/SpawnMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1869#2:165\n1870#2:167\n1#3:166\n*S KotlinDebug\n*F\n+ 1 SpawnMenu.kt\ncom/zuq3r/core/economy/ui/spawn/SpawnMenu\n*L\n24#1:165\n24#1:167\n*E\n"})
public final class SpawnMenu extends Menu {
   @NotNull
   private final Lazy config$delegate = LazyKt.lazy(SpawnMenu::config_delegate$lambda$0);

   private final FileConfiguration getConfig() {
      Lazy var1 = this.config$delegate;
      return (FileConfiguration)var1.getValue();
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      CC var10000 = CC.INSTANCE;
      String var10001 = this.getConfig().getString("SPAWN-MENU.TITLE");
      if (var10001 == null) {
         var10001 = "&8ѕᴘᴀᴡɴ ᴀʀᴇᴀѕ";
      }

      return var10000.translate(var10001);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection var10000 = this.getConfig().getConfigurationSection("SPAWN-MENU.AREAS");
      if (var10000 == null) {
         return buttons;
      } else {
         ConfigurationSection areas = var10000;
         Set var38 = areas.getKeys(false);
         Intrinsics.checkNotNullExpressionValue(var38, "getKeys(...)");
         Iterable $this$forEach$iv = (Iterable)var38;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String key = (String)element$iv;
            int var9 = 0;
            ConfigurationSection var39 = areas.getConfigurationSection(key);
            if (var39 != null) {
               ConfigurationSection section = var39;
               int slot = section.getInt("SLOT");
               String var40 = section.getString("MATERIAL");
               if (var40 == null) {
                  var40 = "GRASS_BLOCK";
               }

               String materialName = var40;
               SpawnMenu var13 = this;

               Object $this$getButtons_u24lambda_u240_u240;
               try {
                  Result.Companion var42 = Result.Companion;
                  SpawnMenu $this$getButtons_u24lambda_u240_u240 = var13;
                  int var15 = 0;
                  $this$getButtons_u24lambda_u240_u240 = Result.constructor-impl(Material.valueOf(materialName));
               } catch (Throwable var19) {
                  Result.Companion var41 = Result.Companion;
                  $this$getButtons_u24lambda_u240_u240 = Result.constructor-impl(ResultKt.createFailure(var19));
               }

               Object var43;
               if (Result.exceptionOrNull-impl($this$getButtons_u24lambda_u240_u240) == null) {
                  var43 = $this$getButtons_u24lambda_u240_u240;
               } else {
                  int var36 = 0;
                  var43 = Material.GRASS_BLOCK;
               }

               Material material = (Material)var43;
               String var44 = section.getString("DISPLAY-NAME");
               if (var44 == null) {
                  var44 = "&#6BF18Dѕᴘᴀᴡɴ " + key;
               }

               String displayName = var44;
               List var45 = section.getStringList("LORE");
               Intrinsics.checkNotNullExpressionValue(var45, "getStringList(...)");
               List lore = var45;
               String var46 = section.getString("CUBOID");
               if (var46 == null) {
                  var46 = key;
               }

               String cuboidName = var46;
               Intrinsics.checkNotNull(key);
               Integer var10002 = StringsKt.toIntOrNull(key);
               int locationIndex = section.getInt("LOCATION", var10002 != null ? var10002 : 1);
               Integer var10001 = slot;
               Intrinsics.checkNotNull(cuboidName);
               buttons.put(var10001, new SpawnLocationButton(material, displayName, lore, cuboidName, locationIndex));
            }
         }

         ConfigurationSection randomSection = this.getConfig().getConfigurationSection("SPAWN-MENU.RANDOM-BUTTON");
         if (randomSection != null) {
            $i$f$forEach = randomSection.getInt("SLOT", 49);
            String var47 = randomSection.getString("MATERIAL");
            if (var47 == null) {
               var47 = "BEACON";
            }

            String materialName = var47;
            SpawnMenu displayName = this;

            Object $this$getButtons_u24lambda_u241;
            try {
               Result.Companion var49 = Result.Companion;
               SpawnMenu $this$getButtons_u24lambda_u241 = displayName;
               int var29 = 0;
               $this$getButtons_u24lambda_u241 = Result.constructor-impl(Material.valueOf(materialName));
            } catch (Throwable var18) {
               Result.Companion var48 = Result.Companion;
               $this$getButtons_u24lambda_u241 = Result.constructor-impl(ResultKt.createFailure(var18));
            }

            Object var50;
            if (Result.exceptionOrNull-impl($this$getButtons_u24lambda_u241) == null) {
               var50 = $this$getButtons_u24lambda_u241;
            } else {
               int var30 = 0;
               var50 = Material.BEACON;
            }

            Material material = (Material)var50;
            String var51 = randomSection.getString("DISPLAY-NAME");
            if (var51 == null) {
               var51 = "&#6BF18Dʀᴀɴᴅᴏᴍ ѕᴘᴀᴡɴ";
            }

            String displayName = var51;
            Collection var31 = (Collection)randomSection.getStringList("LORE");
            Object var52;
            if (var31.isEmpty()) {
               int var32 = 0;
               var52 = CollectionsKt.listOf("&fClick to teleport to a random spawn area");
            } else {
               var52 = var31;
            }

            List lore = (List)var52;
            buttons.put($i$f$forEach, new RandomSpawnButton(material, displayName, lore));
         }

         return buttons;
      }
   }

   public int getSize() {
      int size = this.getConfig().getInt("SPAWN-MENU.SIZE", 27);
      Integer[] var2 = new Integer[]{9, 18, 27, 36, 45, 54};
      return CollectionsKt.listOf(var2).contains(size) ? size : 27;
   }

   private static final FileConfiguration config_delegate$lambda$0(SpawnMenu this$0) {
      return this$0.getPlugin().getMenusConfig().getConfig();
   }
}
