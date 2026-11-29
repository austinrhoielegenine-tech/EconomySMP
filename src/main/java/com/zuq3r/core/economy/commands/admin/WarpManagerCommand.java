package com.zuq3r.core.economy.commands.admin;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableWarp;
import com.zuq3r.core.economy.data.warp.Warp;
import com.zuq3r.core.economy.managers.WarpManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Command({"warpmanager"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u001a\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0018"},
   d2 = {"Lcom/zuq3r/core/economy/commands/admin/WarpManagerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "warpManager", "Lcom/zuq3r/core/economy/managers/WarpManager;", "getWarpManager", "()Lcom/zuq3r/core/economy/managers/WarpManager;", "warpManager$delegate", "onWarpManager", "", "player", "Lorg/bukkit/entity/Player;", "onCreate", "name", "", "onDelete", "onWarpListCommand", "Economy"}
)
@SourceDebugExtension({"SMAP\nWarpManagerCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WarpManagerCommand.kt\ncom/zuq3r/core/economy/commands/admin/WarpManagerCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1869#2,2:82\n1869#2,2:84\n*S KotlinDebug\n*F\n+ 1 WarpManagerCommand.kt\ncom/zuq3r/core/economy/commands/admin/WarpManagerCommand\n*L\n32#1:82,2\n76#1:84,2\n*E\n"})
public final class WarpManagerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(WarpManagerCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy warpManager$delegate = LazyKt.lazy(WarpManagerCommand::warpManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final WarpManager getWarpManager() {
      Lazy var1 = this.warpManager$delegate;
      return (WarpManager)var1.getValue();
   }

   @Command({"warpmanager"})
   public final void onWarpManager(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         String[] var3 = new String[]{"", "&b&lWarp Manager &7(Commands)", "&f/warpmanager create (name) &7- Create a warp", "&f/warpmanager delete (name) &7- Delete a warp", "&f/warpmanager list &7- Warp list", ""};
         List message = CollectionsKt.listOf(var3);
         Iterable $this$forEach$iv = (Iterable)message;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            player.sendMessage(CC.INSTANCE.translate(it));
         }

      }
   }

   @Subcommand({"create"})
   public final void onCreate(@NotNull Player player, @NotNull String name) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(name, "name");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getWarpManager().getWarpByName(name) != null) {
            player.sendMessage(CC.INSTANCE.translate("&cThis warp already exist."));
         } else {
            WarpManager var10000 = this.getWarpManager();
            Location var10002 = player.getLocation();
            Intrinsics.checkNotNullExpressionValue(var10002, "getLocation(...)");
            var10000.createWarp(name, var10002);
            player.sendMessage(CC.INSTANCE.translate("&aWarp created. &7(" + name + ")"));
         }
      }
   }

   @Subcommand({"delete"})
   public final void onDelete(@NotNull Player player, @AvailableWarp @NotNull String name) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(name, "name");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getWarpManager().getWarpByName(name) != null) {
            this.getWarpManager().deleteWarp(name);
            player.sendMessage(CC.INSTANCE.translate("&aWarp &7(" + name + ") &ahas been deleted."));
         } else {
            player.sendMessage(CC.INSTANCE.translate("&cWarp &6(" + name + ") &cdoes not exist."));
         }

      }
   }

   @Subcommand({"list"})
   public final void onWarpListCommand(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Collection warps = this.getWarpManager().getAllWarps();
         if (warps.isEmpty()) {
            player.sendMessage(CC.INSTANCE.translate("&cNo warps have been created yet."));
         } else {
            player.sendMessage("");
            player.sendMessage(CC.INSTANCE.translate("&b&lWarp List &7(&f" + warps.size() + "&7)"));
            Iterable $this$forEach$iv = (Iterable)warps;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               Warp warp = (Warp)element$iv;
               int var8 = 0;
               player.sendMessage(CC.INSTANCE.translate(" &7- &f" + warp.getName()));
            }

            player.sendMessage(" ");
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final WarpManager warpManager_delegate$lambda$0(WarpManagerCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getWarpManager();
   }
}
