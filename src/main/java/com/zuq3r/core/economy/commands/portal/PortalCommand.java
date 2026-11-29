package com.zuq3r.core.economy.commands.portal;

import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.portal.Portal;
import com.zuq3r.core.economy.data.wand.Wand;
import com.zuq3r.core.economy.managers.PortalManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Command({"portal"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0007J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0018"},
   d2 = {"Lcom/zuq3r/core/economy/commands/portal/PortalCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "portalManager", "Lcom/zuq3r/core/economy/managers/PortalManager;", "getPortalManager", "()Lcom/zuq3r/core/economy/managers/PortalManager;", "portalManager$delegate", "onPortalListCommand", "", "player", "Lorg/bukkit/entity/Player;", "onPortalCreateCommand", "name", "", "worldDestination", "onPortalDeleteCommand", "Economy"}
)
@SourceDebugExtension({"SMAP\nPortalCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortalCommand.kt\ncom/zuq3r/core/economy/commands/portal/PortalCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1869#2,2:74\n*S KotlinDebug\n*F\n+ 1 PortalCommand.kt\ncom/zuq3r/core/economy/commands/portal/PortalCommand\n*L\n31#1:74,2\n*E\n"})
public final class PortalCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(PortalCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy portalManager$delegate = LazyKt.lazy(PortalCommand::portalManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final PortalManager getPortalManager() {
      Lazy var1 = this.portalManager$delegate;
      return (PortalManager)var1.getValue();
   }

   @Subcommand({"list"})
   public final void onPortalListCommand(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Collection portals = this.getPortalManager().getAllPortals();
         if (portals.isEmpty()) {
            player.sendMessage(CC.INSTANCE.translate("&cNo portals have been created yet."));
         } else {
            player.sendMessage("");
            player.sendMessage(CC.INSTANCE.translate("&b&lPortals List &7(&f" + portals.size() + "&7)"));
            Iterable $this$forEach$iv = (Iterable)portals;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               Portal portal = (Portal)element$iv;
               int var8 = 0;
               CC var10001 = CC.INSTANCE;
               String var10002 = portal.getName();
               player.sendMessage(var10001.translate(" &7- &f" + var10002 + " &7(Dest: &f" + portal.getDestination() + "&7)"));
            }

            player.sendMessage(" ");
         }
      }
   }

   @Subcommand({"create"})
   public final void onPortalCreateCommand(@NotNull Player player, @NotNull String name, @NotNull String worldDestination) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(worldDestination, "worldDestination");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Wand var10000 = this.getPlugin().getManagerHandler().getWandManager().getWand(player);
         if (var10000 == null) {
            PortalCommand $this$onPortalCreateCommand_u24lambda_u240 = this;
            int var10 = 0;
            player.sendMessage(CC.INSTANCE.translate("&cWand not found."));
         } else {
            Wand wand = var10000;
            int var8 = 0;
            Pair var5 = new Pair(wand.getFirstLocation(), wand.getSecondLocation());
            Location firstLocation = (Location)var5.component1();
            Location secondLocation = (Location)var5.component2();
            if (firstLocation != null && secondLocation != null) {
               this.getPortalManager().createPortal(name, firstLocation, secondLocation, worldDestination);
               player.sendMessage(CC.INSTANCE.translate("&aPortal created successfully &7(" + name + ")."));
            } else {
               player.sendMessage(CC.INSTANCE.translate("&cWand locations are not selected."));
            }
         }
      }
   }

   @Subcommand({"delete"})
   public final void onPortalDeleteCommand(@NotNull Player player, @NotNull String name) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(name, "name");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getPortalManager().getPortalByName(name) != null) {
            this.getPortalManager().deletePortal(name);
            player.sendMessage(CC.INSTANCE.translate("&aPortal &7(" + name + ") &ahas been deleted."));
         } else {
            player.sendMessage(CC.INSTANCE.translate("&cPortal &6(" + name + ") &cdoes not exist."));
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final PortalManager portalManager_delegate$lambda$0(PortalCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getPortalManager();
   }
}
