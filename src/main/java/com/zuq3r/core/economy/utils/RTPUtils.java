package com.zuq3r.core.economy.utils;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.World.Environment;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/utils/RTPUtils;", "", "<init>", "()V", "findSafeYInRange", "", "world", "Lorg/bukkit/World;", "x", "z", "minY", "maxY", "checkSafety", "Lkotlin/Pair;", "", "", "location", "Lorg/bukkit/Location;", "Economy"}
)
public final class RTPUtils {
   @NotNull
   public static final RTPUtils INSTANCE = new RTPUtils();

   private RTPUtils() {
   }

   public final int findSafeYInRange(@NotNull World world, int x, int z, int minY, int maxY) {
      Intrinsics.checkNotNullParameter(world, "world");
      int y = maxY;
      if (minY <= maxY) {
         while(true) {
            Block var10000 = world.getBlockAt(x, y, z);
            Intrinsics.checkNotNullExpressionValue(var10000, "getBlockAt(...)");
            Block block = var10000;
            var10000 = world.getBlockAt(x, y + 1, z);
            Intrinsics.checkNotNullExpressionValue(var10000, "getBlockAt(...)");
            Block above = var10000;
            var10000 = world.getBlockAt(x, y + 2, z);
            Intrinsics.checkNotNullExpressionValue(var10000, "getBlockAt(...)");
            Block above2 = var10000;
            var10000 = world.getBlockAt(x, y - 1, z);
            Intrinsics.checkNotNullExpressionValue(var10000, "getBlockAt(...)");
            Block below = var10000;
            if (block.getType() == Material.AIR && above.getType() == Material.AIR && above2.getType() == Material.AIR && below.getType().isSolid() && below.getType() != Material.LAVA && below.getType() != Material.MAGMA_BLOCK) {
               return y;
            }

            if (y == minY) {
               break;
            }

            --y;
         }
      }

      return -1;
   }

   @NotNull
   public final Pair<Boolean, String> checkSafety(@NotNull Location location) {
      Intrinsics.checkNotNullParameter(location, "location");
      World world = location.getWorld();
      Block var10000 = location.getBlock();
      Intrinsics.checkNotNullExpressionValue(var10000, "getBlock(...)");
      Block block = var10000;
      var10000 = block.getRelative(BlockFace.UP);
      Intrinsics.checkNotNullExpressionValue(var10000, "getRelative(...)");
      Block above = var10000;
      var10000 = block.getRelative(BlockFace.DOWN);
      Intrinsics.checkNotNullExpressionValue(var10000, "getRelative(...)");
      Block below = var10000;
      if (block.getType() != Material.AIR) {
         return new Pair(false, "Main block is not air: " + block.getType());
      } else if (above.getType() != Material.AIR) {
         return new Pair(false, "Upper block is not air: " + above.getType());
      } else if (!below.getType().isSolid()) {
         return new Pair(false, "Lower block is not solid: " + below.getType());
      } else {
         Material[] var7 = new Material[]{Material.LAVA, Material.WATER, Material.CACTUS, Material.FIRE, Material.MAGMA_BLOCK, Material.CAMPFIRE, Material.SOUL_CAMPFIRE, Material.SWEET_BERRY_BUSH, Material.WITHER_ROSE, Material.POINTED_DRIPSTONE, Material.POWDER_SNOW, Material.COBWEB};
         Set unsafeBlocks = SetsKt.setOf(var7);
         if (unsafeBlocks.contains(below.getType())) {
            return new Pair(false, "Lower block is dangerous: " + below.getType());
         } else {
            switch (RTPUtils.WhenMappings.$EnumSwitchMapping$0[world.getEnvironment().ordinal()]) {
               case 1:
                  if (location.getY() > (double)150.0F) {
                     return new Pair(false, "Too high for Overworld: " + location.getY());
                  }
                  break;
               case 2:
                  if (location.getY() > (double)120.0F) {
                     return new Pair(false, "Too close to Nether ceiling: " + location.getY());
                  }

                  if (location.getY() < (double)20.0F) {
                     return new Pair(false, "Too close to Nether lava floor: " + location.getY());
                  }
                  break;
               case 3:
                  if (location.getY() < (double)40.0F || location.getY() > (double)80.0F) {
                     return new Pair(false, "Unsafe height for The End: " + location.getY());
                  }
            }

            return new Pair(true, "Safe location");
         }
      }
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
