package com.zuq3r.core.economy.managers;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bson.Document;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.warp.Warp;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\fJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0015J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ\b\u0010\u0017\u001a\u00020\u000fH\u0002J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001aR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/zuq3r/core/economy/managers/WarpManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "warps", "", "", "Lcom/zuq3r/core/economy/data/warp/Warp;", "createWarp", "", "name", "location", "Lorg/bukkit/Location;", "getWarpByName", "getAllWarps", "", "deleteWarp", "loadAllWarps", "save", "warp", "(Lcom/zuq3r/core/economy/data/warp/Warp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
@SourceDebugExtension({"SMAP\nWarpManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WarpManager.kt\ncom/zuq3r/core/economy/managers/WarpManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1869#2,2:69\n*S KotlinDebug\n*F\n+ 1 WarpManager.kt\ncom/zuq3r/core/economy/managers/WarpManager\n*L\n56#1:69,2\n*E\n"})
public final class WarpManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(WarpManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<String, Warp> warps = (Map)(new ConcurrentHashMap());

   public WarpManager() {
      this.loadAllWarps();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void createWarp(@NotNull String name, @NotNull Location location) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(location, "location");
      final Warp warp = new Warp(name, LocationUtils.INSTANCE.toLocationString(location));
      this.warps.put(warp.getName(), warp);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  WarpManager var10000 = WarpManager.this;
                  Warp var10001 = warp;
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
   }

   @Nullable
   public final Warp getWarpByName(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      return (Warp)this.warps.get(name);
   }

   @NotNull
   public final Collection<Warp> getAllWarps() {
      return this.warps.values();
   }

   public final void deleteWarp(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      Warp var10000 = (Warp)this.warps.remove(name);
      if (var10000 != null) {
         final Warp warp = var10000;
         int var3 = 0;
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = WarpManager.this.getPlugin().getDatabaseAdapter();
                     String var10001 = warp.getName();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.deleteWarp(var10001, var10002) == var2) {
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
      }

   }

   private final void loadAllWarps() {
      Iterable $this$forEach$iv = (Iterable)this.getPlugin().getDatabaseAdapter().loadAllWarps();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Warp warp = (Warp)element$iv;
         int var6 = 0;
         this.warps.put(warp.getName(), warp);
      }

   }

   @Nullable
   public final Object save(@NotNull final Warp warp, @NotNull Continuation<? super Unit> $completion) {
      Document $this$save_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$save_u24lambda_u240.append("name", warp.getName());
      $this$save_u24lambda_u240.append("location", warp.getLocation());
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var10000 = WarpManager.this.getPlugin().getDatabaseAdapter();
                  Warp var10001 = warp;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.saveWarp(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
