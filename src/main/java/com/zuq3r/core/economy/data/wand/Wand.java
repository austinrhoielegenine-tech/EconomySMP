package com.zuq3r.core.economy.data.wand;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/data/wand/Wand;", "", "player", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "firstLocation", "Lorg/bukkit/Location;", "getFirstLocation", "()Lorg/bukkit/Location;", "setFirstLocation", "(Lorg/bukkit/Location;)V", "secondLocation", "getSecondLocation", "setSecondLocation", "Economy"}
)
public final class Wand {
   @Nullable
   private Location firstLocation;
   @Nullable
   private Location secondLocation;

   public Wand(@NotNull Player player) {
      super();
      Intrinsics.checkNotNullParameter(player, "player");
      EconomyPlugin plugin = EconomyPlugin.Companion.getINSTANCE();
      PlayerInventory var10000 = player.getInventory();
      ItemStack[] var3 = new ItemStack[]{plugin.getManagerHandler().getWandManager().getItem()};
      var10000.addItem(var3);
      plugin.getManagerHandler().getWandManager().getWands().put(player, this);
   }

   @Nullable
   public final Location getFirstLocation() {
      return this.firstLocation;
   }

   public final void setFirstLocation(@Nullable Location setValue) {
      this.firstLocation = setValue;
   }

   @Nullable
   public final Location getSecondLocation() {
      return this.secondLocation;
   }

   public final void setSecondLocation(@Nullable Location setValue) {
      this.secondLocation = setValue;
   }
}
