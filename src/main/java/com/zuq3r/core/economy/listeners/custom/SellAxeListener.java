package com.zuq3r.core.economy.listeners.custom;

import com.cjcrafter.foliascheduler.AsyncSchedulerImplementation;
import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Chest;
import org.bukkit.block.Container;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.DoubleChestInventory;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.sell.SellServiceManager;
import com.zuq3r.core.economy.sell.data.SellResult;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DrillUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001eH\u0007J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0010H\u0002J\u0010\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020*H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007RN\u0010\n\u001aB\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000e0\u000e \r* \u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u000f\u001aB\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00100\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000e0\u000e \r* \u0012\f\u0012\n \r*\u0004\u0018\u00010\u00100\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/custom/SellAxeListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "processingPlayers", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "", "processingInventories", "Lorg/bukkit/inventory/Inventory;", "追踪标识", "", "get追踪标识", "()Ljava/lang/String;", "set追踪标识", "(Ljava/lang/String;)V", "serviceManager", "Lcom/zuq3r/core/economy/sell/SellServiceManager;", "onBlockBreak", "", "event", "Lorg/bukkit/event/block/BlockBreakEvent;", "onPlayerInteract", "Lorg/bukkit/event/player/PlayerInteractEvent;", "getContainerInventory", "block", "Lorg/bukkit/block/Block;", "sellChestItems", "player", "Lorg/bukkit/entity/Player;", "inventory", "updateAxeUses", "item", "Lorg/bukkit/inventory/ItemStack;", "onSellAxeQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellAxeListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellAxeListener.kt\ncom/zuq3r/core/economy/listeners/custom/SellAxeListener\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,285:1\n12767#2,2:286\n360#3,7:288\n1869#3,2:295\n*S KotlinDebug\n*F\n+ 1 SellAxeListener.kt\ncom/zuq3r/core/economy/listeners/custom/SellAxeListener\n*L\n155#1:286,2\n262#1:288,7\n232#1:295,2\n*E\n"})
public final class SellAxeListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SellAxeListener::plugin_delegate$lambda$0);
   private final ConcurrentHashMap.KeySetView<UUID, Boolean> processingPlayers = ConcurrentHashMap.newKeySet();
   private final ConcurrentHashMap.KeySetView<Inventory, Boolean> processingInventories = ConcurrentHashMap.newKeySet();
   @NotNull
   private String 追踪标识 = "%%__USER__%%";
   @NotNull
   private final SellServiceManager serviceManager;

   public SellAxeListener() {
      this.serviceManager = SellServiceManager.Companion.getInstance();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public final String get追踪标识() {
      return this.追踪标识;
   }

   public final void set追踪标识(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.追踪标识 = setValue;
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
            Block var6 = event.getBlock();
            Intrinsics.checkNotNullExpressionValue(var6, "getBlock(...)");
            Block block = var6;
            if (block.getType() == Material.CHEST || block.getType() == Material.BARREL) {
               ItemStack var7 = player.getInventory().getItemInMainHand();
               Intrinsics.checkNotNullExpressionValue(var7, "getItemInMainHand(...)");
               ItemStack item = var7;
               if (item.getType() == Material.NETHERITE_AXE && DrillUtils.INSTANCE.isSpecificAmethystTool(item, "sellaxe")) {
                  if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                     event.setCancelled(true);
                  } else {
                     event.setCancelled(true);
                     if (!this.processingPlayers.contains(player.getUniqueId())) {
                        if (!DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                           player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                        } else if (!this.updateAxeUses(item)) {
                           player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                           SoundUtils.INSTANCE.playSound(player, "drill.item-break", Sound.ENTITY_ITEM_BREAK, 1.0F, 1.0F);
                        } else {
                           event.setCancelled(true);
                           Inventory var8 = this.getContainerInventory(block);
                           if (var8 != null) {
                              Inventory inventory = var8;
                              Utilities.INSTANCE.sendBlockParticles(block, "sellaxe");
                              this.sellChestItems(player, inventory);
                              SoundUtils.INSTANCE.playSound(player, "drill.amethyst-break", Sound.BLOCK_AMETHYST_BLOCK_BREAK, 1.0F, 1.0F);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onPlayerInteract(@NotNull PlayerInteractEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
               Player var10000 = event.getPlayer();
               Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
               Player player = var10000;
               Block var6 = event.getClickedBlock();
               if (var6 != null) {
                  Block block = var6;
                  if (block.getType() == Material.CHEST || block.getType() == Material.BARREL) {
                     ItemStack var7 = player.getInventory().getItemInMainHand();
                     Intrinsics.checkNotNullExpressionValue(var7, "getItemInMainHand(...)");
                     ItemStack item = var7;
                     if (item.getType() == Material.NETHERITE_AXE && DrillUtils.INSTANCE.isSpecificAmethystTool(item, "sellaxe")) {
                        if (DrillUtils.INSTANCE.isAmethystToolDisabled(player)) {
                           player.sendMessage(CC.INSTANCE.translate("&cAmethyst tools are disabled in this world!"));
                           event.setCancelled(true);
                        } else if (!this.processingPlayers.contains(player.getUniqueId())) {
                           if (!DrillUtils.INSTANCE.checkSpecificTool(player, item)) {
                              player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                           } else if (!this.updateAxeUses(item)) {
                              player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
                              SoundUtils.INSTANCE.playSound(player, "drill.item-break", Sound.ENTITY_ITEM_BREAK, 1.0F, 1.0F);
                              event.setCancelled(true);
                           } else {
                              event.setCancelled(true);
                              Inventory var8 = this.getContainerInventory(block);
                              if (var8 != null) {
                                 Inventory inventory = var8;
                                 Utilities.INSTANCE.sendBlockParticles(block, "sellaxe");
                                 this.sellChestItems(player, inventory);
                                 SoundUtils.INSTANCE.playSound(player, "drill.amethyst-break", Sound.BLOCK_AMETHYST_BLOCK_BREAK, 1.0F, 1.0F);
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

   private final Inventory getContainerInventory(Block block) {
      BlockState var10000 = block.getState();
      Intrinsics.checkNotNullExpressionValue(var10000, "getState(...)");
      BlockState state = var10000;
      if (state instanceof Chest) {
         Inventory var4 = ((Chest)state).getInventory();
         Intrinsics.checkNotNullExpressionValue(var4, "getInventory(...)");
         Inventory inventory = var4;
         return inventory instanceof DoubleChestInventory ? inventory : ((Chest)state).getBlockInventory();
      } else {
         return state instanceof Container ? ((Container)state).getInventory() : null;
      }
   }

   private final void sellChestItems(Player player, Inventory inventory) {
      ItemStack[] var10000 = inventory.getContents();
      Intrinsics.checkNotNullExpressionValue(var10000, "getContents(...)");
      final Object[] $this$all$iv = var10000;
      int $i$f$all = 0;
      int var5 = 0;
      int var6 = $this$all$iv.length;

      while(true) {
         if (var5 >= var6) {
            var19 = true;
            break;
         }

         Object element$iv = $this$all$iv[var5];
         ItemStack it = (ItemStack)element$iv;
         int var9 = 0;
         if (it != null && it.getType() != Material.AIR) {
            var19 = false;
            break;
         }

         ++var5;
      }

      if (!var19) {
         if (this.processingInventories.add(inventory)) {
            ProfileManager var20 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var21 = var20.getProfile(var10001);
            if (var21 != null) {
               $this$all$iv = var21;
               this.processingPlayers.add(player.getUniqueId());
               AsyncSchedulerImplementation $this$sellChestItems_u24lambda_u241 = this.getPlugin().getFoliaScheduler().async();
               var6 = 0;

               try {
                  SellResult sellResult = this.serviceManager.getSellProcessingService().processInventoryContents(inventory, $this$all$iv);
                  this.serviceManager.getProgressUpdateService().updatePlayerStats($this$all$iv, sellResult.getStatCategoryEarnings());
                  BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              ProfileManager var10000 = SellAxeListener.this.getPlugin().getManagerHandler().getProfileManager();
                              Profile var10001 = $this$all$iv;
                              Continuation var10002 = (Continuation)this;
                              this.label = 1;
                              if (var10000.save(var10001, var10002) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }, 3, (Object)null);
                  double finalTotalWorth = sellResult.getTotalWorth();
                  TaskImplementation var17 = this.getPlugin().getFoliaScheduler().entity((Entity)player).run(SellAxeListener::sellChestItems$lambda$1$0);
               } catch (Exception e) {
                  TaskImplementation sellResult = this.getPlugin().getFoliaScheduler().entity((Entity)player).run(SellAxeListener::sellChestItems$lambda$1$1);
               }

            }
         }
      }
   }

   private final boolean updateAxeUses(ItemStack item) {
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
                  if (StringsKt.contains$default((CharSequence)it, (CharSequence)"Uses:", false, 2, (Object)null)) {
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
               String cleanLine = StringsKt.replace$default(var15.replace(var13, var17), "§[0-9a-fk-or]", "", false, 4, (Object)null);
               MatchResult var21 = Regex.find$default(new Regex("\\d+"), (CharSequence)cleanLine, 0, 2, (Object)null);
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

   @EventHandler
   public final void onSellAxeQuit(@NotNull PlayerQuitEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         this.processingPlayers.remove(event.getPlayer().getUniqueId());
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void sellChestItems$lambda$1$0(final double $finalTotalWorth, final SellAxeListener this$0, SellResult $sellResult, Inventory $inventory, final Player $player, final Profile $profile, TaskImplementation it) {
      try {
         if ($finalTotalWorth > (double)0.0F) {
            final String formattedWorth = PlayerUtils.INSTANCE.getNicestInteger($finalTotalWorth);
            BuildersKt.launch$default(this$0.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);

                        try {
                           Economy var10000 = this$0.getPlugin().getEconomy();
                           if (var10000 != null) {
                              var10000.depositPlayer((OfflinePlayer)$player, $finalTotalWorth);
                           }

                           this$0.getPlugin().getFoliaScheduler().entity((Entity)$player).run(<undefinedtype>::invokeSuspend$lambda$0);
                        } catch (Exception e) {
                           e.printStackTrace();
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }

               private static final void invokeSuspend$lambda$0(SellAxeListener this$0x, String $formattedWorth, Player $playerx, Profile $profilex, double $finalTotalWorthx, TaskImplementation it) {
                  String var10000;
                  label12: {
                     String var8 = this$0.getPlugin().getMainConfig().getConfig().getString("SETTINGS.SELL-MESSAGE");
                     if (var8 != null) {
                        String var9 = StringsKt.replace$default(var8, "%price%", $formattedWorth, false, 4, (Object)null);
                        if (var9 != null) {
                           var10000 = var9;
                           break label12;
                        }
                     }

                     var10000 = "&a+$" + $formattedWorth;
                  }

                  String sellMsg = var10000;
                  $player.sendMessage(CC.INSTANCE.translate(sellMsg));
                  PlayerUtils.INSTANCE.sendActionBar($player, sellMsg);
                  $profile.setMoneyMade($profile.getMoneyMade() + $finalTotalWorth);
               }
            }, 3, (Object)null);
         }

         if (!((Collection)$sellResult.getItemsToReturn()).isEmpty()) {
            Iterable $this$forEach$iv = (Iterable)$sellResult.getItemsToReturn();
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               ItemStack item = (ItemStack)element$iv;
               int var13 = 0;
               ItemStack[] var14 = new ItemStack[]{item};
               $inventory.addItem(var14);
            }
         }

         $inventory.clear();
      } finally {
         this$0.processingPlayers.remove($player.getUniqueId());
         this$0.processingInventories.remove($inventory);
      }

   }

   private static final void sellChestItems$lambda$1$1(SellAxeListener this$0, Player $player, Inventory $inventory, Exception $e, TaskImplementation it) {
      this$0.processingPlayers.remove($player.getUniqueId());
      this$0.processingInventories.remove($inventory);
      $e.printStackTrace();
   }
}
