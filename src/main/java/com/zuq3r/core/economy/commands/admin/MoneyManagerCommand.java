package com.zuq3r.core.economy.commands.admin;

import java.util.Collection;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.EconomyManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Command({"moneymanager", "balmanager"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\"\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\"\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J \u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010!R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""},
   d2 = {"Lcom/zuq3r/core/economy/commands/admin/MoneyManagerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "economyManager", "Lcom/zuq3r/core/economy/managers/EconomyManager;", "getEconomyManager", "()Lcom/zuq3r/core/economy/managers/EconomyManager;", "economyManager$delegate", "profileManager", "Lcom/zuq3r/core/economy/managers/ProfileManager;", "getProfileManager", "()Lcom/zuq3r/core/economy/managers/ProfileManager;", "profileManager$delegate", "onAdd", "", "sender", "Lorg/bukkit/command/CommandSender;", "playerName", "", "amount", "", "onGiveAll", "onRemove", "onSet", "getPlayerSafely", "Lorg/bukkit/OfflinePlayer;", "(Lorg/bukkit/command/CommandSender;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
public final class MoneyManagerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(MoneyManagerCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy economyManager$delegate = LazyKt.lazy(MoneyManagerCommand::economyManager_delegate$lambda$0);
   @NotNull
   private final Lazy profileManager$delegate = LazyKt.lazy(MoneyManagerCommand::profileManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final EconomyManager getEconomyManager() {
      Lazy var1 = this.economyManager$delegate;
      return (EconomyManager)var1.getValue();
   }

   private final ProfileManager getProfileManager() {
      Lazy var1 = this.profileManager$delegate;
      return (ProfileManager)var1.getValue();
   }

   @Subcommand({"add"})
   public final void onAdd(@NotNull final CommandSender sender, @OnlinePlayers @NotNull final String playerName, final double amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            Object L$0;
            int label;

            public final Object invokeSuspend(Object $result) {
               OfflinePlayer player;
               Object var10000;
               label33: {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        MoneyManagerCommand var6 = MoneyManagerCommand.this;
                        CommandSender var10001 = sender;
                        String var10002 = playerName;
                        Continuation var10003 = (Continuation)this;
                        this.label = 1;
                        var10000 = var6.getPlayerSafely(var10001, var10002, var10003);
                        if (var10000 == var4) {
                           return var4;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     case 2:
                        player = (OfflinePlayer)this.L$0;
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break label33;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  OfflinePlayer var7 = (OfflinePlayer)var10000;
                  if (var7 == null) {
                     return Unit.INSTANCE;
                  }

                  player = var7;
                  EconomyManager var8 = MoneyManagerCommand.this.getEconomyManager();
                  double var9 = amount;
                  Continuation var10 = (Continuation)this;
                  this.L$0 = player;
                  this.label = 2;
                  var10000 = var8.addMoney(player, var9, var10);
                  if (var10000 == var4) {
                     return var4;
                  }
               }

               boolean success = (Boolean)var10000;
               sender.sendMessage(CC.INSTANCE.translate(success ? "&eYou added &a" + PlayerUtils.INSTANCE.getNicestInteger(amount) + " money &eto &a" + player.getName() : "&cFailed to add money to " + player.getName()));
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
   }

   @Subcommand({"giveall"})
   public final void onGiveAll(@NotNull final CommandSender sender, final double amount) {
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
                           ProfileManager var8 = MoneyManagerCommand.this.getProfileManager();
                           UUID var10001 = player.getUniqueId();
                           Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                           Profile profile = var8.getProfile(var10001);
                           if (profile != null) {
                              profile.setMoney(profile.getMoney() + amount);
                              ++count;
                           }
                        }

                        CommandSender var9 = sender;
                        CC var10 = CC.INSTANCE;
                        String var10002 = PlayerUtils.INSTANCE.getNicestInteger(amount);
                        var9.sendMessage(var10.translate("&eYou gave &a$" + var10002 + " money &eto &a" + count + " &eplayers."));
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

   @Subcommand({"remove"})
   public final void onRemove(@NotNull final CommandSender sender, @OnlinePlayers @NotNull final String playerName, final double amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            Object L$0;
            int label;

            public final Object invokeSuspend(Object $result) {
               OfflinePlayer player;
               Object var10000;
               label33: {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        MoneyManagerCommand var6 = MoneyManagerCommand.this;
                        CommandSender var10001 = sender;
                        String var10002 = playerName;
                        Continuation var10003 = (Continuation)this;
                        this.label = 1;
                        var10000 = var6.getPlayerSafely(var10001, var10002, var10003);
                        if (var10000 == var4) {
                           return var4;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     case 2:
                        player = (OfflinePlayer)this.L$0;
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break label33;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  OfflinePlayer var7 = (OfflinePlayer)var10000;
                  if (var7 == null) {
                     return Unit.INSTANCE;
                  }

                  player = var7;
                  EconomyManager var8 = MoneyManagerCommand.this.getEconomyManager();
                  double var9 = amount;
                  Continuation var10 = (Continuation)this;
                  this.L$0 = player;
                  this.label = 2;
                  var10000 = var8.removeMoney(player, var9, var10);
                  if (var10000 == var4) {
                     return var4;
                  }
               }

               boolean success = (Boolean)var10000;
               sender.sendMessage(CC.INSTANCE.translate(success ? "&eYou removed &a$" + PlayerUtils.INSTANCE.getNicestInteger(amount) + " money &efrom &a" + player.getName() : "&cFailed to remove money from " + player.getName() + " (insufficient funds?)"));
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
   }

   @Subcommand({"set"})
   public final void onSet(@NotNull final CommandSender sender, @OnlinePlayers @NotNull final String playerName, final double amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            Object L$0;
            int label;

            public final Object invokeSuspend(Object $result) {
               OfflinePlayer player;
               Object var10000;
               label33: {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        MoneyManagerCommand var6 = MoneyManagerCommand.this;
                        CommandSender var10001 = sender;
                        String var10002 = playerName;
                        Continuation var10003 = (Continuation)this;
                        this.label = 1;
                        var10000 = var6.getPlayerSafely(var10001, var10002, var10003);
                        if (var10000 == var4) {
                           return var4;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     case 2:
                        player = (OfflinePlayer)this.L$0;
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break label33;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  OfflinePlayer var7 = (OfflinePlayer)var10000;
                  if (var7 == null) {
                     return Unit.INSTANCE;
                  }

                  player = var7;
                  EconomyManager var8 = MoneyManagerCommand.this.getEconomyManager();
                  double var9 = amount;
                  Continuation var10 = (Continuation)this;
                  this.L$0 = player;
                  this.label = 2;
                  var10000 = var8.setMoney(player, var9, var10);
                  if (var10000 == var4) {
                     return var4;
                  }
               }

               boolean success = (Boolean)var10000;
               sender.sendMessage(CC.INSTANCE.translate(success ? "&eYou set &a$" + PlayerUtils.INSTANCE.getNicestInteger(amount) + " money &efor &a" + player.getName() : "&cFailed to set money for " + player.getName()));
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
   }

   private final Object getPlayerSafely(final CommandSender sender, final String playerName, Continuation<? super OfflinePlayer> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super OfflinePlayer>, Object>((Continuation)null) {
         Object L$0;
         Object L$1;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Player onlinePlayer = Bukkit.getPlayerExact(playerName);
                  if (onlinePlayer != null) {
                     return onlinePlayer;
                  }

                  OfflinePlayer cachedPlayer = Bukkit.getOfflinePlayerIfCached(playerName);
                  if (cachedPlayer != null && cachedPlayer.hasPlayedBefore()) {
                     return cachedPlayer;
                  }

                  ProfileManager var9 = MoneyManagerCommand.this.getProfileManager();
                  String var10001 = playerName;
                  Continuation var10002 = (Continuation)this;
                  this.L$0 = SpillingKt.nullOutSpilledVariable(onlinePlayer);
                  this.L$1 = SpillingKt.nullOutSpilledVariable(cachedPlayer);
                  this.label = 1;
                  var10000 = var9.playerExistsInDatabase(var10001, var10002);
                  if (var10000 == var6) {
                     return var6;
                  }
                  break;
               case 1:
                  OfflinePlayer cachedPlayer = (OfflinePlayer)this.L$1;
                  Player onlinePlayer = (Player)this.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            UUID uuid = (UUID)var10000;
            if (uuid != null) {
               OfflinePlayer var10 = Bukkit.getOfflinePlayer(uuid);
               Intrinsics.checkNotNullExpressionValue(var10, "getOfflinePlayer(...)");
               OfflinePlayer offlinePlayer = var10;
               return offlinePlayer;
            } else {
               sender.sendMessage(CC.INSTANCE.translate("&cPlayer '" + playerName + "' not found."));
               return null;
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super OfflinePlayer> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final EconomyManager economyManager_delegate$lambda$0(MoneyManagerCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getEconomyManager();
   }

   private static final ProfileManager profileManager_delegate$lambda$0(MoneyManagerCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getProfileManager();
   }
}
