package com.zuq3r.core.economy.managers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import com.zuq3r.core.net.kyori.adventure.text.BuildableComponent;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.TextComponent;
import com.zuq3r.core.net.kyori.adventure.text.event.ClickEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEvent;
import com.zuq3r.core.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bson.Document;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ttl.TtlHashMap;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u000fJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001eJ\u0016\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\rJ\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0$2\u0006\u0010 \u001a\u00020!J\u0016\u0010%\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\rJ\u0016\u0010&\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\rJ\u0016\u0010'\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\rJ\u0016\u0010'\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010(\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\rJ\u0016\u0010)\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\r2\u0006\u0010*\u001a\u00020\fJ\u0018\u0010+\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010-J\u0006\u0010.\u001a\u00020\u0012J\u0006\u0010/\u001a\u00020\u0012J\b\u00100\u001a\u00020\u0012H\u0002J\u0016\u00101\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\rH\u0086@¢\u0006\u0002\u00102J\n\u00103\u001a\u000204*\u00020\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"},
   d2 = {"Lcom/zuq3r/core/economy/managers/TeamManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "teams", "", "", "Lcom/zuq3r/core/economy/data/team/Team;", "teamInvites", "Ljava/util/UUID;", "", "createTeam", "", "id", "name", "leader", "date", "getTeam", "uuid", "getTeamById", "removeTeam", "hasTeam", "", "getAllTeams", "", "addInvite", "player", "Lorg/bukkit/entity/Player;", "team", "getInvites", "", "acceptInvite", "removeInvite", "leave", "disband", "broadcast", "message", "saveHome", "location", "Lorg/bukkit/Location;", "saveAllTeams", "clearAllTeams", "loadAllTeams", "save", "(Lcom/zuq3r/core/economy/data/team/Team;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "colorize", "Lcom/zuq3r/core/net/kyori/adventure/text/Component;", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamManager.kt\ncom/zuq3r/core/economy/managers/TeamManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1#2:224\n1761#3,3:225\n1869#3,2:228\n1869#3,2:230\n1563#3:232\n1634#3,3:233\n1563#3:236\n1634#3,3:237\n1563#3:240\n1634#3,3:241\n1563#3:244\n1634#3,3:245\n1563#3:248\n1634#3,3:249\n1563#3:252\n1634#3,3:253\n*S KotlinDebug\n*F\n+ 1 TeamManager.kt\ncom/zuq3r/core/economy/managers/TeamManager\n*L\n71#1:225,3\n162#1:228,2\n196#1:230,2\n208#1:232\n208#1:233,3\n209#1:236\n209#1:237,3\n210#1:240\n210#1:241,3\n211#1:244\n211#1:245,3\n212#1:248\n212#1:249,3\n213#1:252\n213#1:253,3\n*E\n"})
public final class TeamManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TeamManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<String, Team> teams = (Map)(new ConcurrentHashMap());
   @NotNull
   private final Map<UUID, List<String>> teamInvites;

   public TeamManager() {
      this.teamInvites = new TtlHashMap<UUID, List<String>>(TimeUnit.SECONDS, 60L);
      this.loadAllTeams();
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void createTeam(@NotNull String id, @NotNull String name, @NotNull UUID leader, @NotNull String date) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(leader, "leader");
      Intrinsics.checkNotNullParameter(date, "date");
      final Team $this$createTeam_u24lambda_u240 = new Team(id, (String)null, (UUID)null, (String)null, (String)null, false, (Set)null, (Set)null, (Set)null, (Set)null, (Set)null, (Set)null, 4094, (DefaultConstructorMarker)null);
      int var8 = 0;
      $this$createTeam_u24lambda_u240.setName(name);
      $this$createTeam_u24lambda_u240.setLeader(leader);
      $this$createTeam_u24lambda_u240.setDate(date);
      $this$createTeam_u24lambda_u240.getMembers().add(leader);
      this.teams.put(id, $this$createTeam_u24lambda_u240);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  TeamManager var10000 = TeamManager.this;
                  Team var10001 = $this$createTeam_u24lambda_u240;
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
   public final Team getTeam(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Iterable var2 = (Iterable)this.teams.values();
      Iterator var3 = var2.iterator();

      Object var10000;
      while(true) {
         if (!var3.hasNext()) {
            var10000 = null;
            break;
         }

         Object var4 = var3.next();
         Team it = (Team)var4;
         int var6 = 0;
         if (Intrinsics.areEqual(it.getLeader(), uuid) || it.getMembers().contains(uuid)) {
            var10000 = var4;
            break;
         }
      }

      return (Team)var10000;
   }

   @Nullable
   public final Team getTeamById(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Iterable var2 = (Iterable)this.teams.values();
      Iterator var3 = var2.iterator();

      Object var10000;
      while(true) {
         if (var3.hasNext()) {
            Object var4 = var3.next();
            Team it = (Team)var4;
            int var6 = 0;
            if (!Intrinsics.areEqual(it.getId(), id)) {
               continue;
            }

            var10000 = var4;
            break;
         }

         var10000 = null;
         break;
      }

      return (Team)var10000;
   }

   public final void removeTeam(@NotNull final String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      Team var10000 = (Team)this.teams.get(id);
      if (var10000 != null) {
         final Team team = var10000;
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     TeamManager var10000 = TeamManager.this;
                     Team var10001 = team;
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

               TeamManager.this.teams.remove(id);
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

   public final boolean hasTeam(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Iterable $this$any$iv = (Iterable)this.teams.values();
      int $i$f$any = 0;
      boolean var10000;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var10000 = false;
      } else {
         Iterator var4 = $this$any$iv.iterator();

         while(true) {
            if (!var4.hasNext()) {
               var10000 = false;
               break;
            }

            Object element$iv = var4.next();
            Team it = (Team)element$iv;
            int var7 = 0;
            if (it.getMembers().contains(uuid) || Intrinsics.areEqual(it.getLeader(), uuid)) {
               var10000 = true;
               break;
            }
         }
      }

      return var10000;
   }

   @NotNull
   public final Collection<Team> getAllTeams() {
      return this.teams.values();
   }

   public final void addInvite(@NotNull Player player, @NotNull Team team) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(team, "team");
      ((List)this.teamInvites.computeIfAbsent(player.getUniqueId(), TeamManager::addInvite$lambda$1)).add(team.getId());
      Player adventure = player.getPlayer();
      String command = "/team join " + team.getName();
      String var10001 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.INVITED-TO-JOIN");
      Intrinsics.checkNotNull(var10001);
      String var10003 = team.getName();
      Intrinsics.checkNotNull(var10003);
      Component primaryMessage = this.colorize(StringsKt.replace$default(var10001, "{team}", var10003, false, 4, (Object)null));
      TextComponent.Builder var10000 = Component.text();
      String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.CLICK-TO-JOIN");
      Intrinsics.checkNotNull(var10002);
      Component var9 = this.colorize(var10002).clickEvent(ClickEvent.runCommand(command));
      var10003 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.HOVER-JOIN");
      Intrinsics.checkNotNull(var10003);
      String var10005 = team.getName();
      Intrinsics.checkNotNull(var10005);
      var10000 = (TextComponent.Builder)((TextComponent.Builder)var10000.append(var9.hoverEvent(HoverEvent.showText(this.colorize(StringsKt.replace$default(var10003, "{team}", var10005, false, 4, (Object)null)))))).append(Component.text(" "));
      var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.OR-TYPE-COMMAND");
      Intrinsics.checkNotNull(var10002);
      BuildableComponent var8 = ((TextComponent.Builder)var10000.append(this.colorize(StringsKt.replace$default(var10002, "{command}", command, false, 4, (Object)null)))).build();
      Intrinsics.checkNotNullExpressionValue(var8, "build(...)");
      TextComponent clickableMessage = (TextComponent)var8;
      if (adventure != null) {
         adventure.sendMessage(Component.newline());
      }

      if (adventure != null) {
         adventure.sendMessage(primaryMessage);
      }

      if (adventure != null) {
         adventure.sendMessage(clickableMessage);
      }

      if (adventure != null) {
         adventure.sendMessage(Component.newline());
      }

   }

   @NotNull
   public final List<String> getInvites(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = (List)this.teamInvites.get(player.getUniqueId());
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   public final void acceptInvite(@NotNull final Player player, @NotNull final Team team) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(team, "team");
      List invites = this.getInvites(player);
      if (invites.contains(team.getId())) {
         String var10000 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.JOINED-BROADCAST");
         Intrinsics.checkNotNull(var10000);
         String var10002 = player.getName();
         Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
         String joinMessage = StringsKt.replace$default(var10000, "{player}", var10002, false, 4, (Object)null);
         this.broadcast(team, joinMessage);
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     TeamManager.this.teamInvites.remove(player.getUniqueId());
                     Set var10000 = team.getMembers();
                     UUID var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     var10000.add(var10001);
                     var10000 = team.getMembersEditChat();
                     var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     var10000.add(var10001);
                     TeamManager var4 = TeamManager.this;
                     Team var6 = team;
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var4.save(var6, var10002) == var2) {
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

   public final void removeInvite(@NotNull Player player, @NotNull Team team) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(team, "team");
      List var10000 = (List)this.teamInvites.get(player.getUniqueId());
      if (var10000 != null) {
         var10000.remove(team.getId());
      }

   }

   public final void leave(@NotNull final Player player, @NotNull final Team team) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(team, "team");
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  team.getMembers().remove(player.getUniqueId());
                  Team var10000 = team;
                  UUID var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  var10000.removeAllPermissions(var10001);
                  TeamManager var3 = TeamManager.this;
                  Team var4 = team;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var3.save(var4, var10002) == var2) {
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

   public final void leave(@NotNull final UUID uuid, @NotNull final Team team) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(team, "team");
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  team.getMembers().remove(uuid);
                  team.removeAllPermissions(uuid);
                  TeamManager var10000 = TeamManager.this;
                  Team var10001 = team;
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

   public final void disband(@NotNull final Team team) {
      Intrinsics.checkNotNullParameter(team, "team");
      if (this.teams.containsKey(team.getId())) {
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = TeamManager.this.getPlugin().getDatabaseAdapter();
                     String var10001 = team.getId();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.deleteTeam(var10001, var10002) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               TeamManager.this.teams.remove(team.getId());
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

   public final void broadcast(@NotNull Team team, @NotNull String message) {
      Intrinsics.checkNotNullParameter(team, "team");
      Intrinsics.checkNotNullParameter(message, "message");
      Iterable $this$forEach$iv = (Iterable)team.getOnlineMembers();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Player member = (Player)element$iv;
         int var8 = 0;
         member.sendMessage(CC.INSTANCE.translate(message));
      }

   }

   public final void saveHome(@NotNull final Team team, @Nullable Location location) {
      String var10000;
      label11: {
         Intrinsics.checkNotNullParameter(team, "team");
         if (location != null) {
            int var5 = 0;
            var10000 = location.getX() + "," + location.getY() + "," + location.getZ() + "," + location.getYaw() + "," + location.getPitch() + "," + location.getWorld().getName();
            if (var10000 != null) {
               break label11;
            }
         }

         var10000 = "";
      }

      String coords = var10000;
      team.setHome(coords);
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  TeamManager var10000 = TeamManager.this;
                  Team var10001 = team;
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

   public final void saveAllTeams() {
      BuildersKt.runBlocking$default((CoroutineContext)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         int I$0;
         int I$1;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Iterable $this$forEach$iv;
            TeamManager var3;
            int $i$f$forEach;
            Iterator var5;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$forEach$iv = (Iterable)TeamManager.this.getAllTeams();
                  var3 = TeamManager.this;
                  $i$f$forEach = 0;
                  var5 = $this$forEach$iv.iterator();
                  break;
               case 1:
                  int var8 = this.I$1;
                  $i$f$forEach = this.I$0;
                  Team team = (Team)this.L$4;
                  Object element$iv = this.L$3;
                  var5 = (Iterator)this.L$2;
                  var3 = (TeamManager)this.L$1;
                  $this$forEach$iv = (Iterable)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while(var5.hasNext()) {
               Object element$iv = var5.next();
               Team team = (Team)element$iv;
               int var12 = 0;
               this.L$0 = SpillingKt.nullOutSpilledVariable($this$forEach$iv);
               this.L$1 = var3;
               this.L$2 = var5;
               this.L$3 = SpillingKt.nullOutSpilledVariable(element$iv);
               this.L$4 = SpillingKt.nullOutSpilledVariable(team);
               this.I$0 = $i$f$forEach;
               this.I$1 = var12;
               this.label = 1;
               if (var3.save(team, this) == var9) {
                  return var9;
               }
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 1, (Object)null);
   }

   public final void clearAllTeams() {
      this.teams.clear();
   }

   private final void loadAllTeams() {
      Iterable $this$forEach$iv = (Iterable)this.getPlugin().getDatabaseAdapter().loadAllTeams();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Team team = (Team)element$iv;
         int var6 = 0;
         this.teams.put(team.getId(), team);
      }

   }

   @Nullable
   public final Object save(@NotNull final Team team, @NotNull Continuation<? super Unit> $completion) {
      Document $this$save_u24lambda_u240 = new Document();
      int var6 = 0;
      $this$save_u24lambda_u240.append("id", team.getId());
      $this$save_u24lambda_u240.append("name", team.getName());
      UUID var10002 = team.getLeader();
      $this$save_u24lambda_u240.append("leader", var10002 != null ? var10002.toString() : null);
      $this$save_u24lambda_u240.append("date", team.getDate());
      $this$save_u24lambda_u240.append("home", team.getHome());
      $this$save_u24lambda_u240.append("pvp", Boxing.boxBoolean(team.getPvp()));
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
      $this$save_u24lambda_u240.append(var8, var17);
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
      $this$save_u24lambda_u240.append(var8, var17);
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
      $this$save_u24lambda_u240.append(var8, var17);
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
      $this$save_u24lambda_u240.append(var8, var17);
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
      $this$save_u24lambda_u240.append(var8, var17);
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
      $this$save_u24lambda_u240.append(var8, var17);
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var10000 = TeamManager.this.getPlugin().getDatabaseAdapter();
                  Team var10001 = team;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.saveTeam(var10001, var10002) == var2) {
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

   @NotNull
   public final Component colorize(@NotNull String $this$colorize) {
      Intrinsics.checkNotNullParameter($this$colorize, "<this>");
      TextComponent var10000 = LegacyComponentSerializer.legacyAmpersand().deserialize($this$colorize);
      Intrinsics.checkNotNullExpressionValue(var10000, "deserialize(...)");
      return var10000;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final List addInvite$lambda$0(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (List)(new ArrayList());
   }

   private static final List addInvite$lambda$1(Function1 $tmp0, Object p0) {
      return (List)$tmp0.invoke(p0);
   }
}
