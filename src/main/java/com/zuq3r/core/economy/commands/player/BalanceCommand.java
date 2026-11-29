package com.zuq3r.core.economy.commands.player;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Cooldown;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.EconomyManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.pay.PayConfirmMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.UUIDFetcher;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132*\u0010\u0015\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00170\u0016\"\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007J\"\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000f\u001a\u00070\u0010¢\u0006\u0002\b\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/BalanceCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "economyManager", "Lcom/zuq3r/core/economy/managers/EconomyManager;", "getEconomyManager", "()Lcom/zuq3r/core/economy/managers/EconomyManager;", "economyManager$delegate", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getMessage", "", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "onBalance", "", "player", "Lorg/bukkit/entity/Player;", "target", "onPay", "targetName", "amount", "Economy"}
)
@SourceDebugExtension({"SMAP\nBalanceCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BalanceCommand.kt\ncom/zuq3r/core/economy/commands/player/BalanceCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,160:1\n13805#2,2:161\n*S KotlinDebug\n*F\n+ 1 BalanceCommand.kt\ncom/zuq3r/core/economy/commands/player/BalanceCommand\n*L\n29#1:161,2\n*E\n"})
public final class BalanceCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(BalanceCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy economyManager$delegate = LazyKt.lazy(BalanceCommand::economyManager_delegate$lambda$0);
   @NotNull
   private final ConfigurationSection config;

   public BalanceCommand() {
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("BALANCE");
      if (var10001 == null) {
         throw new IllegalStateException("Balance configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final EconomyManager getEconomyManager() {
      Lazy var1 = this.economyManager$delegate;
      return (EconomyManager)var1.getValue();
   }

   private final String getMessage(String key, Pair<String, String>... replacements) {
      Object message = null;
      String var10000 = this.config.getString(key);
      if (var10000 == null) {
         return "&cMissing message for " + key;
      } else {
         Object var13 = var10000;
         Object[] $this$forEach$iv = replacements;
         int $i$f$forEach = 0;
         int var6 = 0;

         for(int var7 = replacements.length; var6 < var7; ++var6) {
            Object element$iv = $this$forEach$iv[var6];
            int var10 = 0;
            String key = (String)((Pair)element$iv).component1();
            String value = (String)((Pair)element$iv).component2();
            var13 = StringsKt.replace$default(var13, key, value, false, 4, (Object)null);
         }

         return CC.INSTANCE.translate(var13);
      }
   }

   @Command({"balance", "money", "bal"})
   public final void onBalance(@NotNull final Player player, @Optional @Nullable final Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (target == null) {
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = BalanceCommand.this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var4 = var10000.getProfile(var10001);
                        if (var4 == null) {
                           return Unit.INSTANCE;
                        }

                        Profile profile = var4;
                        Player var5 = player;
                        BalanceCommand var6 = BalanceCommand.this;
                        Pair[] var3 = new Pair[]{TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(profile.getMoney()))};
                        var5.sendMessage(var6.getMessage("YOUR-BALANCE", var3));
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
         } else {
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = BalanceCommand.this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = target.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var4 = var10000.getProfile(var10001);
                        if (var4 == null) {
                           return Unit.INSTANCE;
                        }

                        Profile targetProfile = var4;
                        Player var5 = player;
                        BalanceCommand var6 = BalanceCommand.this;
                        Pair[] var3 = new Pair[]{TuplesKt.to("{player}", target.getName()), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(targetProfile.getMoney()))};
                        var5.sendMessage(var6.getMessage("OTHER-BALANCE", var3));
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

   @Command({"pay"})
   @Cooldown(
      value = 3L,
      unit = TimeUnit.SECONDS
   )
   public final void onPay(@NotNull final Player player, @OnlinePlayers @NotNull final String targetName, @NotNull final String amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(targetName, "targetName");
      Intrinsics.checkNotNullParameter(amount, "amount");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            double D$0;
            int label;
            // $FF: synthetic field
            private Object L$0;

            public final Object invokeSuspend(Object $result) {
               Profile profile;
               Profile targetProfile;
               Double amountFr;
               Player targetPlayer;
               label80: {
                  CoroutineScope $this$launch;
                  Object var13;
                  UUID targetUuid;
                  Profile var23;
                  label73: {
                     $this$launch = (CoroutineScope)this.L$0;
                     var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     Object var10000;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           targetUuid = UUIDFetcher.INSTANCE.getUUID(targetName);
                           if (targetUuid == null) {
                              player.sendMessage(CC.INSTANCE.translate("&cPlayer not found."));
                              return Unit.INSTANCE;
                           }

                           if (Intrinsics.areEqual(player.getUniqueId(), targetUuid)) {
                              player.sendMessage(BalanceCommand.this.getMessage("PAY.CANT-PAY-SELF"));
                              return Unit.INSTANCE;
                           }

                           ProfileManager var21 = BalanceCommand.this.getPlugin().getManagerHandler().getProfileManager();
                           UUID var10001 = player.getUniqueId();
                           Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                           Profile var22 = var21.getProfile(var10001);
                           if (var22 == null) {
                              return Unit.INSTANCE;
                           }

                           profile = var22;
                           var23 = BalanceCommand.this.getPlugin().getManagerHandler().getProfileManager().getProfile(targetUuid);
                           if (var23 != null) {
                              break label73;
                           }

                           ProfileManager var24 = BalanceCommand.this.getPlugin().getManagerHandler().getProfileManager();
                           Continuation var10002 = (Continuation)this;
                           this.L$0 = $this$launch;
                           this.L$1 = targetUuid;
                           this.L$2 = profile;
                           this.label = 1;
                           var10000 = var24.loadOfflineProfile(targetUuid, var10002);
                           if (var10000 == var13) {
                              return var13;
                           }
                           break;
                        case 1:
                           profile = (Profile)this.L$2;
                           targetUuid = (UUID)this.L$1;
                           ResultKt.throwOnFailure($result);
                           var10000 = $result;
                           break;
                        case 2:
                           double currentBalance = this.D$0;
                           targetPlayer = (Player)this.L$5;
                           amountFr = (Double)this.L$4;
                           targetProfile = (Profile)this.L$3;
                           profile = (Profile)this.L$2;
                           targetUuid = (UUID)this.L$1;
                           ResultKt.throwOnFailure($result);
                           break label80;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var23 = (Profile)var10000;
                     if (var23 == null) {
                        targetPlayer = player;
                        BalanceCommand var10 = BalanceCommand.this;
                        int var12 = 0;
                        targetPlayer.sendMessage(var10.getMessage("PAY.TARGET-PROFILE-NOT-FOUND"));
                        return Unit.INSTANCE;
                     }
                  }

                  targetProfile = var23;
                  if (!targetProfile.getSettings().getPayments()) {
                     player.sendMessage(BalanceCommand.this.getMessage("PAY.TARGET-DISABLED-PAYMENTS"));
                     return Unit.INSTANCE;
                  }

                  amountFr = Utilities.INSTANCE.parseAmount(amount);
                  if (amountFr == null) {
                     player.sendMessage(BalanceCommand.this.getMessage("PAY.INVALID-AMOUNT"));
                     return Unit.INSTANCE;
                  }

                  if (amountFr <= 0.1) {
                     player.sendMessage(BalanceCommand.this.getMessage("PAY.MUST-BE-POSITIVE"));
                     return Unit.INSTANCE;
                  }

                  double currentBalance = profile.getMoney();
                  if (currentBalance < amountFr) {
                     player.sendMessage(BalanceCommand.this.getMessage("PAY.NOT-ENOUGH-MONEY"));
                     return Unit.INSTANCE;
                  }

                  targetPlayer = Bukkit.getPlayer(targetUuid);
                  if (profile.getSettings().getPayConfirmMenus()) {
                     BalanceCommand.this.getPlugin().getFoliaScheduler().entity((Entity)player).run(<undefinedtype>::invokeSuspend$lambda$1);
                     return Unit.INSTANCE;
                  }

                  profile.setMoney(profile.getMoney() - amountFr);
                  targetProfile.setMoney(targetProfile.getMoney() + amountFr);
                  ProfileManager var25 = BalanceCommand.this.getPlugin().getManagerHandler().getProfileManager();
                  Continuation var32 = (Continuation)this;
                  this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                  this.L$1 = SpillingKt.nullOutSpilledVariable(targetUuid);
                  this.L$2 = profile;
                  this.L$3 = targetProfile;
                  this.L$4 = amountFr;
                  this.L$5 = targetPlayer;
                  this.D$0 = currentBalance;
                  this.label = 2;
                  if (var25.save(targetProfile, var32) == var13) {
                     return var13;
                  }
               }

               if (profile.getSettings().getPayAlerts()) {
                  Player var26 = player;
                  BalanceCommand var29 = BalanceCommand.this;
                  Pair[] var17 = new Pair[]{TuplesKt.to("{player}", targetName), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(amountFr))};
                  var26.sendMessage(var29.getMessage("PAY.SUCCESS-SENDER", var17));
                  PlayerUtils var27 = PlayerUtils.INSTANCE;
                  Player var30 = player;
                  BalanceCommand var33 = BalanceCommand.this;
                  var17 = new Pair[]{TuplesKt.to("{player}", targetName), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(amountFr))};
                  var27.sendActionBar(var30, var33.getMessage("PAY.SUCCESS-SENDER", var17));
               }

               if (targetPlayer != null && targetProfile.getSettings().getPayAlerts()) {
                  BalanceCommand var31 = BalanceCommand.this;
                  Pair[] var19 = new Pair[]{TuplesKt.to("{player}", player.getName()), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(amountFr))};
                  targetPlayer.sendMessage(var31.getMessage("PAY.SUCCESS-RECEIVER", var19));
                  PlayerUtils var28 = PlayerUtils.INSTANCE;
                  BalanceCommand var34 = BalanceCommand.this;
                  var19 = new Pair[]{TuplesKt.to("{player}", player.getName()), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(amountFr))};
                  var28.sendActionBar(targetPlayer, var34.getMessage("PAY.SUCCESS-RECEIVER", var19));
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               Function2 var3 = new <anonymous constructor>($completion);
               var3.L$0 = value;
               return (Continuation)var3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }

            private static final void invokeSuspend$lambda$1(String $targetName, UUID $targetUuid, Double $amountFr, Player $player, TaskImplementation <unused var>) {
               (new PayConfirmMenu($targetName, $targetUuid, $amountFr)).openMenu($player);
            }
         }, 3, (Object)null);
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final EconomyManager economyManager_delegate$lambda$0(BalanceCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getEconomyManager();
   }
}
