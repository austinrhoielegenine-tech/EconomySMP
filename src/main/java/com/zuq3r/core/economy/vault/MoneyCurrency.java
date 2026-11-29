package com.zuq3r.core.economy.vault;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import net.milkbowl.vault.economy.AbstractEconomy;
import net.milkbowl.vault.economy.EconomyResponse;
import net.milkbowl.vault.economy.EconomyResponse.ResponseType;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012H\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0012H\u0002J1\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\u001c\u0010#\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0%\u0012\u0006\u0012\u0004\u0018\u00010&0$H\u0002¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*H\u0016J\u001a\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u001a\u0010(\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\"\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010,\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\"\u0010,\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*H\u0016J\u001a\u0010-\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u001a\u0010-\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010.\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\"\u0010.\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010.\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\"\u0010.\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010/\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\"\u0010/\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010/\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\"\u0010/\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u00100\u001a\u00020\u0010H\u0016J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u001202H\u0016J\u001c\u00104\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u00106\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u00107\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u00108\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u001a\u00109\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u001a\u0010:\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u001c\u0010;\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010<\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u00103\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="},
   d2 = {"Lcom/zuq3r/core/economy/vault/MoneyCurrency;", "Lnet/milkbowl/vault/economy/AbstractEconomy;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "profileManager", "Lcom/zuq3r/core/economy/managers/ProfileManager;", "getProfileManager", "()Lcom/zuq3r/core/economy/managers/ProfileManager;", "profileManager$delegate", "isEnabled", "", "getName", "", "format", "double", "", "fractionalDigits", "", "currencyNamePlural", "currencyNameSingular", "createPlayerAccount", "playerName", "worldName", "failResponse", "Lnet/milkbowl/vault/economy/EconomyResponse;", "amount", "reason", "blockingFallback", "T", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getBalance", "player", "Lorg/bukkit/OfflinePlayer;", "world", "has", "hasAccount", "depositPlayer", "withdrawPlayer", "hasBankSupport", "getBanks", "", "notImpl", "createBank", "name", "deleteBank", "bankBalance", "bankHas", "bankWithdraw", "bankDeposit", "isBankOwner", "isBankMember", "Economy"}
)
@SourceDebugExtension({"SMAP\nMoneyCurrency.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoneyCurrency.kt\ncom/zuq3r/core/economy/vault/MoneyCurrency\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
public final class MoneyCurrency extends AbstractEconomy {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(MoneyCurrency::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy profileManager$delegate = LazyKt.lazy(MoneyCurrency::profileManager_delegate$lambda$0);
   @NotNull
   private final EconomyResponse notImpl;

   public MoneyCurrency() {
      this.notImpl = new EconomyResponse((double)0.0F, (double)0.0F, ResponseType.NOT_IMPLEMENTED, "Banks not supported");
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final ProfileManager getProfileManager() {
      Lazy var1 = this.profileManager$delegate;
      return (ProfileManager)var1.getValue();
   }

   public boolean isEnabled() {
      return true;
   }

   @NotNull
   public String getName() {
      return "money-economy";
   }

   @NotNull
   public String format(double double) {
      StringCompanionObject var10000 = StringCompanionObject.INSTANCE;
      String var3 = "$%.2f";
      Object[] var4 = new Object[]{double};
      String var5 = String.format(var3, Arrays.copyOf(var4, var4.length));
      Intrinsics.checkNotNullExpressionValue(var5, "format(...)");
      return var5;
   }

   public int fractionalDigits() {
      return -1;
   }

   @NotNull
   public String currencyNamePlural() {
      return "money";
   }

   @NotNull
   public String currencyNameSingular() {
      return "money";
   }

   public boolean createPlayerAccount(@NotNull String playerName) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      return false;
   }

   public boolean createPlayerAccount(@NotNull String playerName, @NotNull String worldName) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      Intrinsics.checkNotNullParameter(worldName, "worldName");
      return this.createPlayerAccount(playerName);
   }

   private final EconomyResponse failResponse(double amount, String reason) {
      return new EconomyResponse(amount, (double)0.0F, ResponseType.FAILURE, reason);
   }

   private final <T> T blockingFallback(final Function1<? super Continuation<? super T>, ? extends Object> block) {
      return (T)BuildersKt.runBlocking((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super T>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Function1 var3 = block;
                  this.label = 1;
                  var10000 = var3.invoke(this);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super T> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      });
   }

   public double getBalance(@NotNull final OfflinePlayer player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ProfileManager var10000 = this.getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var4 = var10000.getProfile(var10001);
      if (var4 != null) {
         Profile it = var4;
         int var3 = 0;
         return it.getMoney();
      } else {
         return ((Number)this.blockingFallback(new Function1<Continuation<? super Double>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var3 = MoneyCurrency.this.getProfileManager();
                     UUID var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     var10000 = var3.loadOfflineProfile(var10001, var10002);
                     if (var10000 == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Boxing.boxDouble((Profile)var10000 != null ? ((Profile)var10000).getMoney() : (double)0.0F);
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(Continuation<? super Double> p1) {
               return ((<undefinedtype>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
         })).doubleValue();
      }
   }

   public double getBalance(@NotNull OfflinePlayer player, @Nullable String world) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.getBalance(player);
   }

   public double getBalance(@NotNull String playerName) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      OfflinePlayer var10001 = Bukkit.getOfflinePlayer(playerName);
      Intrinsics.checkNotNullExpressionValue(var10001, "getOfflinePlayer(...)");
      return this.getBalance(var10001);
   }

   public double getBalance(@NotNull String playerName, @Nullable String world) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      return this.getBalance(playerName);
   }

   public boolean has(@NotNull final OfflinePlayer player, final double amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      ProfileManager var10000 = this.getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile it = var10000.getProfile(var10001);
      if (it != null) {
         int var6 = 0;
         return it.getMoney() >= amount;
      } else {
         return (Boolean)this.blockingFallback(new Function1<Continuation<? super Boolean>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var10 = MoneyCurrency.this.getProfileManager();
                     UUID var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     var10000 = var10.loadOfflineProfile(var10001, var10002);
                     if (var10000 == var9) {
                        return var9;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Profile var11 = (Profile)var10000;
               boolean var12;
               if (var11 != null) {
                  double it = var11.getMoney();
                  double var4 = amount;
                  int var8 = 0;
                  var12 = it >= var4;
               } else {
                  var12 = false;
               }

               return Boxing.boxBoolean(var12);
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(Continuation<? super Boolean> p1) {
               return ((<undefinedtype>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
         });
      }
   }

   public boolean has(@NotNull OfflinePlayer player, @Nullable String worldName, double amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.has(player, amount);
   }

   public boolean has(@NotNull String playerName, double amount) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      OfflinePlayer var10001 = Bukkit.getOfflinePlayer(playerName);
      Intrinsics.checkNotNullExpressionValue(var10001, "getOfflinePlayer(...)");
      return this.has(var10001, amount);
   }

   public boolean has(@NotNull String playerName, @Nullable String worldName, double amount) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      return this.has(playerName, amount);
   }

   public boolean hasAccount(@NotNull final OfflinePlayer player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ProfileManager var10000 = this.getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      return var10000.getProfile(var10001) != null ? true : (Boolean)this.blockingFallback(new Function1<Continuation<? super Boolean>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ProfileManager var3 = MoneyCurrency.this.getProfileManager();
                  UUID var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = var3.loadOfflineProfile(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Boxing.boxBoolean(var10000 != null);
         }

         public final Continuation<Unit> create(Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(Continuation<? super Boolean> p1) {
            return ((<undefinedtype>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
         }
      });
   }

   public boolean hasAccount(@NotNull OfflinePlayer player, @Nullable String worldName) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.hasAccount(player);
   }

   public boolean hasAccount(@NotNull String playerName) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      OfflinePlayer var10001 = Bukkit.getOfflinePlayer(playerName);
      Intrinsics.checkNotNullExpressionValue(var10001, "getOfflinePlayer(...)");
      return this.hasAccount(var10001);
   }

   public boolean hasAccount(@NotNull String playerName, @Nullable String world) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      return this.hasAccount(playerName);
   }

   @NotNull
   public EconomyResponse depositPlayer(@NotNull final OfflinePlayer player, final double amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (amount < (double)0.0F) {
         return this.failResponse(amount, "Cannot deposit negative amount.");
      } else {
         ProfileManager var10000 = this.getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         final Profile cached = var10000.getProfile(var10001);
         if (cached != null) {
            cached.setMoney(cached.getMoney() + amount);
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = MoneyCurrency.this.getProfileManager();
                        Profile var10001 = cached;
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
            return new EconomyResponse(amount, cached.getMoney(), ResponseType.SUCCESS, (String)null);
         } else {
            return (EconomyResponse)this.blockingFallback(new Function1<Continuation<? super EconomyResponse>, Object>((Continuation)null) {
               Object L$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Profile profile;
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var4 = MoneyCurrency.this.getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Continuation var10002 = (Continuation)this;
                        this.label = 1;
                        var10000 = var4.loadOfflineProfile(var10001, var10002);
                        if (var10000 == var3) {
                           return var3;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     case 2:
                        profile = (Profile)this.L$0;
                        ResultKt.throwOnFailure($result);
                        return new EconomyResponse(amount, profile.getMoney(), ResponseType.SUCCESS, (String)null);
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  Profile var5 = (Profile)var10000;
                  if (var5 == null) {
                     return MoneyCurrency.this.failResponse(amount, "Profile not found.");
                  } else {
                     profile = var5;
                     profile.setMoney(profile.getMoney() + amount);
                     ProfileManager var6 = MoneyCurrency.this.getProfileManager();
                     Continuation var7 = (Continuation)this;
                     this.L$0 = profile;
                     this.label = 2;
                     if (var6.save(profile, var7) == var3) {
                        return var3;
                     } else {
                        return new EconomyResponse(amount, profile.getMoney(), ResponseType.SUCCESS, (String)null);
                     }
                  }
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(Continuation<? super EconomyResponse> p1) {
                  return ((<undefinedtype>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
               }
            });
         }
      }
   }

   @NotNull
   public EconomyResponse depositPlayer(@NotNull OfflinePlayer player, @Nullable String worldName, double amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.depositPlayer(player, amount);
   }

   @NotNull
   public EconomyResponse depositPlayer(@NotNull String playerName, double amount) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      OfflinePlayer var10001 = Bukkit.getOfflinePlayer(playerName);
      Intrinsics.checkNotNullExpressionValue(var10001, "getOfflinePlayer(...)");
      return this.depositPlayer(var10001, amount);
   }

   @NotNull
   public EconomyResponse depositPlayer(@NotNull String playerName, @Nullable String worldName, double amount) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      return this.depositPlayer(playerName, amount);
   }

   @NotNull
   public EconomyResponse withdrawPlayer(@NotNull final OfflinePlayer player, final double amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (amount < (double)0.0F) {
         return this.failResponse(amount, "Cannot withdraw negative amount.");
      } else {
         ProfileManager var10000 = this.getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         final Profile cached = var10000.getProfile(var10001);
         if (cached != null) {
            if (cached.getMoney() < amount) {
               return new EconomyResponse(amount, cached.getMoney(), ResponseType.FAILURE, "Insufficient funds.");
            } else {
               cached.setMoney(cached.getMoney() - amount);
               BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           ProfileManager var10000 = MoneyCurrency.this.getProfileManager();
                           Profile var10001 = cached;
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
               return new EconomyResponse(amount, cached.getMoney(), ResponseType.SUCCESS, (String)null);
            }
         } else {
            return (EconomyResponse)this.blockingFallback(new Function1<Continuation<? super EconomyResponse>, Object>((Continuation)null) {
               Object L$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Profile profile;
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var4 = MoneyCurrency.this.getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Continuation var10002 = (Continuation)this;
                        this.label = 1;
                        var10000 = var4.loadOfflineProfile(var10001, var10002);
                        if (var10000 == var3) {
                           return var3;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     case 2:
                        profile = (Profile)this.L$0;
                        ResultKt.throwOnFailure($result);
                        return new EconomyResponse(amount, profile.getMoney(), ResponseType.SUCCESS, (String)null);
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  Profile var5 = (Profile)var10000;
                  if (var5 == null) {
                     return MoneyCurrency.this.failResponse(amount, "Profile not found.");
                  } else {
                     profile = var5;
                     if (profile.getMoney() < amount) {
                        return new EconomyResponse(amount, profile.getMoney(), ResponseType.FAILURE, "Insufficient funds.");
                     } else {
                        profile.setMoney(profile.getMoney() - amount);
                        ProfileManager var6 = MoneyCurrency.this.getProfileManager();
                        Continuation var7 = (Continuation)this;
                        this.L$0 = profile;
                        this.label = 2;
                        if (var6.save(profile, var7) == var3) {
                           return var3;
                        } else {
                           return new EconomyResponse(amount, profile.getMoney(), ResponseType.SUCCESS, (String)null);
                        }
                     }
                  }
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(Continuation<? super EconomyResponse> p1) {
                  return ((<undefinedtype>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
               }
            });
         }
      }
   }

   @NotNull
   public EconomyResponse withdrawPlayer(@NotNull OfflinePlayer player, @Nullable String worldName, double amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.withdrawPlayer(player, amount);
   }

   @NotNull
   public EconomyResponse withdrawPlayer(@NotNull String playerName, double amount) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      OfflinePlayer var10001 = Bukkit.getOfflinePlayer(playerName);
      Intrinsics.checkNotNullExpressionValue(var10001, "getOfflinePlayer(...)");
      return this.withdrawPlayer(var10001, amount);
   }

   @NotNull
   public EconomyResponse withdrawPlayer(@NotNull String playerName, @Nullable String worldName, double amount) {
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      return this.withdrawPlayer(playerName, amount);
   }

   public boolean hasBankSupport() {
      return false;
   }

   @NotNull
   public List<String> getBanks() {
      return (List)(new ArrayList());
   }

   @NotNull
   public EconomyResponse createBank(@Nullable String name, @Nullable String playerName) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse deleteBank(@Nullable String name) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse bankBalance(@Nullable String name) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse bankHas(@Nullable String name, double amount) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse bankWithdraw(@Nullable String name, double amount) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse bankDeposit(@Nullable String name, double amount) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse isBankOwner(@Nullable String name, @Nullable String playerName) {
      return this.notImpl;
   }

   @NotNull
   public EconomyResponse isBankMember(@Nullable String name, @Nullable String playerName) {
      return this.notImpl;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final ProfileManager profileManager_delegate$lambda$0(MoneyCurrency this$0) {
      return this$0.getPlugin().getManagerHandler().getProfileManager();
   }
}
