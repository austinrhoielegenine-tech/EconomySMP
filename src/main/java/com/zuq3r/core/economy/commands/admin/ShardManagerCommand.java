package com.zuq3r.core.economy.commands.admin;

import java.util.Collection;
import java.util.Locale;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Command({"shardmanager"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\"\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\"\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J,\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0003\u0010\u001c\u001a\u00020\u001bH\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J2\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00142\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160$H\u0082@¢\u0006\u0002\u0010%J\u0018\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0082@¢\u0006\u0002\u0010*R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006+"},
   d2 = {"Lcom/zuq3r/core/economy/commands/admin/ShardManagerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "profileManager", "Lcom/zuq3r/core/economy/managers/ProfileManager;", "getProfileManager", "()Lcom/zuq3r/core/economy/managers/ProfileManager;", "profileManager$delegate", "onAdd", "", "sender", "Lorg/bukkit/command/CommandSender;", "username", "Lorg/bukkit/OfflinePlayer;", "amount", "", "onGiveAll", "onSet", "onRemove", "onBoost", "", "time", "parseDurationMs", "", "input", "editShards", "", "player", "operation", "Lkotlin/Function1;", "(Lorg/bukkit/command/CommandSender;Lorg/bukkit/OfflinePlayer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOfflineProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
public final class ShardManagerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ShardManagerCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy profileManager$delegate = LazyKt.lazy(ShardManagerCommand::profileManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final ProfileManager getProfileManager() {
      Lazy var1 = this.profileManager$delegate;
      return (ProfileManager)var1.getValue();
   }

   @Subcommand({"add"})
   public final void onAdd(@NotNull final CommandSender sender, @OnlinePlayers @NotNull final OfflinePlayer username, final int amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ShardManagerCommand var4 = ShardManagerCommand.this;
                     CommandSender var10001 = sender;
                     OfflinePlayer var10002 = username;
                     Function1 var10003 = <undefinedtype>::invokeSuspend$lambda$0;
                     Continuation var10004 = (Continuation)this;
                     this.label = 1;
                     var10000 = var4.editShards(var10001, var10002, var10003, var10004);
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

               boolean result = (Boolean)var10000;
               if (result) {
                  int var5 = amount;
                  sender.sendMessage(CC.INSTANCE.translate("&eYou added &5x" + var5 + " shards &eto &a" + username.getName()));
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }

            private static final int invokeSuspend$lambda$0(int $amount, int current) {
               return current + $amount;
            }
         }, 3, (Object)null);
      }
   }

   @Subcommand({"giveall"})
   public final void onGiveAll(@NotNull final CommandSender sender, final int amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Collection var10000 = Bukkit.getOnlinePlayers();
                     Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
                     Collection players = var10000;
                     if (players.isEmpty()) {
                        sender.sendMessage(CC.INSTANCE.translate("&cNo players online."));
                        return Unit.INSTANCE;
                     } else {
                        int count = 0;

                        for(Player player : players) {
                           ProfileManager var8 = ShardManagerCommand.this.getProfileManager();
                           UUID var10001 = player.getUniqueId();
                           Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                           Profile profile = var8.getProfile(var10001);
                           if (profile != null) {
                              profile.setShards(profile.getShards() + amount);
                              ++count;
                           }
                        }

                        sender.sendMessage(CC.INSTANCE.translate("&eYou gave &5x" + amount + " shards &eto &a" + count + " &eplayers."));
                        return Unit.INSTANCE;
                     }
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

   @Subcommand({"set"})
   public final void onSet(@NotNull final CommandSender sender, @OnlinePlayers @NotNull final OfflinePlayer username, final int amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ShardManagerCommand var4 = ShardManagerCommand.this;
                     CommandSender var10001 = sender;
                     OfflinePlayer var10002 = username;
                     Function1 var10003 = <undefinedtype>::invokeSuspend$lambda$0;
                     Continuation var10004 = (Continuation)this;
                     this.label = 1;
                     var10000 = var4.editShards(var10001, var10002, var10003, var10004);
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

               boolean result = (Boolean)var10000;
               if (result) {
                  int var5 = amount;
                  sender.sendMessage(CC.INSTANCE.translate("&eYou set &5x" + var5 + " shards &eto &a" + username.getName()));
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }

            private static final int invokeSuspend$lambda$0(int $amount, int <unused var>) {
               return $amount;
            }
         }, 3, (Object)null);
      }
   }

   @Subcommand({"remove"})
   public final void onRemove(@NotNull final CommandSender sender, @OnlinePlayers @NotNull final OfflinePlayer username, final int amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ShardManagerCommand var4 = ShardManagerCommand.this;
                     CommandSender var10001 = sender;
                     OfflinePlayer var10002 = username;
                     Function1 var10003 = <undefinedtype>::invokeSuspend$lambda$0;
                     Continuation var10004 = (Continuation)this;
                     this.label = 1;
                     var10000 = var4.editShards(var10001, var10002, var10003, var10004);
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

               boolean result = (Boolean)var10000;
               if (result) {
                  int var5 = amount;
                  sender.sendMessage(CC.INSTANCE.translate("&eYou removed &5x" + var5 + " shards &eto &a" + username.getName()));
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }

            private static final int invokeSuspend$lambda$0(int $amount, int current) {
               return current - $amount;
            }
         }, 3, (Object)null);
      }
   }

   @Subcommand({"booster"})
   public final void onBoost(@NotNull CommandSender sender, @OnlinePlayers @NotNull String username, int amount, @Optional @NotNull String time) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      Intrinsics.checkNotNullParameter(time, "time");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         OfflinePlayer target = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(username);
         if (target == null) {
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer '" + username + "' not found."));
         } else {
            BoosterManager boosterManager = this.getPlugin().getManagerHandler().getBoosterManager();
            UUID var10000 = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
            UUID uuid = var10000;
            long durationMs = this.parseDurationMs(time);
            if (durationMs <= 0L) {
               sender.sendMessage(CC.INSTANCE.translate("&cInvalid time format. Use formats like 30m, 2h, 1d."));
            } else {
               int multiplier = RangesKt.coerceAtLeast(amount, 1);
               boosterManager.createBooster(uuid, multiplier, durationMs);
               String var12 = target.getName();
               if (var12 == null) {
                  var12 = username;
               }

               String targetName = var12;
               sender.sendMessage(CC.INSTANCE.translate("&7Granted a &5Shard Booster &bx" + multiplier + "&7 to &b" + targetName + " &7for &b" + time + "&7."));
            }
         }
      }
   }

   // $FF: synthetic method
   public static void onBoost$default(ShardManagerCommand var0, CommandSender var1, String var2, int var3, String var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = "72h";
      }

      var0.onBoost(var1, var2, var3, var4);
   }

   private final long parseDurationMs(String input) {
      String var10000 = StringsKt.trim((CharSequence)input).toString().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      String trimmed = var10000;
      String numberPart = StringsKt.dropLast(trimmed, 1);
      Character unitChar = StringsKt.lastOrNull((CharSequence)trimmed);
      Long var11 = StringsKt.toLongOrNull(numberPart);
      if (var11 == null) {
         return -1L;
      } else {
         long value = var11;
         byte var8 = 109;
         long var12;
         if (unitChar != null) {
            if (unitChar == var8) {
               var12 = Duration.getInWholeMilliseconds-impl(DurationKt.toDuration(value, DurationUnit.MINUTES));
               return var12;
            }
         }

         var8 = 104;
         if (unitChar != null) {
            if (unitChar == var8) {
               var12 = Duration.getInWholeMilliseconds-impl(DurationKt.toDuration(value, DurationUnit.HOURS));
               return var12;
            }
         }

         var8 = 100;
         if (unitChar != null) {
            if (unitChar == var8) {
               var12 = Duration.getInWholeMilliseconds-impl(DurationKt.toDuration(value, DurationUnit.DAYS));
               return var12;
            }
         }

         var12 = -1L;
         return var12;
      }
   }

   private final Object editShards(CommandSender sender, OfflinePlayer player, Function1<? super Integer, Integer> operation, Continuation<? super Boolean> $completion) {
      label43: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ShardManagerCommand.this.editShards((CommandSender)null, (OfflinePlayer)null, (Function1)null, (Continuation)this);
            }
         };
      }

      Object var10;
      Profile var16;
      label35: {
         Object $result = $continuation.result;
         var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProfileManager var15 = this.getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               var16 = var15.getProfile(var10001);
               if (var16 != null) {
                  break label35;
               }

               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               $continuation.L$0 = sender;
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(player);
               $continuation.L$2 = operation;
               $continuation.label = 1;
               var10000 = this.handleOfflineProfile(var10001, $continuation);
               if (var10000 == var10) {
                  return var10;
               }
               break;
            case 1:
               operation = (Function1)$continuation.L$2;
               player = (OfflinePlayer)$continuation.L$1;
               sender = (CommandSender)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            case 2:
               Profile profile = (Profile)$continuation.L$3;
               operation = (Function1)$continuation.L$2;
               player = (OfflinePlayer)$continuation.L$1;
               sender = (CommandSender)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               return Boxing.boxBoolean(true);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var16 = (Profile)var10000;
         if (var16 == null) {
            ShardManagerCommand $this$editShards_u24lambda_u240 = this;
            int var7 = 0;
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found!"));
            return Boxing.boxBoolean(false);
         }
      }

      Profile profile = var16;
      profile.setShards(((Number)operation.invoke(Boxing.boxInt(profile.getShards()))).intValue());
      ProfileManager var17 = this.getProfileManager();
      $continuation.L$0 = SpillingKt.nullOutSpilledVariable(sender);
      $continuation.L$1 = SpillingKt.nullOutSpilledVariable(player);
      $continuation.L$2 = SpillingKt.nullOutSpilledVariable(operation);
      $continuation.L$3 = SpillingKt.nullOutSpilledVariable(profile);
      $continuation.label = 2;
      if (var17.save(profile, $continuation) == var10) {
         return var10;
      } else {
         return Boxing.boxBoolean(true);
      }
   }

   private final Object handleOfflineProfile(UUID uuid, Continuation<? super Profile> $completion) {
      return this.getProfileManager().loadOfflineProfile(uuid, $completion);
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final ProfileManager profileManager_delegate$lambda$0(ShardManagerCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getProfileManager();
   }

   // $FF: synthetic method
   public static final Object access$handleOfflineProfile(ShardManagerCommand $this, UUID uuid, Continuation $completion) {
      return $this.handleOfflineProfile(uuid, $completion);
   }
}
