package com.zuq3r.core.economy.listeners.custom;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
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
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J.\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\u0006\u0010,\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020*2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u00100\u001a\u00020.2\u0006\u00101\u001a\u000202H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/custom/PickaxeDrillListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "blocksLimit", "", "logMaterials", "", "Lorg/bukkit/Material;", "追踪标识", "", "get追踪标识", "()Ljava/lang/String;", "set追踪标识", "(Ljava/lang/String;)V", "追踪用户", "get追踪用户", "set追踪用户", "资源引用", "get资源引用", "set资源引用", "资源版本", "get资源版本", "set资源版本", "下载时间", "get下载时间", "set下载时间", "完整性随机数", "get完整性随机数", "set完整性随机数", "processingEvents", "", "onBlockBreak", "", "event", "Lorg/bukkit/event/block/BlockBreakEvent;", "getPlayerFacing", "Lorg/bukkit/block/BlockFace;", "player", "Lorg/bukkit/entity/Player;", "collectBlocks", "centerBlock", "Lorg/bukkit/block/Block;", "blocksToBreak", "playerFacing", "isBlockBreakable", "", "block", "updatePickaxeUses", "item", "Lorg/bukkit/inventory/ItemStack;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPickaxeDrillListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickaxeDrillListener.kt\ncom/zuq3r/core/economy/listeners/custom/PickaxeDrillListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n774#2:244\n865#2,2:245\n1869#2,2:247\n360#2,7:249\n*S KotlinDebug\n*F\n+ 1 PickaxeDrillListener.kt\ncom/zuq3r/core/economy/listeners/custom/PickaxeDrillListener\n*L\n24#1:244\n24#1:245,2\n78#1:247,2\n228#1:249,7\n*E\n"})
public final class PickaxeDrillListener implements Listener {
   private final int blocksLimit = 9;
   @NotNull
   private final Set<Material> logMaterials;
   @NotNull
   private String 追踪标识;
   @NotNull
   private String 追踪用户;
   @NotNull
   private String 资源引用;
   @NotNull
   private String 资源版本;
   @NotNull
   private String 下载时间;
   @NotNull
   private String 完整性随机数;
   @NotNull
   private final Set<String> processingEvents;

   public PickaxeDrillListener() {
      Iterable $this$filter$iv = (Iterable)PickaxeDrillListener.EntriesMappings.entries$0;
      int $i$f$filter = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList());
      int $i$f$filterTo = 0;

