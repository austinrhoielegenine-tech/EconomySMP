package com.zuq3r.core.economy.ui.sell;

import com.cjcrafter.foliascheduler.AsyncSchedulerImplementation;
import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.sell.SellInventoryManager;
import com.zuq3r.core.economy.sell.SellServiceManager;
import com.zuq3r.core.economy.sell.data.SellResult;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DebugUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.VersionUtils;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u001e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010$\u001a\u00020\"H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006%"},
   d2 = {"Lcom/zuq3r/core/economy/ui/sell/SellMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "serviceManager", "Lcom/zuq3r/core/economy/sell/SellServiceManager;", "inventoryManager", "Lcom/zuq3r/core/economy/sell/SellInventoryManager;", "getInventoryManager", "()Lcom/zuq3r/core/economy/sell/SellInventoryManager;", "inventoryManager$delegate", "Lkotlin/Lazy;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "onClose", "", "handleSellCompletion", "sellResult", "Lcom/zuq3r/core/economy/sell/data/SellResult;", "handleSellError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "returnBlockedItems", "itemsToReturn", "", "Lorg/bukkit/inventory/ItemStack;", "processSellReward", "totalWorth", "", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1563#2:139\n1634#2,3:140\n1869#2:143\n1869#2,2:144\n1870#2:146\n*S KotlinDebug\n*F\n+ 1 SellMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellMenu\n*L\n50#1:139\n50#1:140,3\n99#1:143\n100#1:144,2\n99#1:146\n*E\n"})
public final class SellMenu extends Menu {
   @NotNull
   private final SellServiceManager serviceManager;
   @NotNull
   private final Lazy inventoryManager$delegate;

   public SellMenu() {
      this.serviceManager = SellServiceManager.Companion.getInstance();
      this.inventoryManager$delegate = LazyKt.lazy(SellMenu::inventoryManager_delegate$lambda$0);
      this.setCanInteract(true);
   }

   private final SellInventoryManager getInventoryManager() {
      Lazy var1 = this.inventoryManager$delegate;
      return (SellInventoryManager)var1.getValue();
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("SELL-MENU.TITLE");
      if (var10000 == null) {
         var10000 = "&8ᴘʟᴀᴄᴇ ɪᴛᴇᴍѕ ɪɴ ʜᴇʀᴇ ᴛᴏ ѕᴇʟʟ";
      }

      return var10000;
   }

