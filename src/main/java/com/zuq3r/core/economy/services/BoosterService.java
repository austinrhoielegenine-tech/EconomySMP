package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.managers.BoosterManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/services/BoosterService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "init", "", "update", "Economy"}
)
@SourceDebugExtension({"SMAP\nBoosterService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoosterService.kt\ncom/zuq3r/core/economy/services/BoosterService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1869#2,2:43\n*S KotlinDebug\n*F\n+ 1 BoosterService.kt\ncom/zuq3r/core/economy/services/BoosterService\n*L\n25#1:43,2\n*E\n"})
public final class BoosterService {
   @NotNull
   private final EconomyPlugin plugin;

   public BoosterService(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      this.plugin = plugin;
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate(BoosterService::init$lambda$0, 20L, 20L);
   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         long now = System.currentTimeMillis();
         final BoosterManager boosterManager = this.plugin.getManagerHandler().getBoosterManager();
         Iterable $this$forEach$iv = (Iterable)boosterManager.getAllBoosters();
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            final Booster booster = (Booster)element$iv;
            int var9 = 0;
            if (booster.getActive() && booster.getEnd() <= now) {
               booster.setActive(false);
               BuildersKt.launch$default(this.plugin.getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           boosterManager.removeBooster(booster.getUuid());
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
               Player player = this.plugin.getCUY().getServer().getPlayer(booster.getUuid());
               if (player != null && player.isOnline()) {
                  CC var10001 = CC.INSTANCE;
                  String var10002 = this.plugin.getMessagesConfig().getConfig().getString("SHARD-BOOSTER.EXPIRED");
                  if (var10002 == null) {
                     var10002 = "&cYour shard booster has expired.";
                  }

                  player.sendMessage(var10001.translate(var10002));
               }
            }
         }

      }
   }

   private static final void init$lambda$0(BoosterService this$0, TaskImplementation it) {
      this$0.update();
   }
}
