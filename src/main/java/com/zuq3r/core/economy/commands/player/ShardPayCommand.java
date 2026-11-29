package com.zuq3r.core.economy.commands.player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Cooldown;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.UUIDFetcher;
import com.zuq3r.core.economy.utils.Utilities;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142*\u0010\u0017\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00190\u0018\"\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0019H\u0002¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0001\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0015\u0010\u000f\u001a\t\u0018\u00010\u0010¢\u0006\u0002\b\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/ShardPayCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "profileManager", "Lcom/zuq3r/core/economy/managers/ProfileManager;", "getProfileManager", "()Lcom/zuq3r/core/economy/managers/ProfileManager;", "profileManager$delegate", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "defaults", "", "", "getMessage", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "onShardPay", "", "player", "Lorg/bukkit/entity/Player;", "targetName", "amount", "Economy"}
)
@SourceDebugExtension({"SMAP\nShardPayCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShardPayCommand.kt\ncom/zuq3r/core/economy/commands/player/ShardPayCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,126:1\n13805#2,2:127\n*S KotlinDebug\n*F\n+ 1 ShardPayCommand.kt\ncom/zuq3r/core/economy/commands/player/ShardPayCommand\n*L\n36#1:127,2\n*E\n"})
public final class ShardPayCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ShardPayCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy profileManager$delegate = LazyKt.lazy(ShardPayCommand::profileManager_delegate$lambda$0);
   @Nullable
   private final ConfigurationSection config = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("SHARD_PAY");
   @NotNull
   private final Map<String, String> defaults;

   public ShardPayCommand() {
      Pair[] var1 = new Pair[]{TuplesKt.to("CANT-PAY-SELF", "&cYou cannot pay yourself."), TuplesKt.to("INVALID-AMOUNT", "&cInvalid amount format. Use numbers with optional K, M, or B suffix (e.g. 100K, 1.5M, 2B)"), TuplesKt.to("MUST-BE-POSITIVE", "&cThe amount must be positive."), TuplesKt.to("NOT-ENOUGH-SHARDS", "&cYou don't have enough shards."), TuplesKt.to("TARGET-PROFILE-NOT-FOUND", "&cTarget profile not found."), TuplesKt.to("TARGET-DISABLED-PAYMENTS", "&cThe target player has the payments disabled."), TuplesKt.to("SUCCESS-SENDER", "&7You paid &b{player} &#A303F9{amount}&7 shards."), TuplesKt.to("SUCCESS-RECEIVER", "&7You received &#A303F9{amount}&7 shards from &b{player}&7.")};
      this.defaults = MapsKt.mapOf(var1);
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final ProfileManager getProfileManager() {
      Lazy var1 = this.profileManager$delegate;
      return (ProfileManager)var1.getValue();
   }

   private final String getMessage(String key, Pair<String, String>... replacements) {
      String var14;
      label22: {
         Object message = null;
         ConfigurationSection var10000 = this.config;
         if (var10000 != null) {
            var14 = var10000.getString(key);
            if (var14 != null) {
               break label22;
            }
         }

         var14 = (String)this.defaults.get(key);
         if (var14 == null) {
            var14 = "&cMissing message for " + key;
         }
      }

      Object var13 = var14;
      Object[] $this$forEach$iv = replacements;
      int $i$f$forEach = 0;
      int var6 = 0;

      for(int var7 = replacements.length; var6 < var7; ++var6) {
         Object element$iv = $this$forEach$iv[var6];
         int var10 = 0;
         String k = (String)((Pair)element$iv).component1();
         String v = (String)((Pair)element$iv).component2();
         var13 = StringsKt.replace$default(var13, k, v, false, 4, (Object)null);
      }

      return CC.INSTANCE.translate(var13);
   }

   @Command({"shardpay"})
   @Cooldown(
      value = 3L,
      unit = TimeUnit.SECONDS
   )
   public final void onShardPay(@NotNull final Player player, @OnlinePlayers @NotNull final String targetName, @NotNull final String amount) {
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
            int I$0;
            int label;
            // $FF: synthetic field
            private Object L$0;

            public final Object invokeSuspend(Object $result) {
               Profile senderProfile;
               Profile targetProfile;
               int amountInt;
               Player targetPlayer;
               label93: {
                  CoroutineScope $this$launch;
                  Object var13;
                  UUID targetUuid;
                  Double amountParsed;
                  label86: {
                     Profile var22;
                     label77: {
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
                                 player.sendMessage(ShardPayCommand.this.getMessage("CANT-PAY-SELF"));
                                 return Unit.INSTANCE;
                              }

                              ProfileManager var20 = ShardPayCommand.this.getProfileManager();
                              UUID var10001 = player.getUniqueId();
                              Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                              Profile var21 = var20.getProfile(var10001);
                              if (var21 == null) {
                                 return Unit.INSTANCE;
                              }

                              senderProfile = var21;
                              var22 = ShardPayCommand.this.getProfileManager().getProfile(targetUuid);
                              if (var22 != null) {
                                 break label77;
                              }

                              ProfileManager var23 = ShardPayCommand.this.getProfileManager();
                              Continuation var10002 = (Continuation)this;
                              this.L$0 = $this$launch;
                              this.L$1 = targetUuid;
                              this.L$2 = senderProfile;
                              this.label = 1;
                              var10000 = var23.loadOfflineProfile(targetUuid, var10002);
                              if (var10000 == var13) {
                                 return var13;
                              }
                              break;
                           case 1:
                              senderProfile = (Profile)this.L$2;
                              targetUuid = (UUID)this.L$1;
                              ResultKt.throwOnFailure($result);
                              var10000 = $result;
                              break;
                           case 2:
                              amountInt = this.I$0;
                              targetPlayer = (Player)this.L$5;
                              amountParsed = (Double)this.L$4;
                              targetProfile = (Profile)this.L$3;
                              senderProfile = (Profile)this.L$2;
                              targetUuid = (UUID)this.L$1;
                              ResultKt.throwOnFailure($result);
                              break label86;
                           case 3:
                              amountInt = this.I$0;
                              targetPlayer = (Player)this.L$5;
                              amountParsed = (Double)this.L$4;
                              targetProfile = (Profile)this.L$3;
                              senderProfile = (Profile)this.L$2;
                              targetUuid = (UUID)this.L$1;
                              ResultKt.throwOnFailure($result);
                              break label93;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var22 = (Profile)var10000;
                        if (var22 == null) {
                           Player var9 = player;
                           ShardPayCommand var10 = ShardPayCommand.this;
                           int var12 = 0;
                           var9.sendMessage(var10.getMessage("TARGET-PROFILE-NOT-FOUND"));
                           return Unit.INSTANCE;
                        }
                     }

                     targetProfile = var22;
                     if (!targetProfile.getSettings().getPayments()) {
                        player.sendMessage(ShardPayCommand.this.getMessage("TARGET-DISABLED-PAYMENTS"));
                        return Unit.INSTANCE;
                     }

                     amountParsed = Utilities.INSTANCE.parseAmount(amount);
                     if (amountParsed == null) {
                        player.sendMessage(ShardPayCommand.this.getMessage("INVALID-AMOUNT"));
                        return Unit.INSTANCE;
                     }

                     amountInt = (int)amountParsed;
                     if (amountInt < 1) {
                        player.sendMessage(ShardPayCommand.this.getMessage("MUST-BE-POSITIVE"));
                        return Unit.INSTANCE;
                     }

                     if (senderProfile.getShards() < amountInt) {
                        player.sendMessage(ShardPayCommand.this.getMessage("NOT-ENOUGH-SHARDS"));
                        return Unit.INSTANCE;
                     }

                     targetPlayer = Bukkit.getPlayer(targetUuid);
                     senderProfile.setShards(senderProfile.getShards() - amountInt);
                     targetProfile.setShards(targetProfile.getShards() + amountInt);
                     ProfileManager var24 = ShardPayCommand.this.getProfileManager();
                     Continuation var32 = (Continuation)this;
                     this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                     this.L$1 = SpillingKt.nullOutSpilledVariable(targetUuid);
                     this.L$2 = senderProfile;
                     this.L$3 = targetProfile;
                     this.L$4 = SpillingKt.nullOutSpilledVariable(amountParsed);
                     this.L$5 = targetPlayer;
                     this.I$0 = amountInt;
                     this.label = 2;
                     if (var24.save(senderProfile, var32) == var13) {
                        return var13;
                     }
                  }

                  ProfileManager var25 = ShardPayCommand.this.getProfileManager();
                  Continuation var33 = (Continuation)this;
                  this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                  this.L$1 = SpillingKt.nullOutSpilledVariable(targetUuid);
                  this.L$2 = senderProfile;
                  this.L$3 = targetProfile;
                  this.L$4 = SpillingKt.nullOutSpilledVariable(amountParsed);
                  this.L$5 = targetPlayer;
                  this.I$0 = amountInt;
                  this.label = 3;
                  if (var25.save(targetProfile, var33) == var13) {
                     return var13;
                  }
               }

               if (senderProfile.getSettings().getPayAlerts()) {
                  Player var26 = player;
                  ShardPayCommand var29 = ShardPayCommand.this;
                  Pair[] var16 = new Pair[]{TuplesKt.to("{player}", targetName), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger((double)amountInt))};
                  var26.sendMessage(var29.getMessage("SUCCESS-SENDER", var16));
                  PlayerUtils var27 = PlayerUtils.INSTANCE;
                  Player var30 = player;
                  ShardPayCommand var34 = ShardPayCommand.this;
                  var16 = new Pair[]{TuplesKt.to("{player}", targetName), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger((double)amountInt))};
                  var27.sendActionBar(var30, var34.getMessage("SUCCESS-SENDER", var16));
               }

               if (targetPlayer != null && targetProfile.getSettings().getPayAlerts()) {
                  ShardPayCommand var31 = ShardPayCommand.this;
                  Pair[] var18 = new Pair[]{TuplesKt.to("{player}", player.getName()), TuplesKt.to("{amount}", String.valueOf(amountInt))};
                  targetPlayer.sendMessage(var31.getMessage("SUCCESS-RECEIVER", var18));
                  PlayerUtils var28 = PlayerUtils.INSTANCE;
                  ShardPayCommand var35 = ShardPayCommand.this;
                  var18 = new Pair[]{TuplesKt.to("{player}", player.getName()), TuplesKt.to("{amount}", String.valueOf(amountInt))};
                  var28.sendActionBar(targetPlayer, var35.getMessage("SUCCESS-RECEIVER", var18));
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
         }, 3, (Object)null);
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final ProfileManager profileManager_delegate$lambda$0(ShardPayCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getProfileManager();
   }
}
