package com.zuq3r.core.economy.databases;

import com.zuq3r.core.economy.utils.SuspendFn1;
import com.zuq3r.core.economy.utils.SuspendFn2;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.bson.Document;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.portal.Portal;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileHomes;
import com.zuq3r.core.economy.data.profile.ProgressData;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.warp.Warp;
import com.zuq3r.core.economy.utils.DebugUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u000bH\u0016J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001bH\u0016J\u0016\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020$H\u0096@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014J\b\u0010*\u001a\u00020\u000bH\u0016J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u001bH\u0016J\u0016\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020,H\u0096@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014J\b\u00102\u001a\u00020\u000bH\u0016J\u000e\u00103\u001a\b\u0012\u0004\u0012\u0002040\u001bH\u0016J\u0016\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u000204H\u0096@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014J\b\u00109\u001a\u00020\u000bH\u0016J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u001bH\u0016J\u0016\u0010<\u001a\u00020\u00162\u0006\u0010=\u001a\u00020;H\u0096@¢\u0006\u0002\u0010>J\u0016\u0010?\u001a\u00020\u00162\u0006\u00101\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014J\b\u0010@\u001a\u00020\u000bH\u0016J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u001bH\u0016J\u0016\u0010C\u001a\u00020\u00162\u0006\u0010D\u001a\u00020BH\u0096@¢\u0006\u0002\u0010EJ\u0018\u0010F\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0016\u0010G\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\b\u0010H\u001a\u00020\u000bH\u0016J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u001bH\u0016J\u0016\u0010K\u001a\u00020\u00162\u0006\u0010L\u001a\u00020JH\u0096@¢\u0006\u0002\u0010MJ\u0016\u0010N\u001a\u00020\u00162\u0006\u00101\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0014J\b\u0010O\u001a\u00020\u000bH\u0016J\u000e\u0010P\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010QJ\u000e\u0010R\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010QJ\u000e\u0010S\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010QJ\u0010\u0010T\u001a\u00020\r2\u0006\u0010U\u001a\u00020VH\u0002J\u0018\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000f0X2\b\u0010Y\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["},
   d2 = {"Lcom/zuq3r/core/economy/databases/SqlAdapter;", "Lcom/zuq3r/core/economy/databases/DatabaseAdapter;", "sql", "Lcom/zuq3r/core/economy/databases/SqlHandler;", "<init>", "(Lcom/zuq3r/core/economy/databases/SqlHandler;)V", "gson", "Lcom/google/gson/Gson;", "placeholders", "", "n", "", "loadProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStatsOnly", "playerExistsByUsername", "username", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "", "profile", "(Lcom/zuq3r/core/economy/data/profile/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProfile", "getLeaderboard", "", "Lcom/zuq3r/core/economy/databases/LeaderboardEntry;", "field", "limit", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRank", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countProfiles", "loadAllTeams", "Lcom/zuq3r/core/economy/data/team/Team;", "saveTeam", "team", "(Lcom/zuq3r/core/economy/data/team/Team;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTeam", "id", "countTeams", "loadAllWarps", "Lcom/zuq3r/core/economy/data/warp/Warp;", "saveWarp", "warp", "(Lcom/zuq3r/core/economy/data/warp/Warp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWarp", "name", "countWarps", "loadAllBounties", "Lcom/zuq3r/core/economy/data/bounty/Bounty;", "saveBounty", "bounty", "(Lcom/zuq3r/core/economy/data/bounty/Bounty;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBounty", "countBounties", "loadAllCuboids", "Lcom/zuq3r/core/economy/data/cuboid/Cuboid;", "saveCuboid", "cuboid", "(Lcom/zuq3r/core/economy/data/cuboid/Cuboid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCuboid", "countCuboids", "loadAllBoosters", "Lcom/zuq3r/core/economy/data/booster/Booster;", "saveBooster", "booster", "(Lcom/zuq3r/core/economy/data/booster/Booster;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSellHistoryFor", "deleteBooster", "countBoosters", "loadAllPortals", "Lcom/zuq3r/core/economy/data/portal/Portal;", "savePortal", "portal", "(Lcom/zuq3r/core/economy/data/portal/Portal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePortal", "countPortals", "wipeProfiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wipeTeams", "wipeBounties", "rsToProfile", "rs", "Ljava/sql/ResultSet;", "fromJsonUUIDSet", "", "json", "Companion", "Economy"}
)
@SourceDebugExtension({"SMAP\nSqlAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SqlAdapter.kt\ncom/zuq3r/core/economy/databases/SqlAdapter\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,848:1\n116#2,10:849\n116#2,10:859\n116#2,10:869\n116#2,11:879\n116#2,11:890\n116#2,10:901\n116#2,10:911\n116#2,11:934\n116#2,11:945\n116#2,11:956\n116#2,11:967\n116#2,11:978\n116#2,11:989\n116#2,11:1000\n116#2,11:1011\n116#2,11:1022\n116#2,11:1033\n116#2,11:1044\n116#2,11:1055\n116#2,11:1066\n116#2,11:1077\n116#2,11:1088\n1#3:921\n1#3:1111\n1869#4,2:922\n1869#4,2:924\n1869#4,2:926\n1869#4,2:928\n1869#4,2:930\n1869#4,2:932\n1617#4,9:1101\n1869#4:1110\n1870#4:1112\n1626#4:1113\n216#5,2:1099\n*S KotlinDebug\n*F\n+ 1 SqlAdapter.kt\ncom/zuq3r/core/economy/databases/SqlAdapter\n*L\n31#1:849,10\n52#1:859,10\n84#1:869,10\n101#1:879,11\n240#1:890,11\n257#1:901,10\n280#1:911,10\n345#1:934,11\n402#1:945,11\n435#1:956,11\n455#1:967,11\n497#1:978,11\n518#1:989,11\n555#1:1000,11\n576#1:1011,11\n615#1:1022,11\n658#1:1033,11\n700#1:1044,11\n722#1:1055,11\n744#1:1066,11\n755#1:1077,11\n765#1:1088,11\n845#1:1111\n321#1:922,2\n322#1:924,2\n325#1:926,2\n328#1:928,2\n331#1:930,2\n334#1:932,2\n845#1:1101,9\n845#1:1110\n845#1:1112\n845#1:1113\n827#1:1099,2\n*E\n"})
public final class SqlAdapter implements DatabaseAdapter {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final SqlHandler sql;
   @NotNull
   private final Gson gson;
   @NotNull
   private static final Mutex dbLock = com.zuq3r.core.economy.utils.KtDefaults.Mutex$default(false, 1, (Object)null);

   public SqlAdapter(@NotNull SqlHandler sql) {
      super();
      Intrinsics.checkNotNullParameter(sql, "sql");
      this.sql = sql;
      this.gson = new Gson();
   }

