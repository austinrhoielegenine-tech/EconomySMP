package com.zuq3r.core.economy.databases;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoIterable;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.portal.Portal;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileHomes;
import com.zuq3r.core.economy.data.profile.ProfileSettings;
import com.zuq3r.core.economy.data.profile.ProgressData;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.warp.Warp;
import com.zuq3r.core.economy.utils.DebugUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0018\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001aH\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000eH\u0002J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0016H\u0016J\u0016\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020%H\u0096@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010+\u001a\u00020\u001aH\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0016H\u0016J\u0016\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020-H\u0096@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u00103\u001a\u00020\u001aH\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0016H\u0016J\u0016\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u000205H\u0096@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010:\u001a\u00020\u001aH\u0016J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0016H\u0016J\u0016\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020<H\u0096@¢\u0006\u0002\u0010?J\u0016\u0010@\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010A\u001a\u00020\u001aH\u0016J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0016H\u0016J\u0016\u0010D\u001a\u00020\u00112\u0006\u0010E\u001a\u00020CH\u0096@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\b\u0010H\u001a\u00020\u001aH\u0016J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u0016H\u0016J\u0016\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020JH\u0096@¢\u0006\u0002\u0010MJ\u0016\u0010N\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010O\u001a\u00020\u001aH\u0016J\u000e\u0010P\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010QJ\u000e\u0010R\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010QJ\u000e\u0010S\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010QR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"},
   d2 = {"Lcom/zuq3r/core/economy/databases/MongoAdapter;", "Lcom/zuq3r/core/economy/databases/DatabaseAdapter;", "handler", "Lcom/zuq3r/core/economy/databases/MongoHandler;", "<init>", "(Lcom/zuq3r/core/economy/databases/MongoHandler;)V", "loadProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStatsOnly", "playerExistsByUsername", "username", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "", "profile", "(Lcom/zuq3r/core/economy/data/profile/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProfile", "getLeaderboard", "", "Lcom/zuq3r/core/economy/databases/LeaderboardEntry;", "field", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRank", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countProfiles", "getNestedValue", "", "document", "Lorg/bson/Document;", "path", "loadAllTeams", "Lcom/zuq3r/core/economy/data/team/Team;", "saveTeam", "team", "(Lcom/zuq3r/core/economy/data/team/Team;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTeam", "id", "countTeams", "loadAllWarps", "Lcom/zuq3r/core/economy/data/warp/Warp;", "saveWarp", "warp", "(Lcom/zuq3r/core/economy/data/warp/Warp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWarp", "name", "countWarps", "loadAllBounties", "Lcom/zuq3r/core/economy/data/bounty/Bounty;", "saveBounty", "bounty", "(Lcom/zuq3r/core/economy/data/bounty/Bounty;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBounty", "countBounties", "loadAllCuboids", "Lcom/zuq3r/core/economy/data/cuboid/Cuboid;", "saveCuboid", "cuboid", "(Lcom/zuq3r/core/economy/data/cuboid/Cuboid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCuboid", "countCuboids", "loadAllBoosters", "Lcom/zuq3r/core/economy/data/booster/Booster;", "saveBooster", "booster", "(Lcom/zuq3r/core/economy/data/booster/Booster;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBooster", "countBoosters", "loadAllPortals", "Lcom/zuq3r/core/economy/data/portal/Portal;", "savePortal", "portal", "(Lcom/zuq3r/core/economy/data/portal/Portal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePortal", "countPortals", "wipeProfiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wipeTeams", "wipeBounties", "Economy"}
)
@SourceDebugExtension({"SMAP\nMongoAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MongoAdapter.kt\ncom/zuq3r/core/economy/databases/MongoAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,551:1\n216#2,2:552\n216#2,2:554\n1563#3:556\n1634#3,3:557\n1563#3:560\n1634#3,3:561\n1563#3:564\n1634#3,3:565\n1563#3:568\n1634#3,3:569\n1563#3:572\n1634#3,3:573\n1563#3:576\n1634#3,3:577\n808#3,11:581\n1869#3,2:592\n808#3,11:594\n1869#3,2:605\n808#3,11:607\n1869#3,2:618\n808#3,11:620\n1869#3,2:631\n808#3,11:633\n1869#3,2:644\n808#3,11:646\n1869#3,2:657\n1#4:580\n*S KotlinDebug\n*F\n+ 1 MongoAdapter.kt\ncom/zuq3r/core/economy/databases/MongoAdapter\n*L\n209#1:552,2\n215#1:554,2\n325#1:556\n325#1:557,3\n326#1:560\n326#1:561,3\n327#1:564\n327#1:565,3\n328#1:568\n328#1:569,3\n329#1:572\n329#1:573,3\n330#1:576\n330#1:577,3\n293#1:581,11\n293#1:592,2\n296#1:594,11\n296#1:605,2\n299#1:607,11\n299#1:618,2\n302#1:620,11\n302#1:631,2\n305#1:633,11\n305#1:644,2\n308#1:646,11\n308#1:657,2\n*E\n"})
public final class MongoAdapter implements DatabaseAdapter {
   @NotNull
   private final MongoHandler handler;

   public MongoAdapter(@NotNull MongoHandler handler) {
      Intrinsics.checkNotNullParameter(handler, "handler");
      super();
      this.handler = handler;
   }

