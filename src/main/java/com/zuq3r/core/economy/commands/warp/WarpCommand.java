package com.zuq3r.core.economy.commands.warp;

import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableWarp;
import com.zuq3r.core.economy.data.warp.Warp;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.managers.WarpManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"},
   d2 = {"Lcom/zuq3r/core/economy/commands/warp/WarpCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "warpManager", "Lcom/zuq3r/core/economy/managers/WarpManager;", "getWarpManager", "()Lcom/zuq3r/core/economy/managers/WarpManager;", "warpManager$delegate", "teleportManager", "Lcom/zuq3r/core/economy/managers/TeleportManager;", "getTeleportManager", "()Lcom/zuq3r/core/economy/managers/TeleportManager;", "teleportManager$delegate", "onWarpUsage", "", "player", "Lorg/bukkit/entity/Player;", "warpName", "", "showAvailableWarps", "teleportToWarp", "warp", "Lcom/zuq3r/core/economy/data/warp/Warp;", "Economy"}
)
@SourceDebugExtension({"SMAP\nWarpCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WarpCommand.kt\ncom/zuq3r/core/economy/commands/warp/WarpCommand\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class WarpCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(WarpCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy warpManager$delegate = LazyKt.lazy(() -> WarpCommand.warpManager_delegate$lambda$0(this));
   @NotNull
   private final Lazy teleportManager$delegate = LazyKt.lazy(() -> WarpCommand.teleportManager_delegate$lambda$0(this));

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final WarpManager getWarpManager() {
      Lazy var1 = this.warpManager$delegate;
      return (WarpManager)var1.getValue();
   }

   private final TeleportManager getTeleportManager() {
      Lazy var1 = this.teleportManager$delegate;
      return (TeleportManager)var1.getValue();
   }

   @Command({"warp"})
   public final void onWarpUsage(@NotNull Player player, @AvailableWarp @Nullable String warpName) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (warpName == null) {
            this.showAvailableWarps(player);
         } else if (this.getWarpManager().getAllWarps().isEmpty()) {
            player.sendMessage(CC.INSTANCE.translate("&cNo warps available."));
         } else {
            Warp warp = this.getWarpManager().getWarpByName(warpName);
            if (warp != null) {
               this.teleportToWarp(player, warp);
            } else {
               player.sendMessage(CC.INSTANCE.translate("&cWarp '" + warpName + "' not found!"));
            }
         }

      }
   }

   private final void showAvailableWarps(Player player) {
      String var10000;
      label21: {
         Collection it = this.getWarpManager().getAllWarps();
         int var6 = 0;
         Collection var3 = !it.isEmpty() ? it : null;
         if (var3 != null) {
            String it_82 = com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)var3, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (kotlin.jvm.functions.Function1)((Object __x) -> WarpCommand.showAvailableWarps$lambda$1((Warp)__x)), 30, (Object)null);
            if (it_82 != null) {
               var10000 = it_82;
               break label21;
            }
         }

         var10000 = "No warps available";
      }

      String warpsList = var10000;
      player.sendMessage(CC.INSTANCE.translate("&cUsage: /warp (destination)"));
      player.sendMessage(CC.INSTANCE.translate("&cDestinations: " + warpsList));
   }

   private final void teleportToWarp(Player player, Warp warp) {
      Location var10000 = warp.cleanLocation();
      if (var10000 != null) {
         Location safeLocation = var10000;
         int var4 = 0;
         TeleportManager.addTeleport$default(this.getTeleportManager(), player, (Location)safeLocation, "WARP", 0L, (Function0)null, 24, (Object)null);
      } else {
         player.sendMessage(CC.INSTANCE.translate("&cInvalid warp location!"));
      }

   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final WarpManager warpManager_delegate$lambda$0(WarpCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getWarpManager();
   }

   private static final TeleportManager teleportManager_delegate$lambda$0(WarpCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getTeleportManager();
   }

   private static final CharSequence showAvailableWarps$lambda$1(Warp it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (CharSequence)it.getName();
   }
}
