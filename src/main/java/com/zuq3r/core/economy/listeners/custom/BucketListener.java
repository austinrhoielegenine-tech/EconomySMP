package com.zuq3r.core.economy.listeners.custom;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.DrillUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0007J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/custom/BucketListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "stationaryWater", "Lorg/bukkit/Material;", "isWater", "", "block", "Lorg/bukkit/block/Block;", "onBucketFill", "", "e", "Lorg/bukkit/event/player/PlayerBucketFillEvent;", "onUseBucketEntity", "event", "Lorg/bukkit/event/player/PlayerInteractEntityEvent;", "onUseBucket", "Lorg/bukkit/event/player/PlayerInteractEvent;", "findNearestWater", "center", "radius", "", "drainContiguousWater", "start", "Economy"}
)
@SourceDebugExtension({"SMAP\nBucketListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BucketListener.kt\ncom/zuq3r/core/economy/listeners/custom/BucketListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
public final class BucketListener implements Listener {
   @Nullable
   private final Material stationaryWater = Material.matchMaterial("STATIONARY_WATER");

   private final boolean isWater(Block block) {
      Material var10000 = block.getType();
      Intrinsics.checkNotNullExpressionValue(var10000, "getType(...)");
      Material type = var10000;
      return type == Material.WATER || this.stationaryWater != null && type == this.stationaryWater;
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = false
   )
   public final void onBucketFill(@NotNull PlayerBucketFillEvent e) {
      Intrinsics.checkNotNullParameter(e, "e");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         ItemStack var10000 = e.getItemStack();
         if (var10000 != null) {
            ItemStack item = var10000;
            if (DrillUtils.INSTANCE.isAmethystTool(item)) {
               if (DrillUtils.INSTANCE.isSpecificAmethystTool(item, "bucket")) {
                  DrillUtils var3 = DrillUtils.INSTANCE;
                  Player var10001 = e.getPlayer();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getPlayer(...)");
                  if (!var3.isAmethystToolDisabled(var10001)) {
                     e.setCancelled(true);
                     e.getPlayer().updateInventory();
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = false
   )
   public final void onUseBucketEntity(@NotNull PlayerInteractEntityEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ItemStack var4 = player.getInventory().getItem(event.getHand());
         Intrinsics.checkNotNullExpressionValue(var4, "getItem(...)");
         ItemStack item = var4;
         if (item.getType() != Material.AIR) {
            if (DrillUtils.INSTANCE.isAmethystTool(item)) {
               if (DrillUtils.INSTANCE.isSpecificAmethystTool(item, "bucket")) {
                  if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                     event.setCancelled(true);
                  } else {
                     event.setCancelled(true);
                     player.updateInventory();
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = false
   )
   public final void onUseBucket(@NotNull PlayerInteractEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ItemStack var13 = event.getItem();
         if (var13 != null) {
            ItemStack item = var13;
            if (item.getItemMeta() != null) {
               if (DrillUtils.INSTANCE.isAmethystTool(item)) {
                  if (DrillUtils.INSTANCE.isSpecificAmethystTool(item, "bucket")) {
                     if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                        event.setCancelled(true);
                     } else {
                        event.setCancelled(true);
                        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                           if (DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                              Block var15;
                              if (event.getClickedBlock() != null) {
                                 var15 = event.getClickedBlock();
                                 Intrinsics.checkNotNull(var15);
                                 var15 = var15.getRelative(event.getBlockFace());
                              } else {
                                 Block var7;
                                 try {
                                    var15 = player.getTargetBlockExact(10, FluidCollisionMode.ALWAYS);
                                    if (var15 != null) {
                                       Block it = var15;
                                       int var10 = 0;
                                       var15 = player.getWorld().getBlockAt(it.getLocation());
                                    } else {
                                       var15 = null;
                                    }

                                    var7 = var15;
                                 } catch (Throwable var11) {
                                    var7 = player.getTargetBlock((Set)null, 10);
                                 }

                                 var15 = var7;
                              }

                              if (var15 == null) {
                                 var15 = player.getLocation().getBlock();
                                 Intrinsics.checkNotNullExpressionValue(var15, "getBlock(...)");
                              }

                              Block center = var15;
                              Block start = this.isWater(center) ? center : this.findNearestWater(center, 2);
                              if (start != null) {
                                 int drained = this.drainContiguousWater(start);
                                 if (drained > 0) {
                                    SoundUtils.INSTANCE.playSound(player, "bucket.fill", Sound.ITEM_BUCKET_FILL, 1.0F, 1.0F);
                                    if (event.getHand() == EquipmentSlot.OFF_HAND) {
                                       player.updateInventory();
                                    }
                                 }

                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private final Block findNearestWater(Block center, int radius) {
      World var10000 = center.getWorld();
      Intrinsics.checkNotNullExpressionValue(var10000, "getWorld(...)");
      World world = var10000;
      Location var9 = center.getLocation();
      Intrinsics.checkNotNullExpressionValue(var9, "getLocation(...)");
      Location base = var9;
      int dx = -radius;
      if (dx <= radius) {
         while(true) {
            int dy = -radius;
            if (dy <= radius) {
               while(true) {
                  int dz = -radius;
                  if (dz <= radius) {
                     while(true) {
                        Block var10 = world.getBlockAt(base.clone().add((double)dx, (double)dy, (double)dz));
                        Intrinsics.checkNotNullExpressionValue(var10, "getBlockAt(...)");
                        Block b = var10;
                        if (this.isWater(b)) {
                           return b;
                        }

                        if (dz == radius) {
                           break;
                        }

                        ++dz;
                     }
                  }

                  if (dy == radius) {
                     break;
                  }

                  ++dy;
               }
            }

            if (dx == radius) {
               break;
            }

            ++dx;
         }
      }

      return null;
   }

   private final int drainContiguousWater(Block start) {
      World var10000 = start.getWorld();
      Intrinsics.checkNotNullExpressionValue(var10000, "getWorld(...)");
      World world = var10000;
      HashSet visited = new HashSet();
      ArrayDeque q = new ArrayDeque();
      int drained = 0;
      drainContiguousWater$enqueue(this, visited, q, start);
      int[][] var7 = new int[6][];
      int[] var8 = new int[]{1, 0, 0};
      var7[0] = var8;
      var8 = new int[]{-1, 0, 0};
      var7[1] = var8;
      var8 = new int[]{0, 1, 0};
      var7[2] = var8;
      var8 = new int[]{0, -1, 0};
      var7[3] = var8;
      var8 = new int[]{0, 0, 1};
      var7[4] = var8;
      var8 = new int[]{0, 0, -1};
      var7[5] = var8;
      int[][] offsets = var7;

      while(!((Collection)q).isEmpty() && drained < 27) {
         Block b = (Block)q.removeFirst();
         if (this.isWater(b)) {
            b.setType(Material.AIR);
            Utilities.INSTANCE.sendBlockParticles(b, "bucket");
            ++drained;
            int bx = b.getX();
            int by = b.getY();
            int bz = b.getZ();
            int var11 = 0;

            for(int var12 = ((Object[])offsets).length; var11 < var12; ++var11) {
               int[] o = offsets[var11];
               Block var22 = world.getBlockAt(bx + o[0], by + o[1], bz + o[2]);
               Intrinsics.checkNotNullExpressionValue(var22, "getBlockAt(...)");
               Block nb = var22;
               drainContiguousWater$enqueue(this, visited, q, nb);
            }
         }
      }

      return drained;
   }

   private static final long drainContiguousWater$keyOf(Block b) {
      int x = b.getX();
      int y = b.getY();
      int z = b.getZ();
      return (((long)x & 67108863L) << 38 | (long)z & 67108863L) << 12 | (long)y & 4095L;
   }

   private static final void drainContiguousWater$enqueue(BucketListener this$0, HashSet<Long> visited, ArrayDeque<Block> q, Block b) {
      if (this$0.isWater(b)) {
         long k = drainContiguousWater$keyOf(b);
         if (visited.add(k)) {
            q.add(b);
         }

      }
   }
}