   @Nullable
   public Object loadProfile(@NotNull final UUID uuid, @NotNull Continuation<? super Profile> $completion) {
      DebugUtils.INSTANCE.logDebug("MONGO", "Querying profile for " + uuid);
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Profile>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         private Object L$0;

         public final Object invokeSuspend(Object $result) {
            CoroutineScope var2 = (CoroutineScope)this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  FindIterable var10000 = MongoAdapter.this.handler.getProfileCollection().find(Filters.eq("uuid", uuid.toString()));
                  Intrinsics.checkNotNullExpressionValue(var10000, "find(...)");
                  Document var34 = (Document)CollectionsKt.firstOrNull((Iterable)var10000);
                  if (var34 == null) {
                     UUID var6 = uuid;
                     int var26 = 0;
                     DebugUtils.INSTANCE.logDebug("MONGO", "No document found in MongoDB for " + var6);
                     return null;
                  }

                  Document doc = var34;
                  DebugUtils.INSTANCE.logDebug("MONGO", "Document found for " + uuid + ", parsing...");
                  Profile profile = new Profile(uuid);
                  String var10001 = doc.getString("username");
                  if (var10001 == null) {
                     var10001 = "";
                  }

                  profile.setUsername(var10001);
                  var10001 = doc.getString("skinTexture");
                  if (var10001 == null) {
                     var10001 = "";
                  }

                  profile.setSkinTexture(var10001);
                  var10001 = doc.getString("skinSignature");
                  if (var10001 == null) {
                     var10001 = "";
                  }

                  profile.setSkinSignature(var10001);
                  Integer var74 = doc.getInteger("shards");
                  profile.setShards(var74 != null ? var74 : 0);
                  Double var75 = doc.getDouble("money");
                  profile.setMoney(var75 != null ? var75 : profile.getMoney());
                  Integer var76 = doc.getInteger("playtime");
                  profile.setPlaytime(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("kills");
                  profile.setKills(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("deaths");
                  profile.setDeaths(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("killStreak");
                  profile.setKillStreak(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("highestKillStreak");
                  profile.setHighestKillStreak(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("blocksPlaced");
                  profile.setBlocksPlaced(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("blocksBroken");
                  profile.setBlocksBroken(var76 != null ? var76 : 0);
                  var76 = doc.getInteger("mobsKilled");
                  profile.setMobsKilled(var76 != null ? var76 : 0);
                  Double var84 = doc.getDouble("moneySpent");
                  profile.setMoneySpent(var84 != null ? var84 : (double)0.0F);
                  var84 = doc.getDouble("moneyMade");
                  profile.setMoneyMade(var84 != null ? var84 : (double)0.0F);
                  var34 = (Document)doc.get("homes", Document.class);
                  if (var34 != null) {
                     Document homes = var34;
                     int var8 = 0;
                     ProfileHomes var36 = profile.getHomes();
                     String var86 = homes.getString("home1");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome1(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home2");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome2(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home3");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome3(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home4");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome4(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home5");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome5(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home6");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome6(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home7");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome7(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home8");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome8(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home9");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome9(var86);
                     var36 = profile.getHomes();
                     var86 = homes.getString("home10");
                     if (var86 == null) {
                        var86 = "";
                     }

                     var36.setHome10(var86);
                  }

                  var34 = (Document)doc.get("settings", Document.class);
                  if (var34 != null) {
                     Document settings = var34;
                     int var23 = 0;
                     ProfileSettings var47 = profile.getSettings();
                     Boolean var96 = settings.getBoolean("showScoreboard");
                     var47.setShowScoreboard(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("clearEntitiesMessages");
                     var47.setClearEntitiesMessages(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("lunarTeammates");
                     var47.setLunarTeammates(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("chainmailOnRespawn");
                     var47.setChainmailOnRespawn(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("hotbarMessages");
                     var47.setHotbarMessages(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("teamInvites");
                     var47.setTeamInvites(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("tpaRequests");
                     var47.setTpaRequests(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("tpaConfirmMenus");
                     var47.setTpaConfirmMenus(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("tpaHereRequests");
                     var47.setTpaHereRequests(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("payAlerts");
                     var47.setPayAlerts(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("bountyAlerts");
                     var47.setBountyAlerts(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("payments");
                     var47.setPayments(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("disableMobSpawn");
                     var47.setDisableMobSpawn(var96 != null ? var96 : false);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("disablePhantomSpawn");
                     var47.setDisablePhantomSpawn(var96 != null ? var96 : false);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("payConfirmMenus");
                     var47.setPayConfirmMenus(var96 != null ? var96 : false);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("tpAuto");
                     var47.setTpAuto(var96 != null ? var96 : false);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("totemParticles");
                     var47.setTotemParticles(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("fastCrystals");
                     var47.setFastCrystals(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("worthDisplay");
                     var47.setWorthDisplay(var96 != null ? var96 : true);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("nightVision");
                     var47.setNightVision(var96 != null ? var96 : false);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("destroyPearlOnDeath");
                     var47.setDestroyPearlOnDeath(var96 != null ? var96 : false);
                     var47 = profile.getSettings();
                     var96 = settings.getBoolean("randomizedCoords");
                     var47.setRandomizedCoords(var96 != null ? var96 : false);
                  }

                  var34 = (Document)doc.get("sellHistory", Document.class);
                  if (var34 != null) {
                     Document sold = var34;
                     int var24 = 0;
                     Map $this$forEach$iv = (Map)sold;
                     int $i$f$forEach = 0;

                     for(Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                        int var14 = 0;
                        String material = (String)element$iv.getKey();
                        Object data = element$iv.getValue();
                        Map var70 = profile.getSellHistory().getSoldItems();
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type org.bson.Document");
                        var70.put(material, (Document)data);
                     }
                  }

                  var34 = (Document)doc.get("progress", Document.class);
                  if (var34 != null) {
                     Document progress = var34;
                     int var25 = 0;
                     Map $this$forEach$iv = (Map)progress;
                     int $i$f$forEach = 0;

                     for(Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                        int var31 = 0;
                        String key = (String)element$iv.getKey();
                        Object value = element$iv.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type org.bson.Document");
                        Document d = (Document)value;
                        Map var18 = profile.getStats();
                        Integer var10002 = d.getInteger("currentLevel");
                        int var118 = var10002 != null ? var10002 : 0;
                        Double var10003 = d.getDouble("earned");
                        ProgressData var19 = new ProgressData(var118, var10003 != null ? var10003 : (double)0.0F);
                        var18.put(key, var19);
                     }
                  }

                  return profile;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Profile> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public Object loadStatsOnly(@NotNull final UUID uuid, @NotNull Continuation<? super Profile> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Profile>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  FindIterable var10000 = MongoAdapter.this.handler.getProfileCollection().find(Filters.eq("uuid", uuid.toString()));
                  Intrinsics.checkNotNullExpressionValue(var10000, "find(...)");
                  Document var6 = (Document)CollectionsKt.firstOrNull((Iterable)var10000);
                  if (var6 == null) {
                     return null;
                  }

                  Document doc = var6;
                  Profile $this$invokeSuspend_u24lambda_u240 = new Profile(uuid);
                  int var5 = 0;
                  String var10001 = doc.getString("username");
                  if (var10001 == null) {
                     var10001 = "";
                  }

                  $this$invokeSuspend_u24lambda_u240.setUsername(var10001);
                  Integer var7 = doc.getInteger("shards");
                  $this$invokeSuspend_u24lambda_u240.setShards(var7 != null ? var7 : 0);
                  Double var8 = doc.getDouble("money");
                  $this$invokeSuspend_u24lambda_u240.setMoney(var8 != null ? var8 : (double)0.0F);
                  Integer var9 = doc.getInteger("playtime");
                  $this$invokeSuspend_u24lambda_u240.setPlaytime(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("kills");
                  $this$invokeSuspend_u24lambda_u240.setKills(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("deaths");
                  $this$invokeSuspend_u24lambda_u240.setDeaths(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("killStreak");
                  $this$invokeSuspend_u24lambda_u240.setKillStreak(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("highestKillStreak");
                  $this$invokeSuspend_u24lambda_u240.setHighestKillStreak(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("blocksPlaced");
                  $this$invokeSuspend_u24lambda_u240.setBlocksPlaced(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("blocksBroken");
                  $this$invokeSuspend_u24lambda_u240.setBlocksBroken(var9 != null ? var9 : 0);
                  var9 = doc.getInteger("mobsKilled");
                  $this$invokeSuspend_u24lambda_u240.setMobsKilled(var9 != null ? var9 : 0);
                  Double var17 = doc.getDouble("moneySpent");
                  $this$invokeSuspend_u24lambda_u240.setMoneySpent(var17 != null ? var17 : (double)0.0F);
                  var17 = doc.getDouble("moneyMade");
                  $this$invokeSuspend_u24lambda_u240.setMoneyMade(var17 != null ? var17 : (double)0.0F);
                  return $this$invokeSuspend_u24lambda_u240;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Profile> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public Object playerExistsByUsername(@NotNull final String username, @NotNull Continuation<? super UUID> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UUID>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  FindIterable var10000 = MongoAdapter.this.handler.getProfileCollection().find(Filters.regex("username", "^" + username + "$", "i"));
                  Intrinsics.checkNotNullExpressionValue(var10000, "find(...)");
                  Document doc = (Document)CollectionsKt.firstOrNull((Iterable)var10000);
                  UUID var6;
                  if (doc != null) {
                     String var5 = doc.getString("uuid");
                     if (var5 != null) {
                        String it = var5;
                        int var4 = 0;
                        var6 = UUID.fromString(it);
                        return var6;
                     }
                  }

                  var6 = null;
                  return var6;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UUID> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public Object saveProfile(@NotNull final Profile profile, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$saveProfile_u24lambda_u240 = new Document();
      int $this$saveProfile_u24lambda_u242 = 0;
      $this$saveProfile_u24lambda_u240.append("uuid", profile.getUuid().toString());
      $this$saveProfile_u24lambda_u240.append("username", profile.getUsername());
      $this$saveProfile_u24lambda_u240.append("shards", Boxing.boxInt(profile.getShards()));
      $this$saveProfile_u24lambda_u240.append("money", Boxing.boxDouble(profile.getMoney()));
      $this$saveProfile_u24lambda_u240.append("playtime", Boxing.boxInt(profile.getPlaytime()));
      $this$saveProfile_u24lambda_u240.append("kills", Boxing.boxInt(profile.getKills()));
      $this$saveProfile_u24lambda_u240.append("deaths", Boxing.boxInt(profile.getDeaths()));
      $this$saveProfile_u24lambda_u240.append("killStreak", Boxing.boxInt(profile.getKillStreak()));
      $this$saveProfile_u24lambda_u240.append("highestKillStreak", Boxing.boxInt(profile.getHighestKillStreak()));
      $this$saveProfile_u24lambda_u240.append("blocksPlaced", Boxing.boxInt(profile.getBlocksPlaced()));
      $this$saveProfile_u24lambda_u240.append("blocksBroken", Boxing.boxInt(profile.getBlocksBroken()));
      $this$saveProfile_u24lambda_u240.append("mobsKilled", Boxing.boxInt(profile.getMobsKilled()));
      $this$saveProfile_u24lambda_u240.append("moneySpent", Boxing.boxDouble(profile.getMoneySpent()));
      $this$saveProfile_u24lambda_u240.append("moneyMade", Boxing.boxDouble(profile.getMoneyMade()));
      $this$saveProfile_u24lambda_u240.append("skinTexture", profile.getSkinTexture());
      $this$saveProfile_u24lambda_u240.append("skinSignature", profile.getSkinSignature());
      Document $this$saveProfile_u24lambda_u240 = new Document();
      int soldItems = 0;
      $this$saveProfile_u24lambda_u240.append("home1", profile.getHomes().getHome1());
      $this$saveProfile_u24lambda_u240.append("home2", profile.getHomes().getHome2());
      $this$saveProfile_u24lambda_u240.append("home3", profile.getHomes().getHome3());
      $this$saveProfile_u24lambda_u240.append("home4", profile.getHomes().getHome4());
      $this$saveProfile_u24lambda_u240.append("home5", profile.getHomes().getHome5());
      $this$saveProfile_u24lambda_u240.append("home6", profile.getHomes().getHome6());
      $this$saveProfile_u24lambda_u240.append("home7", profile.getHomes().getHome7());
      $this$saveProfile_u24lambda_u240.append("home8", profile.getHomes().getHome8());
      $this$saveProfile_u24lambda_u240.append("home9", profile.getHomes().getHome9());
      $this$saveProfile_u24lambda_u240.append("home10", profile.getHomes().getHome10());
      Document $this$saveProfile_u24lambda_u241 = new Document();
      int progressDoc = 0;
      $this$saveProfile_u24lambda_u241.append("showScoreboard", Boxing.boxBoolean(profile.getSettings().getShowScoreboard()));
      $this$saveProfile_u24lambda_u241.append("clearEntitiesMessages", Boxing.boxBoolean(profile.getSettings().getClearEntitiesMessages()));
      $this$saveProfile_u24lambda_u241.append("lunarTeammates", Boxing.boxBoolean(profile.getSettings().getLunarTeammates()));
      $this$saveProfile_u24lambda_u241.append("chainmailOnRespawn", Boxing.boxBoolean(profile.getSettings().getChainmailOnRespawn()));
      $this$saveProfile_u24lambda_u241.append("hotbarMessages", Boxing.boxBoolean(profile.getSettings().getHotbarMessages()));
      $this$saveProfile_u24lambda_u241.append("teamInvites", Boxing.boxBoolean(profile.getSettings().getTeamInvites()));
      $this$saveProfile_u24lambda_u241.append("tpaRequests", Boxing.boxBoolean(profile.getSettings().getTpaRequests()));
      $this$saveProfile_u24lambda_u241.append("tpaConfirmMenus", Boxing.boxBoolean(profile.getSettings().getTpaConfirmMenus()));
      $this$saveProfile_u24lambda_u241.append("tpaHereRequests", Boxing.boxBoolean(profile.getSettings().getTpaHereRequests()));
      $this$saveProfile_u24lambda_u241.append("payAlerts", Boxing.boxBoolean(profile.getSettings().getPayAlerts()));
      $this$saveProfile_u24lambda_u241.append("bountyAlerts", Boxing.boxBoolean(profile.getSettings().getBountyAlerts()));
      $this$saveProfile_u24lambda_u241.append("payments", Boxing.boxBoolean(profile.getSettings().getPayments()));
      $this$saveProfile_u24lambda_u241.append("disableMobSpawn", Boxing.boxBoolean(profile.getSettings().getDisableMobSpawn()));
      $this$saveProfile_u24lambda_u241.append("disablePhantomSpawn", Boxing.boxBoolean(profile.getSettings().getDisablePhantomSpawn()));
      $this$saveProfile_u24lambda_u241.append("payConfirmMenus", Boxing.boxBoolean(profile.getSettings().getPayConfirmMenus()));
      $this$saveProfile_u24lambda_u241.append("tpAuto", Boxing.boxBoolean(profile.getSettings().getTpAuto()));
      $this$saveProfile_u24lambda_u241.append("totemParticles", Boxing.boxBoolean(profile.getSettings().getTotemParticles()));
      $this$saveProfile_u24lambda_u241.append("fastCrystals", Boxing.boxBoolean(profile.getSettings().getFastCrystals()));
      $this$saveProfile_u24lambda_u241.append("worthDisplay", Boxing.boxBoolean(profile.getSettings().getWorthDisplay()));
      $this$saveProfile_u24lambda_u241.append("nightVision", Boxing.boxBoolean(profile.getSettings().getNightVision()));
      $this$saveProfile_u24lambda_u241.append("destroyPearlOnDeath", Boxing.boxBoolean(profile.getSettings().getDestroyPearlOnDeath()));
      $this$saveProfile_u24lambda_u241.append("randomizedCoords", Boxing.boxBoolean(profile.getSettings().getRandomizedCoords()));
      Document $this$saveProfile_u24lambda_u242 = new Document();
      Document $this$saveProfile_u24lambda_u243 = $this$saveProfile_u24lambda_u242;
      int var9 = 0;
      Map $this$forEach$iv = profile.getSellHistory().getSoldItems();
      int $i$f$forEach = 0;

      for(Map.Entry element$iv : $this$forEach$iv.entrySet()) {
         int var15 = 0;
         String material = (String)element$iv.getKey();
         Document data = (Document)element$iv.getValue();
         $this$saveProfile_u24lambda_u243.append(material, data);
      }

      $this$saveProfile_u24lambda_u243 = new Document();
      Document $this$saveProfile_u24lambda_u244 = $this$saveProfile_u24lambda_u243;
      int var30 = 0;
      Map $this$forEach$iv = profile.getStats();
      int $i$f$forEach = 0;

      for(Map.Entry element$iv : $this$forEach$iv.entrySet()) {
         int var34 = 0;
         String key = (String)element$iv.getKey();
         ProgressData statData = (ProgressData)element$iv.getValue();
         Document var19 = new Document();
         int var23 = 0;
         var19.append("currentLevel", Boxing.boxInt(statData.getCurrentLevel()));
         var19.append("earned", Boxing.boxDouble(statData.getEarned()));
         Unit var24 = Unit.INSTANCE;
         $this$saveProfile_u24lambda_u244.append(key, var19);
      }

      ((Map)$this$saveProfile_u24lambda_u240).put("homes", $this$saveProfile_u24lambda_u240);
      ((Map)$this$saveProfile_u24lambda_u240).put("settings", $this$saveProfile_u24lambda_u241);
      ((Map)$this$saveProfile_u24lambda_u240).put("sellHistory", $this$saveProfile_u24lambda_u242);
      ((Map)$this$saveProfile_u24lambda_u240).put("progress", $this$saveProfile_u24lambda_u243);
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getProfileCollection().replaceOne(Filters.eq("uuid", profile.getUuid().toString()), $this$saveProfile_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deleteProfile(@NotNull final UUID uuid, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getProfileCollection().deleteOne(Filters.eq("uuid", uuid.toString()));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object getLeaderboard(@NotNull String field, int limit, @NotNull Continuation<? super List<LeaderboardEntry>> $completion) {
      String[] var5 = new String[]{field};
      Bson sort = Sorts.descending(var5);
      FindIterable profiles = this.handler.getProfileCollection().find().sort(sort).limit(limit);
      List result = (List)(new ArrayList());
      MongoCursor var10000 = profiles.iterator();
      Intrinsics.checkNotNullExpressionValue(var10000, "iterator(...)");
      MongoCursor var7 = var10000;

      while(var7.hasNext()) {
         Document doc = (Document)var7.next();
         String var13 = doc.getString("uuid");
         if (var13 != null) {
            String uuidString = var13;
            var13 = doc.getString("username");
            if (var13 != null) {
               String name = var13;
               Intrinsics.checkNotNull(doc);
               Object var15 = this.getNestedValue(doc, field);
               if (var15 != null) {
                  Object value = var15;
                  UUID var10003 = UUID.fromString(uuidString);
                  Intrinsics.checkNotNullExpressionValue(var10003, "fromString(...)");
                  result.add(new LeaderboardEntry(var10003, name, value));
               }
            }
         }
      }

      return result;
   }

   @Nullable
   public Object getRank(@NotNull final UUID uuid, @NotNull final String field, @NotNull Continuation<? super Integer> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Integer>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  FindIterable var10000 = MongoAdapter.this.handler.getProfileCollection().find(Filters.eq("uuid", uuid.toString()));
                  Intrinsics.checkNotNullExpressionValue(var10000, "find(...)");
                  Document var4 = (Document)CollectionsKt.firstOrNull((Iterable)var10000);
                  if (var4 == null) {
                     return Boxing.boxInt(-1);
                  } else {
                     Document doc = var4;
                     Object var5 = MongoAdapter.this.getNestedValue(doc, field);
                     if (var5 == null) {
                        return Boxing.boxInt(-1);
                     }

                     Object value = var5;
                     return Boxing.boxInt((int)(MongoAdapter.this.handler.getProfileCollection().countDocuments(Filters.gt(field, value)) + 1L));
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Integer> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   public int countProfiles() {
      return (int)this.handler.getProfileCollection().countDocuments();
   }

   private final Object getNestedValue(Document document, String path) {
      CharSequence var10000 = (CharSequence)path;
      char[] var4 = new char[]{'.'};
      List keys = StringsKt.split$default(var10000, var4, false, 0, 6, (Object)null);
      Object current = document;

      for(String key : keys) {
         current = current instanceof Document ? ((Document)current).get(key) : null;
         if (current == null) {
            break;
         }
      }

      return current;
   }

   @NotNull
   public List<Team> loadAllTeams() {
      MongoIterable var10000 = this.handler.getTeamCollection().find().map(MongoAdapter::loadAllTeams$lambda$0);
      Intrinsics.checkNotNullExpressionValue(var10000, "map(...)");
      return CollectionsKt.toList((Iterable)var10000);
   }

   @Nullable
   public Object saveTeam(@NotNull final Team team, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$saveTeam_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$saveTeam_u24lambda_u240.append("id", team.getId());
      $this$saveTeam_u24lambda_u240.append("name", team.getName());
      UUID var10002 = team.getLeader();
      $this$saveTeam_u24lambda_u240.append("leader", var10002 != null ? var10002.toString() : null);
      $this$saveTeam_u24lambda_u240.append("date", team.getDate());
      $this$saveTeam_u24lambda_u240.append("home", team.getHome());
      $this$saveTeam_u24lambda_u240.append("pvp", Boxing.boxBoolean(team.getPvp()));
      Iterable $this$map$iv = (Iterable)team.getMembers();
      String var8 = "members";
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var18 = 0;
         destination$iv$iv.add(it.toString());
      }

      List var17 = (List)destination$iv$iv;
      $this$saveTeam_u24lambda_u240.append(var8, var17);
      $this$map$iv = (Iterable)team.getMembersEditHome();
      var8 = "membersEditHome";
      $i$f$map = 0;
      destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var64 = 0;
         destination$iv$iv.add(it.toString());
      }

      var17 = (List)destination$iv$iv;
      $this$saveTeam_u24lambda_u240.append(var8, var17);
      $this$map$iv = (Iterable)team.getMembersEditTeammates();
      var8 = "membersEditTeammates";
      $i$f$map = 0;
      destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var65 = 0;
         destination$iv$iv.add(it.toString());
      }

      var17 = (List)destination$iv$iv;
      $this$saveTeam_u24lambda_u240.append(var8, var17);
      $this$map$iv = (Iterable)team.getMembersEditVisitHome();
      var8 = "membersEditVisitHome";
      $i$f$map = 0;
      destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var66 = 0;
         destination$iv$iv.add(it.toString());
      }

      var17 = (List)destination$iv$iv;
      $this$saveTeam_u24lambda_u240.append(var8, var17);
      $this$map$iv = (Iterable)team.getMembersEditPvp();
      var8 = "membersEditPvp";
      $i$f$map = 0;
      destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var67 = 0;
         destination$iv$iv.add(it.toString());
      }

      var17 = (List)destination$iv$iv;
      $this$saveTeam_u24lambda_u240.append(var8, var17);
      $this$map$iv = (Iterable)team.getMembersEditChat();
      var8 = "membersEditChat";
      $i$f$map = 0;
      destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var68 = 0;
         destination$iv$iv.add(it.toString());
      }

      var17 = (List)destination$iv$iv;
      $this$saveTeam_u24lambda_u240.append(var8, var17);
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getTeamCollection().replaceOne(Filters.eq("id", team.getId()), $this$saveTeam_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deleteTeam(@NotNull final String id, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getTeamCollection().deleteOne(Filters.eq("id", id));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   public int countTeams() {
      return (int)this.handler.getTeamCollection().countDocuments();
   }

   @NotNull
   public List<Warp> loadAllWarps() {
      MongoIterable var10000 = this.handler.getWarpCollection().find().map(MongoAdapter::loadAllWarps$lambda$0);
      Intrinsics.checkNotNullExpressionValue(var10000, "map(...)");
      return CollectionsKt.toList((Iterable)var10000);
   }

   @Nullable
   public Object saveWarp(@NotNull final Warp warp, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$saveWarp_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$saveWarp_u24lambda_u240.append("name", warp.getName());
      $this$saveWarp_u24lambda_u240.append("location", warp.getLocation());
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getWarpCollection().replaceOne(Filters.eq("name", warp.getName()), $this$saveWarp_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deleteWarp(@NotNull final String name, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getWarpCollection().deleteOne(Filters.eq("name", name));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   public int countWarps() {
      return (int)this.handler.getWarpCollection().countDocuments();
   }

   @NotNull
   public List<Bounty> loadAllBounties() {
      MongoIterable var10000 = this.handler.getBountyCollection().find().map(MongoAdapter::loadAllBounties$lambda$0);
      Intrinsics.checkNotNullExpressionValue(var10000, "map(...)");
      return CollectionsKt.toList((Iterable)var10000);
   }

   @Nullable
   public Object saveBounty(@NotNull final Bounty bounty, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$saveBounty_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$saveBounty_u24lambda_u240.append("id", bounty.getId());
      $this$saveBounty_u24lambda_u240.append("uuid", bounty.getUuid());
      $this$saveBounty_u24lambda_u240.append("price", Boxing.boxDouble(bounty.getPrice()));
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getBountyCollection().replaceOne(Filters.eq("id", bounty.getId()), $this$saveBounty_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deleteBounty(@NotNull final String id, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getBountyCollection().deleteOne(Filters.eq("id", id));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   public int countBounties() {
      return (int)this.handler.getBountyCollection().countDocuments();
   }

   @NotNull
   public List<Cuboid> loadAllCuboids() {
      MongoIterable var10000 = this.handler.getCuboidCollection().find().map(MongoAdapter::loadAllCuboids$lambda$0);
      Intrinsics.checkNotNullExpressionValue(var10000, "map(...)");
      return CollectionsKt.toList((Iterable)var10000);
   }

   @Nullable
   public Object saveCuboid(@NotNull final Cuboid cuboid, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$saveCuboid_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$saveCuboid_u24lambda_u240.append("name", cuboid.getName());
      $this$saveCuboid_u24lambda_u240.append("pos1", cuboid.getPos1());
      $this$saveCuboid_u24lambda_u240.append("pos2", cuboid.getPos2());
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getCuboidCollection().replaceOne(Filters.eq("name", cuboid.getName()), $this$saveCuboid_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deleteCuboid(@NotNull final String name, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getCuboidCollection().deleteOne(Filters.eq("name", name));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   public int countCuboids() {
      return (int)this.handler.getCuboidCollection().countDocuments();
   }

   @NotNull
   public List<Booster> loadAllBoosters() {
      MongoIterable var10000 = this.handler.getBoosterCollection().find().map(MongoAdapter::loadAllBoosters$lambda$0);
      Intrinsics.checkNotNullExpressionValue(var10000, "map(...)");
      return CollectionsKt.toList((Iterable)var10000);
   }

   @Nullable
   public Object saveBooster(@NotNull final Booster booster, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$saveBooster_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$saveBooster_u24lambda_u240.append("uuid", booster.getUuid().toString());
      $this$saveBooster_u24lambda_u240.append("active", Boxing.boxBoolean(booster.getActive()));
      $this$saveBooster_u24lambda_u240.append("end", Boxing.boxLong(booster.getEnd()));
      $this$saveBooster_u24lambda_u240.append("multiplier", Boxing.boxInt(booster.getMultiplier()));
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getBoosterCollection().replaceOne(Filters.eq("uuid", booster.getUuid().toString()), $this$saveBooster_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deleteBooster(@NotNull final UUID uuid, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getBoosterCollection().deleteOne(Filters.eq("uuid", uuid.toString()));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   public int countBoosters() {
      return (int)this.handler.getBoosterCollection().countDocuments();
   }

   @NotNull
   public List<Portal> loadAllPortals() {
      MongoIterable var10000 = this.handler.getPortalCollection().find().map(MongoAdapter::loadAllPortals$lambda$0);
      Intrinsics.checkNotNullExpressionValue(var10000, "map(...)");
      return CollectionsKt.toList((Iterable)var10000);
   }

   @Nullable
   public Object savePortal(@NotNull final Portal portal, @NotNull Continuation<? super Unit> $completion) {
      final Document $this$savePortal_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$savePortal_u24lambda_u240.append("name", portal.getName());
      $this$savePortal_u24lambda_u240.append("pos1", portal.getPos1());
      $this$savePortal_u24lambda_u240.append("pos2", portal.getPos2());
      $this$savePortal_u24lambda_u240.append("destination", portal.getDestination());
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UpdateResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getPortalCollection().replaceOne(Filters.eq("name", portal.getName()), $this$savePortal_u24lambda_u240, (new ReplaceOptions()).upsert(true));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UpdateResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object deletePortal(@NotNull final String name, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DeleteResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  return MongoAdapter.this.handler.getPortalCollection().deleteOne(Filters.eq("name", name));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DeleteResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   public int countPortals() {
      return (int)this.handler.getPortalCollection().countDocuments();
   }

   @Nullable
   public Object wipeProfiles(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MongoAdapter.this.handler.getProfileCollection().drop();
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object wipeTeams(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MongoAdapter.this.handler.getTeamCollection().drop();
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public Object wipeBounties(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MongoAdapter.this.handler.getBountyCollection().drop();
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   private static final Team loadAllTeams$lambda$0(Document doc) {
      String var10002 = doc.getString("id");
      Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
      Team team = new Team(var10002, (String)null, (UUID)null, (String)null, (String)null, false, (Set)null, (Set)null, (Set)null, (Set)null, (Set)null, (Set)null, 4094, (DefaultConstructorMarker)null);
      team.setName(doc.getString("name"));
      Team var10000 = team;
      String var10001 = doc.getString("leader");
      UUID var95;
      if (var10001 != null) {
         String it = var10001;
         int var4 = 0;
         var95 = UUID.fromString(it);
         var10000 = team;
      } else {
         var95 = null;
      }

      var10000.setLeader(var95);
      team.setDate(doc.getString("date"));
      team.setHome(doc.getString("home"));
      team.setPvp(doc.getBoolean("pvp", false));
      Object var2 = doc.get("members");
      List var83 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance$iv = (Iterable)var83;
         int $i$f$filterIsInstance = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterIsInstanceTo = 0;

         for(Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
         $i$f$filterIsInstance = 0;

         for(Object element$iv : $this$filterIsInstance$iv) {
            String it = (String)element$iv;
            int var67 = 0;
            Set var84 = team.getMembers();
            var95 = UUID.fromString(it);
            Intrinsics.checkNotNullExpressionValue(var95, "fromString(...)");
            var84.add(var95);
         }
      }

      var2 = doc.get("membersEditHome");
      var83 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance$iv = (Iterable)var83;
         int $i$f$filterIsInstance = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterIsInstanceTo = 0;

         for(Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
         $i$f$filterIsInstance = 0;

         for(Object element$iv : $this$filterIsInstance$iv) {
            String it = (String)element$iv;
            int var69 = 0;
            Set var86 = team.getMembersEditHome();
            var95 = UUID.fromString(it);
            Intrinsics.checkNotNullExpressionValue(var95, "fromString(...)");
            var86.add(var95);
         }
      }

      var2 = doc.get("membersEditTeammates");
      var83 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance$iv = (Iterable)var83;
         int $i$f$filterIsInstance = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterIsInstanceTo = 0;

         for(Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
         $i$f$filterIsInstance = 0;

         for(Object element$iv : $this$filterIsInstance$iv) {
            String it = (String)element$iv;
            int var71 = 0;
            Set var88 = team.getMembersEditTeammates();
            var95 = UUID.fromString(it);
            Intrinsics.checkNotNullExpressionValue(var95, "fromString(...)");
            var88.add(var95);
         }
      }

      var2 = doc.get("membersEditVisitHome");
      var83 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance$iv = (Iterable)var83;
         int $i$f$filterIsInstance = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterIsInstanceTo = 0;

         for(Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
         $i$f$filterIsInstance = 0;

         for(Object element$iv : $this$filterIsInstance$iv) {
            String it = (String)element$iv;
            int var73 = 0;
            Set var90 = team.getMembersEditVisitHome();
            var95 = UUID.fromString(it);
            Intrinsics.checkNotNullExpressionValue(var95, "fromString(...)");
            var90.add(var95);
         }
      }

      var2 = doc.get("membersEditPvp");
      var83 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance$iv = (Iterable)var83;
         int $i$f$filterIsInstance = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterIsInstanceTo = 0;

         for(Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
         $i$f$filterIsInstance = 0;

         for(Object element$iv : $this$filterIsInstance$iv) {
            String it = (String)element$iv;
            int var75 = 0;
            Set var92 = team.getMembersEditPvp();
            var95 = UUID.fromString(it);
            Intrinsics.checkNotNullExpressionValue(var95, "fromString(...)");
            var92.add(var95);
         }
      }

      var2 = doc.get("membersEditChat");
      var83 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance$iv = (Iterable)var83;
         int $i$f$filterIsInstance = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterIsInstanceTo = 0;

         for(Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         $this$filterIsInstance$iv = (Iterable)((List)destination$iv$iv);
         $i$f$filterIsInstance = 0;

         for(Object element$iv : $this$filterIsInstance$iv) {
            String it = (String)element$iv;
            int var77 = 0;
            Set var94 = team.getMembersEditChat();
            var95 = UUID.fromString(it);
            Intrinsics.checkNotNullExpressionValue(var95, "fromString(...)");
            var94.add(var95);
         }
      }

      return team;
   }

   private static final Warp loadAllWarps$lambda$0(Document d) {
      String var10002 = d.getString("name");
      Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
      String var10003 = d.getString("location");
      Intrinsics.checkNotNullExpressionValue(var10003, "getString(...)");
      return new Warp(var10002, var10003);
   }

   private static final Bounty loadAllBounties$lambda$0(MongoAdapter this$0, Document doc) {
      Bounty $this$loadAllBounties_u24lambda_u240_u240;
      String var7;
      label11: {
         String var10002 = doc.getString("id");
         Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
         $this$loadAllBounties_u24lambda_u240_u240 = new Bounty(var10002);
         int var4 = 0;
         String uuidStr = doc.getString("uuid");
         Intrinsics.checkNotNull(uuidStr);
         $this$loadAllBounties_u24lambda_u240_u240.setUuid(uuidStr);
         Double var10001 = doc.getDouble("price");
         Intrinsics.checkNotNullExpressionValue(var10001, "getDouble(...)");
         $this$loadAllBounties_u24lambda_u240_u240.setPrice(((Number)var10001).doubleValue());
         FindIterable var10000 = this$0.handler.getProfileCollection().find(Filters.eq("uuid", uuidStr));
         Intrinsics.checkNotNullExpressionValue(var10000, "find(...)");
         Document profileDoc = (Document)CollectionsKt.firstOrNull((Iterable)var10000);
         if (profileDoc != null) {
            var7 = profileDoc.getString("username");
            if (var7 != null) {
               break label11;
            }
         }

         var7 = "Unknown";
      }

      $this$loadAllBounties_u24lambda_u240_u240.setUsername(var7);
      return $this$loadAllBounties_u24lambda_u240_u240;
   }

   private static final Cuboid loadAllCuboids$lambda$0(Document d) {
      String var10002 = d.getString("name");
      Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
      String var10003 = d.getString("pos1");
      Intrinsics.checkNotNullExpressionValue(var10003, "getString(...)");
      String var10004 = d.getString("pos2");
      Intrinsics.checkNotNullExpressionValue(var10004, "getString(...)");
      return new Cuboid(var10002, var10003, var10004);
   }

   private static final Booster loadAllBoosters$lambda$0(Document d) {
      UUID var10002 = UUID.fromString(d.getString("uuid"));
      Intrinsics.checkNotNullExpressionValue(var10002, "fromString(...)");
      Booster $this$loadAllBoosters_u24lambda_u240_u240 = new Booster(var10002);
      int var3 = 0;
      $this$loadAllBoosters_u24lambda_u240_u240.setActive(d.getBoolean("active", false));
      Long var10001 = d.getLong("end");
      Intrinsics.checkNotNullExpressionValue(var10001, "getLong(...)");
      $this$loadAllBoosters_u24lambda_u240_u240.setEnd(((Number)var10001).longValue());
      $this$loadAllBoosters_u24lambda_u240_u240.setMultiplier(d.getInteger("multiplier", 4));
      return $this$loadAllBoosters_u24lambda_u240_u240;
   }

   private static final Portal loadAllPortals$lambda$0(Document d) {
      String var10002 = d.getString("name");
      Intrinsics.checkNotNullExpressionValue(var10002, "getString(...)");
      String var10003 = d.getString("pos1");
      Intrinsics.checkNotNullExpressionValue(var10003, "getString(...)");
      String var10004 = d.getString("pos2");
      Intrinsics.checkNotNullExpressionValue(var10004, "getString(...)");
      String var10005 = d.getString("destination");
      Intrinsics.checkNotNullExpressionValue(var10005, "getString(...)");
      return new Portal(var10002, var10003, var10004, var10005);
   }
}
