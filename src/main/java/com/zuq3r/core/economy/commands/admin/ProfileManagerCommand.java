package com.zuq3r.core.economy.commands.admin;

import com.cjcrafter.foliascheduler.TaskImplementation;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.commands.suggestions.annotations.ProfileStats;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileHomes;
import com.zuq3r.core.economy.data.profile.ProfileSettings;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.profile.view.ProfileViewMenu;
import com.zuq3r.core.economy.ui.sell.SellHistoryMenu;
import com.zuq3r.core.economy.utils.CC;

@Command({"profilemanager"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0014\u001a\u00020\u000f2\b\b\u0001\u0010\u0015\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ2\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0087@¢\u0006\u0002\u0010 J2\u0010!\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0087@¢\u0006\u0002\u0010 J2\u0010\"\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0087@¢\u0006\u0002\u0010 J6\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u000fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006)"},
   d2 = {"Lcom/zuq3r/core/economy/commands/admin/ProfileManagerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onView", "", "sender", "Lorg/bukkit/entity/Player;", "player", "", "(Lorg/bukkit/entity/Player;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSellHistory", "onDelete", "onTransferData", "sourceName", "targetName", "(Lorg/bukkit/entity/Player;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOfflineProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStatsAdd", "stat", "value", "", "(Lorg/bukkit/entity/Player;Ljava/lang/String;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStatsRemove", "onStatsSet", "handleStatsUpdate", "playerName", "type", "(Lorg/bukkit/entity/Player;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStatValue", "profile", "Economy"}
)
public final class ProfileManagerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ProfileManagerCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Subcommand({"view"})
   @Nullable
   public final Object onView(@NotNull Player sender, @OnlinePlayers @NotNull String player, @NotNull Continuation<? super Unit> $completion) {
      label39: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ProfileManagerCommand.this.onView((Player)null, (String)null, (Continuation)this);
            }
         };
      }

      Profile var16;
      label33: {
         Object $result = $continuation.result;
         Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
                  return Unit.INSTANCE;
               }

               OfflinePlayer cachedPlayer = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(player);
               if (cachedPlayer == null) {
                  sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found in cache!"));
                  return Unit.INSTANCE;
               }

               ProfileManager var15 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = cachedPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               var16 = var15.getProfile(var10001);
               if (var16 != null) {
                  break label33;
               }

               var10001 = cachedPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               $continuation.L$0 = sender;
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(player);
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(cachedPlayer);
               $continuation.label = 1;
               var10000 = this.handleOfflineProfile(var10001, $continuation);
               if (var10000 == var12) {
                  return var12;
               }
               break;
            case 1:
               OfflinePlayer cachedPlayer = (OfflinePlayer)$continuation.L$2;
               player = (String)$continuation.L$1;
               sender = (Player)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var16 = (Profile)var10000;
         if (var16 == null) {
            ProfileManagerCommand $this$onView_u24lambda_u240 = this;
            int var9 = 0;
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found on database!"));
            return Unit.INSTANCE;
         }
      }

      Profile profile = var16;
      int var7 = 0;
      sender.sendMessage(CC.INSTANCE.translate("&eLoading " + profile.getUsername() + " profile..."));
      this.getPlugin().getFoliaScheduler().entity((Entity)sender).run(ProfileManagerCommand::onView$lambda$1$0);
      return Unit.INSTANCE;
   }

   @Subcommand({"sellhistory"})
   @Nullable
   public final Object onSellHistory(@NotNull Player sender, @OnlinePlayers @NotNull String player, @NotNull Continuation<? super Unit> $completion) {
      label39: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ProfileManagerCommand.this.onSellHistory((Player)null, (String)null, (Continuation)this);
            }
         };
      }

      Profile var16;
      label33: {
         Object $result = $continuation.result;
         Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
                  return Unit.INSTANCE;
               }

               OfflinePlayer cachedPlayer = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(player);
               if (cachedPlayer == null) {
                  sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found in cache!"));
                  return Unit.INSTANCE;
               }

               ProfileManager var15 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = cachedPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               var16 = var15.getProfile(var10001);
               if (var16 != null) {
                  break label33;
               }

               var10001 = cachedPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               $continuation.L$0 = sender;
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(player);
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(cachedPlayer);
               $continuation.label = 1;
               var10000 = this.handleOfflineProfile(var10001, $continuation);
               if (var10000 == var12) {
                  return var12;
               }
               break;
            case 1:
               OfflinePlayer cachedPlayer = (OfflinePlayer)$continuation.L$2;
               player = (String)$continuation.L$1;
               sender = (Player)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var16 = (Profile)var10000;
         if (var16 == null) {
            ProfileManagerCommand $this$onSellHistory_u24lambda_u240 = this;
            int var9 = 0;
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found on database!"));
            return Unit.INSTANCE;
         }
      }

      Profile profile = var16;
      int var7 = 0;
      sender.sendMessage(CC.INSTANCE.translate("&eLoading " + profile.getUsername() + " sell history..."));
      this.getPlugin().getFoliaScheduler().entity((Entity)sender).run(ProfileManagerCommand::onSellHistory$lambda$1$0);
      return Unit.INSTANCE;
   }

   @Subcommand({"delete"})
   @Nullable
   public final Object onDelete(@NotNull Player sender, @OnlinePlayers @NotNull String player, @NotNull Continuation<? super Unit> $completion) {
      label39: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ProfileManagerCommand.this.onDelete((Player)null, (String)null, (Continuation)this);
            }
         };
      }

      Profile var15;
      label33: {
         Object $result = $continuation.result;
         Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
                  return Unit.INSTANCE;
               }

               OfflinePlayer cachedPlayer = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(player);
               if (cachedPlayer == null) {
                  sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found in cache!"));
                  return Unit.INSTANCE;
               }

               ProfileManager var14 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = cachedPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               var15 = var14.getProfile(var10001);
               if (var15 != null) {
                  break label33;
               }

               var10001 = cachedPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               $continuation.L$0 = sender;
               $continuation.L$1 = player;
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(cachedPlayer);
               $continuation.label = 1;
               var10000 = this.handleOfflineProfile(var10001, $continuation);
               if (var10000 == var12) {
                  return var12;
               }
               break;
            case 1:
               OfflinePlayer cachedPlayer = (OfflinePlayer)$continuation.L$2;
               player = (String)$continuation.L$1;
               sender = (Player)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var15 = (Profile)var10000;
         if (var15 == null) {
            ProfileManagerCommand $this$onDelete_u24lambda_u240 = this;
            int var9 = 0;
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found on database!"));
            return Unit.INSTANCE;
         }
      }

      Profile profile = var15;
      int var7 = 0;
      this.getPlugin().getManagerHandler().getProfileManager().deleteProfile(profile.getUuid());
      sender.sendMessage(CC.INSTANCE.translate("&cDeleted profile! &7(" + player + ")"));
      return Unit.INSTANCE;
   }

   @Subcommand({"transfer-data"})
   @Nullable
   public final Object onTransferData(@NotNull Player sender, @OnlinePlayers @NotNull String sourceName, @OnlinePlayers @NotNull String targetName, @NotNull Continuation<? super Unit> $completion) {
      label89: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label89;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ProfileManagerCommand.this.onTransferData((Player)null, (String)null, (String)null, (Continuation)this);
            }
         };
      }

      label82: {
         Object var16;
         UUID sourceUUID;
         UUID targetUUID;
         Profile sourceProfile;
         Profile var36;
         label100: {
            label92: {
               label101: {
                  label93: {
                     label94: {
                        Object $result = $continuation.result;
                        var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var30;
                        switch ($continuation.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
                                 return Unit.INSTANCE;
                              }

                              ProfileManager var31 = this.getPlugin().getManagerHandler().getProfileManager();
                              $continuation.L$0 = sender;
                              $continuation.L$1 = sourceName;
                              $continuation.L$2 = targetName;
                              $continuation.label = 1;
                              var30 = var31.playerExistsInDatabase(sourceName, $continuation);
                              if (var30 == var16) {
                                 return var16;
                              }
                              break;
                           case 1:
                              targetName = (String)$continuation.L$2;
                              sourceName = (String)$continuation.L$1;
                              sender = (Player)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              var30 = $result;
                              break;
                           case 2:
                              sourceUUID = (UUID)$continuation.L$3;
                              targetName = (String)$continuation.L$2;
                              sourceName = (String)$continuation.L$1;
                              sender = (Player)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              var29 = $result;
                              break label94;
                           case 3:
                              targetUUID = (UUID)$continuation.L$4;
                              sourceUUID = (UUID)$continuation.L$3;
                              targetName = (String)$continuation.L$2;
                              sourceName = (String)$continuation.L$1;
                              sender = (Player)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              var28 = $result;
                              break label93;
                           case 4:
                              sourceProfile = (Profile)$continuation.L$5;
                              targetUUID = (UUID)$continuation.L$4;
                              sourceUUID = (UUID)$continuation.L$3;
                              targetName = (String)$continuation.L$2;
                              sourceName = (String)$continuation.L$1;
                              sender = (Player)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              var10000 = $result;
                              break label92;
                           case 5:
                              Profile targetProfile = (Profile)$continuation.L$6;
                              sourceProfile = (Profile)$continuation.L$5;
                              targetUUID = (UUID)$continuation.L$4;
                              sourceUUID = (UUID)$continuation.L$3;
                              targetName = (String)$continuation.L$2;
                              sourceName = (String)$continuation.L$1;
                              sender = (Player)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              break label82;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        UUID var32 = (UUID)var30;
                        if (var32 == null) {
                           ProfileManagerCommand $this$onTransferData_u24lambda_u240 = this;
                           int var24 = 0;
                           sender.sendMessage(CC.INSTANCE.translate("&cSource player " + sourceName + " not found in database!"));
                           return Unit.INSTANCE;
                        }

                        sourceUUID = var32;
                        ProfileManager var33 = this.getPlugin().getManagerHandler().getProfileManager();
                        $continuation.L$0 = sender;
                        $continuation.L$1 = sourceName;
                        $continuation.L$2 = targetName;
                        $continuation.L$3 = sourceUUID;
                        $continuation.label = 2;
                        var29 = var33.playerExistsInDatabase(targetName, $continuation);
                        if (var29 == var16) {
                           return var16;
                        }
                     }

                     UUID var34 = (UUID)var29;
                     if (var34 == null) {
                        ProfileManagerCommand $this$onTransferData_u24lambda_u241 = this;
                        int var10 = 0;
                        sender.sendMessage(CC.INSTANCE.translate("&cTarget player " + targetName + " not found in database!"));
                        return Unit.INSTANCE;
                     }

                     targetUUID = var34;
                     var36 = this.getPlugin().getManagerHandler().getProfileManager().getProfile(sourceUUID);
                     if (var36 != null) {
                        break label101;
                     }

                     $continuation.L$0 = sender;
                     $continuation.L$1 = sourceName;
                     $continuation.L$2 = targetName;
                     $continuation.L$3 = SpillingKt.nullOutSpilledVariable(sourceUUID);
                     $continuation.L$4 = targetUUID;
                     $continuation.label = 3;
                     var28 = this.handleOfflineProfile(sourceUUID, $continuation);
                     if (var28 == var16) {
                        return var16;
                     }
                  }

                  var36 = (Profile)var28;
                  if (var36 == null) {
                     ProfileManagerCommand $this$onTransferData_u24lambda_u242 = this;
                     int var12 = 0;
                     sender.sendMessage(CC.INSTANCE.translate("&cSource profile not found!"));
                     return Unit.INSTANCE;
                  }
               }

               sourceProfile = var36;
               var36 = this.getPlugin().getManagerHandler().getProfileManager().getProfile(targetUUID);
               if (var36 != null) {
                  break label100;
               }

               $continuation.L$0 = sender;
               $continuation.L$1 = sourceName;
               $continuation.L$2 = targetName;
               $continuation.L$3 = SpillingKt.nullOutSpilledVariable(sourceUUID);
               $continuation.L$4 = SpillingKt.nullOutSpilledVariable(targetUUID);
               $continuation.L$5 = sourceProfile;
               $continuation.label = 4;
               var10000 = this.handleOfflineProfile(targetUUID, $continuation);
               if (var10000 == var16) {
                  return var16;
               }
            }

            var36 = (Profile)var10000;
            if (var36 == null) {
               ProfileManagerCommand $this$onTransferData_u24lambda_u243 = this;
               int var13 = 0;
               sender.sendMessage(CC.INSTANCE.translate("&cTarget profile not found!"));
               return Unit.INSTANCE;
            }
         }

         final Profile targetProfile = var36;
         targetProfile.setShards(sourceProfile.getShards());
         targetProfile.setMoney(sourceProfile.getMoney());
         targetProfile.setPlaytime(sourceProfile.getPlaytime());
         targetProfile.setKills(sourceProfile.getKills());
         targetProfile.setDeaths(sourceProfile.getDeaths());
         targetProfile.setKillStreak(sourceProfile.getKillStreak());
         targetProfile.setHighestKillStreak(sourceProfile.getHighestKillStreak());
         targetProfile.setBlocksPlaced(sourceProfile.getBlocksPlaced());
         targetProfile.setBlocksBroken(sourceProfile.getBlocksBroken());
         targetProfile.setMobsKilled(sourceProfile.getMobsKilled());
         targetProfile.setMoneySpent(sourceProfile.getMoneySpent());
         targetProfile.setMoneyMade(sourceProfile.getMoneyMade());
         ProfileSettings $this$onTransferData_u24lambda_u244 = targetProfile.getSettings();
         int var25 = 0;
         $this$onTransferData_u24lambda_u244.setShowScoreboard(sourceProfile.getSettings().getShowScoreboard());
         $this$onTransferData_u24lambda_u244.setClearEntitiesMessages(sourceProfile.getSettings().getClearEntitiesMessages());
         $this$onTransferData_u24lambda_u244.setLunarTeammates(sourceProfile.getSettings().getLunarTeammates());
         $this$onTransferData_u24lambda_u244.setChainmailOnRespawn(sourceProfile.getSettings().getChainmailOnRespawn());
         $this$onTransferData_u24lambda_u244.setHotbarMessages(sourceProfile.getSettings().getHotbarMessages());
         $this$onTransferData_u24lambda_u244.setTeamInvites(sourceProfile.getSettings().getTeamInvites());
         $this$onTransferData_u24lambda_u244.setTpaRequests(sourceProfile.getSettings().getTpaRequests());
         $this$onTransferData_u24lambda_u244.setTpaConfirmMenus(sourceProfile.getSettings().getTpaConfirmMenus());
         $this$onTransferData_u24lambda_u244.setTpaHereRequests(sourceProfile.getSettings().getTpaHereRequests());
         $this$onTransferData_u24lambda_u244.setPayAlerts(sourceProfile.getSettings().getPayAlerts());
         $this$onTransferData_u24lambda_u244.setBountyAlerts(sourceProfile.getSettings().getBountyAlerts());
         $this$onTransferData_u24lambda_u244.setPayments(sourceProfile.getSettings().getPayments());
         $this$onTransferData_u24lambda_u244.setDisableMobSpawn(sourceProfile.getSettings().getDisableMobSpawn());
         $this$onTransferData_u24lambda_u244.setDisablePhantomSpawn(sourceProfile.getSettings().getDisablePhantomSpawn());
         $this$onTransferData_u24lambda_u244.setPayConfirmMenus(sourceProfile.getSettings().getPayConfirmMenus());
         $this$onTransferData_u24lambda_u244.setTpAuto(sourceProfile.getSettings().getTpAuto());
         $this$onTransferData_u24lambda_u244.setTotemParticles(sourceProfile.getSettings().getTotemParticles());
         $this$onTransferData_u24lambda_u244.setFastCrystals(sourceProfile.getSettings().getFastCrystals());
         $this$onTransferData_u24lambda_u244.setWorthDisplay(sourceProfile.getSettings().getWorthDisplay());
         $this$onTransferData_u24lambda_u244.setNightVision(sourceProfile.getSettings().getNightVision());
         ProfileHomes $this$onTransferData_u24lambda_u241 = targetProfile.getHomes();
         var25 = 0;
         $this$onTransferData_u24lambda_u241.setHome1(sourceProfile.getHomes().getHome1());
         $this$onTransferData_u24lambda_u241.setHome2(sourceProfile.getHomes().getHome2());
         $this$onTransferData_u24lambda_u241.setHome3(sourceProfile.getHomes().getHome3());
         $this$onTransferData_u24lambda_u241.setHome4(sourceProfile.getHomes().getHome4());
         $this$onTransferData_u24lambda_u241.setHome5(sourceProfile.getHomes().getHome5());
         $this$onTransferData_u24lambda_u241.setHome6(sourceProfile.getHomes().getHome6());
         $this$onTransferData_u24lambda_u241.setHome7(sourceProfile.getHomes().getHome7());
         $this$onTransferData_u24lambda_u241.setHome8(sourceProfile.getHomes().getHome8());
         $this$onTransferData_u24lambda_u241.setHome9(sourceProfile.getHomes().getHome9());
         $this$onTransferData_u24lambda_u241.setHome10(sourceProfile.getHomes().getHome10());
         targetProfile.getSellHistory().getSoldItems().clear();
         targetProfile.getSellHistory().getSoldItems().putAll(sourceProfile.getSellHistory().getSoldItems());
         targetProfile.getStats().clear();
         targetProfile.getStats().putAll(sourceProfile.getStats());
         CoroutineContext var37 = (CoroutineContext)Dispatchers.getIO();
         Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var10000 = ProfileManagerCommand.this.getPlugin().getManagerHandler().getProfileManager();
                     Profile var10001 = targetProfile;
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
         };
         $continuation.L$0 = sender;
         $continuation.L$1 = sourceName;
         $continuation.L$2 = targetName;
         $continuation.L$3 = SpillingKt.nullOutSpilledVariable(sourceUUID);
         $continuation.L$4 = SpillingKt.nullOutSpilledVariable(targetUUID);
         $continuation.L$5 = SpillingKt.nullOutSpilledVariable(sourceProfile);
         $continuation.L$6 = SpillingKt.nullOutSpilledVariable(targetProfile);
         $continuation.label = 5;
         if (BuildersKt.withContext(var37, var10001, $continuation) == var16) {
            return var16;
         }
      }

      sender.sendMessage(CC.INSTANCE.translate("&7Successfully transferred data from &#6BF18D" + sourceName + " &7to &#6BF18D" + targetName + "&7."));
      return Unit.INSTANCE;
   }

   private final Object handleOfflineProfile(final UUID uuid, Continuation<? super Profile> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Profile>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ProfileManager var3 = ProfileManagerCommand.this.getPlugin().getManagerHandler().getProfileManager();
                  UUID var10001 = uuid;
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

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Profile> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Subcommand({"stats add"})
   @Nullable
   public final Object onStatsAdd(@NotNull Player sender, @OnlinePlayers @NotNull String player, @ProfileStats @NotNull String stat, double value, @NotNull Continuation<? super Unit> $completion) {
      if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
         return Unit.INSTANCE;
      } else {
         Object var10000 = this.handleStatsUpdate(sender, player, stat, value, "add", $completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      }
   }

   @Subcommand({"stats remove"})
   @Nullable
   public final Object onStatsRemove(@NotNull Player sender, @OnlinePlayers @NotNull String player, @ProfileStats @NotNull String stat, double value, @NotNull Continuation<? super Unit> $completion) {
      if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
         return Unit.INSTANCE;
      } else {
         Object var10000 = this.handleStatsUpdate(sender, player, stat, value, "remove", $completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      }
   }

   @Subcommand({"stats set"})
   @Nullable
   public final Object onStatsSet(@NotNull Player sender, @OnlinePlayers @NotNull String player, @ProfileStats @NotNull String stat, double value, @NotNull Continuation<? super Unit> $completion) {
      if (!CuyRuntimeGuard.INSTANCE.checkCuy(sender)) {
         return Unit.INSTANCE;
      } else {
         Object var10000 = this.handleStatsUpdate(sender, player, stat, value, "set", $completion);
         return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
      }
   }

   private final Object handleStatsUpdate(Player sender, String playerName, String stat, double value, String type, Continuation<? super Unit> $completion) {
      label307: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label307;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            double D$0;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ProfileManagerCommand.this.handleStatsUpdate((Player)null, (String)null, (String)null, (double)0.0F, (String)null, (Continuation)this);
            }
         };
      }

      final Profile profile;
      label310: {
         Object var17;
         OfflinePlayer cachedPlayer;
         Profile var30;
         label298: {
            Object $result = $continuation.result;
            var17 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  cachedPlayer = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(playerName);
                  if (cachedPlayer == null) {
                     sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found in cache!"));
                     return Unit.INSTANCE;
                  }

                  ProfileManager var29 = this.getPlugin().getManagerHandler().getProfileManager();
                  UUID var10001 = cachedPlayer.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  var30 = var29.getProfile(var10001);
                  if (var30 != null) {
                     break label298;
                  }

                  var10001 = cachedPlayer.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  $continuation.L$0 = sender;
                  $continuation.L$1 = playerName;
                  $continuation.L$2 = stat;
                  $continuation.L$3 = type;
                  $continuation.L$4 = SpillingKt.nullOutSpilledVariable(cachedPlayer);
                  $continuation.D$0 = value;
                  $continuation.label = 1;
                  var10000 = this.handleOfflineProfile(var10001, $continuation);
                  if (var10000 == var17) {
                     return var17;
                  }
                  break;
               case 1:
                  value = $continuation.D$0;
                  cachedPlayer = (OfflinePlayer)$continuation.L$4;
                  type = (String)$continuation.L$3;
                  stat = (String)$continuation.L$2;
                  playerName = (String)$continuation.L$1;
                  sender = (Player)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               case 2:
                  value = $continuation.D$0;
                  profile = (Profile)$continuation.L$5;
                  cachedPlayer = (OfflinePlayer)$continuation.L$4;
                  type = (String)$continuation.L$3;
                  stat = (String)$continuation.L$2;
                  playerName = (String)$continuation.L$1;
                  sender = (Player)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break label310;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var30 = (Profile)var10000;
            if (var30 == null) {
               ProfileManagerCommand $this$handleStatsUpdate_u24lambda_u240 = this;
               int var14 = 0;
               sender.sendMessage(CC.INSTANCE.translate("&cPlayer profile not found on database!"));
               return Unit.INSTANCE;
            }
         }

         profile = var30;
         String var31 = stat.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var31, "toLowerCase(...)");
         String var10 = var31;
         label282:
         switch (var10.hashCode()) {
            case -1860042832:
               if (!var10.equals("mobskilled")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setMobsKilled(profile.getMobsKilled() - intValue);
                     break label282;
                  case "add":
                     profile.setMobsKilled(profile.getMobsKilled() + intValue);
                     break label282;
                  case "set":
                     profile.setMobsKilled(intValue);
                  default:
                     break label282;
               }
            case -1712798251:
               if (!var10.equals("moneymade")) {
                  return Unit.INSTANCE;
               }

               switch (type) {
                  case "remove":
                     profile.setMoneyMade(profile.getMoneyMade() - value);
                     break label282;
                  case "add":
                     profile.setMoneyMade(profile.getMoneyMade() + value);
                     break label282;
                  case "set":
                     profile.setMoneyMade(value);
                  default:
                     break label282;
               }
            case -1551148882:
               if (!var10.equals("moneyspent")) {
                  return Unit.INSTANCE;
               }

               switch (type) {
                  case "remove":
                     profile.setMoneySpent(profile.getMoneySpent() - value);
                     break label282;
                  case "add":
                     profile.setMoneySpent(profile.getMoneySpent() + value);
                     break label282;
                  case "set":
                     profile.setMoneySpent(value);
                  default:
                     break label282;
               }
            case -1335772033:
               if (!var10.equals("deaths")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setDeaths(profile.getDeaths() - intValue);
                     break label282;
                  case "add":
                     profile.setDeaths(profile.getDeaths() + intValue);
                     break label282;
                  case "set":
                     profile.setDeaths(intValue);
                  default:
                     break label282;
               }
            case -903566251:
               if (!var10.equals("shards")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setShards(profile.getShards() - intValue);
                     break label282;
                  case "add":
                     profile.setShards(profile.getShards() + intValue);
                     break label282;
                  case "set":
                     profile.setShards(intValue);
                  default:
                     break label282;
               }
            case -642184100:
               if (!var10.equals("killstreak")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setKillStreak(profile.getKillStreak() - intValue);
                     break label282;
                  case "add":
                     profile.setKillStreak(profile.getKillStreak() + intValue);
                     break label282;
                  case "set":
                     profile.setKillStreak(intValue);
                  default:
                     break label282;
               }
            case -519337765:
               if (!var10.equals("blocksbroken")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setBlocksBroken(profile.getBlocksBroken() - intValue);
                     break label282;
                  case "add":
                     profile.setBlocksBroken(profile.getBlocksBroken() + intValue);
                     break label282;
                  case "set":
                     profile.setBlocksBroken(intValue);
                  default:
                     break label282;
               }
            case -124495549:
               if (!var10.equals("blocksplaced")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setBlocksPlaced(profile.getBlocksPlaced() - intValue);
                     break label282;
                  case "add":
                     profile.setBlocksPlaced(profile.getBlocksPlaced() + intValue);
                     break label282;
                  case "set":
                     profile.setBlocksPlaced(intValue);
                  default:
                     break label282;
               }
            case 102052053:
               if (!var10.equals("kills")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setKills(profile.getKills() - intValue);
                     break label282;
                  case "add":
                     profile.setKills(profile.getKills() + intValue);
                     break label282;
                  case "set":
                     profile.setKills(intValue);
                  default:
                     break label282;
               }
            case 104079552:
               if (!var10.equals("money")) {
                  return Unit.INSTANCE;
               }

               switch (type) {
                  case "remove":
                     profile.setMoney(profile.getMoney() - value);
                     break label282;
                  case "add":
                     profile.setMoney(profile.getMoney() + value);
                     break label282;
                  case "set":
                     profile.setMoney(value);
                  default:
                     break label282;
               }
            case 319864832:
               if (!var10.equals("highestkillstreak")) {
                  return Unit.INSTANCE;
               }

               int intValue = (int)value;
               switch (type) {
                  case "remove":
                     profile.setHighestKillStreak(profile.getHighestKillStreak() - intValue);
                     break label282;
                  case "add":
                     profile.setHighestKillStreak(profile.getHighestKillStreak() + intValue);
                     break label282;
                  case "set":
                     profile.setHighestKillStreak(intValue);
                  default:
                     break label282;
               }
            case 1879712769:
               if (var10.equals("playtime")) {
                  int intValue = (int)value;
                  switch (type) {
                     case "remove":
                        profile.setPlaytime(profile.getPlaytime() - intValue);
                        break label282;
                     case "add":
                        profile.setPlaytime(profile.getPlaytime() + intValue);
                        break label282;
                     case "set":
                        profile.setPlaytime(intValue);
                     default:
                        break label282;
                  }
               }

               return Unit.INSTANCE;
            default:
               return Unit.INSTANCE;
         }

         CoroutineContext var32 = (CoroutineContext)Dispatchers.getIO();
         Function2 var34 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var10000 = ProfileManagerCommand.this.getPlugin().getManagerHandler().getProfileManager();
                     Profile var10001 = profile;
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
         };
         $continuation.L$0 = sender;
         $continuation.L$1 = playerName;
         $continuation.L$2 = stat;
         $continuation.L$3 = SpillingKt.nullOutSpilledVariable(type);
         $continuation.L$4 = SpillingKt.nullOutSpilledVariable(cachedPlayer);
         $continuation.L$5 = profile;
         $continuation.D$0 = value;
         $continuation.label = 2;
         if (BuildersKt.withContext(var32, var34, $continuation) == var17) {
            return var17;
         }
      }

      sender.sendMessage(CC.INSTANCE.translate("&7Successfully updated &#6BF18D" + stat + " &7for &#6BF18D" + playerName + "&7. &e[New value: " + this.getStatValue(profile, stat) + "]"));
      return Unit.INSTANCE;
   }

   private final String getStatValue(Profile profile, String stat) {
      String var10000 = stat.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      switch (var3) {
         case "mobskilled":
            var10000 = String.valueOf(profile.getMobsKilled());
            return var10000;
         case "moneymade":
            var10000 = String.valueOf(profile.getMoneyMade());
            return var10000;
         case "moneyspent":
            var10000 = String.valueOf(profile.getMoneySpent());
            return var10000;
         case "deaths":
            var10000 = String.valueOf(profile.getDeaths());
            return var10000;
         case "shards":
            var10000 = String.valueOf(profile.getShards());
            return var10000;
         case "killstreak":
            var10000 = String.valueOf(profile.getKillStreak());
            return var10000;
         case "blocksbroken":
            var10000 = String.valueOf(profile.getBlocksBroken());
            return var10000;
         case "blocksplaced":
            var10000 = String.valueOf(profile.getBlocksPlaced());
            return var10000;
         case "kills":
            var10000 = String.valueOf(profile.getKills());
            return var10000;
         case "money":
            var10000 = String.valueOf(profile.getMoney());
            return var10000;
         case "highestkillstreak":
            var10000 = String.valueOf(profile.getHighestKillStreak());
            return var10000;
         case "playtime":
            var10000 = String.valueOf(profile.getPlaytime());
            return var10000;
      }

      var10000 = "N/A";
      return var10000;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void onView$lambda$1$0(Profile $it, Player $sender, TaskImplementation <unused var>) {
      (new ProfileViewMenu($it)).openMenu($sender);
   }

   private static final void onSellHistory$lambda$1$0(Profile $it, Player $sender, TaskImplementation <unused var>) {
      (new SellHistoryMenu($it)).openMenu($sender);
   }

   // $FF: synthetic method
   public static final Object access$handleOfflineProfile(ProfileManagerCommand $this, UUID uuid, Continuation $completion) {
      return $this.handleOfflineProfile(uuid, $completion);
   }
}