   public void onClose(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (!this.getInventoryManager().isProcessing(player)) {
         this.getInventoryManager().setProcessing(player, true);
         VersionUtils var10000 = VersionUtils.INSTANCE;
         InventoryView var10001 = player.getOpenInventory();
         Intrinsics.checkNotNullExpressionValue(var10001, "getOpenInventory(...)");
         Inventory inventory = var10000.getTopInventory(var10001);
         ProfileManager var20 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var23 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var23, "getUniqueId(...)");
         Profile var21 = var20.getProfile(var23);
         if (var21 == null) {
            SellMenu $this$onClose_u24lambda_u240 = this;
            int $this$mapTo$iv$iv = 0;
            $this$onClose_u24lambda_u240.getInventoryManager().setProcessing(player, false);
         } else {
            Profile profile = var21;
            ItemStack[] var22 = inventory.getContents();
            Intrinsics.checkNotNullExpressionValue(var22, "getContents(...)");
            Iterable $this$map$iv = (Iterable)ArraysKt.filterNotNull(var22);
            int $i$f$map = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            int $i$f$mapTo = 0;

            for(Object item$iv$iv : $this$map$iv) {
               ItemStack it = (ItemStack)item$iv$iv;
               int var13 = 0;
               destination$iv$iv.add(it.clone());
            }

            List itemsToProcess = (List)destination$iv$iv;
            inventory.clear();
            AsyncSchedulerImplementation $this$onClose_u24lambda_u242 = this.getPlugin().getFoliaScheduler().async();
            int var7 = 0;

            try {
               SellResult sellResult = this.serviceManager.getSellProcessingService().processItems(itemsToProcess, profile);
               this.serviceManager.getProgressUpdateService().updatePlayerStats(profile, sellResult.getStatCategoryEarnings());
               this.handleSellCompletion(player, sellResult);
            } catch (Exception e) {
               this.handleSellError(player, e);
            }

         }
      }
   }

   private final void handleSellCompletion(Player player, SellResult sellResult) {
      this.getPlugin().getFoliaScheduler().entity((Entity)player).run(SellMenu::handleSellCompletion$lambda$0);
   }

   private final void handleSellError(Player player, Exception exception) {
      this.getPlugin().getFoliaScheduler().entity((Entity)player).run(SellMenu::handleSellError$lambda$0);
   }

   private final void returnBlockedItems(Player player, List<? extends ItemStack> itemsToReturn) {
      Iterable $this$forEach$iv = (Iterable)itemsToReturn;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         ItemStack item = (ItemStack)element$iv;
         int var8 = 0;
         PlayerInventory var10000 = player.getInventory();
         ItemStack[] var9 = new ItemStack[]{item};
         Collection var16 = var10000.addItem(var9).values();
         Intrinsics.checkNotNullExpressionValue(var16, "<get-values>(...)");
         Iterable $this$forEach$iv = (Iterable)var16;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            ItemStack remaining = (ItemStack)element$iv;
            int var14 = 0;
            player.getWorld().dropItem(player.getLocation(), remaining);
         }
      }

   }

   private final void processSellReward(final Player player, final double totalWorth) {
      final String formattedWorth = PlayerUtils.INSTANCE.getNicestInteger(totalWorth);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);

                  try {
                     ProfileManager var9 = SellMenu.this.getPlugin().getManagerHandler().getProfileManager();
                     UUID var11 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var11, "getUniqueId(...)");
                     Profile profile = var9.getProfile(var11);
                     if (profile != null) {
                        double var4 = totalWorth;
                        int var7 = 0;
                        profile.setMoneyMade(profile.getMoneyMade() + var4);
                     }

                     Economy var10 = SellMenu.this.getPlugin().getEconomy();
                     if (var10 != null) {
                        var10.depositPlayer((OfflinePlayer)player, totalWorth);
                     }

                     SellMenu.this.getPlugin().getFoliaScheduler().entity((Entity)player).run(<undefinedtype>::invokeSuspend$lambda$1);
                  } catch (Exception e) {
                     Logger var10000 = SellMenu.this.getPlugin().getCUY().getLogger();
                     String var10001 = player.getName();
                     var10000.severe("Error processing sell reward for " + var10001 + ": " + e.getMessage());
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

         private static final void invokeSuspend$lambda$1(SellMenu this$0, String $formattedWorth, Player $player, TaskImplementation it) {
            String var10000;
            label12: {
               String var5 = this$0.getPlugin().getMainConfig().getConfig().getString("SETTINGS.SELL-MESSAGE");
               if (var5 != null) {
                  String var6 = StringsKt.replace$default(var5, "%price%", $formattedWorth, false, 4, (Object)null);
                  if (var6 != null) {
                     var10000 = var6;
                     break label12;
                  }
               }

               var10000 = "&a+" + $formattedWorth;
            }

            String sellMsg = var10000;
            $player.sendMessage(CC.INSTANCE.translate(sellMsg));
            PlayerUtils.INSTANCE.sendActionBar($player, sellMsg);
            SoundUtils.INSTANCE.playSound($player, "sell.level-up", Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 2.0F);
            $player.updateInventory();
         }
      }, 3, (Object)null);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return MapsKt.emptyMap();
   }

   public int getSize() {
      return 36;
   }

   private static final SellInventoryManager inventoryManager_delegate$lambda$0() {
      return new SellInventoryManager();
   }

   private static final void handleSellCompletion$lambda$0(final SellMenu this$0, final Player $player, SellResult $sellResult, TaskImplementation it) {
      try {
         this$0.returnBlockedItems($player, $sellResult.getItemsToReturn());
         if ($sellResult.getTotalWorth() > (double)0.0F) {
            DebugUtils var10000 = DebugUtils.INSTANCE;
            String var10002 = $player.getName();
            var10000.logDebug("SELL", "Player " + var10002 + " (" + $player.getUniqueId() + ") sold items for total worth: " + $sellResult.getTotalWorth());
            this$0.processSellReward($player, $sellResult.getTotalWorth());
         } else {
            DebugUtils var7 = DebugUtils.INSTANCE;
            String var8 = $player.getName();
            var7.logDebug("SELL", "Player " + var8 + " (" + $player.getUniqueId() + ") attempted to sell, but total worth was 0");
            BuildersKt.launch$default(this$0.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               Object L$0;
               Object L$1;
               int I$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = this$0.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = $player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile profile = var10000.getProfile(var10001);
                        if (profile != null) {
                           SellMenu var4 = this$0;
                           int var9 = 0;
                           var10000 = var4.getPlugin().getManagerHandler().getProfileManager();
                           this.L$0 = SpillingKt.nullOutSpilledVariable(profile);
                           this.L$1 = SpillingKt.nullOutSpilledVariable(profile);
                           this.I$0 = var9;
                           this.label = 1;
                           if (var10000.save(profile, this) == var7) {
                              return var7;
                           }
                        }
                        break;
                     case 1:
                        int var6 = this.I$0;
                        Profile it = (Profile)this.L$1;
                        Profile profile = (Profile)this.L$0;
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
         }
      } finally {
         this$0.getInventoryManager().setProcessing($player, false);
      }

   }

   private static final void handleSellError$lambda$0(SellMenu this$0, Player $player, Exception $exception, TaskImplementation it) {
      this$0.getInventoryManager().setProcessing($player, false);
      $exception.printStackTrace();
   }
}
