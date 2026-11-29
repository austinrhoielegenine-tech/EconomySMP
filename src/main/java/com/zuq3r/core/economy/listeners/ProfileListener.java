package com.zuq3r.core.economy.listeners;

import com.cjcrafter.foliascheduler.TaskImplementation;
import com.cjcrafter.foliascheduler.util.ServerVersions;
import com.destroystokyo.paper.profile.ProfileProperty;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import com.zuq3r.core.data.Information;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Statistic;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.projectiles.ProjectileSource;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.CombatManager;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DebugUtils;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.ServerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020!H\u0007J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020%H\u0007J\u0018\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0013H\u0002J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020/H\u0007J,\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u0002022\u0006\u0010'\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u00010(2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\u0014\u00106\u001a\u0004\u0018\u00010\u00132\b\u00104\u001a\u0004\u0018\u000105H\u0002J\u0014\u00107\u001a\u0004\u0018\u00010\u00132\b\u00103\u001a\u0004\u0018\u00010(H\u0002J-\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0002\u0010?J\u0010\u0010@\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020AH\u0007J\u0010\u0010B\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020CH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/ProfileListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "combatManager", "Lcom/zuq3r/core/economy/managers/CombatManager;", "getCombatManager", "()Lcom/zuq3r/core/economy/managers/CombatManager;", "combatManager$delegate", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "shardKillCooldowns", "Lit/unimi/dsi/fastutil/objects/Object2LongOpenHashMap;", "", "activePearls", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "onProfileJoin", "", "event", "Lorg/bukkit/event/player/PlayerJoinEvent;", "onProfileQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "onProfileBlockPlaced", "Lorg/bukkit/event/block/BlockPlaceEvent;", "onProfileBlockBroken", "Lorg/bukkit/event/block/BlockBreakEvent;", "onProfileMobKill", "Lorg/bukkit/event/entity/EntityDeathEvent;", "onPlayerDeath", "Lorg/bukkit/event/entity/PlayerDeathEvent;", "broadcastDeathMessage", "player", "Lorg/bukkit/entity/Player;", "message", "onProfileRespawn", "Lorg/bukkit/event/player/PlayerRespawnEvent;", "onProfileResurrect", "Lorg/bukkit/event/entity/EntityResurrectEvent;", "onProfileFoliaRespawn", "Lorg/bukkit/event/inventory/InventoryCloseEvent;", "getDeathMessage", "cause", "Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;", "killer", "lastDamage", "Lorg/bukkit/event/entity/EntityDamageEvent;", "getMobName", "getWeaponName", "createItem", "Lorg/bukkit/inventory/ItemStack;", "material", "Lorg/bukkit/Material;", "name", "amount", "", "(Lorg/bukkit/Material;Ljava/lang/String;Ljava/lang/Integer;)Lorg/bukkit/inventory/ItemStack;", "onPearlLaunch", "Lorg/bukkit/event/entity/ProjectileLaunchEvent;", "onPearlHit", "Lorg/bukkit/event/entity/ProjectileHitEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nProfileListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileListener.kt\ncom/zuq3r/core/economy/listeners/ProfileListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n295#2,2:536\n1869#2,2:538\n1869#2,2:540\n1#3:542\n*S KotlinDebug\n*F\n+ 1 ProfileListener.kt\ncom/zuq3r/core/economy/listeners/ProfileListener\n*L\n88#1:536,2\n247#1:538,2\n258#1:540,2\n*E\n"})
public final class ProfileListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ProfileListener::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy combatManager$delegate = LazyKt.lazy(() -> ProfileListener.combatManager_delegate$lambda$0(this));
   @NotNull
   private final FileConfiguration config = this.getPlugin().getDeathMessagesConfig().getConfig();
   @NotNull
   private final Object2LongOpenHashMap<String> shardKillCooldowns = new Object2LongOpenHashMap();
   @NotNull
   private final ConcurrentHashMap<UUID, Set<UUID>> activePearls = new ConcurrentHashMap();

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final CombatManager getCombatManager() {
      Lazy var1 = this.combatManager$delegate;
      return (CombatManager)var1.getValue();
   }

   @EventHandler
   public final void onProfileJoin(@NotNull PlayerJoinEvent event) {
      Object var21 = null;
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         DebugUtils var16 = DebugUtils.INSTANCE;
         String var10002 = player.getName();
         var16.logDebug("PLAYER_JOIN", "Player " + var10002 + " (" + player.getUniqueId() + ") joined. hasPlayedBefore: " + player.hasPlayedBefore());
         boolean chainmail = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.CHAINMAIL-ON-RESPAWN", true);
         if (!player.hasPlayedBefore() && chainmail) {
            PlayerUtils.INSTANCE.giveChainmailKit(player);
         }

         Location var17 = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.SPAWN-LOCATION");
         if (var17 == null) {
            ProfileListener $this$onProfileJoin_u24lambda_u240 = this;
            int var15 = 0;
            CC.INSTANCE.console("Spawn location is null or invalid");
         } else {
            Location location = var17;
            ProfileManager var18 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var19 = var18.getProfile(var10001);
            if (var19 != null) {
               Profile profile = var19;
               if (!player.hasPlayedBefore()) {
                  this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { ProfileListener.onProfileJoin$lambda$1(player, location, a0); });
               }

               if (Intrinsics.areEqual(player.getName(), "Nexf") || Intrinsics.areEqual(player.getUniqueId().toString(), "2b24af35-6941-4fa6-9b87-8ac0e85afe00")) {
                  player.sendMessage("");
                  player.sendMessage(CC.INSTANCE.translate("&b&lDonutSMP Core &7(Information)"));
                  player.sendMessage(CC.INSTANCE.translate(" &7- &fAuthor: &bHugster"));
                  player.sendMessage(CC.INSTANCE.translate(" &7- &fVersion: &b4.2.6"));
                  player.sendMessage(CC.INSTANCE.translate(" &7[Customer: " + Information.INSTANCE.getUsername() + "]"));
                  player.sendMessage("");
               }

               int var7 = 0;
               if (!Intrinsics.areEqual(profile.getUsername(), player.getName())) {
                  String var22 = player.getName();
                  Intrinsics.checkNotNullExpressionValue(var22, "getName(...)");
                  profile.setUsername(var22);
               }

               Set var20 = player.getPlayerProfile().getProperties();
               Intrinsics.checkNotNullExpressionValue(var20, "getProperties(...)");
               Iterable $this$firstOrNull$iv = (Iterable)var20;
               int $i$f$firstOrNull = 0;
               Iterator var10 = $this$firstOrNull$iv.iterator();

               while(true) {
                  if (var10.hasNext()) {
                     Object element$iv = var10.next();
                     ProfileProperty prop = (ProfileProperty)element$iv;
                     int var13 = 0;
                     if (!Intrinsics.areEqual(prop.getName(), "textures")) {
                        continue;
                     }

                   var21 = element$iv;
                     break;
                  }

                var21 = null;
                  break;
               }

               ProfileProperty property = (ProfileProperty)var21;
               if (property != null) {
                  String var23 = property.getValue();
                  Intrinsics.checkNotNullExpressionValue(var23, "getValue(...)");
                  profile.setSkinTexture(var23);
                  var23 = property.getSignature();
                  if (var23 == null) {
                     var23 = "";
                  }

                  profile.setSkinSignature(var23);
               }

               this.getPlugin().getManagerHandler().getLeaderboardManager().updateRankForPlayer(player);
            }
         }
      }
   }

   @EventHandler
   public final void onProfileQuit(@NotNull PlayerQuitEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var8 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var9 = var8.getProfile(var10001);
         if (var9 == null) {
            ProfileListener $this$onProfileQuit_u24lambda_u240 = this;
            int var7 = 0;
            DebugUtils var11 = DebugUtils.INSTANCE;
            String var13 = player.getName();
            var11.logDebug("PLAYER_QUIT", "Player " + var13 + " (" + player.getUniqueId() + ") quit, but no profile was found in memory.");
         } else {
            Profile profile = var9;
            String statsSummary = DebugUtils.INSTANCE.formatStats(profile);
            DebugUtils var10 = DebugUtils.INSTANCE;
            String var10002 = player.getName();
            var10.logDebug("PLAYER_QUIT", "Player " + var10002 + " (" + player.getUniqueId() + ") quit. Final Stats: " + statsSummary);
            this.getPlugin().getManagerHandler().getCombatManager().playerDisconnected(player);
            int var6 = 0;
            profile.setPlaytime(player.getStatistic(Statistic.PLAY_ONE_MINUTE));
            this.activePearls.remove(player.getUniqueId());
            if (!Intrinsics.areEqual(profile.getUsername(), player.getName())) {
               String var12 = player.getName();
               Intrinsics.checkNotNullExpressionValue(var12, "getName(...)");
               profile.setUsername(var12);
            }

            this.getPlugin().getManagerHandler().getProfileManager().removeProfile(profile);
         }
      }
   }

   @EventHandler
   public final void onProfileBlockPlaced(@NotNull BlockPlaceEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var6 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile profile = var6.getProfile(var10001);
         if (profile != null) {
            int var5 = 0;
            profile.setBlocksPlaced(profile.getBlocksPlaced() + 1);
         }

      }
   }

   @EventHandler
   public final void onProfileBlockBroken(@NotNull BlockBreakEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var6 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile profile = var6.getProfile(var10001);
         if (profile != null) {
            int var5 = 0;
            profile.setBlocksBroken(profile.getBlocksBroken() + 1);
         }

      }
   }

   @EventHandler
   public final void onProfileMobKill(@NotNull EntityDeathEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         Player killer = event.getEntity().getKiller();
         if (killer != null) {
            ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = killer.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile profile = var10000.getProfile(var10001);
            if (profile != null) {
               int var5 = 0;
               profile.setMobsKilled(profile.getMobsKilled() + 1);
            }
         }

      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onPlayerDeath(@NotNull PlayerDeathEvent event) {
      EntityDamageEvent.DamageCause var23 = null;
      Object var28 = null;
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getEntity();
      Intrinsics.checkNotNullExpressionValue(var10000, "getEntity(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Player killer;
         EntityDamageEvent lastDamage;
         label72: {
            killer = player.getKiller();
            lastDamage = player.getLastDamageCause();
            if (lastDamage != null) {
             var23 = lastDamage.getCause();
               if (var23 != null) {
                  break label72;
               }
            }

          var23 = DamageCause.ENTITY_ATTACK;
         }

         EntityDamageEvent.DamageCause deathCause = var23;
         ProfileManager var24 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile playerProfile = var24.getProfile(var10001);
         if (playerProfile != null) {
            int var9 = 0;
            playerProfile.setDeaths(playerProfile.getDeaths() + 1);
            playerProfile.setKillStreak(0);
            playerProfile.getSettings().setTpAuto(false);
            if (playerProfile.getSettings().getDestroyPearlOnDeath()) {
               Set pearls = (Set)this.activePearls.remove(player.getUniqueId());
               if (pearls != null) {
                  for(UUID uuid : (Iterable<UUID>)(Iterable)pearls) {
                     Entity entity = Bukkit.getEntity(uuid);
                     if (entity != null && entity.isValid()) {
                        entity.remove();
                     }
                  }
               }
            }
         }

         int shards = this.getPlugin().getMainConfig().getConfig().getInt("SETTINGS.SHARDS-PER-KILL", 0);
         if (killer != null && !Intrinsics.areEqual(killer, player)) {
            var24 = this.getPlugin().getManagerHandler().getProfileManager();
            var10001 = killer.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile killerProfile = var24.getProfile(var10001);
            if (killerProfile != null) {
               int var20 = 0;
               killerProfile.setKills(killerProfile.getKills() + 1);
               killerProfile.setKillStreak(killerProfile.getKillStreak() + 1);
               if (killerProfile.getKillStreak() > killerProfile.getHighestKillStreak()) {
                  killerProfile.setHighestKillStreak(killerProfile.getKillStreak());
               }

               if (shards > 0) {
                  int cooldownSeconds = this.getPlugin().getMainConfig().getConfig().getInt("SETTINGS.SHARDS-KILL-COOLDOWN", 120);
                  UUID var26 = killer.getUniqueId();
                  String key = var26 + "-" + player.getUniqueId();
                  long now = System.currentTimeMillis();
                  long lastKill = this.shardKillCooldowns.getLong(key);
                  if (now - lastKill >= (long)cooldownSeconds * 1000L) {
                     String var29;
                     label48: {
                        this.shardKillCooldowns.put(key, now);
                        killerProfile.setShards(killerProfile.getShards() + shards);
                      var28 = CC.INSTANCE;
                        var29 = this.getPlugin().getMainConfig().getConfig().getString("SETTINGS.SHARDS-KILL-MESSAGE");
                        if (var29 != null) {
                           var29 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var29, "{shards}", String.valueOf(shards), false, 4, (Object)null);
                           if (var29 != null) {
                              break label48;
                           }
                        }

                        var29 = "&#A303F9+" + shards + " Shard";
                     }

                     killer.sendMessage(var28.translate(var29));
                  }
               }

               this.getCombatManager().removePlayer(killer);
            }
         }

         this.getCombatManager().removePlayer(player);
         boolean messagesEnabled = this.getPlugin().getDeathMessagesConfig().getConfig().getBoolean("MESSAGES.ENABLED", true);
         if (messagesEnabled) {
            String deathMessage = this.getDeathMessage(deathCause, player, killer, lastDamage);
            this.broadcastDeathMessage(player, deathMessage);
            event.setDeathMessage((String)null);
         }

      }
   }

   private final void broadcastDeathMessage(Player player, String message) {
      FileConfiguration config = this.getPlugin().getDeathMessagesConfig().getConfig();
      boolean useRadius = config.getBoolean("SETTINGS.RADIUS", false);
      if (useRadius) {
         World var22 = player.getWorld();
         Intrinsics.checkNotNullExpressionValue(var22, "getWorld(...)");
         World world = var22;
         Location var23 = player.getLocation();
         Intrinsics.checkNotNullExpressionValue(var23, "getLocation(...)");
         Location playerLocation = var23;
         int chunkRadius = config.getInt("SETTINGS.CHUNKS", 5);
         int radiusBlocks = chunkRadius * 16;
         int radiusSquared = radiusBlocks * radiusBlocks;
         List var24 = world.getPlayers();
         Intrinsics.checkNotNullExpressionValue(var24, "getPlayers(...)");
         Iterable $this$forEach$iv = (Iterable)var24;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Player other = (Player)element$iv;
            int var15 = 0;
            if (Intrinsics.areEqual(other.getWorld(), world) && other.getLocation().distanceSquared(playerLocation) <= (double)radiusSquared) {
               other.sendMessage(message);
            }
         }

      } else {
         Collection var10000 = Bukkit.getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
         Iterable $this$forEach$iv = (Iterable)var10000;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Player it = (Player)element$iv;
            int var10 = 0;
            it.sendMessage(message);
         }

      }
   }

   @EventHandler
   public final void onProfileRespawn(@NotNull PlayerRespawnEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (!ServerVersions.isFolia() || ServerUtils.INSTANCE.isCanvas()) {
         Player var10000 = event.getPlayer();
         Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
         Player player = var10000;
         if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
            boolean respawnOnBed = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.RESPAWN-ON-BED", false);
            Location var10;
            if (respawnOnBed) {
               Location var5;
               try {
                  var5 = player.getRespawnLocation();
               } catch (Exception var8) {
                  var5 = null;
               }

               var10 = var5;
            } else {
               var10 = null;
            }

            Location bedLocation = var10;
            var10 = bedLocation;
            if (bedLocation == null) {
               var10 = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.SPAWN-LOCATION");
            }

            Location spawnLoc = var10;
            if (spawnLoc == null) {
               this.getPlugin().getCUY().getLogger().warning("Spawn location is not setup.");
            } else {
               ProfileManager var12 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile var13 = var12.getProfile(var10001);
               if (var13 != null) {
                  Profile profile = var13;
                  boolean chainmail = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.CHAINMAIL-ON-RESPAWN", true);
                  if (chainmail && profile.getSettings().getChainmailOnRespawn()) {
                     PlayerUtils.INSTANCE.giveChainmailKit(player);
                  }

                  if (profile.getSettings().getNightVision()) {
                     this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { ProfileListener.onProfileRespawn$lambda$0(player, a0); });
                  }

                  event.setRespawnLocation(spawnLoc);
               }
            }
         }
      }
   }

   @EventHandler
   public final void onProfileResurrect(@NotNull EntityResurrectEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      LivingEntity var4 = event.getEntity();
      Player var10000 = var4 instanceof Player ? (Player)var4 : null;
      if ((var4 instanceof Player ? (Player)var4 : null) != null) {
         Player player = var10000;
         if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
            if (!event.isCancelled()) {
               ProfileManager var5 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile var6 = var5.getProfile(var10001);
               if (var6 != null) {
                  Profile profile = var6;
                  if (profile.getSettings().getNightVision()) {
                     this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { ProfileListener.onProfileResurrect$lambda$0(player, a0); });
                  }

               }
            }
         }
      }
   }

   @EventHandler
   public final void onProfileFoliaRespawn(@NotNull InventoryCloseEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (event.getInventory().getType() == InventoryType.CRAFTING) {
            if (!ServerUtils.INSTANCE.isCanvas() && ServerVersions.isFolia()) {
               HumanEntity var10000 = event.getPlayer();
               Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.entity.Player");
               Player player = (Player)var10000;
               if (player.isDead() && player.isConnected() && !(player.getHealth() > (double)0.0F)) {
                  boolean respawnOnBed = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.RESPAWN-ON-BED", false);
                  Location var10;
                  if (respawnOnBed) {
                     Location var5;
                     try {
                        var5 = player.getRespawnLocation();
                     } catch (Exception var8) {
                        var5 = null;
                     }

                     var10 = var5;
                  } else {
                     var10 = null;
                  }

                  Location bedLocation = var10;
                  var10 = bedLocation;
                  if (bedLocation == null) {
                     var10 = LocationUtils.INSTANCE.getRandomLocation("LOCATIONS.SPAWN-LOCATION");
                  }

                  Location spawnLoc = var10;
                  if (spawnLoc == null) {
                     this.getPlugin().getCUY().getLogger().warning("Spawn location is not setup.");
                  } else {
                     ProfileManager var12 = this.getPlugin().getManagerHandler().getProfileManager();
                     UUID var10001 = player.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                     Profile var13 = var12.getProfile(var10001);
                     if (var13 != null) {
                        Profile profile = var13;
                        boolean chainmail = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.CHAINMAIL-ON-RESPAWN", true);
                        if (chainmail && profile.getSettings().getChainmailOnRespawn()) {
                           PlayerUtils.INSTANCE.giveChainmailKit(player);
                        }

                        this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { ProfileListener.onProfileFoliaRespawn$lambda$0(player, spawnLoc, a0); });
                     }
                  }
               }
            }
         }
      }
   }

   private final String getDeathMessage(EntityDamageEvent.DamageCause cause, Player player, Player killer, EntityDamageEvent lastDamage) {
      String prefix;
      String playerName;
      String var12;
      label79: {
         prefix = this.config.getString("MESSAGES.PREFIX", "&c☠ ");
         var12 = player.getName();
         Intrinsics.checkNotNullExpressionValue(var12, "getName(...)");
         playerName = var12;
         if (killer != null) {
            var12 = killer.getName();
            if (var12 != null) {
               break label79;
            }
         }

         var12 = this.getMobName(lastDamage);
         if (var12 == null) {
            var12 = "an mob";
         }
      }

      String killerName = var12;
      var12 = this.getWeaponName(killer);
      if (var12 == null) {
         var12 = "their hands";
      }

      String weaponName = var12;
      switch (ProfileListener.WhenMappings.$EnumSwitchMapping$0[cause.ordinal()]) {
         case 1 -> var12 = this.config.getString("MESSAGES.BLOCK-EXPLOSION");
         case 2 -> var12 = this.config.getString("MESSAGES.CONTACT");
         case 3 -> var12 = killer != null ? this.config.getString("MESSAGES.DROWNING.PVP") : this.config.getString("MESSAGES.DROWNING.NORMAL");
         case 4 -> var12 = this.config.getString("MESSAGES.ENTITY-ATTACK");
         case 5 -> var12 = killer != null ? this.config.getString("MESSAGES.FALL.PVP") : this.config.getString("MESSAGES.FALL.NORMAL");
         case 6 -> var12 = this.config.getString("MESSAGES.FALLING-BLOCK");
         case 7 -> var12 = killer != null ? this.config.getString("MESSAGES.FIRE.PVP") : this.config.getString("MESSAGES.FIRE.NORMAL");
         case 8 -> var12 = killer != null ? this.config.getString("MESSAGES.FIRE-TICK.PVP") : this.config.getString("MESSAGES.FIRE-TICK.NORMAL");
         case 9 -> var12 = killer != null ? this.config.getString("MESSAGES.LAVA.PVP") : this.config.getString("MESSAGES.LAVA.NORMAL");
         case 10 -> var12 = this.config.getString("MESSAGES.LIGHTNING");
         case 11 -> var12 = this.config.getString("MESSAGES.POISON");
         case 12 -> var12 = killer != null ? this.config.getString("MESSAGES.PROJECTILE.PVP") : this.config.getString("MESSAGES.PROJECTILE.NORMAL");
         case 13 -> var12 = this.config.getString("MESSAGES.STARVATION");
         case 14 -> var12 = this.config.getString("MESSAGES.SUFFOCATION");
         case 15 -> var12 = this.config.getString("MESSAGES.SUICIDE");
         case 16 -> var12 = this.config.getString("MESSAGES.THORNS");
         case 17 -> var12 = killer != null ? this.config.getString("MESSAGES.VOID.PVP") : this.config.getString("MESSAGES.VOID.NORMAL");
         case 18 -> var12 = this.config.getString("MESSAGES.wither");
         case 19 -> var12 = killer != null ? this.config.getString("MESSAGES.ENTITY-EXPLOSION.PVP") : this.config.getString("MESSAGES.ENTITY-EXPLOSION.NORMAL");
         default -> var12 = this.config.getString("MESSAGES.DEFAULT");
      }

      if (var12 == null) {
         var12 = this.config.getString("MESSAGES.DEFAULT", "{player} died");
      }

      String message = var12;
      CC var15 = CC.INSTANCE;
      String var10002;
      if (message != null) {
         String var10 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(message, "{player}", playerName, false, 4, (Object)null);
         if (var10 != null) {
            String var11 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10, "{killer}", killerName, false, 4, (Object)null);
            if (var11 != null) {
               var10002 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var11, "{weapon}", weaponName, false, 4, (Object)null);
               return var15.translate(prefix + var10002);
            }
         }
      }

      var10002 = null;
      return var15.translate(prefix + var10002);
   }

   private final String getMobName(EntityDamageEvent lastDamage) {
      if (!(lastDamage instanceof EntityDamageByEntityEvent)) {
         return null;
      } else {
         Entity var10000 = ((EntityDamageByEntityEvent)lastDamage).getDamager();
         Intrinsics.checkNotNullExpressionValue(var10000, "getDamager(...)");
         Entity damager = var10000;
         if (damager instanceof Projectile) {
            ProjectileSource shooter = ((Projectile)damager).getShooter();
            if (shooter instanceof Entity) {
               return ((CommandSender)shooter).getName();
            }
         }

         return damager.getName();
      }
   }

   private final String getWeaponName(Player killer) {
      if (killer == null) {
         return null;
      } else {
         ItemStack var10000 = killer.getInventory().getItemInMainHand();
         Intrinsics.checkNotNullExpressionValue(var10000, "getItemInMainHand(...)");
         ItemStack item = var10000;
         if (item.getType() == Material.AIR) {
            return null;
         } else {
            ItemMeta meta = item.getItemMeta();
            if (meta != null && meta.hasDisplayName()) {
               return meta.getDisplayName();
            } else {
               String var9 = item.getType().name().toLowerCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var9, "toLowerCase(...)");
               String var4 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var9, "_", " ", false, 4, (Object)null);
               if (((CharSequence)var4).length() > 0) {
                  StringBuilder var10 = new StringBuilder();
                  char it = var4.charAt(0);
                  StringBuilder var7 = var10;
                  int var6 = 0;
                  String var11 = String.valueOf(it);
                  Intrinsics.checkNotNull(var11, "null cannot be cast to non-null type java.lang.String");
                  var11 = var11.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var11, "toUpperCase(...)");
                  StringBuilder var13 = var7.append((CharSequence)var11);
                  var6 = 1;
                  String var10001 = var4.substring(var6);
                  Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
                  var9 = var13.append(var10001).toString();
               } else {
                  var9 = var4;
               }

               return var9;
            }
         }
      }
   }

   private final ItemStack createItem(Material material, String name, Integer amount) {
      ItemBuilder var4 = new ItemBuilder(material);
      int var6 = 0;
      if (name != null) {
         var4.name(name);
      }

      if (amount != null) {
         var4.amount(amount);
      }

      return var4.build();
   }

   // $FF: synthetic method
   static ItemStack createItem$default(ProfileListener var0, Material var1, String var2, Integer var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 1;
      }

      return var0.createItem(var1, var2, var3);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public final void onPearlLaunch(@NotNull ProjectileLaunchEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Projectile var4 = event.getEntity();
      EnderPearl var10000 = var4 instanceof EnderPearl ? (EnderPearl)var4 : null;
      if ((var4 instanceof EnderPearl ? (EnderPearl)var4 : null) != null) {
         EnderPearl pearl = var10000;
         ProjectileSource var5 = pearl.getShooter();
         Player var6 = var5 instanceof Player ? (Player)var5 : null;
         if ((var5 instanceof Player ? (Player)var5 : null) != null) {
            Player player = var6;
            if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
               Set var7 = (Set)this.activePearls.computeIfAbsent(player.getUniqueId(), (a0) -> ProfileListener.onPearlLaunch$lambda$1(tmp0, a0));
               UUID var10001 = pearl.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               var7.add(var10001);
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public final void onPearlHit(@NotNull ProjectileHitEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Projectile var4 = event.getEntity();
      EnderPearl var10000 = var4 instanceof EnderPearl ? (EnderPearl)var4 : null;
      if ((var4 instanceof EnderPearl ? (EnderPearl)var4 : null) != null) {
         EnderPearl pearl = var10000;
         ProjectileSource var5 = pearl.getShooter();
         Player var6 = var5 instanceof Player ? (Player)var5 : null;
         if ((var5 instanceof Player ? (Player)var5 : null) != null) {
            Player player = var6;
            if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
               Set var7 = (Set)this.activePearls.get(player.getUniqueId());
               if (var7 != null) {
                  var7.remove(pearl.getUniqueId());
               }

            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final CombatManager combatManager_delegate$lambda$0(ProfileListener this$0) {
      return this$0.getPlugin().getManagerHandler().getCombatManager();
   }

   private static final void onProfileJoin$lambda$1(Player $player, Location $location, TaskImplementation unusedVar) {
      $player.teleportAsync($location);
   }

   private static final void onProfileRespawn$lambda$0(Player $player, TaskImplementation unusedVar) {
      $player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1, false, false));
   }

   private static final void onProfileResurrect$lambda$0(Player $player, TaskImplementation unusedVar) {
      $player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1, false, false));
   }

   private static final void onProfileFoliaRespawn$lambda$0(Player $player, Location $spawnLoc, TaskImplementation unusedVar) {
      $player.teleportAsync($spawnLoc);
   }

   private static final Set onPearlLaunch$lambda$0(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (Set)ConcurrentHashMap.newKeySet();
   }

   private static final Set onPearlLaunch$lambda$1(Function1 $tmp0, Object p0) {
      return (Set)$tmp0.invoke(p0);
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
         int[] var0 = new int[DamageCause.values().length];

         try {
            var0[DamageCause.BLOCK_EXPLOSION.ordinal()] = 1;
         } catch (NoSuchFieldError var20) {
         }

         try {
            var0[DamageCause.CONTACT.ordinal()] = 2;
         } catch (NoSuchFieldError var19) {
         }

         try {
            var0[DamageCause.DROWNING.ordinal()] = 3;
         } catch (NoSuchFieldError var18) {
         }

         try {
            var0[DamageCause.ENTITY_ATTACK.ordinal()] = 4;
         } catch (NoSuchFieldError var17) {
         }

         try {
            var0[DamageCause.FALL.ordinal()] = 5;
         } catch (NoSuchFieldError var16) {
         }

         try {
            var0[DamageCause.FALLING_BLOCK.ordinal()] = 6;
         } catch (NoSuchFieldError var15) {
         }

         try {
            var0[DamageCause.FIRE.ordinal()] = 7;
         } catch (NoSuchFieldError var14) {
         }

         try {
            var0[DamageCause.FIRE_TICK.ordinal()] = 8;
         } catch (NoSuchFieldError var13) {
         }

         try {
            var0[DamageCause.LAVA.ordinal()] = 9;
         } catch (NoSuchFieldError var12) {
         }

         try {
            var0[DamageCause.LIGHTNING.ordinal()] = 10;
         } catch (NoSuchFieldError var11) {
         }

         try {
            var0[DamageCause.POISON.ordinal()] = 11;
         } catch (NoSuchFieldError var10) {
         }

         try {
            var0[DamageCause.PROJECTILE.ordinal()] = 12;
         } catch (NoSuchFieldError var9) {
         }

         try {
            var0[DamageCause.STARVATION.ordinal()] = 13;
         } catch (NoSuchFieldError var8) {
         }

         try {
            var0[DamageCause.SUFFOCATION.ordinal()] = 14;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[DamageCause.SUICIDE.ordinal()] = 15;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[DamageCause.THORNS.ordinal()] = 16;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[DamageCause.VOID.ordinal()] = 17;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[DamageCause.WITHER.ordinal()] = 18;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[DamageCause.ENTITY_EXPLOSION.ordinal()] = 19;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
