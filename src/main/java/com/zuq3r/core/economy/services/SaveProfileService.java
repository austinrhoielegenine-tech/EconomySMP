package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/zuq3r/core/economy/services/SaveProfileService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "time", "", "init", "", "update", "Economy"}
)
public final class SaveProfileService {
   @NotNull
   private final EconomyPlugin plugin;
   private final int time;

   public SaveProfileService(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      this.plugin = plugin;
      this.time = this.plugin.getMainConfig().getConfig().getInt("PROFILE.SAVE-EVERY", 10);
   }

   public final void init() {
      this.plugin.getFoliaScheduler().async().runAtFixedRate(SaveProfileService::init$lambda$0, 20L, (long)(20 * this.time * 60));
   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         BuildersKt.launch$default(this.plugin.getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int I$0;
            int I$1;
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Collection profiles;
               Iterable $this$forEach$iv;
               SaveProfileService var4;
               int $i$f$forEach;
               Iterator var6;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     profiles = SaveProfileService.this.plugin.getManagerHandler().getProfileManager().getAllProfiles();
                     $this$forEach$iv = (Iterable)profiles;
                     var4 = SaveProfileService.this;
                     $i$f$forEach = 0;
                     var6 = $this$forEach$iv.iterator();
                     break;
                  case 1:
                     int var9 = this.I$1;
                     $i$f$forEach = this.I$0;
                     Profile it = (Profile)this.L$5;
                     Object element$iv = this.L$4;
                     var6 = (Iterator)this.L$3;
                     var4 = (SaveProfileService)this.L$2;
                     $this$forEach$iv = (Iterable)this.L$1;
                     profiles = (Collection)this.L$0;
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               while(var6.hasNext()) {
                  Object element$iv = var6.next();
                  Profile it = (Profile)element$iv;
                  int var15 = 0;
                  ProfileManager var10000 = var4.plugin.getManagerHandler().getProfileManager();
                  this.L$0 = profiles;
                  this.L$1 = SpillingKt.nullOutSpilledVariable($this$forEach$iv);
                  this.L$2 = var4;
                  this.L$3 = var6;
                  this.L$4 = SpillingKt.nullOutSpilledVariable(element$iv);
                  this.L$5 = SpillingKt.nullOutSpilledVariable(it);
                  this.I$0 = $i$f$forEach;
                  this.I$1 = var15;
                  this.label = 1;
                  if (var10000.save(it, this) == var10) {
                     return var10;
                  }
               }

               String var11 = SaveProfileService.this.plugin.getMainConfig().getConfig().getString("PROFILE.CONSOLE-MESSAGE");
               if (var11 != null) {
                  String var12 = StringsKt.replace$default(var11, "{profiles}", String.valueOf(profiles.size()), false, 4, (Object)null);
                  if (var12 != null) {
                     CC.INSTANCE.console(var12);
                     return Unit.INSTANCE;
                  }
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
      }
   }

   private static final void init$lambda$0(SaveProfileService this$0, TaskImplementation <unused var>) {
      this$0.update();
   }
}