   private String placeholders(int n) {
      return com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)(new IntRange(1, n)), (CharSequence)",", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (kotlin.jvm.functions.Function1)((Object __x) -> SqlAdapter.placeholders$lambda$0((Integer)__x)), 30, (Object)null);
   }

   @Nullable
   public Object loadProfile(@NotNull UUID uuid, @NotNull Continuation<? super Profile> $completion) {
      UUID queryUuid = uuid;
      Object var27 = null;
      class $Cont1_10219 extends ContinuationImpl {
         $Cont1_10219(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.loadProfile((UUID)null, (Continuation)this);
            }
               }

      $Cont1_10219 $continuation;
      if ($completion instanceof $Cont1_10219 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont1_10219((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label215: {
         label216: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DebugUtils.INSTANCE.logDebug("SQL", "Querying profile for " + uuid);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = uuid;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label216;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label215;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               Function2 var30 = new SuspendFn2<Profile>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           UUID var3 = queryUuid;
                           SqlAdapter var4 = SqlAdapter.this;
                           Throwable var5 = null;

                           Profile var26;
                           Profile var27;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              AutoCloseable var8 = (AutoCloseable)conn.prepareStatement("SELECT * FROM profiles WHERE uuid = ?");
                              Throwable var9 = null;

                              try {
                                 PreparedStatement ps = (PreparedStatement)var8;
                                 int var11 = 0;
                                 ps.setString(1, var3.toString());
                                 ResultSet rs = ps.executeQuery();
                                 Profile var10000;
                                 if (!rs.next()) {
                                    DebugUtils.INSTANCE.logDebug("SQL", "No record found in SQL for " + var3);
                                    var10000 = null;
                                 } else {
                                    DebugUtils.INSTANCE.logDebug("SQL", "Record found for " + var3 + ", parsing...");
                                    Intrinsics.checkNotNull(rs);
                                    Profile p = var4.rsToProfile(rs);
                                    var4.loadSellHistoryFor(var3, p);
                                    var10000 = p;
                                 }

                               var27 = var10000;
                              } catch (Throwable var22) {
                                 var9 = var22;
                                 throw sneakyThrow(var22);
                              } finally {
                                 AutoCloseableKt.closeFinally(var8, var9);
                              }

                              var26 = (Profile)var27;
                           } catch (Throwable var24) {
                              var5 = var24;
                              throw sneakyThrow(var24);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var26;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(uuid);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label215;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         Object var8;
         try {
            var8 = var27;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label215;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return var8;
      }

      Throwable var7 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var7);
   }

   @Nullable
   public Object loadStatsOnly(@NotNull UUID uuid, @NotNull Continuation<? super Profile> $completion) {
      UUID statsUuid = uuid;
      Object var27 = null;
      class $Cont2_90426 extends ContinuationImpl {
         $Cont2_90426(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.loadStatsOnly((UUID)null, (Continuation)this);
            }
               }

      $Cont2_90426 $continuation;
      if ($completion instanceof $Cont2_90426 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont2_90426((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label215: {
         label216: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = uuid;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label216;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label215;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               Function2 var30 = new SuspendFn2<Profile>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           UUID var3 = statsUuid;
                           Throwable var4 = null;

                           Profile var27;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("SELECT uuid,username,shards,money,playtime,kills,deaths,killStreak,highestKillStreak,blocksPlaced,blocksBroken,mobsKilled,moneySpent,moneyMade FROM profiles WHERE uuid = ?");
                              Throwable var8 = null;

                              Profile var28;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3.toString());
                                 ResultSet rs = ps.executeQuery();
                                 Profile var10000;
                                 if (!rs.next()) {
                                    var10000 = null;
                                 } else {
                                    UUID var10002 = UUID.fromString(rs.getString("uuid"));
                                    Intrinsics.checkNotNullExpressionValue(var10002, "fromString(...)");
                                    Profile $this$invokeSuspend_u24lambda_u240_u240_u240 = new Profile(var10002);
                                    int var14 = 0;
                                    String var10001 = rs.getString("username");
                                    if (var10001 == null) {
                                       var10001 = "";
                                    }

                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setUsername(var10001);
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setShards(rs.getInt("shards"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setMoney(rs.getDouble("money"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setPlaytime(rs.getInt("playtime"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setKills(rs.getInt("kills"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setDeaths(rs.getInt("deaths"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setKillStreak(rs.getInt("killStreak"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setHighestKillStreak(rs.getInt("highestKillStreak"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setBlocksPlaced(rs.getInt("blocksPlaced"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setBlocksBroken(rs.getInt("blocksBroken"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setMobsKilled(rs.getInt("mobsKilled"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setMoneySpent(rs.getDouble("moneySpent"));
                                    $this$invokeSuspend_u24lambda_u240_u240_u240.setMoneyMade(rs.getDouble("moneyMade"));
                                    var10000 = $this$invokeSuspend_u24lambda_u240_u240_u240;
                                 }

                                 var28 = var10000;
                              } catch (Throwable var23) {
                                 var8 = var23;
                                 throw sneakyThrow(var23);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                            var27 = var28;
                           } catch (Throwable var25) {
                              var4 = var25;
                              throw sneakyThrow(var25);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var27;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(uuid);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label215;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         Object var8;
         try {
            var8 = var27;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label215;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return var8;
      }

      Throwable var7 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var7);
   }

   @Nullable
   public Object playerExistsByUsername(@NotNull String username, @NotNull Continuation<? super UUID> $completion) {
      Object var27 = null;
      class $Cont3_88603 extends ContinuationImpl {
         $Cont3_88603(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.playerExistsByUsername((String)null, (Continuation)this);
            }
               }

      $Cont3_88603 $continuation;
      if ($completion instanceof $Cont3_88603 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont3_88603((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label215: {
         label216: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = username;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  username = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  username = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label216;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label215;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final String captured_username_fix = username;
               Function2 var30 = new SuspendFn2<UUID>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_username_fix;
                           Throwable var4 = null;

                           UUID var24;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("SELECT uuid FROM profiles WHERE LOWER(username) = LOWER(?) LIMIT 1");
                              Throwable var8 = null;

                              UUID var25;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3);
                                 ResultSet rs = ps.executeQuery();
                                 var25 = rs.next() ? UUID.fromString(rs.getString("uuid")) : null;
                              } catch (Throwable var20) {
                                 var8 = var20;
                                 throw sneakyThrow(var20);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var24 = var25;
                           } catch (Throwable var22) {
                              var4 = var22;
                              throw sneakyThrow(var22);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var24;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(username);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label215;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         Object var8;
         try {
            var8 = var27;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label215;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return var8;
      }

      Throwable var7 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var7);
   }

   @Nullable
   public Object saveProfile(@NotNull Profile profile, @NotNull Continuation<? super Unit> $completion) {
      Object var28 = null;
      class $Cont4_5765 extends ContinuationImpl {
         $Cont4_5765(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.saveProfile((Profile)null, (Continuation)this);
            }
               }

      $Cont4_5765 $continuation;
      if ($completion instanceof $Cont4_5765 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont4_5765((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = profile;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  profile = (Profile)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  profile = (Profile)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var27 = (CoroutineContext)Dispatchers.getIO();
               final Profile captured_profile_717 = profile;
               Function2 var30 = new SuspendFn2<Unit>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Profile var4 = captured_profile_717;
                           Throwable var5 = null;

                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String columns = "uuid, username, shards, money, playtime,\nkills, deaths, killStreak, highestKillStreak,\nblocksPlaced, blocksBroken, mobsKilled,\nmoneySpent, moneyMade,\nhome1,home2,home3,home4,home5,home6,home7,home8,home9,home10,\nshowScoreboard, clearEntitiesMessages, lunarTeammates, chainmailOnRespawn,\nhotbarMessages, teamInvites, tpaRequests, tpaConfirmMenus, tpaHereRequests,\npayAlerts, bountyAlerts, payments, disableMobSpawn, disablePhantomSpawn,\npayConfirmMenus, tpAuto, totemParticles, fastCrystals, worthDisplay, nightVision,\ndestroyPearlOnDeath, randomizedCoords,\nskinTexture, skinSignature,\nprogress";
                              String values = var3.placeholders(49);
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? StringsKt.trimIndent("\n                    INSERT INTO profiles (\n                      " + columns + "\n                    ) VALUES (" + values + ")\n                    ON DUPLICATE KEY UPDATE\n                      username=VALUES(username), shards=VALUES(shards), money=VALUES(money), playtime=VALUES(playtime),\n                      kills=VALUES(kills), deaths=VALUES(deaths), killStreak=VALUES(killStreak), highestKillStreak=VALUES(highestKillStreak),\n                      blocksPlaced=VALUES(blocksPlaced), blocksBroken=VALUES(blocksBroken), mobsKilled=VALUES(mobsKilled),\n                      moneySpent=VALUES(moneySpent), moneyMade=VALUES(moneyMade),\n                      home1=VALUES(home1), home2=VALUES(home2), home3=VALUES(home3), home4=VALUES(home4), home5=VALUES(home5),\n                      home6=VALUES(home6), home7=VALUES(home7), home8=VALUES(home8), home9=VALUES(home9), home10=VALUES(home10),\n                      showScoreboard=VALUES(showScoreboard), clearEntitiesMessages=VALUES(clearEntitiesMessages), lunarTeammates=VALUES(lunarTeammates), chainmailOnRespawn=VALUES(chainmailOnRespawn),\n                      hotbarMessages=VALUES(hotbarMessages), teamInvites=VALUES(teamInvites), tpaRequests=VALUES(tpaRequests), tpaConfirmMenus=VALUES(tpaConfirmMenus), tpaHereRequests=VALUES(tpaHereRequests),\n                      payAlerts=VALUES(payAlerts), bountyAlerts=VALUES(bountyAlerts), payments=VALUES(payments), disableMobSpawn=VALUES(disableMobSpawn), disablePhantomSpawn=VALUES(disablePhantomSpawn),\n                      payConfirmMenus=VALUES(payConfirmMenus), tpAuto=VALUES(tpAuto), totemParticles=VALUES(totemParticles), fastCrystals=VALUES(fastCrystals), worthDisplay=VALUES(worthDisplay), nightVision=VALUES(nightVision),\n                      destroyPearlOnDeath=VALUES(destroyPearlOnDeath), randomizedCoords=VALUES(randomizedCoords),\n                      skinTexture=VALUES(skinTexture), skinSignature=VALUES(skinSignature),\n                      progress=VALUES(progress)\n                    ") : StringsKt.trimIndent("\n                    INSERT INTO profiles (\n                      " + columns + "\n                    ) VALUES (" + values + ")\n                    ON CONFLICT(uuid) DO UPDATE SET\n                      username=excluded.username, shards=excluded.shards, money=excluded.money, playtime=excluded.playtime,\n                      kills=excluded.kills, deaths=excluded.deaths, killStreak=excluded.killStreak, highestKillStreak=excluded.highestKillStreak,\n                      blocksPlaced=excluded.blocksPlaced, blocksBroken=excluded.blocksBroken, mobsKilled=excluded.mobsKilled,\n                      moneySpent=excluded.moneySpent, moneyMade=excluded.moneyMade,\n                      home1=excluded.home1, home2=excluded.home2, home3=excluded.home3, home4=excluded.home4, home5=excluded.home5,\n                      home6=excluded.home6, home7=excluded.home7, home8=excluded.home8, home9=excluded.home9, home10=excluded.home10,\n                      showScoreboard=excluded.showScoreboard, clearEntitiesMessages=excluded.clearEntitiesMessages, lunarTeammates=excluded.lunarTeammates, chainmailOnRespawn=excluded.chainmailOnRespawn,\n                      hotbarMessages=excluded.hotbarMessages, teamInvites=excluded.teamInvites, tpaRequests=excluded.tpaRequests, tpaConfirmMenus=excluded.tpaConfirmMenus, tpaHereRequests=excluded.tpaHereRequests,\n                      payAlerts=excluded.payAlerts, bountyAlerts=excluded.bountyAlerts, payments=excluded.payments, disableMobSpawn=excluded.disableMobSpawn, disablePhantomSpawn=excluded.disablePhantomSpawn,\n                      payConfirmMenus=excluded.payConfirmMenus, tpAuto=excluded.tpAuto, totemParticles=excluded.totemParticles, fastCrystals=excluded.fastCrystals, worthDisplay=excluded.worthDisplay, nightVision=excluded.nightVision,\n                      destroyPearlOnDeath=excluded.destroyPearlOnDeath, randomizedCoords=excluded.randomizedCoords,\n                      skinTexture=excluded.skinTexture, skinSignature=excluded.skinSignature,\n                      progress=excluded.progress\n                    ");
                              AutoCloseable var11 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var12 = null;

                              try {
                                 PreparedStatement ps = (PreparedStatement)var11;
                                 int var14 = 0;
                                 int idx = 1;
                                 ps.setString(idx++, var4.getUuid().toString());
                                 ps.setString(idx++, var4.getUsername());
                                 ps.setInt(idx++, var4.getShards());
                                 ps.setDouble(idx++, var4.getMoney());
                                 ps.setInt(idx++, var4.getPlaytime());
                                 ps.setInt(idx++, var4.getKills());
                                 ps.setInt(idx++, var4.getDeaths());
                                 ps.setInt(idx++, var4.getKillStreak());
                                 ps.setInt(idx++, var4.getHighestKillStreak());
                                 ps.setInt(idx++, var4.getBlocksPlaced());
                                 ps.setInt(idx++, var4.getBlocksBroken());
                                 ps.setInt(idx++, var4.getMobsKilled());
                                 ps.setDouble(idx++, var4.getMoneySpent());
                                 ps.setDouble(idx++, var4.getMoneyMade());
                                 ps.setString(idx++, var4.getHomes().getHome1());
                                 ps.setString(idx++, var4.getHomes().getHome2());
                                 ps.setString(idx++, var4.getHomes().getHome3());
                                 ps.setString(idx++, var4.getHomes().getHome4());
                                 ps.setString(idx++, var4.getHomes().getHome5());
                                 ps.setString(idx++, var4.getHomes().getHome6());
                                 ps.setString(idx++, var4.getHomes().getHome7());
                                 ps.setString(idx++, var4.getHomes().getHome8());
                                 ps.setString(idx++, var4.getHomes().getHome9());
                                 ps.setString(idx++, var4.getHomes().getHome10());
                                 ps.setBoolean(idx++, var4.getSettings().getShowScoreboard());
                                 ps.setBoolean(idx++, var4.getSettings().getClearEntitiesMessages());
                                 ps.setBoolean(idx++, var4.getSettings().getLunarTeammates());
                                 ps.setBoolean(idx++, var4.getSettings().getChainmailOnRespawn());
                                 ps.setBoolean(idx++, var4.getSettings().getHotbarMessages());
                                 ps.setBoolean(idx++, var4.getSettings().getTeamInvites());
                                 ps.setBoolean(idx++, var4.getSettings().getTpaRequests());
                                 ps.setBoolean(idx++, var4.getSettings().getTpaConfirmMenus());
                                 ps.setBoolean(idx++, var4.getSettings().getTpaHereRequests());
                                 ps.setBoolean(idx++, var4.getSettings().getPayAlerts());
                                 ps.setBoolean(idx++, var4.getSettings().getBountyAlerts());
                                 ps.setBoolean(idx++, var4.getSettings().getPayments());
                                 ps.setBoolean(idx++, var4.getSettings().getDisableMobSpawn());
                                 ps.setBoolean(idx++, var4.getSettings().getDisablePhantomSpawn());
                                 ps.setBoolean(idx++, var4.getSettings().getPayConfirmMenus());
                                 ps.setBoolean(idx++, var4.getSettings().getTpAuto());
                                 ps.setBoolean(idx++, var4.getSettings().getTotemParticles());
                                 ps.setBoolean(idx++, var4.getSettings().getFastCrystals());
                                 ps.setBoolean(idx++, var4.getSettings().getWorthDisplay());
                                 ps.setBoolean(idx++, var4.getSettings().getNightVision());
                                 ps.setBoolean(idx++, var4.getSettings().getDestroyPearlOnDeath());
                                 ps.setBoolean(idx++, var4.getSettings().getRandomizedCoords());
                                 ps.setString(idx++, var4.getSkinTexture());
                                 ps.setString(idx++, var4.getSkinSignature());
                                 ps.setString(idx++, var3.gson.toJson(var4.getStats()));
                                 int $i$f$forEach = ps.executeUpdate();
                              } catch (Throwable var44) {
                                 var12 = var44;
                                 throw sneakyThrow(var44);
                              } finally {
                                 AutoCloseableKt.closeFinally(var11, var12);
                              }

                              String sellUpsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO sell_history (uuid, material, amount, price) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE amount=VALUES(amount), price=VALUES(price)" : "INSERT INTO sell_history (uuid, material, amount, price) VALUES (?, ?, ?, ?) ON CONFLICT(uuid, material) DO UPDATE SET amount=excluded.amount, price=excluded.price";
                              Map $this$forEach$iv = var4.getSellHistory().getSoldItems();
                              int $i$f$forEach = 0;

                              for(Map.Entry element$iv : (Iterable<Map.Entry>)(Iterable)$this$forEach$iv.entrySet()) {
                                 int var17 = 0;
                                 String material = (String)element$iv.getKey();
                                 Document doc = (Document)element$iv.getValue();
                                 AutoCloseable var20 = (AutoCloseable)conn.prepareStatement(sellUpsert);
                                 Throwable var21 = null;

                                 try {
                                    PreparedStatement ps = (PreparedStatement)var20;
                                    int var23 = 0;
                                    ps.setString(1, var4.getUuid().toString());
                                    ps.setString(2, material);
                                    Integer var10002 = doc.getInteger("amount");
                                    ps.setInt(3, var10002 != null ? var10002 : 0);
                                    Double var153 = doc.getDouble("price");
                                    ps.setDouble(4, var153 != null ? var153 : (double)0.0F);
                                    ps.executeUpdate();
                                    Unit var104 = Unit.INSTANCE;
                                 } catch (Throwable var42) {
                                    var21 = var42;
                                    throw sneakyThrow(var42);
                                 } finally {
                                    AutoCloseableKt.closeFinally(var20, var21);
                                 }
                              }

                              Unit var48 = Unit.INSTANCE;
                           } catch (Throwable var46) {
                              var5 = var46;
                              throw sneakyThrow(var46);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(profile);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var28 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var27, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var28 == var11) {
               return var11;
            }
         }

         try {
            Unit var7 = Unit.INSTANCE;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object deleteProfile(@NotNull UUID uuid, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont5_11022 extends ContinuationImpl {
         $Cont5_11022(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deleteProfile((UUID)null, (Continuation)this);
            }
               }

      $Cont5_11022 $continuation;
      if ($completion instanceof $Cont5_11022 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont5_11022((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = uuid;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final UUID captured_uuid_964 = uuid;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           UUID var3 = captured_uuid_964;
                           Throwable var4 = null;

                           Integer var35;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM profiles WHERE uuid = ?");
                              Throwable var8 = null;

                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3.toString());
                                 int ps_976 = ps.executeUpdate();
                              } catch (Throwable var31) {
                                 var8 = var31;
                                 throw sneakyThrow(var31);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM sell_history WHERE uuid = ?");
                              var8 = null;

                              int var40;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var41 = 0;
                                 ps.setString(1, var3.toString());
                                 var40 = ps.executeUpdate();
                              } catch (Throwable var29) {
                                 var8 = var29;
                                 throw sneakyThrow(var29);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var35 = Boxing.boxInt(var40);
                           } catch (Throwable var33) {
                              var4 = var33;
                              throw sneakyThrow(var33);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var35;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(uuid);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object getLeaderboard(@NotNull String field, int limit, @NotNull Continuation<? super List<LeaderboardEntry>> $completion) {
      Object var29 = null;
      class $Cont6_41730 extends ContinuationImpl {
         $Cont6_41730(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            int I$2;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.getLeaderboard((String)null, 0, (Continuation)this);
            }
               }

      $Cont6_41730 $continuation;
      if ($completion instanceof $Cont6_41730 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont6_41730((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label215: {
         label216: {
            Object $result = $continuation.result;
            Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = field;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = limit;
                  $continuation.I$1 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var12) {
                     return var12;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$1;
                  limit = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  field = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var7 = $continuation.I$2;
                  $i$f$withLock = $continuation.I$1;
                  limit = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  field = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var29 = $result;
                     break label216;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var10001 = false;
                     break label215;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var28 = 0;
               CoroutineContext var30 = (CoroutineContext)Dispatchers.getIO();
               final int captured_limit_1149 = limit;
               final String captured_field_1149 = field;
               Function2 var32 = new SuspendFn2<List<LeaderboardEntry>>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           String query = "SELECT uuid, username, " + captured_field_1149 + " FROM profiles ORDER BY " + captured_field_1149 + " DESC LIMIT ?";
                           List result = (List)(new ArrayList());
                           AutoCloseable var4 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           int var5 = captured_limit_1149;
                           String var6 = captured_field_1149;
                           Throwable var7 = null;

                           try {
                              Connection conn = (Connection)var4;
                              int var9 = 0;
                              AutoCloseable var10 = (AutoCloseable)conn.prepareStatement(query);
                              Throwable var11 = null;

                              try {
                                 PreparedStatement ps = (PreparedStatement)var10;
                                 int var13 = 0;
                                 ps.setInt(1, var5);
                                 ResultSet rs = ps.executeQuery();

                                 while(rs.next()) {
                                    String var10000 = rs.getString("uuid");
                                    if (var10000 != null) {
                                       String uuidString = var10000;
                                       var10000 = rs.getString("username");
                                       if (var10000 != null) {
                                          String name = var10000;
                                          Object var33 = rs.getObject(var6);
                                          if (var33 != null) {
                                             Object value = var33;
                                             UUID var10003 = UUID.fromString(uuidString);
                                             Intrinsics.checkNotNullExpressionValue(var10003, "fromString(...)");
                                             result.add(new LeaderboardEntry(var10003, name, value));
                                          }
                                       }
                                    }
                                 }

                                 Unit var31 = Unit.INSTANCE;
                              } catch (Throwable var26) {
                                 var11 = var26;
                                 throw sneakyThrow(var26);
                              } finally {
                                 AutoCloseableKt.closeFinally(var10, var11);
                              }

                              Unit var30 = Unit.INSTANCE;
                           } catch (Throwable var28) {
                              var7 = var28;
                              throw sneakyThrow(var28);
                           } finally {
                              AutoCloseableKt.closeFinally(var4, var7);
                           }

                           return result;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(field);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = limit;
               $continuation.I$1 = $i$f$withLock;
               $continuation.I$2 = var28;
               $continuation.label = 2;
             var29 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var30, var32, $continuation);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var31 = false;
               break label215;
            }

            if (var29 == var12) {
               return var12;
            }
         }

         Object var9;
         try {
            var9 = var29;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var33 = false;
            break label215;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return var9;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object getRank(@NotNull UUID uuid, @NotNull String field, @NotNull Continuation<? super Integer> $completion) {
      Object var29 = null;
      class $Cont7_36320 extends ContinuationImpl {
         $Cont7_36320(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            Object L$2;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.getRank((UUID)null, (String)null, (Continuation)this);
            }
               }

      $Cont7_36320 $continuation;
      if ($completion instanceof $Cont7_36320 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont7_36320((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label215: {
         label216: {
            Object $result = $continuation.result;
            Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = uuid;
                  $continuation.L$1 = field;
                  $continuation.L$2 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var12) {
                     return var12;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
                  field = (String)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var7 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
                  field = (String)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var29 = $result;
                     break label216;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var10001 = false;
                     break label215;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var28 = 0;
               CoroutineContext var30 = (CoroutineContext)Dispatchers.getIO();
               final String captured_field_1342 = field;
               final UUID captured_uuid_1342 = uuid;
               Function2 var32 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_field_1342;
                           UUID var4 = captured_uuid_1342;
                           Throwable var5 = null;

                           Integer var44;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              AutoCloseable var8 = (AutoCloseable)conn.prepareStatement("SELECT " + var3 + " FROM profiles WHERE uuid = ?");
                              Throwable var9 = null;

                              int var45;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var8;
                                 int var11 = 0;
                                 ps.setString(1, var4.toString());
                                 ResultSet rs = ps.executeQuery();
                                 int var10000;
                                 if (!rs.next()) {
                                    var10000 = -1;
                                 } else {
                                    double value = rs.getDouble(var3);
                                    AutoCloseable var15 = (AutoCloseable)conn.prepareStatement("SELECT COUNT(*) FROM profiles WHERE " + var3 + " > ?");
                                    Throwable var16 = null;

                                    int var46;
                                    try {
                                       PreparedStatement ps2 = (PreparedStatement)var15;
                                       int var18 = 0;
                                       ps2.setDouble(1, value);
                                       ResultSet rs2 = ps2.executeQuery();
                                       var46 = rs2.next() ? rs2.getInt(1) + 1 : 1;
                                    } catch (Throwable var38) {
                                       var16 = var38;
                                       throw sneakyThrow(var38);
                                    } finally {
                                       AutoCloseableKt.closeFinally(var15, var16);
                                    }

                                    var10000 = var46;
                                 }

                                 var45 = var10000;
                              } catch (Throwable var40) {
                                 var9 = var40;
                                 throw sneakyThrow(var40);
                              } finally {
                                 AutoCloseableKt.closeFinally(var8, var9);
                              }

                              var44 = Boxing.boxInt(var45);
                           } catch (Throwable var42) {
                              var5 = var42;
                              throw sneakyThrow(var42);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var44;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(uuid);
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(field);
               $continuation.L$2 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var28;
               $continuation.label = 2;
             var29 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var30, var32, $continuation);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var31 = false;
               break label215;
            }

            if (var29 == var12) {
               return var12;
            }
         }

         Object var9;
         try {
            var9 = var29;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var33 = false;
            break label215;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return var9;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countProfiles() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM profiles");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @NotNull
   public List<Team> loadAllTeams() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      List var19;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         List var18;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT * FROM teams");
            List list = (List)(new ArrayList());

            while(rs.next()) {
               String var10002 = rs.getString("id");
               Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
               Team t = new Team(var10002, (String)null, (UUID)null, (String)null, (String)null, false, (Set)null, (Set)null, (Set)null, (Set)null, (Set)null, (Set)null, 4094, (DefaultConstructorMarker)null);
               t.setName(rs.getString("name"));
               String var10000 = rs.getString("leader");
               if (var10000 != null) {
                  String it = var10000;
                  int var13 = 0;
                  t.setLeader(UUID.fromString(it));
               }

               t.setDate(rs.getString("date"));
               t.setHome(rs.getString("home"));
               t.setPvp(rs.getBoolean("pvp"));
               Iterable $this$forEach$iv = (Iterable)this.fromJsonUUIDSet(rs.getString("members"));
               int $i$f$forEach = 0;

               for(Object element$iv : $this$forEach$iv) {
                  UUID it = (UUID)element$iv;
                  int var17 = 0;
                  t.getMembers().add(it);
               }

               $this$forEach$iv = (Iterable)this.fromJsonUUIDSet(rs.getString("membersEditHome"));
               $i$f$forEach = 0;

               for(Object element$iv : $this$forEach$iv) {
                  UUID it = (UUID)element$iv;
                  int var59 = 0;
                  t.getMembersEditHome().add(it);
               }

               $this$forEach$iv = (Iterable)this.fromJsonUUIDSet(rs.getString("membersEditTeammates"));
               $i$f$forEach = 0;

               for(Object element$iv : $this$forEach$iv) {
                  UUID it = (UUID)element$iv;
                  int var60 = 0;
                  t.getMembersEditTeammates().add(it);
               }

               $this$forEach$iv = (Iterable)this.fromJsonUUIDSet(rs.getString("membersEditVisitHome"));
               $i$f$forEach = 0;

               for(Object element$iv : $this$forEach$iv) {
                  UUID it = (UUID)element$iv;
                  int var61 = 0;
                  t.getMembersEditVisitHome().add(it);
               }

               $this$forEach$iv = (Iterable)this.fromJsonUUIDSet(rs.getString("membersEditPvp"));
               $i$f$forEach = 0;

               for(Object element$iv : $this$forEach$iv) {
                  UUID it = (UUID)element$iv;
                  int var62 = 0;
                  t.getMembersEditPvp().add(it);
               }

               $this$forEach$iv = (Iterable)this.fromJsonUUIDSet(rs.getString("membersEditChat"));
               $i$f$forEach = 0;

               for(Object element$iv : $this$forEach$iv) {
                  UUID it = (UUID)element$iv;
                  int var63 = 0;
                  t.getMembersEditChat().add(it);
               }

               list.add(t);
            }

            var18 = list;
         } catch (Throwable var28) {
            var6 = var28;
            throw sneakyThrow(var28);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var19 = var18;
      } catch (Throwable var30) {
         var2 = var30;
         throw sneakyThrow(var30);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var19;
   }

   @Nullable
   public Object saveTeam(@NotNull Team team, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont8_81375 extends ContinuationImpl {
         $Cont8_81375(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.saveTeam((Team)null, (Continuation)this);
            }
               }

      $Cont8_81375 $continuation;
      if ($completion instanceof $Cont8_81375 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont8_81375((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = team;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  team = (Team)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  team = (Team)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final Team captured_team_1682 = team;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Team var4 = captured_team_1682;
                           Throwable var5 = null;

                           Integer var39;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO teams (\n  id, name, leader, date, home, pvp,\n  members, membersEditHome, membersEditTeammates,\n  membersEditVisitHome, membersEditPvp, membersEditChat\n) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)\nON DUPLICATE KEY UPDATE\n  name=VALUES(name), leader=VALUES(leader), date=VALUES(date), home=VALUES(home), pvp=VALUES(pvp),\n  members=VALUES(members), membersEditHome=VALUES(membersEditHome), membersEditTeammates=VALUES(membersEditTeammates),\n  membersEditVisitHome=VALUES(membersEditVisitHome), membersEditPvp=VALUES(membersEditPvp), membersEditChat=VALUES(membersEditChat)" : "INSERT INTO teams (\n  id, name, leader, date, home, pvp,\n  members, membersEditHome, membersEditTeammates,\n  membersEditVisitHome, membersEditPvp, membersEditChat\n) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)\nON CONFLICT(id) DO UPDATE SET\n  name=excluded.name, leader=excluded.leader, date=excluded.date, home=excluded.home, pvp=excluded.pvp,\n  members=excluded.members, membersEditHome=excluded.membersEditHome, membersEditTeammates=excluded.membersEditTeammates,\n  membersEditVisitHome=excluded.membersEditVisitHome, membersEditPvp=excluded.membersEditPvp, membersEditChat=excluded.membersEditChat";
                              AutoCloseable var9 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var10 = null;

                              int var40;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var9;
                                 int var12 = 0;
                                 int idx = 1;
                                 ps.setString(idx++, var4.getId());
                                 ps.setString(idx++, var4.getName());
                                 int var109 = idx++;
                                 UUID var10002 = var4.getLeader();
                                 ps.setString(var109, var10002 != null ? var10002.toString() : null);
                                 ps.setString(idx++, var4.getDate());
                                 ps.setString(idx++, var4.getHome());
                                 ps.setBoolean(idx++, var4.getPvp());
                                 var109 = idx++;
                                 Gson var119 = var3.gson;
                                 Iterable $this$map$ivxxxx = (Iterable)var4.getMembers();
                                 Gson var15 = var119;
                                 int var16 = var109;
                                 int $i$f$map = 0;
                                 Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivxxxx, 10)));
                                 int $i$f$mapTo = 0;

                                 for(Object item$iv$iv : $this$map$ivxxxx) {
                                    UUID itxxxxx = (UUID)item$iv$iv;
                                    int var26 = 0;
                                    destination$iv$iv.add(itxxxxx.toString());
                                 }

                                 List var25 = (List)destination$iv$iv;
                                 ps.setString(var16, var15.toJson(var25));
                                 var109 = idx++;
                                 var119 = var3.gson;
                                 $this$map$ivxxxx = (Iterable)var4.getMembersEditHome();
                                 var15 = var119;
                                 var16 = var109;
                                 $i$f$map = 0;
                                 destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivxxxx, 10)));
                                 $i$f$mapTo = 0;

                                 for(Object item$iv$iv : $this$map$ivxxxx) {
                                    UUID it = (UUID)item$iv$iv;
                                    int var103 = 0;
                                    destination$iv$iv.add(it.toString());
                                 }

                                 var25 = (List)destination$iv$iv;
                                 ps.setString(var16, var15.toJson(var25));
                                 var109 = idx++;
                                 var119 = var3.gson;
                                 $this$map$ivxxxx = (Iterable)var4.getMembersEditTeammates();
                                 var15 = var119;
                                 var16 = var109;
                                 $i$f$map = 0;
                                 destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivxxxx, 10)));
                                 $i$f$mapTo = 0;

                                 for(Object item$iv$iv : $this$map$ivxxxx) {
                                    UUID itx = (UUID)item$iv$iv;
                                    int var104 = 0;
                                    destination$iv$iv.add(itx.toString());
                                 }

                                 var25 = (List)destination$iv$iv;
                                 ps.setString(var16, var15.toJson(var25));
                                 var109 = idx++;
                                 var119 = var3.gson;
                                 $this$map$ivxxxx = (Iterable)var4.getMembersEditVisitHome();
                                 var15 = var119;
                                 var16 = var109;
                                 $i$f$map = 0;
                                 destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivxxxx, 10)));
                                 $i$f$mapTo = 0;

                                 for(Object item$iv$iv : $this$map$ivxxxx) {
                                    UUID itxx = (UUID)item$iv$iv;
                                    int var105 = 0;
                                    destination$iv$iv.add(itxx.toString());
                                 }

                                 var25 = (List)destination$iv$iv;
                                 ps.setString(var16, var15.toJson(var25));
                                 var109 = idx++;
                                 var119 = var3.gson;
                                 $this$map$ivxxxx = (Iterable)var4.getMembersEditPvp();
                                 var15 = var119;
                                 var16 = var109;
                                 $i$f$map = 0;
                                 destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivxxxx, 10)));
                                 $i$f$mapTo = 0;

                                 for(Object item$iv$iv : $this$map$ivxxxx) {
                                    UUID itxxx = (UUID)item$iv$iv;
                                    int var106 = 0;
                                    destination$iv$iv.add(itxxx.toString());
                                 }

                                 var25 = (List)destination$iv$iv;
                                 ps.setString(var16, var15.toJson(var25));
                                 var109 = idx++;
                                 var119 = var3.gson;
                                 $this$map$ivxxxx = (Iterable)var4.getMembersEditChat();
                                 var15 = var119;
                                 var16 = var109;
                                 $i$f$map = 0;
                                 destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivxxxx, 10)));
                                 $i$f$mapTo = 0;

                                 for(Object item$iv$iv : $this$map$ivxxxx) {
                                    UUID itxxxx = (UUID)item$iv$iv;
                                    int var107 = 0;
                                    destination$iv$iv.add(itxxxx.toString());
                                 }

                                 var25 = (List)destination$iv$iv;
                                 ps.setString(var16, var15.toJson(var25));
                                 var40 = ps.executeUpdate();
                              } catch (Throwable var35) {
                                 var10 = var35;
                                 throw sneakyThrow(var35);
                              } finally {
                                 AutoCloseableKt.closeFinally(var9, var10);
                              }

                              var39 = Boxing.boxInt(var40);
                           } catch (Throwable var37) {
                              var5 = var37;
                              throw sneakyThrow(var37);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var39;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(team);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object deleteTeam(@NotNull String id, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont9_20608 extends ContinuationImpl {
         $Cont9_20608(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deleteTeam((String)null, (Continuation)this);
            }
               }

      $Cont9_20608 $continuation;
      if ($completion instanceof $Cont9_20608 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont9_20608((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = id;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  id = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  id = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final String captured_id_1960 = id;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_id_1960;
                           Throwable var4 = null;

                           Integer var23;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM teams WHERE id = ?");
                              Throwable var8 = null;

                              int var24;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3);
                                 var24 = ps.executeUpdate();
                              } catch (Throwable var19) {
                                 var8 = var19;
                                 throw sneakyThrow(var19);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var23 = Boxing.boxInt(var24);
                           } catch (Throwable var21) {
                              var4 = var21;
                              throw sneakyThrow(var21);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var23;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(id);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countTeams() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM teams");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @NotNull
   public List<Warp> loadAllWarps() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      List var12;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         List var11;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT name, location FROM warps");
            List list = (List)(new ArrayList());

            while(rs.next()) {
               String var10003 = rs.getString("name");
               Intrinsics.checkNotNullExpressionValue(var10003, "getString(...)");
               String var10004 = rs.getString("location");
               Intrinsics.checkNotNullExpressionValue(var10004, "getString(...)");
               list.add(new Warp(var10003, var10004));
            }

            var11 = list;
         } catch (Throwable var21) {
            var6 = var21;
            throw sneakyThrow(var21);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var12 = var11;
      } catch (Throwable var23) {
         var2 = var23;
         throw sneakyThrow(var23);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var12;
   }

   @Nullable
   public Object saveWarp(@NotNull Warp warp, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont10_54665 extends ContinuationImpl {
         $Cont10_54665(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.saveWarp((Warp)null, (Continuation)this);
            }
               }

      $Cont10_54665 $continuation;
      if ($completion instanceof $Cont10_54665 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont10_54665((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = warp;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  warp = (Warp)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  warp = (Warp)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final Warp captured_warp_2207 = warp;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Warp var4 = captured_warp_2207;
                           Throwable var5 = null;

                           Integer var25;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO warps (name, location) VALUES (?, ?) ON DUPLICATE KEY UPDATE location=VALUES(location)" : "INSERT INTO warps (name, location) VALUES (?, ?) ON CONFLICT(name) DO UPDATE SET location=excluded.location";
                              AutoCloseable var9 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var10 = null;

                              int var26;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var9;
                                 int var12 = 0;
                                 ps.setString(1, var4.getName());
                                 ps.setString(2, var4.getLocation());
                                 var26 = ps.executeUpdate();
                              } catch (Throwable var21) {
                                 var10 = var21;
                                 throw sneakyThrow(var21);
                              } finally {
                                 AutoCloseableKt.closeFinally(var9, var10);
                              }

                              var25 = Boxing.boxInt(var26);
                           } catch (Throwable var23) {
                              var5 = var23;
                              throw sneakyThrow(var23);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var25;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(warp);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object deleteWarp(@NotNull String name, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont11_37227 extends ContinuationImpl {
         $Cont11_37227(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deleteWarp((String)null, (Continuation)this);
            }
               }

      $Cont11_37227 $continuation;
      if ($completion instanceof $Cont11_37227 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont11_37227((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = name;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  name = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  name = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final String captured_name_2376 = name;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_name_2376;
                           Throwable var4 = null;

                           Integer var23;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM warps WHERE name = ?");
                              Throwable var8 = null;

                              int var24;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3);
                                 var24 = ps.executeUpdate();
                              } catch (Throwable var19) {
                                 var8 = var19;
                                 throw sneakyThrow(var19);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var23 = Boxing.boxInt(var24);
                           } catch (Throwable var21) {
                              var4 = var21;
                              throw sneakyThrow(var21);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var23;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(name);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countWarps() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM warps");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @NotNull
   public List<Bounty> loadAllBounties() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      List var13;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         List var12;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT b.id, b.uuid, b.price, p.username FROM bounties b LEFT JOIN profiles p ON b.uuid = p.uuid");
            List list = (List)(new ArrayList());

            while(rs.next()) {
               String var10002 = rs.getString("id");
               Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
               Bounty b = new Bounty(var10002);
               String var10001 = rs.getString("uuid");
               Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
               b.setUuid(var10001);
               var10001 = rs.getString("username");
               if (var10001 == null) {
                  var10001 = "Unknown";
               }

               b.setUsername(var10001);
               b.setPrice(rs.getDouble("price"));
               list.add(b);
            }

            var12 = list;
         } catch (Throwable var22) {
            var6 = var22;
            throw sneakyThrow(var22);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var13 = var12;
      } catch (Throwable var24) {
         var2 = var24;
         throw sneakyThrow(var24);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var13;
   }

   @Nullable
   public Object saveBounty(@NotNull Bounty bounty, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont12_76829 extends ContinuationImpl {
         $Cont12_76829(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.saveBounty((Bounty)null, (Continuation)this);
            }
               }

      $Cont12_76829 $continuation;
      if ($completion instanceof $Cont12_76829 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont12_76829((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = bounty;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  bounty = (Bounty)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  bounty = (Bounty)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final Bounty captured_bounty_2632 = bounty;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Bounty var4 = captured_bounty_2632;
                           Throwable var5 = null;

                           Integer var25;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO bounties (id, uuid, price) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE uuid=VALUES(uuid), price=VALUES(price)" : "INSERT INTO bounties (id, uuid, price) VALUES (?, ?, ?) ON CONFLICT(id) DO UPDATE SET uuid=excluded.uuid, price=excluded.price";
                              AutoCloseable var9 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var10 = null;

                              int var26;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var9;
                                 int var12 = 0;
                                 ps.setString(1, var4.getId());
                                 ps.setString(2, var4.getUuid());
                                 ps.setDouble(3, var4.getPrice());
                                 var26 = ps.executeUpdate();
                              } catch (Throwable var21) {
                                 var10 = var21;
                                 throw sneakyThrow(var21);
                              } finally {
                                 AutoCloseableKt.closeFinally(var9, var10);
                              }

                              var25 = Boxing.boxInt(var26);
                           } catch (Throwable var23) {
                              var5 = var23;
                              throw sneakyThrow(var23);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var25;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(bounty);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object deleteBounty(@NotNull String id, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont13_22668 extends ContinuationImpl {
         $Cont13_22668(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deleteBounty((String)null, (Continuation)this);
            }
               }

      $Cont13_22668 $continuation;
      if ($completion instanceof $Cont13_22668 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont13_22668((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = id;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  id = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  id = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final String captured_id_2802 = id;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_id_2802;
                           Throwable var4 = null;

                           Integer var23;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM bounties WHERE id = ?");
                              Throwable var8 = null;

                              int var24;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3);
                                 var24 = ps.executeUpdate();
                              } catch (Throwable var19) {
                                 var8 = var19;
                                 throw sneakyThrow(var19);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var23 = Boxing.boxInt(var24);
                           } catch (Throwable var21) {
                              var4 = var21;
                              throw sneakyThrow(var21);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var23;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(id);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countBounties() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM bounties");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @NotNull
   public List<Cuboid> loadAllCuboids() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      List var12;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         List var11;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT * FROM cuboids");
            List list = (List)(new ArrayList());

            while(rs.next()) {
               String var10003 = rs.getString("name");
               Intrinsics.checkNotNullExpressionValue(var10003, "getString(...)");
               String var10004 = rs.getString("pos1");
               Intrinsics.checkNotNullExpressionValue(var10004, "getString(...)");
               String var10005 = rs.getString("pos2");
               Intrinsics.checkNotNullExpressionValue(var10005, "getString(...)");
               list.add(new Cuboid(var10003, var10004, var10005));
            }

            var11 = list;
         } catch (Throwable var21) {
            var6 = var21;
            throw sneakyThrow(var21);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var12 = var11;
      } catch (Throwable var23) {
         var2 = var23;
         throw sneakyThrow(var23);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var12;
   }

   @Nullable
   public Object saveCuboid(@NotNull Cuboid cuboid, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont14_35083 extends ContinuationImpl {
         $Cont14_35083(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.saveCuboid((Cuboid)null, (Continuation)this);
            }
               }

      $Cont14_35083 $continuation;
      if ($completion instanceof $Cont14_35083 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont14_35083((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = cuboid;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  cuboid = (Cuboid)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  cuboid = (Cuboid)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final Cuboid captured_cuboid_3051 = cuboid;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Cuboid var4 = captured_cuboid_3051;
                           Throwable var5 = null;

                           Integer var25;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO cuboids (name, pos1, pos2) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE pos1=VALUES(pos1), pos2=VALUES(pos2)" : "INSERT INTO cuboids (name, pos1, pos2) VALUES (?, ?, ?) ON CONFLICT(name) DO UPDATE SET pos1=excluded.pos1, pos2=excluded.pos2";
                              AutoCloseable var9 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var10 = null;

                              int var26;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var9;
                                 int var12 = 0;
                                 ps.setString(1, var4.getName());
                                 ps.setString(2, var4.getPos1());
                                 ps.setString(3, var4.getPos2());
                                 var26 = ps.executeUpdate();
                              } catch (Throwable var21) {
                                 var10 = var21;
                                 throw sneakyThrow(var21);
                              } finally {
                                 AutoCloseableKt.closeFinally(var9, var10);
                              }

                              var25 = Boxing.boxInt(var26);
                           } catch (Throwable var23) {
                              var5 = var23;
                              throw sneakyThrow(var23);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var25;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(cuboid);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object deleteCuboid(@NotNull String name, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont15_61430 extends ContinuationImpl {
         $Cont15_61430(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deleteCuboid((String)null, (Continuation)this);
            }
               }

      $Cont15_61430 $continuation;
      if ($completion instanceof $Cont15_61430 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont15_61430((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = name;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  name = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  name = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final String captured_name_3221 = name;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_name_3221;
                           Throwable var4 = null;

                           Integer var23;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM cuboids WHERE name = ?");
                              Throwable var8 = null;

                              int var24;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3);
                                 var24 = ps.executeUpdate();
                              } catch (Throwable var19) {
                                 var8 = var19;
                                 throw sneakyThrow(var19);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var23 = Boxing.boxInt(var24);
                           } catch (Throwable var21) {
                              var4 = var21;
                              throw sneakyThrow(var21);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var23;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(name);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countCuboids() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM cuboids");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @NotNull
   public List<Booster> loadAllBoosters() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      List var13;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         List var12;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT * FROM boosters");
            List list = (List)(new ArrayList());

            while(rs.next()) {
               UUID var10002 = UUID.fromString(rs.getString("uuid"));
               Intrinsics.checkNotNullExpressionValue(var10002, "fromString(...)");
               Booster b = new Booster(var10002);
               b.setActive(rs.getBoolean("active"));
               b.setEnd(rs.getLong("end"));
               b.setMultiplier(rs.getInt("multiplier"));
               list.add(b);
            }

            var12 = list;
         } catch (Throwable var22) {
            var6 = var22;
            throw sneakyThrow(var22);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var13 = var12;
      } catch (Throwable var24) {
         var2 = var24;
         throw sneakyThrow(var24);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var13;
   }

   @Nullable
   public Object saveBooster(@NotNull Booster booster, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont16_47354 extends ContinuationImpl {
         $Cont16_47354(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.saveBooster((Booster)null, (Continuation)this);
            }
               }

      $Cont16_47354 $continuation;
      if ($completion instanceof $Cont16_47354 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont16_47354((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = booster;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  booster = (Booster)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  booster = (Booster)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final Booster captured_booster_3470 = booster;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Booster var4 = captured_booster_3470;
                           Throwable var5 = null;

                           Integer var25;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO boosters (uuid, active, end, multiplier) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE active=VALUES(active), end=VALUES(end), multiplier=VALUES(multiplier)" : "INSERT INTO boosters (uuid, active, end, multiplier) VALUES (?, ?, ?, ?) ON CONFLICT(uuid) DO UPDATE SET active=excluded.active, end=excluded.end, multiplier=excluded.multiplier";
                              AutoCloseable var9 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var10 = null;

                              int var26;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var9;
                                 int var12 = 0;
                                 ps.setString(1, var4.getUuid().toString());
                                 ps.setBoolean(2, var4.getActive());
                                 ps.setLong(3, var4.getEnd());
                                 ps.setInt(4, var4.getMultiplier());
                                 var26 = ps.executeUpdate();
                              } catch (Throwable var21) {
                                 var10 = var21;
                                 throw sneakyThrow(var21);
                              } finally {
                                 AutoCloseableKt.closeFinally(var9, var10);
                              }

                              var25 = Boxing.boxInt(var26);
                           } catch (Throwable var23) {
                              var5 = var23;
                              throw sneakyThrow(var23);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var25;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(booster);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   private final void loadSellHistoryFor(UUID uuid, Profile profile) {
      AutoCloseable var3 = (AutoCloseable)this.sql.getConnection();
      Throwable var4 = null;

      try {
         Connection conn = (Connection)var3;
         int var6 = 0;
         AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("SELECT material, amount, price FROM sell_history WHERE uuid = ?");
         Throwable var8 = null;

         try {
            PreparedStatement ps = (PreparedStatement)var7;
            int var10 = 0;
            ps.setString(1, uuid.toString());
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
               String mat = rs.getString("material");
               int amount = rs.getInt("amount");
               double price = rs.getDouble("price");
               Document $this$loadSellHistoryFor_u24lambda_u240_u240_u240 = new Document();
               int var18 = 0;
               $this$loadSellHistoryFor_u24lambda_u240_u240_u240.append("amount", amount);
               $this$loadSellHistoryFor_u24lambda_u240_u240_u240.append("price", price);
               profile.getSellHistory().getSoldItems().put(mat, $this$loadSellHistoryFor_u24lambda_u240_u240_u240);
            }

            Unit var33 = Unit.INSTANCE;
         } catch (Throwable var28) {
            var8 = var28;
            throw sneakyThrow(var28);
         } finally {
            AutoCloseableKt.closeFinally(var7, var8);
         }

         Unit var32 = Unit.INSTANCE;
      } catch (Throwable var30) {
         var4 = var30;
         throw sneakyThrow(var30);
      } finally {
         AutoCloseableKt.closeFinally(var3, var4);
      }

   }

   @Nullable
   public Object deleteBooster(@NotNull UUID uuid, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont17_52813 extends ContinuationImpl {
         $Cont17_52813(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deleteBooster((UUID)null, (Continuation)this);
            }
               }

      $Cont17_52813 $continuation;
      if ($completion instanceof $Cont17_52813 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont17_52813((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = uuid;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  uuid = (UUID)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final UUID captured_uuid_3686 = uuid;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           UUID var3 = captured_uuid_3686;
                           Throwable var4 = null;

                           Integer var23;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM boosters WHERE uuid = ?");
                              Throwable var8 = null;

                              int var24;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3.toString());
                                 var24 = ps.executeUpdate();
                              } catch (Throwable var19) {
                                 var8 = var19;
                                 throw sneakyThrow(var19);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var23 = Boxing.boxInt(var24);
                           } catch (Throwable var21) {
                              var4 = var21;
                              throw sneakyThrow(var21);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var23;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(uuid);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countBoosters() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM boosters");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @NotNull
   public List<Portal> loadAllPortals() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      List var12;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         List var11;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT * FROM portals");
            List list = (List)(new ArrayList());

            while(rs.next()) {
               String var10003 = rs.getString("name");
               Intrinsics.checkNotNullExpressionValue(var10003, "getString(...)");
               String var10004 = rs.getString("pos1");
               Intrinsics.checkNotNullExpressionValue(var10004, "getString(...)");
               String var10005 = rs.getString("pos2");
               Intrinsics.checkNotNullExpressionValue(var10005, "getString(...)");
               String var10006 = rs.getString("destination");
               Intrinsics.checkNotNullExpressionValue(var10006, "getString(...)");
               list.add(new Portal(var10003, var10004, var10005, var10006));
            }

            var11 = list;
         } catch (Throwable var21) {
            var6 = var21;
            throw sneakyThrow(var21);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var12 = var11;
      } catch (Throwable var23) {
         var2 = var23;
         throw sneakyThrow(var23);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var12;
   }

   @Nullable
   public Object savePortal(@NotNull Portal portal, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont18_97353 extends ContinuationImpl {
         $Cont18_97353(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.savePortal((Portal)null, (Continuation)this);
            }
               }

      $Cont18_97353 $continuation;
      if ($completion instanceof $Cont18_97353 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont18_97353((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = portal;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  portal = (Portal)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  portal = (Portal)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final Portal captured_portal_3937 = portal;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           SqlAdapter var3 = SqlAdapter.this;
                           Portal var4 = captured_portal_3937;
                           Throwable var5 = null;

                           Integer var25;
                           try {
                              Connection conn = (Connection)var2;
                              int var7 = 0;
                              String upsert = var3.sql.getType() == DatabaseType.MYSQL ? "INSERT INTO portals (name, pos1, pos2, destination) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE pos1=VALUES(pos1), pos2=VALUES(pos2), destination=VALUES(destination)" : "INSERT INTO portals (name, pos1, pos2, destination) VALUES (?, ?, ?, ?) ON CONFLICT(name) DO UPDATE SET pos1=excluded.pos1, pos2=excluded.pos2, destination=excluded.destination";
                              AutoCloseable var9 = (AutoCloseable)conn.prepareStatement(upsert);
                              Throwable var10 = null;

                              int var26;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var9;
                                 int var12 = 0;
                                 ps.setString(1, var4.getName());
                                 ps.setString(2, var4.getPos1());
                                 ps.setString(3, var4.getPos2());
                                 ps.setString(4, var4.getDestination());
                                 var26 = ps.executeUpdate();
                              } catch (Throwable var21) {
                                 var10 = var21;
                                 throw sneakyThrow(var21);
                              } finally {
                                 AutoCloseableKt.closeFinally(var9, var10);
                              }

                              var25 = Boxing.boxInt(var26);
                           } catch (Throwable var23) {
                              var5 = var23;
                              throw sneakyThrow(var23);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var5);
                           }

                           return var25;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(portal);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   @Nullable
   public Object deletePortal(@NotNull String name, @NotNull Continuation<? super Unit> $completion) {
      Object var27 = null;
      class $Cont19_92372 extends ContinuationImpl {
         $Cont19_92372(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            Object L$1;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.deletePortal((String)null, (Continuation)this);
            }
               }

      $Cont19_92372 $continuation;
      if ($completion instanceof $Cont19_92372 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont19_92372((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = name;
                  $continuation.L$1 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  name = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var6 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                  name = (String)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var27 = $result;
                     break label217;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var26 = 0;
               CoroutineContext var28 = (CoroutineContext)Dispatchers.getIO();
               final String captured_name_4108 = name;
               Function2 var30 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           String var3 = captured_name_4108;
                           Throwable var4 = null;

                           Integer var23;
                           try {
                              Connection conn = (Connection)var2;
                              int var6 = 0;
                              AutoCloseable var7 = (AutoCloseable)conn.prepareStatement("DELETE FROM portals WHERE name = ?");
                              Throwable var8 = null;

                              int var24;
                              try {
                                 PreparedStatement ps = (PreparedStatement)var7;
                                 int var10 = 0;
                                 ps.setString(1, var3);
                                 var24 = ps.executeUpdate();
                              } catch (Throwable var19) {
                                 var8 = var19;
                                 throw sneakyThrow(var19);
                              } finally {
                                 AutoCloseableKt.closeFinally(var7, var8);
                              }

                              var23 = Boxing.boxInt(var24);
                           } catch (Throwable var21) {
                              var4 = var21;
                              throw sneakyThrow(var21);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var4);
                           }

                           return var23;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(name);
               $continuation.L$1 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var26;
               $continuation.label = 2;
             var27 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var28, var30, $continuation);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label216;
            }

            if (var27 == var11) {
               return var11;
            }
         }

         try {
            int var7 = ((Number)var27).intValue();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var31 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var8 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var8);
   }

   public int countPortals() {
      AutoCloseable var1 = (AutoCloseable)this.sql.getConnection();
      Throwable var2 = null;

      int var11;
      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         int var10;
         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM portals");
            var10 = rs.next() ? rs.getInt(1) : 0;
         } catch (Throwable var20) {
            var6 = var20;
            throw sneakyThrow(var20);
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }

         var11 = var10;
      } catch (Throwable var22) {
         var2 = var22;
         throw sneakyThrow(var22);
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      return var11;
   }

   @Nullable
   public Object wipeProfiles(@NotNull Continuation<? super Unit> $completion) {
      Object var25 = null;
      class $Cont20_43520 extends ContinuationImpl {
         $Cont20_43520(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.wipeProfiles((Continuation)this);
            }
               }

      $Cont20_43520 $continuation;
      if ($completion instanceof $Cont20_43520 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont20_43520((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var9) {
                     return var9;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var5 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var25 = $result;
                     break label217;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var23 = 0;
               CoroutineContext var26 = (CoroutineContext)Dispatchers.getIO();
               Function2 var28 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           Throwable var3 = null;

                           Integer var34;
                           try {
                              Connection conn = (Connection)var2;
                              int var5 = 0;
                              AutoCloseable var6 = (AutoCloseable)conn.createStatement();
                              Throwable var7 = null;

                              try {
                                 Statement it = (Statement)var6;
                                 int var9 = 0;
                                 int it_4285 = it.executeUpdate("DELETE FROM profiles");
                              } catch (Throwable var30) {
                                 var7 = var30;
                                 throw sneakyThrow(var30);
                              } finally {
                                 AutoCloseableKt.closeFinally(var6, var7);
                              }

                              var6 = (AutoCloseable)conn.createStatement();
                              var7 = null;

                              int var39;
                              try {
                                 Statement it = (Statement)var6;
                                 int var40 = 0;
                                 var39 = it.executeUpdate("DELETE FROM sell_history");
                              } catch (Throwable var28) {
                                 var7 = var28;
                                 throw sneakyThrow(var28);
                              } finally {
                                 AutoCloseableKt.closeFinally(var6, var7);
                              }

                              var34 = Boxing.boxInt(var39);
                           } catch (Throwable var32) {
                              var3 = var32;
                              throw sneakyThrow(var32);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var3);
                           }

                           return var34;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var23;
               $continuation.label = 2;
             var25 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var26, var28, $continuation);
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label216;
            }

            if (var25 == var9) {
               return var9;
            }
         }

         try {
            int var6 = ((Number)var25).intValue();
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var29 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var24 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var24);
   }

   @Nullable
   public Object wipeTeams(@NotNull Continuation<? super Unit> $completion) {
      Object var25 = null;
      class $Cont21_55168 extends ContinuationImpl {
         $Cont21_55168(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.wipeTeams((Continuation)this);
            }
               }

      $Cont21_55168 $continuation;
      if ($completion instanceof $Cont21_55168 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont21_55168((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var9) {
                     return var9;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var5 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var25 = $result;
                     break label217;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var23 = 0;
               CoroutineContext var26 = (CoroutineContext)Dispatchers.getIO();
               Function2 var28 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           Throwable var3 = null;

                           Integer var22;
                           try {
                              Connection conn = (Connection)var2;
                              int var5 = 0;
                              AutoCloseable var6 = (AutoCloseable)conn.createStatement();
                              Throwable var7 = null;

                              int var23;
                              try {
                                 Statement it = (Statement)var6;
                                 int var9 = 0;
                                 var23 = it.executeUpdate("DELETE FROM teams");
                              } catch (Throwable var18) {
                                 var7 = var18;
                                 throw sneakyThrow(var18);
                              } finally {
                                 AutoCloseableKt.closeFinally(var6, var7);
                              }

                              var22 = Boxing.boxInt(var23);
                           } catch (Throwable var20) {
                              var3 = var20;
                              throw sneakyThrow(var20);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var3);
                           }

                           return var22;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var23;
               $continuation.label = 2;
             var25 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var26, var28, $continuation);
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label216;
            }

            if (var25 == var9) {
               return var9;
            }
         }

         try {
            int var6 = ((Number)var25).intValue();
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var29 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var24 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var24);
   }

   @Nullable
   public Object wipeBounties(@NotNull Continuation<? super Unit> $completion) {
      Object var25 = null;
      class $Cont22_81419 extends ContinuationImpl {
         $Cont22_81419(Continuation<Object> c) {
            super(c);
         }

            Object L$0;
            int I$0;
            int I$1;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return SqlAdapter.this.wipeBounties((Continuation)this);
            }
               }

      $Cont22_81419 $continuation;
      if ($completion instanceof $Cont22_81419 $c && ($c.label & Integer.MIN_VALUE) != 0) {
         $c.label -= Integer.MIN_VALUE;
         $continuation = $c;
      } else {
         $continuation = new $Cont22_81419((Continuation)$completion);
      }

      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      Throwable var10000;
      label216: {
         label217: {
            Object $result = $continuation.result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int $i$f$withLock;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$withLock_u24default$iv = dbLock;
                  owner$iv = null;
                  $i$f$withLock = 0;
                  $continuation.L$0 = $this$withLock_u24default$iv;
                  $continuation.I$0 = $i$f$withLock;
                  $continuation.label = 1;
                  if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == var9) {
                     return var9;
                  }
                  break;
               case 1:
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  int var5 = $continuation.I$1;
                  $i$f$withLock = $continuation.I$0;
                  owner$iv = null;
                  $this$withLock_u24default$iv = (Mutex)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                   var25 = $result;
                     break label217;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var10001 = false;
                     break label216;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               int var23 = 0;
               CoroutineContext var26 = (CoroutineContext)Dispatchers.getIO();
               Function2 var28 = new SuspendFn2<Integer>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     try {
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           AutoCloseable var2 = (AutoCloseable)SqlAdapter.this.sql.getConnection();
                           Throwable var3 = null;

                           Integer var22;
                           try {
                              Connection conn = (Connection)var2;
                              int var5 = 0;
                              AutoCloseable var6 = (AutoCloseable)conn.createStatement();
                              Throwable var7 = null;

                              int var23;
                              try {
                                 Statement it = (Statement)var6;
                                 int var9 = 0;
                                 var23 = it.executeUpdate("DELETE FROM bounties");
                              } catch (Throwable var18) {
                                 var7 = var18;
                                 throw sneakyThrow(var18);
                              } finally {
                                 AutoCloseableKt.closeFinally(var6, var7);
                              }

                              var22 = Boxing.boxInt(var23);
                           } catch (Throwable var20) {
                              var3 = var20;
                              throw sneakyThrow(var20);
                           } finally {
                              AutoCloseableKt.closeFinally(var2, var3);
                           }

                           return var22;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  } catch (Exception e) { if (e instanceof RuntimeException) { throw (RuntimeException) e; } throw new IllegalStateException("SQL coroutine operation failed", e); }
                  }
               };
               $continuation.L$0 = $this$withLock_u24default$iv;
               $continuation.I$0 = $i$f$withLock;
               $continuation.I$1 = var23;
               $continuation.label = 2;
             var25 = com.zuq3r.core.economy.utils.KtDefaults.withContext(var26, var28, $continuation);
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label216;
            }

            if (var25 == var9) {
               return var9;
            }
         }

         try {
            int var6 = ((Number)var25).intValue();
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var29 = false;
            break label216;
         }

         $this$withLock_u24default$iv.unlock(owner$iv);
         return Unit.INSTANCE;
      }

      Throwable var24 = var10000;
      $this$withLock_u24default$iv.unlock(owner$iv);
      throw sneakyThrow(var24);
   }

   private Profile rsToProfile(ResultSet rs) {
      try {
      UUID var10002 = UUID.fromString(rs.getString("uuid"));
      Intrinsics.checkNotNullExpressionValue(var10002, "fromString(...)");
      Profile p = new Profile(var10002);
      String var10001 = rs.getString("username");
      if (var10001 == null) {
         var10001 = "";
      }

      p.setUsername(var10001);
      p.setShards(rs.getInt("shards"));
      p.setMoney(rs.getDouble("money"));
      p.setPlaytime(rs.getInt("playtime"));
      p.setKills(rs.getInt("kills"));
      p.setDeaths(rs.getInt("deaths"));
      p.setKillStreak(rs.getInt("killStreak"));
      p.setHighestKillStreak(rs.getInt("highestKillStreak"));
      p.setBlocksPlaced(rs.getInt("blocksPlaced"));
      p.setBlocksBroken(rs.getInt("blocksBroken"));
      p.setMobsKilled(rs.getInt("mobsKilled"));
      p.setMoneySpent(rs.getDouble("moneySpent"));
      p.setMoneyMade(rs.getDouble("moneyMade"));
      ProfileHomes var10000 = p.getHomes();
      var10001 = rs.getString("home1");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome1(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home2");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome2(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home3");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome3(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home4");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome4(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home5");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome5(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home6");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome6(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home7");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome7(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home8");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome8(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home9");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome9(var10001);
      var10000 = p.getHomes();
      var10001 = rs.getString("home10");
      if (var10001 == null) {
         var10001 = "";
      }

      var10000.setHome10(var10001);
      p.getSettings().setShowScoreboard(rs.getBoolean("showScoreboard"));
      p.getSettings().setClearEntitiesMessages(rs.getBoolean("clearEntitiesMessages"));
      p.getSettings().setLunarTeammates(rs.getBoolean("lunarTeammates"));
      p.getSettings().setChainmailOnRespawn(rs.getBoolean("chainmailOnRespawn"));
      p.getSettings().setHotbarMessages(rs.getBoolean("hotbarMessages"));
      p.getSettings().setTeamInvites(rs.getBoolean("teamInvites"));
      p.getSettings().setTpaRequests(rs.getBoolean("tpaRequests"));
      p.getSettings().setTpaConfirmMenus(rs.getBoolean("tpaConfirmMenus"));
      p.getSettings().setTpaHereRequests(rs.getBoolean("tpaHereRequests"));
      p.getSettings().setPayAlerts(rs.getBoolean("payAlerts"));
      p.getSettings().setBountyAlerts(rs.getBoolean("bountyAlerts"));
      p.getSettings().setPayments(rs.getBoolean("payments"));
      p.getSettings().setDisableMobSpawn(rs.getBoolean("disableMobSpawn"));
      p.getSettings().setDisablePhantomSpawn(rs.getBoolean("disablePhantomSpawn"));
      p.getSettings().setPayConfirmMenus(rs.getBoolean("payConfirmMenus"));
      p.getSettings().setTpAuto(rs.getBoolean("tpAuto"));
      p.getSettings().setTotemParticles(rs.getBoolean("totemParticles"));
      p.getSettings().setFastCrystals(rs.getBoolean("fastCrystals"));
      p.getSettings().setWorthDisplay(rs.getBoolean("worthDisplay"));
      p.getSettings().setNightVision(rs.getBoolean("nightVision"));
      p.getSettings().setDestroyPearlOnDeath(rs.getBoolean("destroyPearlOnDeath"));
      p.getSettings().setRandomizedCoords(rs.getBoolean("randomizedCoords"));
      var10001 = rs.getString("skinTexture");
      if (var10001 == null) {
         var10001 = "";
      }

      p.setSkinTexture(var10001);
      var10001 = rs.getString("skinSignature");
      if (var10001 == null) {
         var10001 = "";
      }

      p.setSkinSignature(var10001);
      String soldJson = rs.getString("sellHistory");
      if (soldJson != null) {
         Type type = (new TypeToken<Map<String, ? extends Object>>() {
         }).getType();
         Map var25 = (Map)this.gson.fromJson(soldJson, type);
         if (var25 == null) {
            var25 = MapsKt.emptyMap();
         }

         Map map = var25;
         int $i$f$forEach = 0;

         for(Map.Entry element$iv : (Iterable<Map.Entry>)(Iterable)map.entrySet()) {
            int var11 = 0;
            String k = (String)element$iv.getKey();
            Object v = element$iv.getValue();
         }
      }

      String progressJson = rs.getString("progress");
      if (progressJson != null) {
         Type type = (new TypeToken<Map<String, ? extends ProgressData>>() {
         }).getType();
         Map var26 = (Map)this.gson.fromJson(progressJson, type);
         if (var26 == null) {
            var26 = MapsKt.emptyMap();
         }

         Map stats = var26;
         p.getStats().putAll(stats);
      }

      return p;
      } catch (java.sql.SQLException e) { throw new IllegalStateException("Failed to read profile from SQL result", e); }
   }

   private final Set<UUID> fromJsonUUIDSet(String json) {
      CharSequence var2 = (CharSequence)json;
      if (var2 == null || StringsKt.isBlank(var2)) {
         return SetsKt.emptySet();
      } else {
         Type type = (new TypeToken<List<? extends String>>() {
         }).getType();
         List var10000 = (List)this.gson.fromJson(json, type);
         if (var10000 == null) {
            var10000 = CollectionsKt.emptyList();
         }

         List list = var10000;
         Iterable $this$mapNotNull$iv = (Iterable)list;
         int $i$f$mapNotNull = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$mapNotNullTo = 0;
         int $i$f$forEach = 0;

         for(Object element$iv$iv$iv : $this$mapNotNull$iv) {
            int var14 = 0;
            String it = (String)element$iv$iv$iv;
            int var16 = 0;
            SqlAdapter var17 = this;

            Object $this$fromJsonUUIDSet_u24lambda_u240_u240;
            try {
               Result.Companion var26 = Result.Companion;
               int var19 = 0;
               $this$fromJsonUUIDSet_u24lambda_u240_u240 = UUID.fromString(it);
            } catch (Throwable var22) {
               Result.Companion var25 = Result.Companion;
               $this$fromJsonUUIDSet_u24lambda_u240_u240 = ResultKt.createFailure(var22);
            }

            UUID var27 = (UUID)(com.zuq3r.core.economy.utils.KtDefaults.isFailure($this$fromJsonUUIDSet_u24lambda_u240_u240) ? null : $this$fromJsonUUIDSet_u24lambda_u240_u240);
            if (var27 != null) {
               Object it$iv$iv = var27;
               int var21 = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         return CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
      }
   }

   private static final CharSequence placeholders$lambda$0(int it) {
      return (CharSequence)"?";
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"},
      d2 = {"Lcom/zuq3r/core/economy/databases/SqlAdapter$Companion;", "", "<init>", "()V", "dbLock", "Lkotlinx/coroutines/sync/Mutex;", "Economy"}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException sneakyThrow(Throwable t) throws T { throw (T)t; }

}
