package com.zuq3r.core.economy.managers;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bson.Document;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.databases.DatabaseAdapter;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\fJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017J\u0006\u0010\u0018\u001a\u00020\u000fJ\b\u0010\u0019\u001a\u00020\u000fH\u0002J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u001cR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/zuq3r/core/economy/managers/BountyManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "bounties", "", "", "Lcom/zuq3r/core/economy/data/bounty/Bounty;", "addBounty", "", "uuid", "price", "", "getBounty", "removeBounty", "id", "getAllBounties", "", "clearAllBounties", "loadAllBounties", "save", "bounty", "(Lcom/zuq3r/core/economy/data/bounty/Bounty;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
@SourceDebugExtension({"SMAP\nBountyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BountyManager.kt\ncom/zuq3r/core/economy/managers/BountyManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1#2:84\n1869#3,2:85\n*S KotlinDebug\n*F\n+ 1 BountyManager.kt\ncom/zuq3r/core/economy/managers/BountyManager\n*L\n68#1:85,2\n*E\n"})
public final class BountyManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(BountyManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<String, Bounty> bounties = (Map)(new ConcurrentHashMap());

   public BountyManager() {
      this.loadAllBounties();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void addBounty(@NotNull String uuid, double price) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Iterable var6 = (Iterable)this.bounties.values();
      Iterator $this$addBounty_u24lambda_u241 = var6.iterator();

      Object var10000;
      while(true) {
         if ($this$addBounty_u24lambda_u241.hasNext()) {
            Object var8 = $this$addBounty_u24lambda_u241.next();
            Bounty it = (Bounty)var8;
            int var10 = 0;
            if (!Intrinsics.areEqual(it.getUuid(), uuid)) {
               continue;
            }

            var10000 = var8;
            break;
         }

         var10000 = null;
         break;
      }

      final Bounty existingBounty = (Bounty)var10000;
      if (existingBounty != null) {
         existingBounty.setPrice(existingBounty.getPrice() + price);
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     BountyManager var10000 = BountyManager.this;
                     Bounty var10001 = existingBounty;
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
      } else {
         String var14 = UUID.randomUUID().toString();
         Intrinsics.checkNotNullExpressionValue(var14, "toString(...)");
         CharSequence var15 = (CharSequence)var14;
         String[] var11 = new String[]{"-"};
         String id = (String)StringsKt.split$default(var15, var11, false, 0, 6, (Object)null).get(0);
         final Bounty $this$addBounty_u24lambda_u241 = new Bounty(id);
         int var13 = 0;
         $this$addBounty_u24lambda_u241.setUuid(uuid);
         $this$addBounty_u24lambda_u241.setPrice(price);
         this.bounties.put(id, $this$addBounty_u24lambda_u241);
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     BountyManager var10000 = BountyManager.this;
                     Bounty var10001 = $this$addBounty_u24lambda_u241;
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

   }

   @Nullable
   public final Bounty getBounty(@NotNull String uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Iterable var2 = (Iterable)this.bounties.values();
      Iterator var3 = var2.iterator();

      Object var10000;
      while(true) {
         if (var3.hasNext()) {
            Object var4 = var3.next();
            Bounty it = (Bounty)var4;
            int var6 = 0;
            if (!Intrinsics.areEqual(it.getUuid(), uuid)) {
               continue;
            }

            var10000 = var4;
            break;
         }

         var10000 = null;
         break;
      }

      return (Bounty)var10000;
   }

   public final void removeBounty(@NotNull final String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Bounty var10000 = (Bounty)this.bounties.get(id);
      if (var10000 != null) {
         final Bounty bounty = var10000;
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = BountyManager.this.getPlugin().getDatabaseAdapter();
                     String var10001 = bounty.getId();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.deleteBounty(var10001, var10002) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               BountyManager.this.bounties.remove(id);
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
   public final Collection<Bounty> getAllBounties() {
      return this.bounties.values();
   }

   public final void clearAllBounties() {
      this.bounties.clear();
   }

   private final void loadAllBounties() {
      Iterable $this$forEach$iv = (Iterable)this.getPlugin().getDatabaseAdapter().loadAllBounties();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Bounty bounty = (Bounty)element$iv;
         int var6 = 0;
         this.bounties.put(bounty.getId(), bounty);
      }

   }

   private final Object save(final Bounty bounty, Continuation<? super Unit> $completion) {
      Document $this$save_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$save_u24lambda_u240.append("id", bounty.getId());
      $this$save_u24lambda_u240.append("uuid", bounty.getUuid());
      $this$save_u24lambda_u240.append("price", Boxing.boxDouble(bounty.getPrice()));
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var10000 = BountyManager.this.getPlugin().getDatabaseAdapter();
                  Bounty var10001 = bounty;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.saveBounty(var10001, var10002) == var2) {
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
