package com.zuq3r.core.economy.listeners;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.portal.Portal;
import com.zuq3r.core.economy.managers.PortalManager;
import com.zuq3r.core.economy.managers.RtpManager;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020'H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u001d\u001a&\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001b0\u001b \u001f*\u0012\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010 0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010!\u001a&\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001b0\u001b \u001f*\u0012\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010 0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("},
   d2 = {"Lcom/zuq3r/core/economy/listeners/PortalListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "portalManager", "Lcom/zuq3r/core/economy/managers/PortalManager;", "getPortalManager", "()Lcom/zuq3r/core/economy/managers/PortalManager;", "portalManager$delegate", "teleportManager", "Lcom/zuq3r/core/economy/managers/TeleportManager;", "getTeleportManager", "()Lcom/zuq3r/core/economy/managers/TeleportManager;", "teleportManager$delegate", "rtpManager", "Lcom/zuq3r/core/economy/managers/RtpManager;", "getRtpManager", "()Lcom/zuq3r/core/economy/managers/RtpManager;", "rtpManager$delegate", "portalCooldowns", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "processingPlayers", "", "kotlin.jvm.PlatformType", "", "ignoreMove", "onPlayerMove", "", "event", "Lorg/bukkit/event/player/PlayerMoveEvent;", "onQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPortalListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortalListener.kt\ncom/zuq3r/core/economy/listeners/PortalListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1761#2,3:91\n*S KotlinDebug\n*F\n+ 1 PortalListener.kt\ncom/zuq3r/core/economy/listeners/PortalListener\n*L\n40#1:91,3\n*E\n"})
public final class PortalListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(PortalListener::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy portalManager$delegate = LazyKt.lazy(() -> PortalListener.portalManager_delegate$lambda$0(this));
   @NotNull
   private final Lazy teleportManager$delegate = LazyKt.lazy(() -> PortalListener.teleportManager_delegate$lambda$0(this));
   @NotNull
   private final Lazy rtpManager$delegate = LazyKt.lazy(() -> PortalListener.rtpManager_delegate$lambda$0(this));
   @NotNull
   private final ConcurrentHashMap<UUID, Long> portalCooldowns = new ConcurrentHashMap();
   private final Set<UUID> processingPlayers = Collections.newSetFromMap((Map)(new ConcurrentHashMap()));
   private final Set<UUID> ignoreMove = Collections.newSetFromMap((Map)(new ConcurrentHashMap()));

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final PortalManager getPortalManager() {
      Lazy var1 = this.portalManager$delegate;
      return (PortalManager)var1.getValue();
   }

   private final TeleportManager getTeleportManager() {
      Lazy var1 = this.teleportManager$delegate;
      return (TeleportManager)var1.getValue();
   }

   private final RtpManager getRtpManager() {
      Lazy var1 = this.rtpManager$delegate;
      return (RtpManager)var1.getValue();
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public final void onPlayerMove(@NotNull PlayerMoveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         Location var10000 = event.getTo();
         Intrinsics.checkNotNullExpressionValue(var10000, "getTo(...)");
         Location to = var10000;
         var10000 = event.getFrom();
         Intrinsics.checkNotNullExpressionValue(var10000, "getFrom(...)");
         Location from = var10000;
         if (from.getBlockX() != to.getBlockX() || from.getBlockY() != to.getBlockY() || from.getBlockZ() != to.getBlockZ()) {
            Player var22 = event.getPlayer();
            Intrinsics.checkNotNullExpressionValue(var22, "getPlayer(...)");
            Player player = var22;
            UUID var23 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var23, "getUniqueId(...)");
            UUID uuid = var23;
            long now = System.currentTimeMillis();
            if (this.ignoreMove.contains(uuid)) {
               Collection portals = this.getPortalManager().getAllPortals();
               Iterable $this$any$iv = (Iterable)portals;
               int $i$f$any = 0;
               boolean var24;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var24 = false;
               } else {
                  Iterator var12 = $this$any$iv.iterator();

                  while(true) {
                     if (!var12.hasNext()) {
                        var24 = false;
                        break;
                     }

                     Object element$iv = var12.next();
                     Portal it = (Portal)element$iv;
                     int var15 = 0;
                     if (it.isInside(to)) {
                        var24 = true;
                        break;
                     }
                  }
               }

               boolean insideAny = var24;
               if (insideAny) {
                  event.setTo(event.getFrom());
                  return;
               }

               this.ignoreMove.remove(uuid);
            }

            if (!this.processingPlayers.contains(uuid) && !this.getTeleportManager().inTeleport(player)) {
               Long var25 = (Long)this.portalCooldowns.get(uuid);
               long lastUse = var25 != null ? var25 : 0L;
               if (now - lastUse >= 5000L) {
                  for(Portal portal : this.getPortalManager().getAllPortals()) {
                     if (portal.isInside(to) && !portal.isInside(from)) {
                        ((Map)this.portalCooldowns).put(uuid, now);
                        this.processingPlayers.add(uuid);
                        this.ignoreMove.add(uuid);
                        event.setTo(event.getFrom());
                        String destination = portal.getDestination();
                        this.getRtpManager().rtp(player, destination);
                        this.getPlugin().getFoliaScheduler().entity((Entity)player).runDelayed(() -> PortalListener.onPlayerMove$lambda$1(this, uuid), 200L);
                        return;
                     }
                  }

               }
            }
         }
      }
   }

   @EventHandler
   public final void onQuit(@NotNull PlayerQuitEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         UUID var10000 = event.getPlayer().getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10000, "getUniqueId(...)");
         UUID uuid = var10000;
         this.portalCooldowns.remove(uuid);
         this.processingPlayers.remove(uuid);
         this.ignoreMove.remove(uuid);
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final PortalManager portalManager_delegate$lambda$0(PortalListener this$0) {
      return this$0.getPlugin().getManagerHandler().getPortalManager();
   }

   private static final TeleportManager teleportManager_delegate$lambda$0(PortalListener this$0) {
      return this$0.getPlugin().getManagerHandler().getTeleportManager();
   }

   private static final RtpManager rtpManager_delegate$lambda$0(PortalListener this$0) {
      return this$0.getPlugin().getManagerHandler().getRtpManager();
   }

   private static final void onPlayerMove$lambda$1(PortalListener this$0, UUID $uuid) {
      this$0.processingPlayers.remove($uuid);
   }
}
