package com.zuq3r.core.economy.listeners;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.projectiles.ProjectileSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.team.TeamPermission;
import com.zuq3r.core.economy.managers.CombatManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DebugUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002GHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020$H\u0007J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\"H\u0007J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020)H\u0007J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020)H\u0007J\u0012\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\"2\u0006\u00101\u001a\u00020-H\u0002J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u00020-2\u0006\u00101\u001a\u00020-H\u0002J\u0018\u00105\u001a\u0002032\u0006\u00104\u001a\u00020-2\u0006\u00101\u001a\u00020-H\u0002J \u00106\u001a\u00020\u001e2\u0006\u00104\u001a\u00020-2\u0006\u00101\u001a\u00020-2\u0006\u00107\u001a\u000208H\u0002J\u0012\u00109\u001a\u0004\u0018\u00010\u001a2\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020=H\u0002J1\u0010>\u001a\u0004\u0018\u00010\u0017\"\u0004\b\u0000\u0010?2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u0002H?\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010A\u001a\u0002H?H\u0002¢\u0006\u0002\u0010BJ\u001c\u0010C\u001a\u0002032\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000¨\u0006I"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/TeamListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "teamManager", "Lcom/zuq3r/core/economy/managers/TeamManager;", "getTeamManager", "()Lcom/zuq3r/core/economy/managers/TeamManager;", "teamManager$delegate", "combatManager", "Lcom/zuq3r/core/economy/managers/CombatManager;", "getCombatManager", "()Lcom/zuq3r/core/economy/managers/CombatManager;", "combatManager$delegate", "crystalSources", "", "Ljava/util/UUID;", "Lcom/zuq3r/core/economy/listeners/TeamListener$SourceRecord;", "anchorActivations", "", "Lcom/zuq3r/core/economy/listeners/TeamListener$AnchorActivation;", "sourceTtlMillis", "", "onTeamChat", "", "event", "Lorg/bukkit/event/player/AsyncPlayerChatEvent;", "onTeamDamageByEntity", "Lorg/bukkit/event/entity/EntityDamageByEntityEvent;", "onAnchorDamage", "Lorg/bukkit/event/entity/EntityDamageByBlockEvent;", "onAnchorDamageFallback", "Lorg/bukkit/event/entity/EntityDamageEvent;", "onCrystalDamaged", "onAnchorInteract", "Lorg/bukkit/event/player/PlayerInteractEvent;", "onWindChargeUse", "onBlockedInteraction", "getDamagerPlayer", "Lorg/bukkit/entity/Player;", "damager", "Lorg/bukkit/entity/Entity;", "handleCrystalExplosion", "victim", "isWithinRange", "", "attacker", "areAllies", "logAllyCancel", "source", "", "findRecentAnchorActivation", "location", "Lorg/bukkit/Location;", "getAnchorExplosionRange", "", "getRecentSource", "T", "map", "key", "(Ljava/util/Map;Ljava/lang/Object;)Lcom/zuq3r/core/economy/listeners/TeamListener$SourceRecord;", "checkTeam", "team1", "Lcom/zuq3r/core/economy/data/team/Team;", "team2", "AnchorActivation", "SourceRecord", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamListener.kt\ncom/zuq3r/core/economy/listeners/TeamListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,323:1\n1#2:324\n*E\n"})
public final class TeamListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TeamListener::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy teamManager$delegate = LazyKt.lazy(() -> TeamListener.teamManager_delegate$lambda$0(this));
   @NotNull
   private final Lazy combatManager$delegate = LazyKt.lazy(() -> TeamListener.combatManager_delegate$lambda$0(this));
   @NotNull
   private final Map<UUID, SourceRecord> crystalSources = (Map)(new LinkedHashMap());
   @NotNull
   private final List<AnchorActivation> anchorActivations = (List)(new ArrayList());
   private final long sourceTtlMillis = 5000L;

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final TeamManager getTeamManager() {
      Lazy var1 = this.teamManager$delegate;
      return (TeamManager)var1.getValue();
   }

   private final CombatManager getCombatManager() {
      Lazy var1 = this.combatManager$delegate;
      return (CombatManager)var1.getValue();
   }

   @EventHandler
   public final void onTeamChat(@NotNull AsyncPlayerChatEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         TeamManager var5 = this.getTeamManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team var6 = var5.getTeam(var10001);
         if (var6 != null) {
            Team team = var6;
            ProfileManager var7 = this.getPlugin().getManagerHandler().getProfileManager();
            var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var8 = var7.getProfile(var10001);
            if (var8 != null) {
               Profile profile = var8;
               if (!team.isLeader(player)) {
                  var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  if (!team.getPermission(var10001, TeamPermission.SPEAK_CHAT)) {
                     player.sendMessage(CC.INSTANCE.translate("&cYou don't have permissions to do this."));
                     return;
                  }
               }

               if (profile.getTeamChat()) {
                  event.setCancelled(true);
                  TeamManager var9 = this.getTeamManager();
                  String var10002 = player.getName();
                  var9.broadcast(team, "&b[TEAM] " + var10002 + ": &f" + event.getMessage());
               }

            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onTeamDamageByEntity(@NotNull EntityDamageByEntityEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            boolean combat = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.ENABLED", true);
            boolean crystal = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.ENDER-CRYSTAL", false);
            boolean enderPearl = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.ENDER-PEARL", false);
            boolean respawnAnchor = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.RESPAWN-ANCHOR", false);
            boolean windCharge = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.WIND-CHARGE", true);
            if (event.getEntity().hasMetadata("NPC")) {
               event.setCancelled(true);
            } else {
               Entity var9 = event.getEntity();
               Player var10000 = var9 instanceof Player ? (Player)var9 : null;
               if ((var9 instanceof Player ? (Player)var9 : null) != null) {
                  Player victim = var10000;
                  if (event.getDamager() instanceof EnderCrystal) {
                     this.handleCrystalExplosion(event, victim);
                     if (!event.isCancelled()) {
                        if (combat && crystal) {
                           this.getCombatManager().addCombat(victim);
                        }

                     }
                  } else if (event.getDamager() instanceof EnderPearl) {
                     if (combat && enderPearl) {
                        this.getCombatManager().addCombat(victim);
                     }

                  } else {
                     Entity var10001 = event.getDamager();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getDamager(...)");
                     var10000 = this.getDamagerPlayer(var10001);
                     if (var10000 != null) {
                        Player damager = var10000;
                        if (!Intrinsics.areEqual(damager.getUniqueId(), victim.getUniqueId())) {
                           if (this.areAllies(damager, victim)) {
                              event.setCancelled(true);
                              this.logAllyCancel(damager, victim, "ENTITY_DAMAGE");
                           } else {
                              if (combat) {
                                 this.getCombatManager().addCombat(victim);
                                 this.getCombatManager().addCombat(damager);
                              }

                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onAnchorDamage(@NotNull EntityDamageByBlockEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            if (event.getCause() == DamageCause.BLOCK_EXPLOSION) {
               Entity var4 = event.getEntity();
               Player var10000 = var4 instanceof Player ? (Player)var4 : null;
               if ((var4 instanceof Player ? (Player)var4 : null) != null) {
                  Player victim = var10000;
                  Block var11 = event.getDamager();
                  if (var11 != null) {
                     Block block = var11;
                     if (block.getType() == Material.RESPAWN_ANCHOR) {
                        boolean combat = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.ENABLED", true);
                        boolean respawnAnchor = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.RESPAWN-ANCHOR", false);
                        Location var10001 = block.getLocation();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
                        AnchorActivation activation = this.findRecentAnchorActivation(var10001);
                        Player var12;
                        if (activation != null) {
                           int var9 = 0;
                           var12 = Bukkit.getPlayer(activation.getAttackerId());
                        } else {
                           var12 = null;
                        }

                        Player attacker = var12;
                        if (attacker != null && !Intrinsics.areEqual(attacker.getUniqueId(), victim.getUniqueId()) && this.areAllies(attacker, victim)) {
                           event.setCancelled(true);
                           this.logAllyCancel(attacker, victim, "RESPAWN_ANCHOR");
                        } else {
                           if (combat && respawnAnchor) {
                              this.getCombatManager().addCombat(victim);
                           }

                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onAnchorDamageFallback(@NotNull EntityDamageEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            if (!(event instanceof EntityDamageByBlockEvent)) {
               if (event.getCause() == DamageCause.BLOCK_EXPLOSION) {
                  Entity var4 = event.getEntity();
                  Player var10000 = var4 instanceof Player ? (Player)var4 : null;
                  if ((var4 instanceof Player ? (Player)var4 : null) != null) {
                     Player victim = var10000;
                     Location var10001 = victim.getLocation();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
                     AnchorActivation var6 = this.findRecentAnchorActivation(var10001);
                     if (var6 != null) {
                        AnchorActivation activation = var6;
                        Player var7 = Bukkit.getPlayer(activation.getAttackerId());
                        if (var7 != null) {
                           Player attacker = var7;
                           if (!Intrinsics.areEqual(attacker.getUniqueId(), victim.getUniqueId())) {
                              if (this.areAllies(attacker, victim)) {
                                 event.setCancelled(true);
                                 this.logAllyCancel(attacker, victim, "RESPAWN_ANCHOR");
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onCrystalDamaged(@NotNull EntityDamageByEntityEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         Entity var4 = event.getEntity();
         EnderCrystal var10000 = var4 instanceof EnderCrystal ? (EnderCrystal)var4 : null;
         if ((var4 instanceof EnderCrystal ? (EnderCrystal)var4 : null) != null) {
            EnderCrystal crystal = var10000;
            Entity var10001 = event.getDamager();
            Intrinsics.checkNotNullExpressionValue(var10001, "getDamager(...)");
            Player var8 = this.getDamagerPlayer(var10001);
            if (var8 != null) {
               Player damager = var8;
               Map var7 = this.crystalSources;
               UUID var5 = crystal.getUniqueId();
               UUID var10002 = damager.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10002, "getUniqueId(...)");
               String var10003 = damager.getName();
               Intrinsics.checkNotNullExpressionValue(var10003, "getName(...)");
               SourceRecord var6 = new SourceRecord(var10002, var10003, System.currentTimeMillis());
               var7.put(var5, var6);
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onAnchorInteract(@NotNull PlayerInteractEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            Block var10000 = event.getClickedBlock();
            if (var10000 != null) {
               Block block = var10000;
               if (block.getType() == Material.RESPAWN_ANCHOR) {
                  List var3 = this.anchorActivations;
                  UUID var10003 = event.getPlayer().getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10003, "getUniqueId(...)");
                  String var10004 = event.getPlayer().getName();
                  Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
                  Location var10005 = block.getLocation().clone();
                  Intrinsics.checkNotNullExpressionValue(var10005, "clone(...)");
                  var3.add(new AnchorActivation(var10003, var10004, var10005, System.currentTimeMillis()));
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onWindChargeUse(@NotNull PlayerInteractEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         ItemStack var10000 = event.getItem();
         if (var10000 != null) {
            ItemStack item = var10000;
            if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
               if (Intrinsics.areEqual(item.getType().name(), "WIND_CHARGE")) {
                  boolean combat = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.ENABLED", true);
                  boolean windCharge = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.WIND-CHARGE", true);
                  if (combat && windCharge) {
                     CombatManager var5 = this.getCombatManager();
                     Player var10001 = event.getPlayer();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getPlayer(...)");
                     var5.addCombat(var10001);
                  }

               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onBlockedInteraction(@NotNull PlayerInteractEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ItemStack var8 = event.getItem();
         if (var8 != null) {
            ItemStack item = var8;
            if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
               boolean combat = this.getPlugin().getMainConfig().getConfig().getBoolean("COMBAT-MANAGER.ENABLED", true);
               if (combat && this.getCombatManager().isInCombat(player)) {
                  String interactionsConfig = "COMBAT-MANAGER.BLOCK-INTERACTIONS";
                  boolean enabled = this.getPlugin().getMainConfig().getConfig().getBoolean(interactionsConfig + ".ENABLED", false);
                  if (enabled) {
                     List var9 = this.getPlugin().getMainConfig().getConfig().getStringList(interactionsConfig + ".ITEMS");
                     Intrinsics.checkNotNullExpressionValue(var9, "getStringList(...)");
                     List blockedItems = var9;
                     if (blockedItems.contains(item.getType().name())) {
                        event.setCancelled(true);
                        CC var10001 = CC.INSTANCE;
                        String var10002 = this.getPlugin().getMainConfig().getConfig().getString("COMBAT-MANAGER.BLOCK-MESSAGE");
                        Intrinsics.checkNotNull(var10002);
                        player.sendMessage(var10001.translate(var10002));
                     }

                  }
               }
            }
         }
      }
   }

   private final Player getDamagerPlayer(Entity damager) {
      EnderCrystal var10000 = null;
      if (damager instanceof Player var10000_382) {
         ;
      } else if (damager instanceof Projectile) {
         ProjectileSource shooter = ((Projectile)damager).getShooter();
       var10000_382 = shooter instanceof Player ? (Player)shooter : null;
      } else {
       var10000_382 = null;
      }

      return var10000_382;
   }

   private final void handleCrystalExplosion(EntityDamageByEntityEvent event, Player victim) {
      Entity var5 = event.getDamager();
      EnderCrystal var10000 = var5 instanceof EnderCrystal ? (EnderCrystal)var5 : null;
      if ((var5 instanceof EnderCrystal ? (EnderCrystal)var5 : null) != null) {
         EnderCrystal crystal = var10000;
         SourceRecord var7 = this.getRecentSource(this.crystalSources, crystal.getUniqueId());
         if (var7 != null) {
            SourceRecord source = var7;
            Player var8 = Bukkit.getPlayer(source.getAttackerId());
            if (var8 != null) {
               Player attacker = var8;
               if (!Intrinsics.areEqual(attacker.getUniqueId(), victim.getUniqueId())) {
                  if (this.areAllies(attacker, victim)) {
                     event.setCancelled(true);
                     this.logAllyCancel(attacker, victim, "ENDER_CRYSTAL");
                  }
               }
            }
         }
      }
   }

   private final boolean isWithinRange(Player attacker, Player victim) {
      if (!Intrinsics.areEqual(attacker.getWorld(), victim.getWorld())) {
         return false;
      } else {
         double range = this.getPlugin().getMainConfig().getConfig().getDouble("TEAM.ALLY-DAMAGE-RANGE", (double)5.0F);
         double rangeSquared = range * range;
         return attacker.getLocation().distanceSquared(victim.getLocation()) <= rangeSquared;
      }
   }

   private final boolean areAllies(Player attacker, Player victim) {
      TeamManager var10000 = this.getTeamManager();
      UUID var10001 = attacker.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team damagerTeam = var10000.getTeam(var10001);
      var10000 = this.getTeamManager();
      var10001 = victim.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team victimTeam = var10000.getTeam(var10001);
      return this.checkTeam(damagerTeam, victimTeam);
   }

   private final void logAllyCancel(Player attacker, Player victim, String source) {
      DebugUtils.INSTANCE.logDebug("TEAM_DAMAGE", "Cancelled ally damage. source=" + source + " attacker=" + attacker.getName() + " victim=" + victim.getName());
   }

   private final AnchorActivation findRecentAnchorActivation(Location location) {
      long now = System.currentTimeMillis();
      double range = this.getAnchorExplosionRange();
      double rangeSquared = range * range;
      AnchorActivation closest = null;
      double closestDistance = Double.MAX_VALUE;
      Iterator iterator = this.anchorActivations.iterator();

      while(iterator.hasNext()) {
         AnchorActivation activation = (AnchorActivation)iterator.next();
         if (now - activation.getTimestamp() > this.sourceTtlMillis) {
            iterator.remove();
         } else if (Intrinsics.areEqual(activation.getLocation().getWorld(), location.getWorld())) {
            double distance = activation.getLocation().distanceSquared(location);
            if (distance <= rangeSquared && distance < closestDistance) {
               closest = activation;
               closestDistance = distance;
            }
         }
      }

      return closest;
   }

   private final double getAnchorExplosionRange() {
      return this.getPlugin().getMainConfig().getConfig().getDouble("TEAM.ALLY-DAMAGE-RANGE", (double)5.0F);
   }

   private final <T> SourceRecord getRecentSource(Map<T, SourceRecord> map, T key) {
      SourceRecord var10000 = (SourceRecord)map.get(key);
      if (var10000 == null) {
         return null;
      } else {
         SourceRecord record = var10000;
         if (System.currentTimeMillis() - record.getTimestamp() > this.sourceTtlMillis) {
            map.remove(key);
            return null;
         } else {
            return record;
         }
      }
   }

   private final boolean checkTeam(Team team1, Team team2) {
      return team1 != null && team2 != null && Intrinsics.areEqual(team1.getId(), team2.getId()) && !team1.getPvp() && !team2.getPvp();
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final TeamManager teamManager_delegate$lambda$0(TeamListener this$0) {
      return this$0.getPlugin().getManagerHandler().getTeamManager();
   }

   private static final CombatManager combatManager_delegate$lambda$0(TeamListener this$0) {
      return this$0.getPlugin().getManagerHandler().getCombatManager();
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"},
      d2 = {"Lcom/zuq3r/core/economy/listeners/TeamListener$AnchorActivation;", "", "attackerId", "Ljava/util/UUID;", "attackerName", "", "location", "Lorg/bukkit/Location;", "timestamp", "", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Lorg/bukkit/Location;J)V", "getAttackerId", "()Ljava/util/UUID;", "getAttackerName", "()Ljava/lang/String;", "getLocation", "()Lorg/bukkit/Location;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Economy"}
   )
   private static final class AnchorActivation {
      @NotNull
      private final UUID attackerId;
      @NotNull
      private final String attackerName;
      @NotNull
      private final Location location;
      private final long timestamp;

      public AnchorActivation(@NotNull UUID attackerId, @NotNull String attackerName, @NotNull Location location, long timestamp) {
         super();
         Intrinsics.checkNotNullParameter(attackerId, "attackerId");
         Intrinsics.checkNotNullParameter(attackerName, "attackerName");
         Intrinsics.checkNotNullParameter(location, "location");
         this.attackerId = attackerId;
         this.attackerName = attackerName;
         this.location = location;
         this.timestamp = timestamp;
      }

      @NotNull
      public final UUID getAttackerId() {
         return this.attackerId;
      }

      @NotNull
      public final String getAttackerName() {
         return this.attackerName;
      }

      @NotNull
      public final Location getLocation() {
         return this.location;
      }

      public final long getTimestamp() {
         return this.timestamp;
      }

      @NotNull
      public final UUID component1() {
         return this.attackerId;
      }

      @NotNull
      public final String component2() {
         return this.attackerName;
      }

      @NotNull
      public final Location component3() {
         return this.location;
      }

      public final long component4() {
         return this.timestamp;
      }

      @NotNull
      public final AnchorActivation copy(@NotNull UUID attackerId, @NotNull String attackerName, @NotNull Location location, long timestamp) {
         Intrinsics.checkNotNullParameter(attackerId, "attackerId");
         Intrinsics.checkNotNullParameter(attackerName, "attackerName");
         Intrinsics.checkNotNullParameter(location, "location");
         return new AnchorActivation(attackerId, attackerName, location, timestamp);
      }

      // $FF: synthetic method
      public static AnchorActivation copy$default(AnchorActivation var0, UUID var1, String var2, Location var3, long var4, int var6, Object var7) {
         if ((var6 & 1) != 0) {
            var1 = var0.attackerId;
         }

         if ((var6 & 2) != 0) {
            var2 = var0.attackerName;
         }

         if ((var6 & 4) != 0) {
            var3 = var0.location;
         }

         if ((var6 & 8) != 0) {
            var4 = var0.timestamp;
         }

         return var0.copy(var1, var2, var3, var4);
      }

      @NotNull
      public String toString() {
         return "AnchorActivation(attackerId=" + this.attackerId + ", attackerName=" + this.attackerName + ", location=" + this.location + ", timestamp=" + this.timestamp + ")";
      }

      public int hashCode() {
         int result = this.attackerId.hashCode();
         result = result * 31 + this.attackerName.hashCode();
         result = result * 31 + this.location.hashCode();
         result = result * 31 + Long.hashCode(this.timestamp);
         return result;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AnchorActivation)) {
            return false;
         } else {
            AnchorActivation var2 = (AnchorActivation)other;
            if (!Intrinsics.areEqual(this.attackerId, var2.attackerId)) {
               return false;
            } else if (!Intrinsics.areEqual(this.attackerName, var2.attackerName)) {
               return false;
            } else if (!Intrinsics.areEqual(this.location, var2.location)) {
               return false;
            } else {
               return this.timestamp == var2.timestamp;
            }
         }
      }
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"},
      d2 = {"Lcom/zuq3r/core/economy/listeners/TeamListener$SourceRecord;", "", "attackerId", "Ljava/util/UUID;", "attackerName", "", "timestamp", "", "<init>", "(Ljava/util/UUID;Ljava/lang/String;J)V", "getAttackerId", "()Ljava/util/UUID;", "getAttackerName", "()Ljava/lang/String;", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Economy"}
   )
   private static final class SourceRecord {
      @NotNull
      private final UUID attackerId;
      @NotNull
      private final String attackerName;
      private final long timestamp;

      public SourceRecord(@NotNull UUID attackerId, @NotNull String attackerName, long timestamp) {
         super();
         Intrinsics.checkNotNullParameter(attackerId, "attackerId");
         Intrinsics.checkNotNullParameter(attackerName, "attackerName");
         this.attackerId = attackerId;
         this.attackerName = attackerName;
         this.timestamp = timestamp;
      }

      @NotNull
      public final UUID getAttackerId() {
         return this.attackerId;
      }

      @NotNull
      public final String getAttackerName() {
         return this.attackerName;
      }

      public final long getTimestamp() {
         return this.timestamp;
      }

      @NotNull
      public final UUID component1() {
         return this.attackerId;
      }

      @NotNull
      public final String component2() {
         return this.attackerName;
      }

      public final long component3() {
         return this.timestamp;
      }

      @NotNull
      public final SourceRecord copy(@NotNull UUID attackerId, @NotNull String attackerName, long timestamp) {
         Intrinsics.checkNotNullParameter(attackerId, "attackerId");
         Intrinsics.checkNotNullParameter(attackerName, "attackerName");
         return new SourceRecord(attackerId, attackerName, timestamp);
      }

      // $FF: synthetic method
      public static SourceRecord copy$default(SourceRecord var0, UUID var1, String var2, long var3, int var5, Object var6) {
         if ((var5 & 1) != 0) {
            var1 = var0.attackerId;
         }

         if ((var5 & 2) != 0) {
            var2 = var0.attackerName;
         }

         if ((var5 & 4) != 0) {
            var3 = var0.timestamp;
         }

         return var0.copy(var1, var2, var3);
      }

      @NotNull
      public String toString() {
         return "SourceRecord(attackerId=" + this.attackerId + ", attackerName=" + this.attackerName + ", timestamp=" + this.timestamp + ")";
      }

      public int hashCode() {
         int result = this.attackerId.hashCode();
         result = result * 31 + this.attackerName.hashCode();
         result = result * 31 + Long.hashCode(this.timestamp);
         return result;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof SourceRecord)) {
            return false;
         } else {
            SourceRecord var2 = (SourceRecord)other;
            if (!Intrinsics.areEqual(this.attackerId, var2.attackerId)) {
               return false;
            } else if (!Intrinsics.areEqual(this.attackerName, var2.attackerName)) {
               return false;
            } else {
               return this.timestamp == var2.timestamp;
            }
         }
      }
   }
}
