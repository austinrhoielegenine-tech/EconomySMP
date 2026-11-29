package com.zuq3r.core.economy.data.team;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.team.TeamMember;
import com.lunarclient.apollo.module.team.TeamModule;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import com.zuq3r.core.CuyPlugin;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.TextComponent;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020.J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020.H\u0002J\u0006\u00102\u001a\u000203J\u0016\u00104\u001a\u0002032\u0006\u00101\u001a\u00020\u00062\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u0002032\u0006\u00101\u001a\u00020\u00062\u0006\u00105\u001a\u000206J\u0016\u00108\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00062\u0006\u00105\u001a\u000206J\u000e\u00109\u001a\u0002032\u0006\u00101\u001a\u00020\u0006J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020;0:J\f\u0010<\u001a\b\u0012\u0004\u0012\u00020.0:J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\u00ad\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\fHÆ\u0001J\u0013\u0010J\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020MHÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0015\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&¨\u0006O"},
   d2 = {"Lcom/zuq3r/core/economy/data/team/Team;", "", "id", "", "name", "leader", "Ljava/util/UUID;", "date", "home", "pvp", "", "members", "", "membersEditHome", "membersEditTeammates", "membersEditVisitHome", "membersEditPvp", "membersEditChat", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getId", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getLeader", "()Ljava/util/UUID;", "setLeader", "(Ljava/util/UUID;)V", "getDate", "setDate", "getHome", "setHome", "getPvp", "()Z", "setPvp", "(Z)V", "getMembers", "()Ljava/util/Set;", "getMembersEditHome", "getMembersEditTeammates", "getMembersEditVisitHome", "getMembersEditPvp", "getMembersEditChat", "isLeader", "player", "Lorg/bukkit/entity/Player;", "createLunarMember", "Lcom/lunarclient/apollo/module/team/TeamMember;", "member", "refreshLunarMembers", "", "addPermission", "permission", "Lcom/zuq3r/core/economy/data/team/TeamPermission;", "removePermission", "getPermission", "removeAllPermissions", "", "Lorg/bukkit/OfflinePlayer;", "getOnlineMembers", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Team.kt\ncom/zuq3r/core/economy/data/team/Team\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1563#2:158\n1634#2,3:159\n1869#2,2:162\n1563#2:164\n1634#2,3:165\n1617#2,9:168\n1869#2:177\n1870#2:179\n1626#2:180\n1#3:178\n*S KotlinDebug\n*F\n+ 1 Team.kt\ncom/zuq3r/core/economy/data/team/Team\n*L\n62#1:158\n62#1:159,3\n66#1:162,2\n146#1:164\n146#1:165,3\n153#1:168,9\n153#1:177\n153#1:179\n153#1:180\n153#1:178\n*E\n"})
public final class Team {
   @NotNull
   private final String id;
   @Nullable
   private String name;
   @Nullable
   private UUID leader;
   @Nullable
   private String date;
   @Nullable
   private String home;
   private boolean pvp;
   @NotNull
   private final Set<UUID> members;
   @NotNull
   private final Set<UUID> membersEditHome;
   @NotNull
   private final Set<UUID> membersEditTeammates;
   @NotNull
   private final Set<UUID> membersEditVisitHome;
   @NotNull
   private final Set<UUID> membersEditPvp;
   @NotNull
   private final Set<UUID> membersEditChat;

   public Team(@NotNull String id, @Nullable String name, @Nullable UUID leader, @Nullable String date, @Nullable String home, boolean pvp, @NotNull Set<UUID> members, @NotNull Set<UUID> membersEditHome, @NotNull Set<UUID> membersEditTeammates, @NotNull Set<UUID> membersEditVisitHome, @NotNull Set<UUID> membersEditPvp, @NotNull Set<UUID> membersEditChat) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(members, "members");
      Intrinsics.checkNotNullParameter(membersEditHome, "membersEditHome");
      Intrinsics.checkNotNullParameter(membersEditTeammates, "membersEditTeammates");
      Intrinsics.checkNotNullParameter(membersEditVisitHome, "membersEditVisitHome");
      Intrinsics.checkNotNullParameter(membersEditPvp, "membersEditPvp");
      Intrinsics.checkNotNullParameter(membersEditChat, "membersEditChat");
      super();
      this.id = id;
      this.name = name;
      this.leader = leader;
      this.date = date;
      this.home = home;
      this.pvp = pvp;
      this.members = members;
      this.membersEditHome = membersEditHome;
      this.membersEditTeammates = membersEditTeammates;
      this.membersEditVisitHome = membersEditVisitHome;
      this.membersEditPvp = membersEditPvp;
      this.membersEditChat = membersEditChat;
   }

   // $FF: synthetic method
   public Team(String var1, String var2, UUID var3, String var4, String var5, boolean var6, Set var7, Set var8, Set var9, Set var10, Set var11, Set var12, int var13, DefaultConstructorMarker var14) {
      if ((var13 & 2) != 0) {
         var2 = null;
      }

      if ((var13 & 4) != 0) {
         var3 = null;
      }

      if ((var13 & 8) != 0) {
         var4 = null;
      }

      if ((var13 & 16) != 0) {
         var5 = null;
      }

      if ((var13 & 32) != 0) {
         var6 = false;
      }

      if ((var13 & 64) != 0) {
         var7 = (Set)(new LinkedHashSet());
      }

      if ((var13 & 128) != 0) {
         var8 = (Set)(new LinkedHashSet());
      }

      if ((var13 & 256) != 0) {
         var9 = (Set)(new LinkedHashSet());
      }

      if ((var13 & 512) != 0) {
         var10 = (Set)(new LinkedHashSet());
      }

      if ((var13 & 1024) != 0) {
         var11 = (Set)(new LinkedHashSet());
      }

      if ((var13 & 2048) != 0) {
         var12 = (Set)(new LinkedHashSet());
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   public final void setName(@Nullable String setValue) {
      this.name = setValue;
   }

   @Nullable
   public final UUID getLeader() {
      return this.leader;
   }

   public final void setLeader(@Nullable UUID setValue) {
      this.leader = setValue;
   }

   @Nullable
   public final String getDate() {
      return this.date;
   }

   public final void setDate(@Nullable String setValue) {
      this.date = setValue;
   }

   @Nullable
   public final String getHome() {
      return this.home;
   }

   public final void setHome(@Nullable String setValue) {
      this.home = setValue;
   }

   public final boolean getPvp() {
      return this.pvp;
   }

   public final void setPvp(boolean setValue) {
      this.pvp = setValue;
   }

   @NotNull
   public final Set<UUID> getMembers() {
      return this.members;
   }

   @NotNull
   public final Set<UUID> getMembersEditHome() {
      return this.membersEditHome;
   }

   @NotNull
   public final Set<UUID> getMembersEditTeammates() {
      return this.membersEditTeammates;
   }

   @NotNull
   public final Set<UUID> getMembersEditVisitHome() {
      return this.membersEditVisitHome;
   }

   @NotNull
   public final Set<UUID> getMembersEditPvp() {
      return this.membersEditPvp;
   }

   @NotNull
   public final Set<UUID> getMembersEditChat() {
      return this.membersEditChat;
   }

   public final boolean isLeader(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return Intrinsics.areEqual(player.getUniqueId(), this.leader);
   }

   private final TeamMember createLunarMember(Player member) {
      Location var10000 = member.getLocation();
      Intrinsics.checkNotNullExpressionValue(var10000, "getLocation(...)");
      Location location = var10000;
      TeamMember var3 = TeamMember.builder().playerUuid(member.getUniqueId()).displayName(((TextComponent.Builder)Component.text().content(member.getName()).color(NamedTextColor.GREEN)).build()).markerColor(Color.GREEN).location(ApolloLocation.builder().world(location.getWorld().getName()).x(location.getX()).y(location.getY()).z(location.getZ()).build()).build();
      Intrinsics.checkNotNullExpressionValue(var3, "build(...)");
      return var3;
   }

   public final void refreshLunarMembers() {
      Iterable $this$map$iv = (Iterable)this.getOnlineMembers();
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         Player player = (Player)item$iv$iv;
         int var10 = 0;
         destination$iv$iv.add(this.createLunarMember(player));
      }

      List teammates = (List)destination$iv$iv;
      $this$map$iv = (Iterable)this.getOnlineMembers();
      $i$f$map = 0;

      for(Object element$iv : $this$map$iv) {
         Player player = (Player)element$iv;
         int var16 = 0;
         Apollo.getPlayerManager().getPlayer(player.getUniqueId()).ifPresent(Team::refreshLunarMembers$lambda$1$1);
      }

   }

   public final void addPermission(@NotNull UUID member, @NotNull TeamPermission permission) {
      Intrinsics.checkNotNullParameter(member, "member");
      Intrinsics.checkNotNullParameter(permission, "permission");
      switch (Team.WhenMappings.$EnumSwitchMapping$0[permission.ordinal()]) {
         case 1 -> this.membersEditHome.add(member);
         case 2 -> this.membersEditTeammates.add(member);
         case 3 -> this.membersEditVisitHome.add(member);
         case 4 -> this.membersEditPvp.add(member);
         case 5 -> this.membersEditChat.add(member);
         default -> throw new NoWhenBranchMatchedException();
      }

   }

   public final void removePermission(@NotNull UUID member, @NotNull TeamPermission permission) {
      Intrinsics.checkNotNullParameter(member, "member");
      Intrinsics.checkNotNullParameter(permission, "permission");
      switch (Team.WhenMappings.$EnumSwitchMapping$0[permission.ordinal()]) {
         case 1 -> this.membersEditHome.remove(member);
         case 2 -> this.membersEditTeammates.remove(member);
         case 3 -> this.membersEditVisitHome.remove(member);
         case 4 -> this.membersEditPvp.remove(member);
         case 5 -> this.membersEditChat.remove(member);
         default -> throw new NoWhenBranchMatchedException();
      }

   }

   public final boolean getPermission(@NotNull UUID member, @NotNull TeamPermission permission) {
      Intrinsics.checkNotNullParameter(member, "member");
      Intrinsics.checkNotNullParameter(permission, "permission");
      boolean var10000;
      switch (Team.WhenMappings.$EnumSwitchMapping$0[permission.ordinal()]) {
         case 1 -> var10000 = this.membersEditHome.contains(member);
         case 2 -> var10000 = this.membersEditTeammates.contains(member);
         case 3 -> var10000 = this.membersEditVisitHome.contains(member);
         case 4 -> var10000 = this.membersEditPvp.contains(member);
         case 5 -> var10000 = this.membersEditChat.contains(member);
         default -> throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public final void removeAllPermissions(@NotNull UUID member) {
      Intrinsics.checkNotNullParameter(member, "member");
      this.membersEditHome.remove(member);
      this.membersEditTeammates.remove(member);
      this.membersEditVisitHome.remove(member);
      this.membersEditPvp.remove(member);
      this.membersEditChat.remove(member);
   }

   @NotNull
   public final List<OfflinePlayer> getMembers() {
      Iterable $this$map$iv = (Iterable)this.members;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         UUID it = (UUID)item$iv$iv;
         int var9 = 0;
         destination$iv$iv.add(CuyPlugin.Companion.getINSTANCE().getServer().getOfflinePlayer(it));
      }

      return (List)destination$iv$iv;
   }

   @NotNull
   public final List<Player> getOnlineMembers() {
      Iterable $this$mapNotNull$iv = (Iterable)this.members;
      int $i$f$mapNotNull = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList());
      int $i$f$mapNotNullTo = 0;
      int $i$f$forEach = 0;

      for(Object element$iv$iv$iv : $this$mapNotNull$iv) {
         int var11 = 0;
         UUID it = (UUID)element$iv$iv$iv;
         int var13 = 0;
         Player var10000 = CuyPlugin.Companion.getINSTANCE().getServer().getPlayer(it);
         if (var10000 != null) {
            Object it$iv$iv = var10000;
            int var15 = 0;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return (List)destination$iv$iv;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final String component2() {
      return this.name;
   }

   @Nullable
   public final UUID component3() {
      return this.leader;
   }

   @Nullable
   public final String component4() {
      return this.date;
   }

   @Nullable
   public final String component5() {
      return this.home;
   }

   public final boolean component6() {
      return this.pvp;
   }

   @NotNull
   public final Set<UUID> component7() {
      return this.members;
   }

   @NotNull
   public final Set<UUID> component8() {
      return this.membersEditHome;
   }

   @NotNull
   public final Set<UUID> component9() {
      return this.membersEditTeammates;
   }

   @NotNull
   public final Set<UUID> component10() {
      return this.membersEditVisitHome;
   }

   @NotNull
   public final Set<UUID> component11() {
      return this.membersEditPvp;
   }

   @NotNull
   public final Set<UUID> component12() {
      return this.membersEditChat;
   }

   @NotNull
   public final Team copy(@NotNull String id, @Nullable String name, @Nullable UUID leader, @Nullable String date, @Nullable String home, boolean pvp, @NotNull Set<UUID> members, @NotNull Set<UUID> membersEditHome, @NotNull Set<UUID> membersEditTeammates, @NotNull Set<UUID> membersEditVisitHome, @NotNull Set<UUID> membersEditPvp, @NotNull Set<UUID> membersEditChat) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(members, "members");
      Intrinsics.checkNotNullParameter(membersEditHome, "membersEditHome");
      Intrinsics.checkNotNullParameter(membersEditTeammates, "membersEditTeammates");
      Intrinsics.checkNotNullParameter(membersEditVisitHome, "membersEditVisitHome");
      Intrinsics.checkNotNullParameter(membersEditPvp, "membersEditPvp");
      Intrinsics.checkNotNullParameter(membersEditChat, "membersEditChat");
      return new Team(id, name, leader, date, home, pvp, members, membersEditHome, membersEditTeammates, membersEditVisitHome, membersEditPvp, membersEditChat);
   }

   // $FF: synthetic method
   public static Team copy$default(Team var0, String var1, String var2, UUID var3, String var4, String var5, boolean var6, Set var7, Set var8, Set var9, Set var10, Set var11, Set var12, int var13, Object var14) {
      if ((var13 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var13 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var13 & 4) != 0) {
         var3 = var0.leader;
      }

      if ((var13 & 8) != 0) {
         var4 = var0.date;
      }

      if ((var13 & 16) != 0) {
         var5 = var0.home;
      }

      if ((var13 & 32) != 0) {
         var6 = var0.pvp;
      }

      if ((var13 & 64) != 0) {
         var7 = var0.members;
      }

      if ((var13 & 128) != 0) {
         var8 = var0.membersEditHome;
      }

      if ((var13 & 256) != 0) {
         var9 = var0.membersEditTeammates;
      }

      if ((var13 & 512) != 0) {
         var10 = var0.membersEditVisitHome;
      }

      if ((var13 & 1024) != 0) {
         var11 = var0.membersEditPvp;
      }

      if ((var13 & 2048) != 0) {
         var12 = var0.membersEditChat;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @NotNull
   public String toString() {
      return "Team(id=" + this.id + ", name=" + this.name + ", leader=" + this.leader + ", date=" + this.date + ", home=" + this.home + ", pvp=" + this.pvp + ", members=" + this.members + ", membersEditHome=" + this.membersEditHome + ", membersEditTeammates=" + this.membersEditTeammates + ", membersEditVisitHome=" + this.membersEditVisitHome + ", membersEditPvp=" + this.membersEditPvp + ", membersEditChat=" + this.membersEditChat + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.leader == null ? 0 : this.leader.hashCode());
      result = result * 31 + (this.date == null ? 0 : this.date.hashCode());
      result = result * 31 + (this.home == null ? 0 : this.home.hashCode());
      result = result * 31 + Boolean.hashCode(this.pvp);
      result = result * 31 + this.members.hashCode();
      result = result * 31 + this.membersEditHome.hashCode();
      result = result * 31 + this.membersEditTeammates.hashCode();
      result = result * 31 + this.membersEditVisitHome.hashCode();
      result = result * 31 + this.membersEditPvp.hashCode();
      result = result * 31 + this.membersEditChat.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Team)) {
         return false;
      } else {
         Team var2 = (Team)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.leader, var2.leader)) {
            return false;
         } else if (!Intrinsics.areEqual(this.date, var2.date)) {
            return false;
         } else if (!Intrinsics.areEqual(this.home, var2.home)) {
            return false;
         } else if (this.pvp != var2.pvp) {
            return false;
         } else if (!Intrinsics.areEqual(this.members, var2.members)) {
            return false;
         } else if (!Intrinsics.areEqual(this.membersEditHome, var2.membersEditHome)) {
            return false;
         } else if (!Intrinsics.areEqual(this.membersEditTeammates, var2.membersEditTeammates)) {
            return false;
         } else if (!Intrinsics.areEqual(this.membersEditVisitHome, var2.membersEditVisitHome)) {
            return false;
         } else if (!Intrinsics.areEqual(this.membersEditPvp, var2.membersEditPvp)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.membersEditChat, var2.membersEditChat);
         }
      }
   }

   private static final Unit refreshLunarMembers$lambda$1$0(Player $player, List $teammates, ApolloPlayer apolloPlayer) {
      Intrinsics.checkNotNullParameter(apolloPlayer, "apolloPlayer");
      ProfileManager var10000 = EconomyPlugin.Companion.getINSTANCE().getManagerHandler().getProfileManager();
      UUID var10001 = $player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var4 = var10000.getProfile(var10001);
      if (var4 == null) {
         return Unit.INSTANCE;
      } else {
         Profile profile = var4;
         if (profile.getSettings().getLunarTeammates()) {
            ((TeamModule)Apollo.getModuleManager().getModule(TeamModule.class)).updateTeamMembers((Recipients)apolloPlayer, $teammates);
         } else {
            ((TeamModule)Apollo.getModuleManager().getModule(TeamModule.class)).updateTeamMembers((Recipients)apolloPlayer, CollectionsKt.emptyList());
         }

         return Unit.INSTANCE;
      }
   }

   private static final void refreshLunarMembers$lambda$1$1(Function1 $tmp0, Object p0) {
      $tmp0.invoke(p0);
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[TeamPermission.values().length];

         try {
            var0[TeamPermission.EDIT_HOME.ordinal()] = 1;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[TeamPermission.EDIT_TEAMMATES.ordinal()] = 2;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[TeamPermission.EDIT_VISIT_HOME.ordinal()] = 3;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[TeamPermission.EDIT_PVP.ordinal()] = 4;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[TeamPermission.SPEAK_CHAT.ordinal()] = 5;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
