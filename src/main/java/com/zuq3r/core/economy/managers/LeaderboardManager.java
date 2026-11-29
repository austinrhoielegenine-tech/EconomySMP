package com.zuq3r.core.economy.managers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.databases.LeaderboardEntry;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.NumberUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0015\u001a\u00020\fJ\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0015\u001a\u00020\fH\u0002J9\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\"\u0010 \u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\"\u0012\u0006\u0012\u0004\u0018\u00010\u00010!H\u0002¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u0002H%0\r\"\u0004\b\u0000\u0010%*\b\u0012\u0004\u0012\u0002H%0&H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u000b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000¨\u0006'"},
   d2 = {"Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "leaderboardCache", "", "", "", "Lcom/zuq3r/core/economy/databases/LeaderboardEntry;", "playerRankCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "limit", "getLeaderboardByField", "field", "getRank", "uuid", "updateAllLeaderboards", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRankForPlayer", "player", "Lorg/bukkit/entity/Player;", "fetchLeaderboardFromDatabase", "runBlockingOrNull", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "toList", "T", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nLeaderboardManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeaderboardManager.kt\ncom/zuq3r/core/economy/managers/LeaderboardManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1563#2:105\n1634#2,3:106\n1869#2,2:109\n*S KotlinDebug\n*F\n+ 1 LeaderboardManager.kt\ncom/zuq3r/core/economy/managers/LeaderboardManager\n*L\n84#1:105\n84#1:106,3\n101#1:109,2\n*E\n"})
