package com.zuq3r.core.economy.managers;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001eJ*\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190!H\u0082@¢\u0006\u0002\u0010\"R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006#"},
   d2 = {"Lcom/zuq3r/core/economy/managers/EconomyManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "profileManager", "Lcom/zuq3r/core/economy/managers/ProfileManager;", "getProfileManager", "()Lcom/zuq3r/core/economy/managers/ProfileManager;", "profileManager$delegate", "handleOfflineProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addMoney", "", "player", "Lorg/bukkit/OfflinePlayer;", "amount", "", "(Lorg/bukkit/OfflinePlayer;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeMoney", "setMoney", "getMoney", "(Lorg/bukkit/OfflinePlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "modifyMoney", "operation", "Lkotlin/Function1;", "(Lorg/bukkit/OfflinePlayer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
public final class EconomyManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(EconomyManager::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy profileManager$delegate = LazyKt.lazy(EconomyManager::profileManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final ProfileManager getProfileManager() {
      Lazy var1 = this.profileManager$delegate;
      return (ProfileManager)var1.getValue();
   }

   private final Object handleOfflineProfile(UUID uuid, Continuation<? super Profile> $completion) {
      return this.getProfileManager().loadOfflineProfile(uuid, $completion);
   }

   @Nullable
   public final Object addMoney(@NotNull OfflinePlayer player, double amount, @NotNull Continuation<? super Boolean> $completion) {
      return amount <= (double)0.0F ? Boxing.boxBoolean(false) : this.modifyMoney(player, EconomyManager::addMoney$lambda$0, $completion);
   }

   @Nullable
   public final Object removeMoney(@NotNull OfflinePlayer player, double amount, @NotNull Continuation<? super Boolean> $completion) {
      return amount <= (double)0.0F ? Boxing.boxBoolean(false) : this.modifyMoney(player, EconomyManager::removeMoney$lambda$0, $completion);
   }

   @Nullable
   public final Object setMoney(@NotNull OfflinePlayer player, double amount, @NotNull Continuation<? super Boolean> $completion) {
      return amount < (double)0.0F ? Boxing.boxBoolean(false) : this.modifyMoney(player, EconomyManager::setMoney$lambda$0, $completion);
   }

   @Nullable
   public final Object getMoney(@NotNull final OfflinePlayer player, @NotNull Continuation<? super Double> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Double>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Profile var5;
            label25: {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var4 = EconomyManager.this.getProfileManager();
                     UUID var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     var5 = var4.getProfile(var10001);
                     if (var5 != null) {
                        break label25;
                     }

                     EconomyManager var6 = EconomyManager.this;
                     var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     var10000 = var6.handleOfflineProfile(var10001, var10002);
                     if (var10000 == var3) {
                        return var3;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var5 = (Profile)var10000;
            }

            Profile profile = var5;
            return Boxing.boxDouble(profile != null ? profile.getMoney() : (double)0.0F);
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Double> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   private final Object modifyMoney(final OfflinePlayer player, final Function1<? super Double, Double> operation, Continuation<? super Boolean> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Boolean>, Object>((Continuation)null) {
         Object L$0;
         double D$0;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var5;
            Profile var9;
            label34: {
               var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var8 = EconomyManager.this.getProfileManager();
                     UUID var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     var9 = var8.getProfile(var10001);
                     if (var9 != null) {
                        break label34;
                     }

                     EconomyManager var10 = EconomyManager.this;
                     var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     var10000 = var10.handleOfflineProfile(var10001, var10002);
                     if (var10000 == var5) {
                        return var5;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  case 2:
                     double newAmount = this.D$0;
                     Profile profile = (Profile)this.L$0;
                     ResultKt.throwOnFailure($result);
                     return Boxing.boxBoolean(true);
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var9 = (Profile)var10000;
               if (var9 == null) {
                  return Boxing.boxBoolean(false);
               }
            }

            Profile profile = var9;
            double newAmount = ((Number)operation.invoke(Boxing.boxDouble(profile.getMoney()))).doubleValue();
            if (newAmount < (double)0.0F) {
               return Boxing.boxBoolean(false);
            } else {
               profile.setMoney(newAmount);
               ProfileManager var11 = EconomyManager.this.getProfileManager();
               Continuation var13 = (Continuation)this;
               this.L$0 = SpillingKt.nullOutSpilledVariable(profile);
               this.D$0 = newAmount;
               this.label = 2;
               if (var11.save(profile, var13) == var5) {
                  return var5;
               } else {
                  return Boxing.boxBoolean(true);
               }
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final ProfileManager profileManager_delegate$lambda$0(EconomyManager this$0) {
      return this$0.getPlugin().getManagerHandler().getProfileManager();
   }

   private static final double addMoney$lambda$0(double $amount, double current) {
      return current + $amount;
   }

   private static final double removeMoney$lambda$0(double $amount, double current) {
      return current < $amount ? current : current - $amount;
   }

   private static final double setMoney$lambda$0(double $amount, double <unused var>) {
      return $amount;
   }

   // $FF: synthetic method
   public static final Object access$modifyMoney(EconomyManager $this, OfflinePlayer player, Function1 operation, Continuation $completion) {
      return $this.modifyMoney(player, operation, $completion);
   }
}
