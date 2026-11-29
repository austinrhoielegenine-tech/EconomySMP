package com.zuq3r.core.economy.commands.player;

import com.cjcrafter.foliascheduler.TaskImplementation;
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
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.profile.ProfileStatsMenu;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/StatsCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onStats", "", "player", "Lorg/bukkit/entity/Player;", "targetName", "", "Economy"}
)
public final class StatsCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(StatsCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"stats"})
   public final void onStats(@NotNull final Player player, @Optional @OnlinePlayers @Nullable final String targetName) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (targetName == null) {
            ProfileManager var6 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var8 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var8, "getUniqueId(...)");
            Profile var7 = var6.getProfile(var8);
            if (var7 != null) {
               Profile profile = var7;
               (new ProfileStatsMenu(profile)).openMenu(player);
            }
         } else {
            Player targetPlayer = Bukkit.getPlayerExact(targetName);
            if (targetPlayer != null && targetPlayer.isOnline()) {
               ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = targetPlayer.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile profile = var10000.getProfile(var10001);
               if (profile != null) {
                  (new ProfileStatsMenu(profile)).openMenu(player);
               }

            } else {
               BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  Object L$0;
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Exception var10000;
                     label60: {
                        label64: {
                           Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var13;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);

                                 try {
                                    ProfileManager var14 = StatsCommand.this.getPlugin().getManagerHandler().getProfileManager();
                                    String var19 = targetName;
                                    Continuation var10002 = (Continuation)this;
                                    this.label = 1;
                                    var13 = var14.playerExistsInDatabase(var19, var10002);
                                 } catch (Exception var6) {
                                    var10000 = var6;
                                    boolean var18 = false;
                                    break label60;
                                 }

                                 if (var13 == var4) {
                                    return var4;
                                 }
                                 break;
                              case 1:
                                 try {
                                    ResultKt.throwOnFailure($result);
                                    var13 = $result;
                                    break;
                                 } catch (Exception var7) {
                                    var10000 = var7;
                                    boolean var17 = false;
                                    break label60;
                                 }
                              case 2:
                                 UUID uuid = (UUID)this.L$0;

                                 try {
                                    ResultKt.throwOnFailure($result);
                                    var12 = $result;
                                    break label64;
                                 } catch (Exception var8) {
                                    var10000 = var8;
                                    boolean var10001 = false;
                                    break label60;
                                 }
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              UUID uuid = (UUID)var13;
                              if (uuid == null) {
                                 player.sendMessage(CC.INSTANCE.translate("&cPlayer '" + targetName + "' not found."));
                                 return Unit.INSTANCE;
                              }

                              ProfileManager var15 = StatsCommand.this.getPlugin().getManagerHandler().getProfileManager();
                              Continuation var22 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(uuid);
                              this.label = 2;
                              var12 = var15.loadStatsOnly(uuid, var22);
                           } catch (Exception var9) {
                              var10000 = var9;
                              boolean var20 = false;
                              break label60;
                           }

                           if (var12 == var4) {
                              return var4;
                           }
                        }

                        try {
                           Profile var16 = (Profile)var12;
                           if (var16 == null) {
                              return Unit.INSTANCE;
                           }

                           Profile statsProfile = var16;
                           StatsCommand.this.getPlugin().getFoliaScheduler().entity((Entity)player).run(<undefinedtype>::invokeSuspend$lambda$0);
                           return Unit.INSTANCE;
                        } catch (Exception var5) {
                           var10000 = var5;
                           boolean var21 = false;
                        }
                     }

                     Exception e = var10000;
                     e.printStackTrace();
                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation)(new <anonymous constructor>($completion));
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }

                  private static final void invokeSuspend$lambda$0(Profile $statsProfile, Player $player, TaskImplementation <unused var>) {
                     (new ProfileStatsMenu($statsProfile)).openMenu($player);
                  }
               }, 3, (Object)null);
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
