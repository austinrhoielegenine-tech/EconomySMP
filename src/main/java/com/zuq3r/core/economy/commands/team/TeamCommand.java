package com.zuq3r.core.economy.commands.team;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.team.TeamPermission;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.team.TeamDisbandMenu;
import com.zuq3r.core.economy.ui.team.TeamMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.time.TimeUtils;

@Command({"team"})
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132*\u0010\u0015\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00170\u0016\"\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0013H\u0007J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0007J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0013H\u0007J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010#\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0013H\u0007J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0007J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000f\u001a\u00070\u0010¢\u0006\u0002\b\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"},
   d2 = {"Lcom/zuq3r/core/economy/commands/team/TeamCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "teamManager", "Lcom/zuq3r/core/economy/managers/TeamManager;", "getTeamManager", "()Lcom/zuq3r/core/economy/managers/TeamManager;", "teamManager$delegate", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getMessage", "", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "onTeam", "", "player", "Lorg/bukkit/entity/Player;", "onCreate", "teamName", "onTeamInvite", "target", "onTeamJoin", "onTeamLeave", "onTeamKick", "onChat", "onDeleteHome", "onHome", "onSetHome", "onInfo", "onDisbandTeam", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamCommand.kt\ncom/zuq3r/core/economy/commands/team/TeamCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n13805#2,2:290\n1761#3,3:292\n1761#3,3:295\n295#3,2:298\n*S KotlinDebug\n*F\n+ 1 TeamCommand.kt\ncom/zuq3r/core/economy/commands/team/TeamCommand\n*L\n27#1:290,2\n62#1:292,3\n67#1:295,3\n123#1:298,2\n*E\n"})
public final class TeamCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TeamCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy teamManager$delegate = LazyKt.lazy(() -> TeamCommand.teamManager_delegate$lambda$0(this));
   @NotNull
   private final ConfigurationSection config;

   public TeamCommand() {
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("TEAM");
      if (var10001 == null) {
         throw new IllegalStateException("Team configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final TeamManager getTeamManager() {
      Lazy var1 = this.teamManager$delegate;
      return (TeamManager)var1.getValue();
   }

   private final String getMessage(String key, Pair<String, String>... replacements) {
      Object message = null;
      String var10000 = this.config.getString(key);
      if (var10000 == null) {
         return "&cMissing message for " + key;
      } else {
         Object var13 = var10000;
         Object[] $this$forEach$iv = replacements;
         int $i$f$forEach = 0;
         int var6 = 0;

         for(int var7 = replacements.length; var6 < var7; ++var6) {
            Object element$iv = $this$forEach$iv[var6];
            int var10 = 0;
            String key_88 = (String)((Pair)element$iv).component1();
            String value = (String)((Pair)element$iv).component2();
            var13 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var13, key_88, value, false, 4, (Object)null);
         }

         return CC.INSTANCE.translate(var13);
      }
   }

   @Command({"team"})
   public final void onTeam(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var3 = var10000.getTeam(var10001);
         if (var3 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var3;
            (new TeamMenu(team)).openMenu(player);
         }
      }
   }

   @Subcommand({"create"})
   public final void onCreate(@NotNull Player player, @NotNull String teamName) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(teamName, "teamName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         if (var10000.hasTeam(var10001)) {
            player.sendMessage(this.getMessage("ALREADY-IN-TEAM"));
         } else {
            int minLength = this.getPlugin().getMainConfig().getConfig().getInt("TEAM.NAME-MIN-LENGTH");
            int maxLength = this.getPlugin().getMainConfig().getConfig().getInt("TEAM.NAME-MAX-LENGTH");
            int var5 = teamName.length();
            if (minLength <= var5 ? var5 <= maxLength : false) {
               CharSequence var12 = (CharSequence)teamName;
               if ((new Regex("^[a-zA-Z0-9]+$")).matches(var12)) {
                  List var21 = this.getPlugin().getMainConfig().getConfig().getStringList("TEAM.RESTRICTED-NAMES");
                  Intrinsics.checkNotNullExpressionValue(var21, "getStringList(...)");
                  List restricted = var21;
                  Iterable $this$any$iv = (Iterable)restricted;
                  int $i$f$any = 0;
                  boolean var22;
                  if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                     var22 = false;
                  } else {
                     Iterator var8 = $this$any$iv.iterator();

                     while(true) {
                        if (!var8.hasNext()) {
                           var22 = false;
                           break;
                        }

                        Object element$iv = var8.next();
                        String it = (String)element$iv;
                        int var11 = 0;
                        if (StringsKt.equals(it, teamName, true)) {
                           var22 = true;
                           break;
                        }
                     }
                  }

                  if (var22) {
                     player.sendMessage(this.getMessage("RESTRICTED-NAME"));
                     return;
                  }

                  $this$any$iv = (Iterable)this.getTeamManager().getAllTeams();
                  $i$f$any = 0;
                  if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                     var22 = false;
                  } else {
                     Iterator var17 = $this$any$iv.iterator();

                     while(true) {
                        if (!var17.hasNext()) {
                           var22 = false;
                           break;
                        }

                        Object element$iv = var17.next();
                        Team it = (Team)element$iv;
                        int var20 = 0;
                        if (StringsKt.equals(it.getName(), teamName, true)) {
                           var22 = true;
                           break;
                        }
                     }
                  }

                  if (var22) {
                     player.sendMessage(this.getMessage("ALREADY-EXISTS"));
                     return;
                  }

                  TeamManager var24 = this.getTeamManager();
                  String var25 = UUID.randomUUID().toString();
                  Intrinsics.checkNotNullExpressionValue(var25, "toString(...)");
                  CharSequence var26 = (CharSequence)var25;
                  String[] var15 = new String[]{"-"};
                  String var27 = (String)com.zuq3r.core.economy.utils.KtDefaults.split$default(var26, var15, false, 0, 6, (Object)null).get(0);
                  UUID var10003 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10003, "getUniqueId(...)");
                  var24.createTeam(var27, teamName, var10003, TimeUtils.INSTANCE.nowDate());
                  player.sendMessage(this.getMessage("TEAM-CREATED"));
                  return;
               }
            }

            player.sendMessage(CC.INSTANCE.translate("&cTeam name must be " + minLength + "-" + maxLength + " characters (A-Z, 0-9 only)."));
         }
      }
   }

   @Subcommand({"invite"})
   public final void onTeamInvite(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var8 = var10000.getTeam(var10001);
         if (var8 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var8;
            if (!team.isLeader(player)) {
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!team.getPermission(var10001, TeamPermission.EDIT_TEAMMATES)) {
                  player.sendMessage(CC.INSTANCE.translate("&cYou don't have permissions to do this."));
                  return;
               }
            }

            ProfileManager var9 = this.getPlugin().getManagerHandler().getProfileManager();
            var10001 = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var10 = var9.getProfile(var10001);
            if (var10 != null) {
               Profile targetProfile = var10;
               if (!targetProfile.getSettings().getTeamInvites()) {
                  player.sendMessage(this.getMessage("PLAYER-NO-INVITES"));
               } else {
                  TeamManager var11 = this.getTeamManager();
                  var10001 = target.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  Team targetTeam = var11.getTeam(var10001);
                  if (targetTeam != null) {
                     Pair[] var7 = new Pair[]{TuplesKt.to("{player}", target.getName())};
                     player.sendMessage(this.getMessage("PLAYER-IN-TEAM", var7));
                  } else if (team.getMembers().size() >= this.getPlugin().getMainConfig().getConfig().getInt("TEAM.LIMIT-MEMBERS")) {
                     player.sendMessage(this.getMessage("TEAM-FULL"));
                  } else {
                     this.getTeamManager().addInvite(target, team);
                     Pair[] var6 = new Pair[]{TuplesKt.to("{player}", target.getName())};
                     player.sendMessage(this.getMessage("INVITE-SENT", var6));
                  }
               }
            }
         }
      }
   }

   @Subcommand({"join"})
   public final void onTeamJoin(@NotNull Player player, @NotNull String teamName) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(teamName, "teamName");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         List invites = this.getTeamManager().getInvites(player);
         Iterable $this$firstOrNull$iv = (Iterable)invites;
         int $i$f$firstOrNull = 0;
         Iterator var8 = $this$firstOrNull$iv.iterator();

         Object var10000;
         while(true) {
            if (var8.hasNext()) {
               Object element$iv = var8.next();
               String it = (String)element$iv;
               int var11 = 0;
               Team var15 = this.getTeamManager().getTeamById(it);
               if (!StringsKt.equals(var15 != null ? var15.getName() : null, teamName, true)) {
                  continue;
               }

               var10000 = element$iv;
               break;
            }

            var10000 = null;
            break;
         }

         String it = (String)var10000;
         Team var16;
         if (it != null) {
            int var14 = 0;
            var16 = this.getTeamManager().getTeamById(it);
         } else {
            var16 = null;
         }

         Team team = var16;
         if (team == null) {
            Pair[] it_301 = new Pair[]{TuplesKt.to("{team}", teamName)};
            player.sendMessage(this.getMessage("NO-PENDING-INVITES", it_301));
         } else if (team.getMembers().size() >= this.getPlugin().getMainConfig().getConfig().getInt("TEAM.LIMIT-MEMBERS")) {
            player.sendMessage(this.getMessage("TEAM-FULL"));
         } else {
            this.getTeamManager().acceptInvite(player, team);
            Pair[] it_307 = new Pair[]{TuplesKt.to("{team}", teamName)};
            player.sendMessage(this.getMessage("JOIN-SUCCESS", it_307));
         }
      }
   }

   @Subcommand({"leave"})
   public final void onTeamLeave(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var3 = var10000.getTeam(var10001);
         if (var3 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var3;
            if (team.isLeader(player)) {
               player.sendMessage(CC.INSTANCE.translate("&7You cannot leave."));
            } else {
               this.getTeamManager().leave(player, team);
               player.sendMessage(CC.INSTANCE.translate("&7You left the team."));
            }
         }
      }
   }

   @Subcommand({"kick"})
   public final void onTeamKick(@NotNull Player player, @NotNull String target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var8 = var10000.getTeam(var10001);
         if (var8 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var8;
            if (!team.isLeader(player)) {
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!team.getPermission(var10001, TeamPermission.EDIT_TEAMMATES)) {
                  player.sendMessage(CC.INSTANCE.translate("&cYou don't have permissions to do this."));
                  return;
               }
            }

            OfflinePlayer var9 = this.getPlugin().getCUY().getServer().getOfflinePlayer(target);
            Intrinsics.checkNotNullExpressionValue(var9, "getOfflinePlayer(...)");
            OfflinePlayer who = var9;
            if (Intrinsics.areEqual(team.getLeader(), who.getUniqueId())) {
               player.sendMessage(this.getMessage("CANT-KICK-SELF"));
            } else {
               if (team.getMembers().contains(who.getUniqueId())) {
                  TeamManager var10 = this.getTeamManager();
                  var10001 = who.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  var10.leave(var10001, team);
                  Pair[] var5 = new Pair[1];
                  String var10006 = who.getName();
                  Intrinsics.checkNotNull(var10006);
                  var5[0] = TuplesKt.to("{player}", var10006);
                  player.sendMessage(this.getMessage("KICK-SUCCESS", var5));
                  if (who.isOnline()) {
                     Player whop = (Player)who;
                     whop.sendMessage(this.getMessage("KICKED-FROM-TEAM"));
                  }
               } else {
                  Pair[] var7 = new Pair[1];
                  String var13 = who.getName();
                  Intrinsics.checkNotNull(var13);
                  var7[0] = TuplesKt.to("{player}", var13);
                  player.sendMessage(this.getMessage("PLAYER-NOT-IN-TEAM", var7));
               }

            }
         }
      }
   }

   @Subcommand({"chat"})
   public final void onChat(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var3 = var10000.getProfile(var10001);
         if (var3 != null) {
            Profile profile = var3;
            profile.setTeamChat(!profile.getTeamChat());
            player.sendMessage(this.getMessage(profile.getTeamChat() ? "TEAM-CHAT-ENABLED" : "TEAM-CHAT-DISABLED"));
         }
      }
   }

   @Subcommand({"delhome"})
   public final void onDeleteHome(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var4 = var10000.getTeam(var10001);
         if (var4 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var4;
            if (!team.isLeader(player)) {
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!team.getPermission(var10001, TeamPermission.EDIT_HOME)) {
                  player.sendMessage(CC.INSTANCE.translate("&cYou don't have permissions to do this."));
                  return;
               }
            }

            CharSequence var3 = (CharSequence)team.getHome();
            if (var3 == null || var3.length() == 0) {
               player.sendMessage(this.getMessage("NO-TEAM-HOME"));
            } else {
               this.getPlugin().getManagerHandler().getTeamManager().saveHome(team, (Location)null);
               player.sendMessage(this.getMessage("TEAM-HOME-DELETED"));
            }

         }
      }
   }

   @Subcommand({"home"})
   public final void onHome(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var7 = var10000.getTeam(var10001);
         if (var7 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var7;
            if (!team.isLeader(player)) {
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!team.getPermission(var10001, TeamPermission.EDIT_VISIT_HOME)) {
                  player.sendMessage(CC.INSTANCE.translate("&cYou don't have permissions to do this."));
                  return;
               }
            }

            CharSequence it = (CharSequence)team.getHome();
            if (it == null || it.length() == 0) {
               player.sendMessage(this.getMessage("NO-TEAM-HOME"));
            } else {
               LocationUtils var8 = LocationUtils.INSTANCE;
               String var10 = team.getHome();
               Intrinsics.checkNotNull(var10);
               Location location = var8.getLocation(var10);
               if (location != null) {
                  int var5 = 0;
                  TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)location, "TEAM-HOME", 0L, (Function0)null, 24, (Object)null);
               }
            }

         }
      }
   }

   @Subcommand({"sethome"})
   public final void onSetHome(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var3 = var10000.getTeam(var10001);
         if (var3 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var3;
            if (!team.isLeader(player)) {
               var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               if (!team.getPermission(var10001, TeamPermission.EDIT_HOME)) {
                  player.sendMessage(CC.INSTANCE.translate("&cYou don't have permissions to do this."));
                  return;
               }
            }

            this.getTeamManager().saveHome(team, player.getLocation());
            player.sendMessage(this.getMessage("TEAM-HOME-SET"));
         }
      }
   }

   @Subcommand({"info"})
   public final void onInfo(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = target.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team team = var10000.getTeam(var10001);
         if (team != null) {
            int var5 = 0;
            (new TeamMenu(team)).openMenu(player);
         } else {
            player.sendMessage(this.getMessage("TEAM-NOT-EXIST"));
         }

      }
   }

   @Subcommand({"disband"})
   public final void onDisbandTeam(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var10000 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var3 = var10000.getTeam(var10001);
         if (var3 == null) {
            player.sendMessage(this.getMessage("NO-TEAM"));
         } else {
            Team team = var3;
            if (!team.isLeader(player)) {
               player.sendMessage(this.getMessage("NOT-LEADER"));
            } else {
               (new TeamDisbandMenu()).openMenu(player);
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final TeamManager teamManager_delegate$lambda$0(TeamCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getTeamManager();
   }
}