public final class LeaderboardManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(LeaderboardManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<String, List<LeaderboardEntry>> leaderboardCache = (Map)(new LinkedHashMap());
   @NotNull
   private final ConcurrentHashMap<String, Map<UUID, Integer>> playerRankCache = new ConcurrentHashMap();
   private final int limit = 100;

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public final List<LeaderboardEntry> getLeaderboardByField(@NotNull String field) {
      Intrinsics.checkNotNullParameter(field, "field");
      List var10000 = (List)this.leaderboardCache.get(field);
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   public final int getRank(@NotNull UUID uuid, @NotNull String field) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(field, "field");
      Map var10000 = (Map)this.playerRankCache.get(field);
      int var4;
      if (var10000 != null) {
         Integer var3 = (Integer)var10000.get(uuid);
         if (var3 != null) {
            var4 = var3;
            return var4;
         }
      }

      var4 = -1;
      return var4;
   }

   @Nullable
   public final Object updateAllLeaderboards(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         Object L$6;
         Object L$7;
         Object L$8;
         Object L$9;
         int I$0;
         int I$1;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            List fields;
            Collection onlinePlayers;
            Iterable $this$forEach$iv;
            LeaderboardManager var5;
            int $i$f$forEach;
            Iterator var7;
            Object element$iv;
            String field;
            int var10;
            Iterator $this$getOrPut$iv;
            Map ranks;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  String[] var19 = new String[]{"shards", "money", "playtime", "kills", "deaths", "killStreak", "highestKillStreak", "blocksPlaced", "blocksBroken", "mobsKilled", "moneySpent", "moneyMade"};
                  fields = CollectionsKt.listOf(var19);
                  Collection var10000 = Bukkit.getOnlinePlayers();
                  Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
                  onlinePlayers = var10000;
                  $this$forEach$iv = (Iterable)fields;
                  var5 = LeaderboardManager.this;
                  $i$f$forEach = 0;
                  var7 = $this$forEach$iv.iterator();
                  if (!var7.hasNext()) {
                     CC.INSTANCE.console("&b&l[ʟᴇᴀᴅᴇʀʙᴏᴀʀᴅѕ] &fᴀʟʟ &aʟᴇᴀᴅᴇʀʙᴏᴀʀᴅѕ &fʜᴀᴠᴇ ʙᴇᴇɴ ᴜᴘᴅᴀᴛᴇᴅ.");
                     return Unit.INSTANCE;
                  }

                  element$iv = var7.next();
                  field = (String)element$iv;
                  var10 = 0;
                  var5.leaderboardCache.put(field, var5.fetchLeaderboardFromDatabase(field));
                  ConcurrentMap var20 = (ConcurrentMap)var5.playerRankCache;
                  boolean var23 = false;
                  Object var29 = var20.get(field);
                  if (var29 == null) {
                     boolean var14 = false;
                     Map var15 = (Map)(new ConcurrentHashMap());
                     boolean var16 = false;
                     var29 = var20.putIfAbsent(field, var15);
                     if (var29 == null) {
                        var29 = var15;
                     }
                  }

                  ranks = (Map)var29;
                  $this$getOrPut$iv = onlinePlayers.iterator();
                  break;
               case 1:
                  var10 = this.I$1;
                  $i$f$forEach = this.I$0;
                  ranks = (Map)this.L$9;
                  Player player = (Player)this.L$8;
                  $this$getOrPut$iv = (Iterator)this.L$7;
                  field = (String)this.L$6;
                  element$iv = this.L$5;
                  var7 = (Iterator)this.L$4;
                  var5 = (LeaderboardManager)this.L$3;
                  $this$forEach$iv = (Iterable)this.L$2;
                  onlinePlayers = (Collection)this.L$1;
                  fields = (List)this.L$0;
                  ResultKt.throwOnFailure($result);
                  int var13 = ((Number)$result).intValue();
                  Intrinsics.checkNotNull(ranks);
                  ranks.put(player.getUniqueId(), Boxing.boxInt(var13));
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while(true) {
               while(!$this$getOrPut$iv.hasNext()) {
                  if (!var7.hasNext()) {
                     CC.INSTANCE.console("&b&l[ʟᴇᴀᴅᴇʀʙᴏᴀʀᴅѕ] &fᴀʟʟ &aʟᴇᴀᴅᴇʀʙᴏᴀʀᴅѕ &fʜᴀᴠᴇ ʙᴇᴇɴ ᴜᴘᴅᴀᴛᴇᴅ.");
                     return Unit.INSTANCE;
                  }

                  element$iv = var7.next();
                  field = (String)element$iv;
                  var10 = 0;
                  var5.leaderboardCache.put(field, var5.fetchLeaderboardFromDatabase(field));
                  ConcurrentMap var21 = (ConcurrentMap)var5.playerRankCache;
                  int $i$f$getOrPut = 0;
                  Object var30 = var21.get(field);
                  if (var30 == null) {
                     int var26 = 0;
                     Object default$iv = (Map)(new ConcurrentHashMap());
                     int var28 = 0;
                     var30 = var21.putIfAbsent(field, default$iv);
                     if (var30 == null) {
                        var30 = default$iv;
                     }
                  }

                  ranks = (Map)var30;
                  $this$getOrPut$iv = onlinePlayers.iterator();
               }

               Player player = (Player)$this$getOrPut$iv.next();
               DatabaseAdapter var31 = var5.getPlugin().getDatabaseAdapter();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               this.L$0 = SpillingKt.nullOutSpilledVariable(fields);
               this.L$1 = onlinePlayers;
               this.L$2 = SpillingKt.nullOutSpilledVariable($this$forEach$iv);
               this.L$3 = var5;
               this.L$4 = var7;
               this.L$5 = SpillingKt.nullOutSpilledVariable(element$iv);
               this.L$6 = field;
               this.L$7 = $this$getOrPut$iv;
               this.L$8 = player;
               this.L$9 = ranks;
               this.I$0 = $i$f$forEach;
               this.I$1 = var10;
               this.label = 1;
               Object var32 = var31.getRank(var10001, field, this);
               if (var32 == var18) {
                  return var18;
               }

               int rank = ((Number)var32).intValue();
               Intrinsics.checkNotNull(ranks);
               ranks.put(player.getUniqueId(), Boxing.boxInt(rank));
            }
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

   public final void updateRankForPlayer(@NotNull final Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         Object L$6;
         int I$0;
         int I$1;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var19 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            List fields;
            Iterable $this$forEach$iv;
            LeaderboardManager var4;
            Player var5;
            int $i$f$forEach;
            Iterator var7;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  String[] var20 = new String[]{"shards", "money", "playtime", "kills", "deaths", "killStreak", "highestKillStreak", "blocksPlaced", "blocksBroken", "mobsKilled", "moneySpent", "moneyMade"};
                  fields = CollectionsKt.listOf(var20);
                  $this$forEach$iv = (Iterable)fields;
                  var4 = LeaderboardManager.this;
                  var5 = player;
                  $i$f$forEach = 0;
                  var7 = $this$forEach$iv.iterator();
                  break;
               case 1:
                  int var10 = this.I$1;
                  $i$f$forEach = this.I$0;
                  String field = (String)this.L$6;
                  Object element$iv = this.L$5;
                  var7 = (Iterator)this.L$4;
                  var5 = (Player)this.L$3;
                  var4 = (LeaderboardManager)this.L$2;
                  $this$forEach$iv = (Iterable)this.L$1;
                  fields = (List)this.L$0;
                  ResultKt.throwOnFailure($result);
                  int var12 = ((Number)$result).intValue();
                  ConcurrentMap var13 = (ConcurrentMap)var4.playerRankCache;
                  boolean var15 = false;
                  Object var10000 = var13.get(field);
                  if (var10000 == null) {
                     boolean var16 = false;
                     Map var17 = (Map)(new ConcurrentHashMap());
                     boolean var18 = false;
                     var10000 = var13.putIfAbsent(field, var17);
                     if (var10000 == null) {
                        var10000 = var17;
                     }
                  }

                  Intrinsics.checkNotNullExpressionValue(var10000, "getOrPut(...)");
                  Map var11 = (Map)var10000;
                  UUID var26 = var5.getUniqueId();
                  Integer var14 = Boxing.boxInt(var12);
                  var11.put(var26, var14);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while(var7.hasNext()) {
               Object element$iv = var7.next();
               String field = (String)element$iv;
               int var23 = 0;
               DatabaseAdapter var34 = var4.getPlugin().getDatabaseAdapter();
               UUID var10001 = var5.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               this.L$0 = SpillingKt.nullOutSpilledVariable(fields);
               this.L$1 = SpillingKt.nullOutSpilledVariable($this$forEach$iv);
               this.L$2 = var4;
               this.L$3 = var5;
               this.L$4 = var7;
               this.L$5 = SpillingKt.nullOutSpilledVariable(element$iv);
               this.L$6 = field;
               this.I$0 = $i$f$forEach;
               this.I$1 = var23;
               this.label = 1;
               Object var35 = var34.getRank(var10001, field, this);
               if (var35 == var19) {
                  return var19;
               }

               int rank = ((Number)var35).intValue();
               ConcurrentMap var27 = (ConcurrentMap)var4.playerRankCache;
               int $i$f$getOrPut = 0;
               var35 = var27.get(field);
               if (var35 == null) {
                  int var31 = 0;
                  Object default$iv = (Map)(new ConcurrentHashMap());
                  int var33 = 0;
                  var35 = var27.putIfAbsent(field, default$iv);
                  if (var35 == null) {
                     var35 = default$iv;
                  }
               }

               Intrinsics.checkNotNullExpressionValue(var35, "getOrPut(...)");
               Map var24 = (Map)var35;
               UUID var28 = var5.getUniqueId();
               Integer var29 = Boxing.boxInt(rank);
               var24.put(var28, var29);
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

   private final List<LeaderboardEntry> fetchLeaderboardFromDatabase(final String field) {
      List var10000 = this.runBlockingOrNull(new Function1<Continuation<? super List<? extends LeaderboardEntry>>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var3 = LeaderboardManager.this.getPlugin().getDatabaseAdapter();
                  String var10001 = field;
                  int var10002 = LeaderboardManager.this.limit;
                  Continuation var10003 = (Continuation)this;
                  this.label = 1;
                  var10000 = var3.getLeaderboard(var10001, var10002, var10003);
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

         public final Continuation<Unit> create(Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(Continuation<? super List<LeaderboardEntry>> p1) {
            return ((<undefinedtype>)this.create(p1)).invokeSuspend(Unit.INSTANCE);
         }
      });
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      List results = var10000;
      Iterable $this$map$iv = (Iterable)results;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         LeaderboardEntry entry = (LeaderboardEntry)item$iv$iv;
         int var11 = 0;
         Object v = Intrinsics.areEqual(field, "playtime") ? PlayerUtils.INSTANCE.getPlaytime(NumberUtils.INSTANCE.toSafeInt(entry.getValue())) : entry.getValue();
         destination$iv$iv.add(LeaderboardEntry.copy$default(entry, (UUID)null, (String)null, v, 3, (Object)null));
      }

      return (List)destination$iv$iv;
   }

   private final List<LeaderboardEntry> runBlockingOrNull(final Function1<? super Continuation<? super List<LeaderboardEntry>>, ? extends Object> block) {
      List var2;
      try {
         var2 = (List)BuildersKt.runBlocking$default((CoroutineContext)null, new Function2<CoroutineScope, Continuation<? super List<? extends LeaderboardEntry>>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Function1 var3 = block;
                     this.label = 1;
                     var10000 = var3.invoke(this);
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

            public final Object invoke(CoroutineScope p1, Continuation<? super List<LeaderboardEntry>> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, 1, (Object)null);
      } catch (Exception var4) {
         var2 = null;
      }

      return var2;
   }

   private final <T> List<T> toList(Iterable<? extends T> $this$toList) {
      List list = (List)(new ArrayList());
      int $i$f$forEach = 0;

      for(Object element$iv : $this$toList) {
         int var8 = 0;
         list.add(element$iv);
      }

      return list;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
