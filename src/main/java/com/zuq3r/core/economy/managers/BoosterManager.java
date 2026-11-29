package com.zuq3r.core.economy.managers;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bson.Document;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.databases.DatabaseAdapter;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\fJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001cJ\b\u0010\u001d\u001a\u00020\u000fH\u0002J\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010 R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/zuq3r/core/economy/managers/BoosterManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "boosters", "", "Ljava/util/UUID;", "Lcom/zuq3r/core/economy/data/booster/Booster;", "createBooster", "", "player", "Lorg/bukkit/entity/Player;", "uuid", "multiplier", "", "durationMs", "", "getBooster", "removeBooster", "getCountdown", "", "getAllBoosters", "", "loadAllBoosters", "save", "booster", "(Lcom/zuq3r/core/economy/data/booster/Booster;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Economy"}
)
@SourceDebugExtension({"SMAP\nBoosterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoosterManager.kt\ncom/zuq3r/core/economy/managers/BoosterManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1869#2,2:109\n*S KotlinDebug\n*F\n+ 1 BoosterManager.kt\ncom/zuq3r/core/economy/managers/BoosterManager\n*L\n93#1:109,2\n*E\n"})
public final class BoosterManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(BoosterManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<UUID, Booster> boosters = (Map)(new ConcurrentHashMap());

   public BoosterManager() {
      this.loadAllBoosters();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void createBooster(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      int multiplier = this.getPlugin().getMainConfig().getConfig().getInt("SHARDS.BOOSTER-MULTIPLIER", 4);
      UUID var10002 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10002, "getUniqueId(...)");
      final Booster $this$createBooster_u24lambda_u240 = new Booster(var10002);
      int var6 = 0;
      $this$createBooster_u24lambda_u240.setActive(true);
      $this$createBooster_u24lambda_u240.setMultiplier(multiplier);
      $this$createBooster_u24lambda_u240.setEnd(System.currentTimeMillis() + (long)86400000);
      this.boosters.put(player.getUniqueId(), $this$createBooster_u24lambda_u240);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  BoosterManager var10000 = BoosterManager.this;
                  Booster var10001 = $this$createBooster_u24lambda_u240;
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

   public final void createBooster(@NotNull UUID uuid, int multiplier, long durationMs) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      long now = System.currentTimeMillis();
      Booster var10000 = (Booster)this.boosters.get(uuid);
      if (var10000 == null) {
         var10000 = new Booster(uuid);
      }

      final Booster booster = var10000;
      booster.setActive(true);
      booster.setMultiplier(multiplier);
      booster.setEnd(now + durationMs);
      this.boosters.put(uuid, booster);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  BoosterManager var10000 = BoosterManager.this;
                  Booster var10001 = booster;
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

   // $FF: synthetic method
   public static void createBooster$default(BoosterManager var0, UUID var1, int var2, long var3, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = 4;
      }

      if ((var5 & 4) != 0) {
         var3 = 86400000L;
      }

      var0.createBooster(var1, var2, var3);
   }

   @Nullable
   public final Booster getBooster(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      return (Booster)this.boosters.get(uuid);
   }

   public final void removeBooster(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Booster var10000 = (Booster)this.boosters.remove(uuid);
      if (var10000 != null) {
         final Booster booster = var10000;
         int var3 = 0;
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = BoosterManager.this.getPlugin().getDatabaseAdapter();
                     UUID var10001 = booster.getUuid();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.deleteBooster(var10001, var10002) == var2) {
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
   public final String getCountdown(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Booster var10000 = this.getBooster(uuid);
      if (var10000 == null) {
         return "N/A";
      } else {
         Booster booster = var10000;
         if (!booster.getActive()) {
            return "N/A";
         } else {
            long currentTime = System.currentTimeMillis();
            long timeRemaining = RangesKt.coerceAtLeast(booster.getEnd() - currentTime, 0L);
            long hours = TimeUnit.MILLISECONDS.toHours(timeRemaining);
            long minutes = TimeUnit.MILLISECONDS.toMinutes(timeRemaining) % (long)60;
            long seconds = TimeUnit.MILLISECONDS.toSeconds(timeRemaining) % (long)60;
            return timeRemaining <= 0L ? "Expired" : (hours > 0L ? hours + "h " + minutes + "m" : (minutes > 0L ? minutes + "m " + seconds + "s" : seconds + "s"));
         }
      }
   }

   @NotNull
   public final Collection<Booster> getAllBoosters() {
      return this.boosters.values();
   }

   private final void loadAllBoosters() {
      Iterable $this$forEach$iv = (Iterable)this.getPlugin().getDatabaseAdapter().loadAllBoosters();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Booster booster = (Booster)element$iv;
         int var6 = 0;
         this.boosters.put(booster.getUuid(), booster);
      }

   }

   private final Object save(final Booster booster, Continuation<? super Unit> $completion) {
      Document $this$save_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$save_u24lambda_u240.append("uuid", booster.getUuid().toString());
      $this$save_u24lambda_u240.append("active", Boxing.boxBoolean(booster.getActive()));
      $this$save_u24lambda_u240.append("end", Boxing.boxLong(booster.getEnd()));
      $this$save_u24lambda_u240.append("multiplier", Boxing.boxInt(booster.getMultiplier()));
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var10000 = BoosterManager.this.getPlugin().getDatabaseAdapter();
                  Booster var10001 = booster;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.saveBooster(var10001, var10002) == var2) {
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
