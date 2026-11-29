package com.zuq3r.core.economy.databases;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.booster.Booster;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.portal.Portal;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.warp.Warp;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0016H&J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012H&J\u0016\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\b\u0010\"\u001a\u00020\u0016H&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0012H&J\u0016\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020$H¦@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\b\u0010*\u001a\u00020\u0016H&J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0012H&J\u0016\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020,H¦@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\r2\u0006\u0010!\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\b\u00101\u001a\u00020\u0016H&J\u000e\u00102\u001a\b\u0012\u0004\u0012\u0002030\u0012H&J\u0016\u00104\u001a\u00020\r2\u0006\u00105\u001a\u000203H¦@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020\r2\u0006\u0010)\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\b\u00108\u001a\u00020\u0016H&J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0012H&J\u0016\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020:H¦@¢\u0006\u0002\u0010=J\u0016\u0010>\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\b\u0010?\u001a\u00020\u0016H&J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u0012H&J\u0016\u0010B\u001a\u00020\r2\u0006\u0010C\u001a\u00020AH¦@¢\u0006\u0002\u0010DJ\u0016\u0010E\u001a\u00020\r2\u0006\u0010)\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\b\u0010F\u001a\u00020\u0016H&J\u000e\u0010G\u001a\u00020\rH¦@¢\u0006\u0002\u0010HJ\u000e\u0010I\u001a\u00020\rH¦@¢\u0006\u0002\u0010HJ\u000e\u0010J\u001a\u00020\rH¦@¢\u0006\u0002\u0010H¨\u0006KÀ\u0006\u0003"},
   d2 = {"Lcom/zuq3r/core/economy/databases/DatabaseAdapter;", "", "loadProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStatsOnly", "playerExistsByUsername", "username", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "", "profile", "(Lcom/zuq3r/core/economy/data/profile/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProfile", "getLeaderboard", "", "Lcom/zuq3r/core/economy/databases/LeaderboardEntry;", "field", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRank", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countProfiles", "loadAllTeams", "Lcom/zuq3r/core/economy/data/team/Team;", "saveTeam", "team", "(Lcom/zuq3r/core/economy/data/team/Team;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTeam", "id", "countTeams", "loadAllWarps", "Lcom/zuq3r/core/economy/data/warp/Warp;", "saveWarp", "warp", "(Lcom/zuq3r/core/economy/data/warp/Warp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWarp", "name", "countWarps", "loadAllBounties", "Lcom/zuq3r/core/economy/data/bounty/Bounty;", "saveBounty", "bounty", "(Lcom/zuq3r/core/economy/data/bounty/Bounty;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBounty", "countBounties", "loadAllCuboids", "Lcom/zuq3r/core/economy/data/cuboid/Cuboid;", "saveCuboid", "cuboid", "(Lcom/zuq3r/core/economy/data/cuboid/Cuboid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCuboid", "countCuboids", "loadAllBoosters", "Lcom/zuq3r/core/economy/data/booster/Booster;", "saveBooster", "booster", "(Lcom/zuq3r/core/economy/data/booster/Booster;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBooster", "countBoosters", "loadAllPortals", "Lcom/zuq3r/core/economy/data/portal/Portal;", "savePortal", "portal", "(Lcom/zuq3r/core/economy/data/portal/Portal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePortal", "countPortals", "wipeProfiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wipeTeams", "wipeBounties", "Economy"}
)
public interface DatabaseAdapter {
   @Nullable
   Object loadProfile(@NotNull UUID uuid, @NotNull Continuation<? super Profile> $completion);

   @Nullable
   Object loadStatsOnly(@NotNull UUID uuid, @NotNull Continuation<? super Profile> $completion);

   @Nullable
   Object playerExistsByUsername(@NotNull String username, @NotNull Continuation<? super UUID> $completion);

   @Nullable
   Object saveProfile(@NotNull Profile profile, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deleteProfile(@NotNull UUID uuid, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object getLeaderboard(@NotNull String field, int limit, @NotNull Continuation<? super List<LeaderboardEntry>> $completion);

   @Nullable
   Object getRank(@NotNull UUID uuid, @NotNull String field, @NotNull Continuation<? super Integer> $completion);

   int countProfiles();

   @NotNull
   List<Team> loadAllTeams();

   @Nullable
   Object saveTeam(@NotNull Team team, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deleteTeam(@NotNull String id, @NotNull Continuation<? super Unit> $completion);

   int countTeams();

   @NotNull
   List<Warp> loadAllWarps();

   @Nullable
   Object saveWarp(@NotNull Warp warp, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deleteWarp(@NotNull String name, @NotNull Continuation<? super Unit> $completion);

   int countWarps();

   @NotNull
   List<Bounty> loadAllBounties();

   @Nullable
   Object saveBounty(@NotNull Bounty bounty, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deleteBounty(@NotNull String id, @NotNull Continuation<? super Unit> $completion);

   int countBounties();

   @NotNull
   List<Cuboid> loadAllCuboids();

   @Nullable
   Object saveCuboid(@NotNull Cuboid cuboid, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deleteCuboid(@NotNull String name, @NotNull Continuation<? super Unit> $completion);

   int countCuboids();

   @NotNull
   List<Booster> loadAllBoosters();

   @Nullable
   Object saveBooster(@NotNull Booster booster, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deleteBooster(@NotNull UUID uuid, @NotNull Continuation<? super Unit> $completion);

   int countBoosters();

   @NotNull
   List<Portal> loadAllPortals();

   @Nullable
   Object savePortal(@NotNull Portal portal, @NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object deletePortal(@NotNull String name, @NotNull Continuation<? super Unit> $completion);

   int countPortals();

   @Nullable
   Object wipeProfiles(@NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object wipeTeams(@NotNull Continuation<? super Unit> $completion);

   @Nullable
   Object wipeBounties(@NotNull Continuation<? super Unit> $completion);
}
