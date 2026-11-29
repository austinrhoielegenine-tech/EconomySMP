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
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DrillUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J&\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J$\u0010\u0014\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0002¨\u0006\u001b"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/custom/AxeTreeChopperListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "isLog", "", "material", "Lorg/bukkit/Material;", "isLeaf", "onBlockBreak", "", "event", "Lorg/bukkit/event/block/BlockBreakEvent;", "collectLogs", "block", "Lorg/bukkit/block/Block;", "blocksToBreak", "", "limit", "", "collectLeaves", "logs", "", "leavesToBreak", "updateAxeUses", "item", "Lorg/bukkit/inventory/ItemStack;", "Economy"}
)
@SourceDebugExtension({"SMAP\nAxeTreeChopperListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AxeTreeChopperListener.kt\ncom/zuq3r/core/economy/listeners/custom/AxeTreeChopperListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1869#2,2:138\n1869#2,2:140\n360#2,7:142\n*S KotlinDebug\n*F\n+ 1 AxeTreeChopperListener.kt\ncom/zuq3r/core/economy/listeners/custom/AxeTreeChopperListener\n*L\n74#1:138,2\n79#1:140,2\n122#1:142,7\n*E\n"})
public final class AxeTreeChopperListener implements Listener {
   private final boolean isLog(Material material) {
      String name = material.name();
      return com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(name, "_LOG", false, 2, (Object)null) || com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(name, "_WOOD", false, 2, (Object)null) || com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(name, "_STEM", false, 2, (Object)null) || com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(name, "_HYPHAE", false, 2, (Object)null);
   }

   private final boolean isLeaf(Material material) {
      String name = material.name();
      return com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(name, "_LEAVES", false, 2, (Object)null) || material == Material.NETHER_WART_BLOCK || material == Material.WARPED_WART_BLOCK || material == Material.MANGROVE_ROOTS || material == Material.MUDDY_MANGROVE_ROOTS || material == Material.SHROOMLIGHT;
   }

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
            ItemStack var21 = player.getInventory().getItemInMainHand();
            Intrinsics.checkNotNullExpressionValue(var21, "getItemInMainHand(...)");
            ItemStack item = var21;
            if (item.getType() == Material.NETHERITE_AXE && DrillUtils.INSTANCE.isSpecificAmethystTool(item, "axe")) {
               Block var22 = event.getBlock();
               Intrinsics.checkNotNullExpressionValue(var22, "getBlock(...)");
               Block brokenBlock = var22;
               Material var10001 = brokenBlock.getType();
               Intrinsics.checkNotNullExpressionValue(var10001, "getType(...)");
               if (this.isLog(var10001)) {
                  if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                     player.sendMessage(CC.INSTANCE.translate("&cAmethyst tools are disabled in this world!"));
                     event.setCancelled(true);
                  } else if (!DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                     player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                  } else if (!this.updateAxeUses(item)) {
                     player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                     SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "amethyst.expired", Sound.ENTITY_ITEM_BREAK, 0.0F, 0.0F, 24, (Object)null);
                  } else {
                     int limit = DrillUtils.INSTANCE.getAxeBlocksLimit();
                     boolean breakLeaves = DrillUtils.INSTANCE.getAxeBreakLeaves();
                     Set logsToBreak = (Set)(new LinkedHashSet());
                     this.collectLogs(brokenBlock, logsToBreak, limit);
                     Set leavesToBreak = (Set)(new LinkedHashSet());
                     if (breakLeaves) {
                        this.collectLeaves(logsToBreak, leavesToBreak);
                     }

                     Iterable $this$forEach$iv = (Iterable)logsToBreak;
                     int $i$f$forEach = 0;

                     for(Object element$iv : $this$forEach$iv) {
                        Block block = (Block)element$iv;
                        int var14 = 0;
                        Utilities.INSTANCE.sendBlockParticles(block, "axe");
                        block.breakNaturally(item);
                     }

                     $this$forEach$iv = (Iterable)leavesToBreak;
                     $i$f$forEach = 0;

                     for(Object element$iv : $this$forEach$iv) {
                        Block block = (Block)element$iv;
                        int var20 = 0;
                        block.breakNaturally(item);
                     }

                     brokenBlock.breakNaturally(item);
                  }
               }
            }
         }
      }
   }

   private final void collectLogs(Block block, Set<Block> blocksToBreak, int limit) {
      if (blocksToBreak.size() < limit) {
         Material var10001 = block.getType();
         Intrinsics.checkNotNullExpressionValue(var10001, "getType(...)");
         if (this.isLog(var10001)) {
            if (block.getType() != Material.BEDROCK && block.getType() != Material.BARRIER) {
               if (!blocksToBreak.add(block)) {
                  return;
               }

               for(int x = -1; x < 2; ++x) {
                  for(int y = -1; y < 2; ++y) {
                     for(int z = -1; z < 2; ++z) {
                        if (x != 0 || y != 0 || z != 0) {
                           Block var7 = block.getRelative(x, y, z);
                           Intrinsics.checkNotNullExpressionValue(var7, "getRelative(...)");
                           this.collectLogs(var7, blocksToBreak, limit);
                        }
                     }
                  }
               }

               return;
            }

            return;
         }
      }

   }

   private final void collectLeaves(Set<? extends Block> logs, Set<Block> leavesToBreak) {
      for(Block log : logs) {
         for(int x = -2; x < 3; ++x) {
            for(int y = -2; y < 3; ++y) {
               for(int z = -2; z < 3; ++z) {
                  Block var10000 = log.getRelative(x, y, z);
                  Intrinsics.checkNotNullExpressionValue(var10000, "getRelative(...)");
                  Block rel = var10000;
                  Material var10001 = rel.getType();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getType(...)");
                  if (this.isLeaf(var10001)) {
                     leavesToBreak.add(rel);
                  }
               }
            }
         }
      }

   }

   private final boolean updateAxeUses(ItemStack item) {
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
}
