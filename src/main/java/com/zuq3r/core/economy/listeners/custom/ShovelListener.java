package com.zuq3r.core.economy.listeners.custom;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.DrillUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J&\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/custom/ShovelListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "blocksLimit", "", "onBlockBreak", "", "event", "Lorg/bukkit/event/block/BlockBreakEvent;", "getPlayerFacing", "Lorg/bukkit/block/BlockFace;", "player", "Lorg/bukkit/entity/Player;", "collectBlocks", "centerBlock", "Lorg/bukkit/block/Block;", "blocksToBreak", "", "playerFacing", "updateShovelUses", "", "item", "Lorg/bukkit/inventory/ItemStack;", "Economy"}
)
@SourceDebugExtension({"SMAP\nShovelListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShovelListener.kt\ncom/zuq3r/core/economy/listeners/custom/ShovelListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1869#2,2:161\n360#2,7:163\n*S KotlinDebug\n*F\n+ 1 ShovelListener.kt\ncom/zuq3r/core/economy/listeners/custom/ShovelListener\n*L\n61#1:161,2\n144#1:163,7\n*E\n"})
public final class ShovelListener implements Listener {
   private final int blocksLimit = 9;

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onBlockBreak(@NotNull BlockBreakEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (!event.isCancelled()) {
         Player var10000 = event.getPlayer();
         Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
         Player player = var10000;
         if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
            Block var14 = event.getBlock();
            Intrinsics.checkNotNullExpressionValue(var14, "getBlock(...)");
            Block brokenBlock = var14;
            ItemStack var15 = player.getInventory().getItemInMainHand();
            Intrinsics.checkNotNullExpressionValue(var15, "getItemInMainHand(...)");
            ItemStack item = var15;
            if (item.getType() == Material.NETHERITE_SHOVEL && DrillUtils.INSTANCE.isSpecificAmethystTool(item, "shovel")) {
               List allowedBlocks = DrillUtils.INSTANCE.getShovelAllowedBlocks();
               if (allowedBlocks.contains(brokenBlock.getType().name())) {
                  if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                     event.setCancelled(true);
                  } else if (!DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                     player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                  } else if (!this.updateShovelUses(item)) {
                     player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                     SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "amethyst.expired", Sound.ENTITY_ITEM_BREAK, 0.0F, 0.0F, 24, (Object)null);
                  } else {
                     BlockFace playerFacing = this.getPlayerFacing(player);
                     Set blocksToBreak = (Set)(new LinkedHashSet());
                     this.collectBlocks(brokenBlock, blocksToBreak, playerFacing);
                     Iterable $this$forEach$iv = (Iterable)blocksToBreak;
                     int $i$f$forEach = 0;

                     for(Object element$iv : $this$forEach$iv) {
                        Block block = (Block)element$iv;
                        int var13 = 0;
                        Utilities.INSTANCE.sendBlockParticles(block, "shovel");
                        block.breakNaturally(item);
                     }

                     brokenBlock.breakNaturally(item);
                     SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "amethyst.break", Sound.BLOCK_AMETHYST_BLOCK_BREAK, 0.0F, 0.0F, 24, (Object)null);
                  }
               }
            }
         }
      }
   }

   private final BlockFace getPlayerFacing(Player player) {
      float pitch = player.getLocation().getPitch();
      BlockFace var10000;
      if (pitch <= -45.0F) {
         var10000 = BlockFace.UP;
      } else if (pitch >= 45.0F) {
         var10000 = BlockFace.DOWN;
      } else {
         var10000 = player.getFacing();
         Intrinsics.checkNotNullExpressionValue(var10000, "getFacing(...)");
      }

      return var10000;
   }

   private final void collectBlocks(Block centerBlock, Set<Block> blocksToBreak, BlockFace playerFacing) {
      if (blocksToBreak.size() < this.blocksLimit) {
         int x = centerBlock.getX();
         int y = centerBlock.getY();
         int z = centerBlock.getZ();
         switch (ShovelListener.WhenMappings.$EnumSwitchMapping$0[playerFacing.ordinal()]) {
            case 1:
            case 2:
               for(int dx = -1; dx < 2; ++dx) {
                  for(int dy = -1; dy < 2; ++dy) {
                     Block var21 = centerBlock.getWorld().getBlockAt(x + dx, y + dy, z);
                     Intrinsics.checkNotNullExpressionValue(var21, "getBlockAt(...)");
                     Block block = var21;
                     if (block.getType() != Material.BEDROCK && block.getType() != Material.BARRIER) {
                        blocksToBreak.add(block);
                     }

                     if (blocksToBreak.size() >= this.blocksLimit) {
                        return;
                     }
                  }
               }
               break;
            case 3:
            case 4:
               for(int dz = -1; dz < 2; ++dz) {
                  for(int dy = -1; dy < 2; ++dy) {
                     Block var20 = centerBlock.getWorld().getBlockAt(x, y + dy, z + dz);
                     Intrinsics.checkNotNullExpressionValue(var20, "getBlockAt(...)");
                     Block block = var20;
                     if (block.getType() != Material.BEDROCK && block.getType() != Material.BARRIER) {
                        blocksToBreak.add(block);
                     }

                     if (blocksToBreak.size() >= this.blocksLimit) {
                        return;
                     }
                  }
               }
               break;
            case 5:
               for(int dx = -1; dx < 2; ++dx) {
                  for(int dz = -1; dz < 2; ++dz) {
                     Block var19 = centerBlock.getWorld().getBlockAt(x + dx, y, z + dz);
                     Intrinsics.checkNotNullExpressionValue(var19, "getBlockAt(...)");
                     Block block = var19;
                     if (block.getType() != Material.BEDROCK && block.getType() != Material.BARRIER) {
                        blocksToBreak.add(block);
                     }

                     if (blocksToBreak.size() >= this.blocksLimit) {
                        return;
                     }
                  }
               }
               break;
            case 6:
               for(int dx = -1; dx < 2; ++dx) {
                  for(int dz = -1; dz < 2; ++dz) {
                     if (dx != 0 || dz != 0) {
                        Block var10000 = centerBlock.getWorld().getBlockAt(x + dx, y, z + dz);
                        Intrinsics.checkNotNullExpressionValue(var10000, "getBlockAt(...)");
                        Block block = var10000;
                        if (block.getType() != Material.BEDROCK && block.getType() != Material.BARRIER) {
                           blocksToBreak.add(block);
                        }

                        if (blocksToBreak.size() >= this.blocksLimit) {
                           return;
                        }
                     }
                  }
               }
               break;
            default:
               return;
         }

      }
   }

   private final boolean updateShovelUses(ItemStack item) {
      Object var20 = null;
      ItemMeta var10000 = item.getItemMeta();
      if (var10000 == null) {
         return true;
      } else {
         ItemMeta meta = var10000;
         List var18 = meta.getLore();
         if (var18 != null) {
            var18 = CollectionsKt.toMutableList((Collection)var18);
            if (var18 != null) {
               List lore = var18;
               int $i$f$indexOfFirst = 0;
               int index$iv = 0;
               Iterator var8 = lore.iterator();

               while(true) {
                  if (!var8.hasNext()) {
                   var20 = -1;
                     break;
                  }

                  Object item$iv = var8.next();
                  String it = (String)item$iv;
                  int var11 = 0;
                  Intrinsics.checkNotNull(it);
                  if (com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)it, (CharSequence)"Uses:", false, 2, (Object)null)) {
                   var20 = index$iv;
                     break;
                  }

                  ++index$iv;
               }

               int useLineIndex = var20;
               if (useLineIndex == -1) {
                  return true;
               }

               String usesLine = (String)lore.get(useLineIndex);
               Intrinsics.checkNotNull(usesLine);
               CharSequence var13 = (CharSequence)usesLine;
               Regex var15 = new Regex("&#[A-Fa-f0-9]{6}");
               String var17 = "";
               String cleanLine = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var15.replace(var13, var17), "§[0-9a-fk-or]", "", false, 4, (Object)null);
               MatchResult var21 = com.zuq3r.core.economy.utils.KtDefaults.find$default(new Regex("\\d+"), (CharSequence)cleanLine, 0, 2, (Object)null);
               if (var21 != null) {
                  String var22 = var21.getValue();
                  if (var22 != null) {
                     Integer var23 = StringsKt.toIntOrNull(var22);
                     if (var23 != null) {
                        int currentUses = var23;
                        int newUses = currentUses - 1;
                        if (newUses <= 0) {
                           return false;
                        }

                        lore.set(useLineIndex, "§fUses: §d" + newUses);
                        meta.setLore(lore);
                        item.setItemMeta(meta);
                        return true;
                     }
                  }
               }

               return true;
            }
         }

         return true;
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
         int[] var0 = new int[BlockFace.values().length];

         try {
            var0[BlockFace.NORTH.ordinal()] = 1;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[BlockFace.SOUTH.ordinal()] = 2;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[BlockFace.EAST.ordinal()] = 3;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[BlockFace.WEST.ordinal()] = 4;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[BlockFace.UP.ordinal()] = 5;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[BlockFace.DOWN.ordinal()] = 6;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