      for(Object element$iv$iv : $this$filter$iv) {
         Material it = (Material)element$iv$iv;
         int var9 = 0;
         if (com.zuq3r.core.economy.utils.KtDefaults.endsWith$default(it.name(), "_LOG", false, 2, (Object)null)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      this.logMaterials = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
      this.追踪标识 = "%%__USER__%%";
      this.追踪用户 = "%%__USERNAME__%%";
      this.资源引用 = "%%__RESOURCE__%%";
      this.资源版本 = "%%__VERSION__%%";
      this.下载时间 = "%%__TIMESTAMP__%%";
      this.完整性随机数 = "%%__NONCE__%%";
      this.processingEvents = (Set)(new LinkedHashSet());
   }

   @NotNull
   public final String get追踪标识() {
      return this.追踪标识;
   }

   public final void set追踪标识(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.追踪标识 = setValue;
   }

   @NotNull
   public final String get追踪用户() {
      return this.追踪用户;
   }

   public final void set追踪用户(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.追踪用户 = setValue;
   }

   @NotNull
   public final String get资源引用() {
      return this.资源引用;
   }

   public final void set资源引用(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.资源引用 = setValue;
   }

   @NotNull
   public final String get资源版本() {
      return this.资源版本;
   }

   public final void set资源版本(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.资源版本 = setValue;
   }

   @NotNull
   public final String get下载时间() {
      return this.下载时间;
   }

   public final void set下载时间(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.下载时间 = setValue;
   }

   @NotNull
   public final String get完整性随机数() {
      return this.完整性随机数;
   }

   public final void set完整性随机数(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.完整性随机数 = setValue;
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
            Block var15 = event.getBlock();
            Intrinsics.checkNotNullExpressionValue(var15, "getBlock(...)");
            Block brokenBlock = var15;
            ItemStack var16 = player.getInventory().getItemInMainHand();
            Intrinsics.checkNotNullExpressionValue(var16, "getItemInMainHand(...)");
            ItemStack item = var16;
            String var17 = player.getName();
            String eventKey = var17 + "-" + brokenBlock.getLocation();
            if (!this.processingEvents.contains(eventKey)) {
               if (item.getType() == Material.NETHERITE_PICKAXE && DrillUtils.INSTANCE.isSpecificAmethystTool(item, "pickaxe")) {
                  List disabledBlocks = DrillUtils.INSTANCE.getPickaxeDisabledBlocks();
                  if (!disabledBlocks.contains(brokenBlock.getType().name()) && !this.logMaterials.contains(brokenBlock.getType())) {
                     if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                        player.sendMessage(CC.INSTANCE.translate("&cAmethyst tools are disabled in this world!"));
                        event.setCancelled(true);
                     } else if (!DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                        player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                     } else if (!this.updatePickaxeUses(item)) {
                        player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                        SoundUtils.INSTANCE.playSound(player, "drill.item-break", Sound.ENTITY_ITEM_BREAK, 1.0F, 1.0F);
                     } else {
                        BlockFace playerFacing = this.getPlayerFacing(player);
                        Set blocksToBreak = (Set)(new LinkedHashSet());
                        this.collectBlocks(brokenBlock, blocksToBreak, playerFacing, player);
                        Iterable $this$forEach$iv = (Iterable)blocksToBreak;
                        int $i$f$forEach = 0;

                        for(Object element$iv : $this$forEach$iv) {
                           Block block = (Block)element$iv;
                           int var14 = 0;
                           Utilities.INSTANCE.sendBlockParticles(block, "pickaxe");
                           block.breakNaturally(item);
                        }

                        brokenBlock.breakNaturally(item);
                        SoundUtils.INSTANCE.playSound(player, "drill.amethyst-break", Sound.BLOCK_AMETHYST_BLOCK_BREAK, 1.0F, 1.0F);
                     }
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

   private final void collectBlocks(Block centerBlock, Set<Block> blocksToBreak, BlockFace playerFacing, Player player) {
      if (blocksToBreak.size() < this.blocksLimit) {
         int x = centerBlock.getX();
         int y = centerBlock.getY();
         int z = centerBlock.getZ();
         switch (PickaxeDrillListener.WhenMappings.$EnumSwitchMapping$0[playerFacing.ordinal()]) {
            case 1:
            case 2:
               for(int dx = -1; dx < 2; ++dx) {
                  for(int dy = -1; dy < 2; ++dy) {
                     Block var32 = centerBlock.getWorld().getBlockAt(x + dx, y + dy, z);
                     Intrinsics.checkNotNullExpressionValue(var32, "getBlockAt(...)");
                     Block block = var32;
                     if (!Intrinsics.areEqual(block.getLocation(), centerBlock.getLocation())) {
                        if (this.isBlockBreakable(block, player)) {
                           blocksToBreak.add(block);
                        }

                        if (blocksToBreak.size() >= this.blocksLimit - 1) {
                           return;
                        }
                     }
                  }
               }
               break;
            case 3:
            case 4:
               for(int dz = -1; dz < 2; ++dz) {
                  for(int dy = -1; dy < 2; ++dy) {
                     Block var31 = centerBlock.getWorld().getBlockAt(x, y + dy, z + dz);
                     Intrinsics.checkNotNullExpressionValue(var31, "getBlockAt(...)");
                     Block block = var31;
                     if (!Intrinsics.areEqual(block.getLocation(), centerBlock.getLocation())) {
                        if (this.isBlockBreakable(block, player)) {
                           blocksToBreak.add(block);
                        }

                        if (blocksToBreak.size() >= this.blocksLimit - 1) {
                           return;
                        }
                     }
                  }
               }
               break;
            case 5:
               BlockFace var28 = player.getFacing();
               Intrinsics.checkNotNullExpressionValue(var28, "getFacing(...)");
               BlockFace horizontalFacing = var28;

               for(int dy = 0; dy < 2; ++dy) {
                  if (horizontalFacing != BlockFace.NORTH && horizontalFacing != BlockFace.SOUTH) {
                     for(int dz = -1; dz < 2; ++dz) {
                        Block var30 = centerBlock.getWorld().getBlockAt(x, y + dy, z + dz);
                        Intrinsics.checkNotNullExpressionValue(var30, "getBlockAt(...)");
                        Block block = var30;
                        if (!Intrinsics.areEqual(block.getLocation(), centerBlock.getLocation())) {
                           if (this.isBlockBreakable(block, player)) {
                              blocksToBreak.add(block);
                           }

                           if (blocksToBreak.size() >= this.blocksLimit - 1) {
                              return;
                           }
                        }
                     }
                  } else {
                     for(int dx = -1; dx < 2; ++dx) {
                        Block var29 = centerBlock.getWorld().getBlockAt(x + dx, y + dy, z);
                        Intrinsics.checkNotNullExpressionValue(var29, "getBlockAt(...)");
                        Block block = var29;
                        if (!Intrinsics.areEqual(block.getLocation(), centerBlock.getLocation())) {
                           if (this.isBlockBreakable(block, player)) {
                              blocksToBreak.add(block);
                           }

                           if (blocksToBreak.size() >= this.blocksLimit - 1) {
                              return;
                           }
                        }
                     }
                  }
               }
               break;
            case 6:
               BlockFace var10000 = player.getFacing();
               Intrinsics.checkNotNullExpressionValue(var10000, "getFacing(...)");
               BlockFace horizontalFacing_304 = var10000;

               for(int dy = 0; dy < 2; ++dy) {
                  if (horizontalFacing_304 != BlockFace.NORTH && horizontalFacing_304 != BlockFace.SOUTH) {
                     for(int dz = -1; dz < 2; ++dz) {
                        Block var27 = centerBlock.getWorld().getBlockAt(x, y - dy, z + dz);
                        Intrinsics.checkNotNullExpressionValue(var27, "getBlockAt(...)");
                        Block block = var27;
                        if (!Intrinsics.areEqual(block.getLocation(), centerBlock.getLocation())) {
                           if (this.isBlockBreakable(block, player)) {
                              blocksToBreak.add(block);
                           }

                           if (blocksToBreak.size() >= this.blocksLimit - 1) {
                              return;
                           }
                        }
                     }
                  } else {
                     for(int dx = -1; dx < 2; ++dx) {
                        Block var26 = centerBlock.getWorld().getBlockAt(x + dx, y - dy, z);
                        Intrinsics.checkNotNullExpressionValue(var26, "getBlockAt(...)");
                        Block block = var26;
                        if (!Intrinsics.areEqual(block.getLocation(), centerBlock.getLocation())) {
                           if (this.isBlockBreakable(block, player)) {
                              blocksToBreak.add(block);
                           }

                           if (blocksToBreak.size() >= this.blocksLimit - 1) {
                              return;
                           }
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

   private final boolean isBlockBreakable(Block block, Player player) {
      if (block.getType() != Material.BEDROCK && block.getType() != Material.BARRIER && block.getType() != Material.SPAWNER && block.getType() != Material.END_PORTAL && block.getType() != Material.END_PORTAL_FRAME && block.getType() != Material.NETHER_PORTAL && block.getType() != Material.AIR && block.getType() != Material.TRIAL_SPAWNER) {
         if (block.getType().getHardness() < 0.0F) {
            return false;
         } else {
            List disabledBlocks = DrillUtils.INSTANCE.getPickaxeDisabledBlocks();
            if (!disabledBlocks.contains(block.getType().name()) && !this.logMaterials.contains(block.getType())) {
               String var10000 = player.getName();
               String eventKey = var10000 + "-" + block.getLocation();
               if (this.processingEvents.contains(eventKey)) {
                  return false;
               } else {
                  this.processingEvents.add(eventKey);

                  boolean var6;
                  try {
                     BlockBreakEvent fakeEvent = new BlockBreakEvent(block, player);
                     Bukkit.getPluginManager().callEvent((Event)fakeEvent);
                     var6 = !fakeEvent.isCancelled();
                  } finally {
                     this.processingEvents.remove(eventKey);
                  }

                  return var6;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private final boolean updatePickaxeUses(ItemStack item) {
      int var20 = 0;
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
   public static final class EntriesMappings {
      // $FF: synthetic field
      public static final EnumEntries<Material> entries$0 = EnumEntriesKt.enumEntries((Enum[])Material.values());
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
