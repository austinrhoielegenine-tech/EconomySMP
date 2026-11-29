package com.zuq3r.core.economy.commands.admin;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.UUIDFetcher;

@Command({"teammanager"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J \u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0007J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0016H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001b"},
   d2 = {"Lcom/zuq3r/core/economy/commands/admin/TeamManagerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "teamManager", "Lcom/zuq3r/core/economy/managers/TeamManager;", "getTeamManager", "()Lcom/zuq3r/core/economy/managers/TeamManager;", "teamManager$delegate", "onDefault", "", "player", "Lorg/bukkit/command/CommandSender;", "onForceKick", "sender", "playerName", "", "onForceJoin", "teamName", "forceDisband", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamManagerCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamManagerCommand.kt\ncom/zuq3r/core/economy/commands/admin/TeamManagerCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1869#2,2:126\n1#3:128\n*S KotlinDebug\n*F\n+ 1 TeamManagerCommand.kt\ncom/zuq3r/core/economy/commands/admin/TeamManagerCommand\n*L\n34#1:126,2\n*E\n"})
public final class TeamManagerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TeamManagerCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy teamManager$delegate = LazyKt.lazy(TeamManagerCommand::teamManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final TeamManager getTeamManager() {
      Lazy var1 = this.teamManager$delegate;
      return (TeamManager)var1.getValue();
   }

   @Command({"teammanager"})
   public final void onDefault(@NotNull CommandSender player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         String[] var3 = new String[]{"", "&b&lTeam Manager &7(Commands)", "&f/teammanager forceDisband (team) &7- Disbands a team by name.", "&f/teammanager forceKick (player) &7- Removes a player from a team.", "&f/teammanager forceJoin (player) (team) &7- Adds a player to a team.", ""};
         List lore = CollectionsKt.listOf(var3);
         Iterable $this$forEach$iv = (Iterable)lore;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            player.sendMessage(CC.INSTANCE.translate(it));
         }

      }
   }

   @Subcommand({"forceKick"})
   public final void onForceKick(@NotNull CommandSender sender, @NotNull String playerName) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         UUID uuid = UUIDFetcher.INSTANCE.getUUID(playerName);
         if (uuid == null) {
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer " + playerName + " not found."));
         } else {
            Team team = this.getTeamManager().getTeam(uuid);
            if (team == null) {
               sender.sendMessage(CC.INSTANCE.translate("&cThat player is not in a team."));
            } else if (Intrinsics.areEqual(team.getLeader(), uuid)) {
               sender.sendMessage(CC.INSTANCE.translate("&cYou cannot kick the leader. Use /teammanager forceDisband (team) to disband the team."));
            } else {
               this.getTeamManager().leave(uuid, team);
               sender.sendMessage(CC.INSTANCE.translate("&eRemoved &c" + playerName + " &efrom team &a" + team.getName() + "."));
               Player targetPlayer = this.getPlugin().getCUY().getServer().getPlayer(uuid);
               if (targetPlayer != null) {
                  targetPlayer.sendMessage(CC.INSTANCE.translate("&cYou have been forcefully removed from your team by an admin."));
               }

            }
         }
      }
   }

   @Subcommand({"forceJoin"})
   public final void onForceJoin(@NotNull CommandSender sender, @NotNull String playerName, @NotNull String teamName) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(playerName, "playerName");
      Intrinsics.checkNotNullParameter(teamName, "teamName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         UUID uuid = UUIDFetcher.INSTANCE.getUUID(playerName);
         if (uuid == null) {
            sender.sendMessage(CC.INSTANCE.translate("&cPlayer " + playerName + " not found."));
         } else {
            Iterable var7 = (Iterable)this.getTeamManager().getAllTeams();
            Iterator var8 = var7.iterator();

            Object var10000;
            while(true) {
               if (var8.hasNext()) {
                  Object var9 = var8.next();
                  Team it = (Team)var9;
                  int var11 = 0;
                  if (!StringsKt.equals(it.getName(), teamName, true)) {
                     continue;
                  }

                  var10000 = var9;
                  break;
               }

               var10000 = null;
               break;
            }

            final Team team = (Team)var10000;
            if (team == null) {
               sender.sendMessage(CC.INSTANCE.translate("&cNo team found with the name &f" + teamName + "&c."));
            } else {
               Team currentTeam = this.getTeamManager().getTeam(uuid);
               if (currentTeam != null) {
                  if (Intrinsics.areEqual(currentTeam.getId(), team.getId())) {
                     sender.sendMessage(CC.INSTANCE.translate("&cThat player is already in that team."));
                     return;
                  }

                  if (Intrinsics.areEqual(currentTeam.getLeader(), uuid)) {
                     this.getTeamManager().disband(currentTeam);
                  } else {
                     this.getTeamManager().leave(uuid, currentTeam);
                  }
               }

               team.getMembers().add(uuid);
               team.getMembersEditChat().add(uuid);
               BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           TeamManager var10000 = TeamManagerCommand.this.getTeamManager();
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
               sender.sendMessage(CC.INSTANCE.translate("&eForcefully added &c" + playerName + " &eto team &a" + team.getName() + "."));
               Player targetPlayer = this.getPlugin().getCUY().getServer().getPlayer(uuid);
               if (targetPlayer != null) {
                  targetPlayer.sendMessage(CC.INSTANCE.translate("&aYou have been forcefully added to team &f" + team.getName() + " &aby an admin."));
               }

            }
         }
      }
   }

   @Subcommand({"forceDisband"})
   public final void forceDisband(@NotNull Player player, @NotNull String teamName) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(teamName, "teamName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Iterable var4 = (Iterable)this.getTeamManager().getAllTeams();
         Iterator var5 = var4.iterator();

         Object var10000;
         while(true) {
            if (var5.hasNext()) {
               Object var6 = var5.next();
               Team it = (Team)var6;
               int var8 = 0;
               if (!StringsKt.equals(it.getName(), teamName, true)) {
                  continue;
               }

               var10000 = var6;
               break;
            }

            var10000 = null;
            break;
         }

         Team team = (Team)var10000;
         if (team == null) {
            player.sendMessage(CC.INSTANCE.translate("&cNo team found with the name &f" + teamName + "&c."));
         } else {
            this.getTeamManager().broadcast(team, "&cThe team has been disbanded by an admin.");
            this.getTeamManager().disband(team);
            player.sendMessage(CC.INSTANCE.translate("&aTeam &f" + team.getName() + " &ahas been disbanded successfully."));
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final TeamManager teamManager_delegate$lambda$0(TeamManagerCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getTeamManager();
   }
}
