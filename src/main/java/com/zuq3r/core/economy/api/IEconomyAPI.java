package com.zuq3r.core.economy.api;

import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import com.zuq3r.core.api.plugin.EconomyAPI;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.sell.SellServiceManager;
import com.zuq3r.core.economy.sell.data.SellResult;
import com.zuq3r.core.economy.utils.worth.WorthCache;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001a"},
   d2 = {"Lcom/zuq3r/core/economy/api/IEconomyAPI;", "Lcom/zuq3r/core/api/plugin/EconomyAPI;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "serviceManager", "Lcom/zuq3r/core/economy/sell/SellServiceManager;", "getServiceManager", "()Lcom/zuq3r/core/economy/sell/SellServiceManager;", "serviceManager$delegate", "getWorth", "", "item", "", "processSale", "", "player", "Lorg/bukkit/entity/Player;", "items", "", "Lorg/bukkit/inventory/ItemStack;", "Economy"}
)
public final class IEconomyAPI implements EconomyAPI {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(IEconomyAPI::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy serviceManager$delegate = LazyKt.lazy(IEconomyAPI::serviceManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final SellServiceManager getServiceManager() {
      Lazy var1 = this.serviceManager$delegate;
      return (SellServiceManager)var1.getValue();
   }

   public double getWorth(@NotNull String item) {
      Intrinsics.checkNotNullParameter(item, "item");
      return WorthCache.INSTANCE.getPrice(item);
   }

   public void processSale(@NotNull final Player player, @NotNull List<? extends ItemStack> items) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(items, "items");
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var7 = var10000.getProfile(var10001);
      if (var7 != null) {
         Profile profile = var7;
         SellResult result = this.getServiceManager().getSellProcessingService().processItems(items, profile);
         if (result.getTotalWorth() > (double)0.0F) {
            this.getServiceManager().getProgressUpdateService().updatePlayerStats(profile, result.getStatCategoryEarnings());
            final double totalWorth = result.getTotalWorth();
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);

                        try {
                           ProfileManager var9 = IEconomyAPI.this.getPlugin().getManagerHandler().getProfileManager();
                           UUID var11 = player.getUniqueId();
                           Intrinsics.checkNotNullExpressionValue(var11, "getUniqueId(...)");
                           Profile currentProfile = var9.getProfile(var11);
                           if (currentProfile != null) {
                              double var4 = totalWorth;
                              int var7 = 0;
                              currentProfile.setMoneyMade(currentProfile.getMoneyMade() + var4);
                           }

                           Economy var10 = IEconomyAPI.this.getPlugin().getEconomy();
                           if (var10 != null) {
                              var10.depositPlayer((OfflinePlayer)player, totalWorth);
                           }
                        } catch (Exception e) {
                           Logger var10000 = IEconomyAPI.this.getPlugin().getCUY().getLogger();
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
            }, 3, (Object)null);
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final SellServiceManager serviceManager_delegate$lambda$0() {
      return SellServiceManager.Companion.getInstance();
   }
}
