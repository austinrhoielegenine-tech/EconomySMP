package com.zuq3r.core.economy.ui.spawn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/zuq3r/core/economy/ui/spawn/SpawnLocationButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "material", "Lorg/bukkit/Material;", "displayName", "", "lore", "", "cuboidName", "locationIndex", "", "<init>", "(Lorg/bukkit/Material;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;I)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
@SourceDebugExtension({"SMAP\nSpawnMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnMenu.kt\ncom/zuq3r/core/economy/ui/spawn/SpawnLocationButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1#2:165\n1563#3:166\n1634#3,3:167\n*S KotlinDebug\n*F\n+ 1 SpawnMenu.kt\ncom/zuq3r/core/economy/ui/spawn/SpawnLocationButton\n*L\n79#1:166\n79#1:167,3\n*E\n"})
final class SpawnLocationButton extends Button {
   @NotNull
   private final Material material;
   @NotNull
   private final String displayName;
   @NotNull
   private final List<String> lore;
   @NotNull
   private final String cuboidName;
   private final int locationIndex;

   public SpawnLocationButton(@NotNull Material material, @NotNull String displayName, @NotNull List<String> lore, @NotNull String cuboidName, int locationIndex) {
      super();
      Intrinsics.checkNotNullParameter(material, "material");
      Intrinsics.checkNotNullParameter(displayName, "displayName");
      Intrinsics.checkNotNullParameter(lore, "lore");
      Intrinsics.checkNotNullParameter(cuboidName, "cuboidName");
      this.material = material;
      this.displayName = displayName;
      this.lore = lore;
      this.cuboidName = cuboidName;
      this.locationIndex = locationIndex;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Cuboid cuboid = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidByName(this.cuboidName);
      int var10000;
      if (cuboid != null) {
         int var7 = 0;
         var10000 = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid).getPlayers().size();
      } else {
         var10000 = 0;
      }

      int playersCount = var10000;
      Collection var5 = (Collection)this.lore;
      Object var20;
      if (var5.isEmpty()) {
         int it = 0;
         String[] $i$f$map = new String[]{"&7Players: &#6BF18D{players}", "&7Click to teleport"};
         var20 = CollectionsKt.listOf($i$f$map);
      } else {
         var20 = var5;
      }

      List resolvedLore = (List)var20;
      Iterable $this$map$iv = (Iterable)resolvedLore;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String line = (String)item$iv$iv;
         int var14 = 0;
         destination$iv$iv.add(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "{players}", String.valueOf(playersCount), false, 4, (Object)null)));
      }

      List finalLore = (List)destination$iv$iv;
      return (new ItemBuilder(this.material)).name(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(this.displayName, "{number}", String.valueOf(this.locationIndex), false, 4, (Object)null))).addLore(finalLore).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
      Location target = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS." + this.locationIndex);
      if (target == null) {
         if (config.isList("LOCATIONS.SPAWN-LOCATION")) {
            List var10000 = config.getStringList("LOCATIONS.SPAWN-LOCATION");
            Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
            List list = var10000;
            if (this.locationIndex > 0 && this.locationIndex <= list.size()) {
               LocationUtils var9 = LocationUtils.INSTANCE;
               Object var10001 = list.get(this.locationIndex - 1);
               Intrinsics.checkNotNullExpressionValue(var10001, "get(...)");
               target = var9.getLocation((String)var10001);
            }
         } else if (this.locationIndex == 1) {
            target = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.SPAWN-LOCATION");
         }
      }

      if (target == null) {
         Button.Companion.playFail(player);
         String var10 = config.getString("MESSAGES.SPAWN_LOCATION_NOT_SET");
         if (var10 == null) {
            var10 = "&cSpawn location &#6BF18D#" + this.locationIndex + " &cnot set";
         }

         String msg = var10;
         player.sendMessage(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(msg, "#{number}", String.valueOf(this.locationIndex), false, 4, (Object)null)));
      } else {
         Button.Companion.playNeutral(player);
         TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)target, "SPAWN", 0L, (Function0)null, 24, (Object)null);
         player.closeInventory();
      }
   }
}
