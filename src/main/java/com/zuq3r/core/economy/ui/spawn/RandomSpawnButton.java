package com.zuq3r.core.economy.ui.spawn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/ui/spawn/RandomSpawnButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "displayName", "", "lore", "", "<init>", "(Lorg/bukkit/Material;Ljava/lang/String;Ljava/util/List;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
@SourceDebugExtension({"SMAP\nSpawnMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnMenu.kt\ncom/zuq3r/core/economy/ui/spawn/RandomSpawnButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1563#2:165\n1634#2,3:166\n1869#2,2:169\n*S KotlinDebug\n*F\n+ 1 SpawnMenu.kt\ncom/zuq3r/core/economy/ui/spawn/RandomSpawnButton\n*L\n132#1:165\n132#1:166,3\n145#1:169,2\n*E\n"})
final class RandomSpawnButton extends Button {
   @NotNull
   private final Material material;
   @NotNull
   private final String displayName;
   @NotNull
   private final List<String> lore;

   public RandomSpawnButton(@NotNull Material material, @NotNull String displayName, @NotNull List<String> lore) {
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(displayName, "displayName");
      Intrinsics.checkNotNullParameter(lore, "lore");
      super();
      this.material = material;
      this.displayName = displayName;
      this.lore = lore;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ItemBuilder var10000 = (new ItemBuilder(this.material)).name(CC.INSTANCE.translate(this.displayName));
      Iterable $this$map$iv = (Iterable)this.lore;
      ItemBuilder var11 = var10000;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var10 = 0;
         destination$iv$iv.add(CC.INSTANCE.translate(it));
      }

      return var11.addLore((List)destination$iv$iv).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
      List allLocations = (List)(new ArrayList());
      allLocations.addAll((Collection)LocationUtils.INSTANCE.getLocations("LOCATIONS.SPAWN-LOCATION"));
      ConfigurationSection section = config.getConfigurationSection("LOCATIONS");
      if (section != null) {
         Set var10000 = section.getKeys(false);
         if (var10000 != null) {
            Iterable $this$forEach$iv = (Iterable)var10000;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String key = (String)element$iv;
               int var14 = 0;
               Intrinsics.checkNotNull(key);
               if (StringsKt.toIntOrNull(key) != null) {
                  allLocations.addAll((Collection)LocationUtils.INSTANCE.getLocations("LOCATIONS." + key));
               }
            }
         }
      }

      if (allLocations.isEmpty()) {
         Button.Companion.playFail(player);
         String var16 = config.getString("MESSAGES.SPAWN_LOCATION_NOT_SET");
         if (var16 == null) {
            var16 = "&cSpawn location &#6BF18D#{number} &cnot set";
         }

         String msg = var16;
         player.sendMessage(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(msg, "#{number}", "?", false, 4, (Object)null)));
      } else {
         Location target = (Location)CollectionsKt.random((Collection)allLocations, (Random)Random.Default);
         Button.Companion.playNeutral(player);
         TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)target, "SPAWN", 0L, (Function0)null, 24, (Object)null);
         player.closeInventory();
      }
   }
}
