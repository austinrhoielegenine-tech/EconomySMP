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
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.portal.Portal;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\fJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rJ\b\u0010\u001c\u001a\u00020\u000fH\u0002J\u0016\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001eR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"},
   d2 = {"Lcom/zuq3r/core/economy/managers/PortalManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "portals", "", "", "Lcom/zuq3r/core/economy/data/portal/Portal;", "createPortal", "", "name", "pos1", "Lorg/bukkit/Location;", "pos2", "destination", "getPortalByName", "getAllPortals", "", "deletePortal", "getPortalArea", "Lcom/zuq3r/core/economy/utils/cuboid/CuboidUtils;", "portal", "loadAllPortals", "save", "(Lcom/zuq3r/core/economy/data/portal/Portal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPortalManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortalManager.kt\ncom/zuq3r/core/economy/managers/PortalManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1869#2,2:65\n*S KotlinDebug\n*F\n+ 1 PortalManager.kt\ncom/zuq3r/core/economy/managers/PortalManager\n*L\n57#1:65,2\n*E\n"})
public final class PortalManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(PortalManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<String, Portal> portals = (Map)(new ConcurrentHashMap());

   public PortalManager() {
      this.loadAllPortals();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void createPortal(@NotNull String name, @NotNull Location pos1, @NotNull Location pos2, @NotNull String destination) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pos1, "pos1");
      Intrinsics.checkNotNullParameter(pos2, "pos2");
      Intrinsics.checkNotNullParameter(destination, "destination");
      final Portal portal = new Portal(name, LocationUtils.INSTANCE.toLocationString(pos1), LocationUtils.INSTANCE.toLocationString(pos2), destination);
      this.portals.put(portal.getName(), portal);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  PortalManager var10000 = PortalManager.this;
                  Portal var10001 = portal;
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
   public final Portal getPortalByName(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      return (Portal)this.portals.get(name);
   }

   @NotNull
   public final Collection<Portal> getAllPortals() {
      return this.portals.values();
   }

   public final void deletePortal(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      Portal var10000 = (Portal)this.portals.remove(name);
      if (var10000 != null) {
         final Portal portal = var10000;
         int var3 = 0;
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = PortalManager.this.getPlugin().getDatabaseAdapter();
                     String var10001 = portal.getName();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.deletePortal(var10001, var10002) == var2) {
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
   public final CuboidUtils getPortalArea(@NotNull Portal portal) {
      Intrinsics.checkNotNullParameter(portal, "portal");
      CuboidUtils var10000 = new CuboidUtils;
      Location var10002 = LocationUtils.INSTANCE.getLocation(portal.getPos1());
      if (var10002 == null) {
         throw new IllegalStateException("Invalid pos1 location");
      } else {
         Location var10003 = LocationUtils.INSTANCE.getLocation(portal.getPos2());
         if (var10003 == null) {
            throw new IllegalStateException("Invalid pos2 location");
         } else {
            var10000.<init>(var10002, var10003);
            return var10000;
         }
      }
   }

   private final void loadAllPortals() {
      Iterable $this$forEach$iv = (Iterable)this.getPlugin().getDatabaseAdapter().loadAllPortals();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Portal portal = (Portal)element$iv;
         int var6 = 0;
         this.portals.put(portal.getName(), portal);
      }

   }

   @Nullable
   public final Object save(@NotNull final Portal portal, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var10000 = PortalManager.this.getPlugin().getDatabaseAdapter();
                  Portal var10001 = portal;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.savePortal(var10001, var10002) == var2) {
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
