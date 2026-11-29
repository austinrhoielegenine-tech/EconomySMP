package com.zuq3r.core.economy.managers;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.wand.Wand;
import com.zuq3r.core.economy.utils.ItemBuilder;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/managers/WandManager;", "", "<init>", "()V", "wands", "", "Lorg/bukkit/entity/Player;", "Lcom/zuq3r/core/economy/data/wand/Wand;", "getWands", "()Ljava/util/Map;", "item", "Lorg/bukkit/inventory/ItemStack;", "getItem", "()Lorg/bukkit/inventory/ItemStack;", "getWand", "player", "Economy"}
)
public final class WandManager {
   @NotNull
   private final Map<Player, Wand> wands = (Map)(new HashMap());
   @NotNull
   private final ItemStack item;

   public WandManager() {
      this.item = (new ItemBuilder(Material.GOLDEN_HOE)).name("&e&lWand").build();
   }

   @NotNull
   public final Map<Player, Wand> getWands() {
      return this.wands;
   }

   @NotNull
   public final ItemStack getItem() {
      return this.item;
   }

   @Nullable
   public final Wand getWand(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return (Wand)this.wands.get(player);
   }
}
