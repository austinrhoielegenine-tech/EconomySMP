package com.zuq3r.core.economy.listeners;

import java.util.Iterator;
import java.util.List;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.managers.BountyManager;
import com.zuq3r.core.economy.managers.EconomyManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0013"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/BountyListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "bountyManager", "Lcom/zuq3r/core/economy/managers/BountyManager;", "getBountyManager", "()Lcom/zuq3r/core/economy/managers/BountyManager;", "bountyManager$delegate", "onBountyDeath", "", "event", "Lorg/bukkit/event/entity/PlayerDeathEvent;", "Economy"}
)
public final class BountyListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(BountyListener::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy bountyManager$delegate = LazyKt.lazy(BountyListener::bountyManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final BountyManager getBountyManager() {
      Lazy var1 = this.bountyManager$delegate;
      return (BountyManager)var1.getValue();
   }

   @EventHandler
   public final void onBountyDeath(@NotNull PlayerDeathEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getEntity();
      Intrinsics.checkNotNullExpressionValue(var10000, "getEntity(...)");
      final Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         final Player killer = player.getKiller();
         if (killer != null) {
            if (!Intrinsics.areEqual(killer.getUniqueId(), player.getUniqueId())) {
               List var6 = this.getPlugin().getMainConfig().getConfig().getStringList("BOUNTY.EXCLUDED-WORLDS");
               Intrinsics.checkNotNullExpressionValue(var6, "getStringList(...)");
               List excludedWorlds = var6;
               String var7 = player.getWorld().getName();
               Intrinsics.checkNotNullExpressionValue(var7, "getName(...)");
               String currentWorld = var7;
               if (!excludedWorlds.contains(currentWorld)) {
                  BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     Object L$0;
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Exception var10000;
                        label75: {
                           Bounty bounty;
                           Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           label56:
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 Iterable var3 = (Iterable)BountyListener.this.getBountyManager().getAllBounties();
                                 Player var4 = player;
                                 Iterator var6 = var3.iterator();

                                 while(true) {
                                    Object var19;
                                    if (var6.hasNext()) {
                                       Object var7 = var6.next();
                                       Bounty it = (Bounty)var7;
                                       int var9 = 0;
                                       if (!Intrinsics.areEqual(it.getUuid(), var4.getUniqueId().toString())) {
                                          continue;
                                       }

                                       var19 = var7;
                                    } else {
                                       var19 = null;
                                    }

                                    bounty = (Bounty)var19;
                                    if (bounty == null) {
                                       return Unit.INSTANCE;
                                    }

                                    try {
                                       EconomyManager var20 = BountyListener.this.getPlugin().getManagerHandler().getEconomyManager();
                                       OfflinePlayer var24 = (OfflinePlayer)killer;
                                       double var10002 = bounty.getPrice();
                                       Continuation var10003 = (Continuation)this;
                                       this.L$0 = bounty;
                                       this.label = 1;
                                       var18 = var20.addMoney(var24, var10002, var10003);
                                    } catch (Exception var12) {
                                       var10000 = var12;
                                       boolean var23 = false;
                                       break label75;
                                    }

                                    if (var18 == var10) {
                                       return var10;
                                    }
                                    break label56;
                                 }
                              case 1:
                                 bounty = (Bounty)this.L$0;

                                 try {
                                    ResultKt.throwOnFailure($result);
                                    var18 = $result;
                                    break;
                                 } catch (Exception var13) {
                                    var10000 = var13;
                                    boolean var10001 = false;
                                    break label75;
                                 }
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              boolean success = (Boolean)var18;
                              if (success) {
                                 label41: {
                                    String var5 = BountyListener.this.getPlugin().getMessagesConfig().getConfig().getString("BOUNTY.CLAIM-SUCCESS");
                                    if (var5 != null) {
                                       PlayerUtils var27 = PlayerUtils.INSTANCE;
                                       String var17 = StringsKt.replace$default(var5, "{amount}", "$" + var27.getNicestInteger(bounty.getPrice()), false, 4, (Object)null);
                                       if (var17 != null) {
                                          String var28 = player.getName();
                                          Intrinsics.checkNotNullExpressionValue(var28, "getName(...)");
                                          var21 = StringsKt.replace$default(var17, "{player}", var28, false, 4, (Object)null);
                                          break label41;
                                       }
                                    }

                                    var21 = null;
                                 }

                                 String message = var21;
                                 Player var22 = killer;
                                 CC var26 = CC.INSTANCE;
                                 String var29 = message;
                                 if (message == null) {
                                    var29 = "&7You received &b$" + PlayerUtils.INSTANCE.getNicestInteger(bounty.getPrice()) + "&7 for killing &c" + player.getName() + "&7.";
                                 }

                                 var22.sendMessage(var26.translate(var29));
                                 BountyListener.this.getBountyManager().removeBounty(bounty.getId());
                              } else {
                                 BountyListener.this.getPlugin().getCUY().getLogger().warning("Failed to add bounty money to " + killer.getName());
                              }

                              return Unit.INSTANCE;
                           } catch (Exception var11) {
                              var10000 = var11;
                              boolean var25 = false;
                           }
                        }

                        Exception e = var10000;
                        BountyListener.this.getPlugin().getCUY().getLogger().severe("Error processing bounty payment: " + e.getMessage());
                        e.printStackTrace();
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
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final BountyManager bountyManager_delegate$lambda$0(BountyListener this$0) {
      return this$0.getPlugin().getManagerHandler().getBountyManager();
   }
}
