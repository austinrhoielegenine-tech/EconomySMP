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
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\fJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rJ\b\u0010\u001b\u001a\u00020\u000fH\u0002J\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001dR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"},
   d2 = {"Lcom/zuq3r/core/economy/managers/CuboidManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "cuboids", "", "", "Lcom/zuq3r/core/economy/data/cuboid/Cuboid;", "createCuboid", "", "name", "pos1", "Lorg/bukkit/Location;", "pos2", "getCuboidByName", "getAllCuboids", "", "deleteCuboid", "getCuboidArea", "Lcom/zuq3r/core/economy/utils/cuboid/CuboidUtils;", "cuboid", "loadAllCuboids", "save", "(Lcom/zuq3r/core/economy/data/cuboid/Cuboid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
@SourceDebugExtension({"SMAP\nCuboidManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CuboidManager.kt\ncom/zuq3r/core/economy/managers/CuboidManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1869#2,2:80\n*S KotlinDebug\n*F\n+ 1 CuboidManager.kt\ncom/zuq3r/core/economy/managers/CuboidManager\n*L\n66#1:80,2\n*E\n"})
public final class CuboidManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(CuboidManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<String, Cuboid> cuboids = (Map)(new ConcurrentHashMap());

   public CuboidManager() {
      this.loadAllCuboids();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void createCuboid(@NotNull String name, @NotNull Location pos1, @NotNull Location pos2) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pos1, "pos1");
      Intrinsics.checkNotNullParameter(pos2, "pos2");
      final Cuboid cuboid = new Cuboid(name, LocationUtils.INSTANCE.toLocationString(pos1), LocationUtils.INSTANCE.toLocationString(pos2));
      this.cuboids.put(cuboid.getName(), cuboid);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  CuboidManager var10000 = CuboidManager.this;
                  Cuboid var10001 = cuboid;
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
   public final Cuboid getCuboidByName(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      return (Cuboid)this.cuboids.get(name);
   }

   @NotNull
   public final Collection<Cuboid> getAllCuboids() {
      return this.cuboids.values();
   }

   public final void deleteCuboid(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      Cuboid var10000 = (Cuboid)this.cuboids.remove(name);
      if (var10000 != null) {
         final Cuboid cuboid = var10000;
         int var3 = 0;
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = CuboidManager.this.getPlugin().getDatabaseAdapter();
                     String var10001 = cuboid.getName();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.deleteCuboid(var10001, var10002) == var2) {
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

   @NotNull
   public final CuboidUtils getCuboidArea(@NotNull Cuboid cuboid) {
      Intrinsics.checkNotNullParameter(cuboid, "cuboid");
      CuboidUtils var10000 = new CuboidUtils;
      Location var10002 = LocationUtils.INSTANCE.getLocation(cuboid.getPos1());
      if (var10002 == null) {
         throw new IllegalStateException("Invalid pos1 location");
      } else {
         Location var10003 = LocationUtils.INSTANCE.getLocation(cuboid.getPos2());
         if (var10003 == null) {
            throw new IllegalStateException("Invalid pos2 location");
         } else {
            var10000.<init>(var10002, var10003);
            return var10000;
         }
      }
   }

   private final void loadAllCuboids() {
      Iterable $this$forEach$iv = (Iterable)this.getPlugin().getDatabaseAdapter().loadAllCuboids();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Cuboid cuboid = (Cuboid)element$iv;
         int var6 = 0;
         this.cuboids.put(cuboid.getName(), cuboid);
      }

   }

   @Nullable
   public final Object save(@NotNull final Cuboid cuboid, @NotNull Continuation<? super Unit> $completion) {
      Document $this$save_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$save_u24lambda_u240.append("name", cuboid.getName());
      $this$save_u24lambda_u240.append("pos1", cuboid.getPos1());
      $this$save_u24lambda_u240.append("pos2", cuboid.getPos2());
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var10000 = CuboidManager.this.getPlugin().getDatabaseAdapter();
                  Cuboid var10001 = cuboid;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.saveCuboid(var10001, var10002) == var2) {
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
