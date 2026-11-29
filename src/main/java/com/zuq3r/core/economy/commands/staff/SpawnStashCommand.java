package com.zuq3r.core.economy.commands.staff;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.Chest;
import org.bukkit.block.data.type.Chest.Type;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Cooldown;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0010R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/commands/staff/SpawnStashCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onDefault", "", "player", "Lorg/bukkit/entity/Player;", "type", "", "(Lorg/bukkit/entity/Player;Ljava/lang/Integer;)V", "Economy"}
)
public final class SpawnStashCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SpawnStashCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"spawnstash"})
   @CommandPermission("economy.command.spawnstash")
   @Cooldown(
      value = 1L,
      unit = TimeUnit.SECONDS
   )
   public final void onDefault(@NotNull Player player, @Optional @Nullable Integer type) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Location var10000 = player.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10000, "getLocation(...)");
         Location loc = var10000;
         Block var18 = loc.getBlock();
         Intrinsics.checkNotNullExpressionValue(var18, "getBlock(...)");
         Block baseBlock = var18;
         BlockFace var19 = player.getFacing();
         Intrinsics.checkNotNullExpressionValue(var19, "getFacing(...)");
         BlockFace forward = var19;
         switch (SpawnStashCommand.WhenMappings.$EnumSwitchMapping$0[forward.ordinal()]) {
            case 1 -> var19 = BlockFace.EAST;
            case 2 -> var19 = BlockFace.SOUTH;
            case 3 -> var19 = BlockFace.WEST;
            case 4 -> var19 = BlockFace.NORTH;
            default -> var19 = BlockFace.EAST;
         }

         BlockFace right = var19;
         byte var8 = 1;
         if (type != null) {
            if (type == var8) {
               TaskImplementation var17 = this.getPlugin().getFoliaScheduler().region(loc).run((a0) -> { SpawnStashCommand.onDefault$lambda$0(baseBlock, player, type, a0); });
               Intrinsics.checkNotNull(var17);
               return;
            }
         }

         var8 = 2;
         if (type != null) {
            if (type == var8) {
               TaskImplementation var16 = this.getPlugin().getFoliaScheduler().region(loc).run((a0) -> { SpawnStashCommand.onDefault$lambda$1(player, type, baseBlock, right, forward, a0); });
               Intrinsics.checkNotNull(var16);
               return;
            }
         }

         var8 = 3;
         if (type != null) {
            if (type == var8) {
               TaskImplementation var15 = this.getPlugin().getFoliaScheduler().region(loc).run((a0) -> { SpawnStashCommand.onDefault$lambda$2(player, type, baseBlock, right, forward, a0); });
               Intrinsics.checkNotNull(var15);
               return;
            }
         }

         var8 = 4;
         if (type != null) {
            if (type == var8) {
               TaskImplementation var14 = this.getPlugin().getFoliaScheduler().region(loc).run((a0) -> { SpawnStashCommand.onDefault$lambda$3(forward, player, type, baseBlock, right, a0); });
               Intrinsics.checkNotNull(var14);
               return;
            }
         }

         var8 = 5;
         if (type != null) {
            if (type == var8) {
               TaskImplementation var13 = this.getPlugin().getFoliaScheduler().region(loc).run((a0) -> { SpawnStashCommand.onDefault$lambda$4(player, type, baseBlock, right, forward, a0); });
               Intrinsics.checkNotNull(var13);
               return;
            }
         }

         player.sendMessage(CC.INSTANCE.translate("&cUsage: /spawnstash (1-5)"));
      }
   }

   // $FF: synthetic method
   public static void onDefault$default(SpawnStashCommand var0, Player var1, Integer var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 1;
      }

      var0.onDefault(var1, var2);
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final Block onDefault$getBlock(Block baseBlock, BlockFace right, BlockFace forward, int r, int u, int f) {
      Block var10000 = baseBlock.getRelative(right.getModX() * r + forward.getModX() * f, u, right.getModZ() * r + forward.getModZ() * f);
      Intrinsics.checkNotNullExpressionValue(var10000, "getRelative(...)");
      return var10000;
   }

   private static final void onDefault$lambda$0(Block $baseBlock, Player $player, Integer $type, TaskImplementation it) {
      $baseBlock.setType(Material.SPAWNER);
      BlockState var10000 = $baseBlock.getState();
      Intrinsics.checkNotNullExpressionValue(var10000, "getState(...)");
      BlockState state = var10000;
      if (state instanceof CreatureSpawner) {
         ((CreatureSpawner)state).setSpawnedType(EntityType.SKELETON);
         state.update(true, false);
      }

      Block var7 = $baseBlock.getRelative(BlockFace.UP);
      Intrinsics.checkNotNullExpressionValue(var7, "getRelative(...)");
      Block airBlock = var7;
      airBlock.setType(Material.AIR);
      var7 = airBlock.getRelative($player.getFacing());
      Intrinsics.checkNotNullExpressionValue(var7, "getRelative(...)");
      Block budBlock = var7;
      budBlock.setType(Material.SMALL_AMETHYST_BUD);
      $player.sendMessage(CC.INSTANCE.translate("&7Spawned stash #" + $type + " successfully."));
   }

   private static final void onDefault$lambda$1(Player $player, Integer $type, Block $baseBlock, BlockFace $right, BlockFace $forward, TaskImplementation it) {
      for(int r = -1; r < 3; ++r) {
         for(int u = 0; u < 4; ++u) {
            for(int f = 0; f < 4; ++f) {
               onDefault$getBlock($baseBlock, $right, $forward, r, u, f).setType(Material.AIR);
            }
         }
      }

      for(int r = -1; r < 3; ++r) {
         Block spawnerBlock = onDefault$getBlock($baseBlock, $right, $forward, r, 0, 3);
         spawnerBlock.setType(Material.SPAWNER);
         BlockState var10000 = spawnerBlock.getState();
         Intrinsics.checkNotNullExpressionValue(var10000, "getState(...)");
         BlockState state = var10000;
         if (state instanceof CreatureSpawner) {
            ((CreatureSpawner)state).setSpawnedType(EntityType.SKELETON);
            state.update(true, false);
         }
      }

      java.util.function.BiFunction<Integer, Chest.Type, Unit> setChest = (a0, a1) -> SpawnStashCommand.onDefault$lambda$1$0($forward, $baseBlock, $right, a0, a1);
      setChest.apply(-1, Type.RIGHT);
      setChest.apply(0, Type.LEFT);
      setChest.apply(1, Type.RIGHT);
      setChest.apply(2, Type.LEFT);
      onDefault$getBlock($baseBlock, $right, $forward, -2, 2, 2).setType(Material.CRAFTING_TABLE);
      onDefault$getBlock($baseBlock, $right, $forward, -2, 4, 2).setType(Material.ENDER_CHEST);
      onDefault$getBlock($baseBlock, $right, $forward, -2, 5, 2).setType(Material.SHULKER_BOX);
      $player.sendMessage(CC.INSTANCE.translate("&7Spawned stash #" + $type + " successfully."));
   }

   private static final Unit onDefault$lambda$1$0(BlockFace $forward, Block $baseBlock, BlockFace $right, int r, Chest.Type type) {
      Intrinsics.checkNotNullParameter(type, "type");
      Block b = onDefault$getBlock($baseBlock, $right, $forward, r, 1, 3);
      b.setType(Material.CHEST);
      BlockData var10000 = b.getBlockData();
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.block.data.type.Chest");
      Chest data = (Chest)var10000;
      data.setFacing($forward.getOppositeFace());
      data.setType(type);
      b.setBlockData((BlockData)data);
      return Unit.INSTANCE;
   }

   private static final void onDefault$lambda$2(Player $player, Integer $type, Block $baseBlock, BlockFace $right, BlockFace $forward, TaskImplementation it) {
      for(int r = -2; r < 3; ++r) {
         for(int u = -1; u < 4; ++u) {
            for(int f = -1; f < 4; ++f) {
               Block block = onDefault$getBlock($baseBlock, $right, $forward, r, u, f);
               if (r != -2 && r != 2 && u != -1 && u != 3 && f != -1 && f != 3) {
                  block.setType(Material.AIR);
               } else {
                  block.setType((r + u + f) % 3 == 0 ? Material.MOSSY_COBBLESTONE : Material.COBBLESTONE);
               }
            }
         }
      }

      Block spawnerBlock = onDefault$getBlock($baseBlock, $right, $forward, 0, 0, 1);
      spawnerBlock.setType(Material.SPAWNER);
      BlockState var10000 = spawnerBlock.getState();
      Intrinsics.checkNotNullExpressionValue(var10000, "getState(...)");
      BlockState state = var10000;
      if (state instanceof CreatureSpawner) {
         ((CreatureSpawner)state).setSpawnedType(EntityType.ZOMBIE);
         state.update(true, false);
      }

      java.util.function.Function<Integer, Unit> setChest = (a0) -> SpawnStashCommand.onDefault$lambda$2$0($forward, $baseBlock, $right, a0);
      setChest.apply(-1);
      setChest.apply(1);
      onDefault$getBlock($baseBlock, $right, $forward, 1, 1, 2).setType(Material.GOLD_ORE);
      onDefault$getBlock($baseBlock, $right, $forward, -1, 1, 2).setType(Material.REDSTONE_ORE);
      onDefault$getBlock($baseBlock, $right, $forward, 0, 2, 2).setType(Material.LANTERN);
      $player.sendMessage(CC.INSTANCE.translate("&7Spawned stash #" + $type + " successfully."));
   }

   private static final Unit onDefault$lambda$2$0(BlockFace $forward, Block $baseBlock, BlockFace $right, int r) {
      Block b = onDefault$getBlock($baseBlock, $right, $forward, r, 0, 2);
      b.setType(Material.CHEST);
      BlockData var10000 = b.getBlockData();
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.block.data.type.Chest");
      Chest data = (Chest)var10000;
      data.setFacing($forward.getOppositeFace());
      data.setType(Type.SINGLE);
      b.setBlockData((BlockData)data);
      return Unit.INSTANCE;
   }

   private static final void onDefault$lambda$3(BlockFace $forward, Player $player, Integer $type, Block $baseBlock, BlockFace $right, TaskImplementation it) {
      for(int r = -1; r < 2; ++r) {
         for(int u = 0; u < 3; ++u) {
            for(int f = 0; f < 3; ++f) {
               onDefault$getBlock($baseBlock, $right, $forward, r, u, f).setType(Material.AIR);
            }
         }
      }

      onDefault$getBlock($baseBlock, $right, $forward, -1, 0, 1).setType(Material.OAK_FENCE);
      onDefault$getBlock($baseBlock, $right, $forward, -1, 1, 1).setType(Material.OAK_FENCE);
      onDefault$getBlock($baseBlock, $right, $forward, 1, 0, 1).setType(Material.OAK_FENCE);
      onDefault$getBlock($baseBlock, $right, $forward, 1, 1, 1).setType(Material.OAK_FENCE);
      onDefault$getBlock($baseBlock, $right, $forward, 0, 2, 1).setType(Material.OAK_PLANKS);
      Block spawnerBlock = onDefault$getBlock($baseBlock, $right, $forward, 0, 0, 1);
      spawnerBlock.setType(Material.SPAWNER);
      BlockState var10000 = spawnerBlock.getState();
      Intrinsics.checkNotNullExpressionValue(var10000, "getState(...)");
      BlockState state = var10000;
      if (state instanceof CreatureSpawner) {
         ((CreatureSpawner)state).setSpawnedType(EntityType.CAVE_SPIDER);
         state.update(true, false);
      }

      Block b = onDefault$getBlock($baseBlock, $right, $forward, 0, 0, 2);
      b.setType(Material.CHEST);
      BlockData var13 = b.getBlockData();
      Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type org.bukkit.block.data.type.Chest");
      Chest data = (Chest)var13;
      data.setFacing($forward.getOppositeFace());
      data.setType(Type.SINGLE);
      b.setBlockData((BlockData)data);
      onDefault$getBlock($baseBlock, $right, $forward, 0, 0, 0).setType(Material.RAIL);
      onDefault$getBlock($baseBlock, $right, $forward, 1, 0, 0).setType(Material.IRON_ORE);
      $player.sendMessage(CC.INSTANCE.translate("&7Spawned stash #" + $type + " successfully."));
   }

   private static final void onDefault$lambda$4(Player $player, Integer $type, Block $baseBlock, BlockFace $right, BlockFace $forward, TaskImplementation it) {
      for(int r = -2; r < 3; ++r) {
         for(int u = -1; u < 4; ++u) {
            for(int f = -1; f < 4; ++f) {
               Block block = onDefault$getBlock($baseBlock, $right, $forward, r, u, f);
               if (r != -2 && r != 2 && u != -1 && u != 3 && f != -1 && f != 3) {
                  block.setType(Material.AIR);
               } else {
                  block.setType((r + u + f) % 2 == 0 ? Material.SMOOTH_BASALT : Material.AMETHYST_BLOCK);
               }
            }
         }
      }

      Integer[] var12 = new Integer[]{-1, 1};
      Iterator var10 = CollectionsKt.listOf(var12).iterator();

      while(var10.hasNext()) {
         int r = ((Number)var10.next()).intValue();
         Block spawnerBlock = onDefault$getBlock($baseBlock, $right, $forward, r, 0, 1);
         spawnerBlock.setType(Material.SPAWNER);
         BlockState var10000 = spawnerBlock.getState();
         Intrinsics.checkNotNullExpressionValue(var10000, "getState(...)");
         BlockState state = var10000;
         if (state instanceof CreatureSpawner) {
            ((CreatureSpawner)state).setSpawnedType(EntityType.SKELETON);
            state.update(true, false);
         }
      }

      java.util.function.Function<Integer, Unit> setChest = (a0) -> SpawnStashCommand.onDefault$lambda$4$0($forward, $baseBlock, $right, a0);
      setChest.apply(-1);
      setChest.apply(1);
      onDefault$getBlock($baseBlock, $right, $forward, 0, 0, 2).setType(Material.BUDDING_AMETHYST);
      onDefault$getBlock($baseBlock, $right, $forward, 0, 1, 2).setType(Material.LARGE_AMETHYST_BUD);
      onDefault$getBlock($baseBlock, $right, $forward, 0, 2, 2).setType(Material.CALCITE);
      $player.sendMessage(CC.INSTANCE.translate("&7Spawned stash #" + $type + " successfully."));
   }

   private static final Unit onDefault$lambda$4$0(BlockFace $forward, Block $baseBlock, BlockFace $right, int r) {
      Block b = onDefault$getBlock($baseBlock, $right, $forward, r, 0, 2);
      b.setType(Material.CHEST);
      BlockData var10000 = b.getBlockData();
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.block.data.type.Chest");
      Chest data = (Chest)var10000;
      data.setFacing($forward.getOppositeFace());
      data.setType(Type.SINGLE);
      b.setBlockData((BlockData)data);
      return Unit.INSTANCE;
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
         int[] var0 = new int[BlockFace.values().length];

         try {
            var0[BlockFace.NORTH.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[BlockFace.EAST.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[BlockFace.SOUTH.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[BlockFace.WEST.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
