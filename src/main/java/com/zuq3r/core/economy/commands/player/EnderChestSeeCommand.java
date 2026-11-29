package com.zuq3r.core.economy.commands.player;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.player.EnderChestSeeMenu;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/EnderChestSeeCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onEnderChest", "", "player", "Lorg/bukkit/entity/Player;", "target", "Economy"}
)
public final class EnderChestSeeCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(EnderChestSeeCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"enderchestsee", "ecsee", "echestsee"})
   @CommandPermission("economy.enderchest.see")
   public final void onEnderChest(@NotNull Player player, @Optional @OnlinePlayers @Nullable Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
         if (!config.getBoolean("COMMANDS.ENDERCHEST-SEE", true)) {
            player.sendMessage(CC.INSTANCE.translate("&cThis command is currently disabled."));
         } else {
            Player var10000 = target;
            if (target == null) {
               var10000 = player;
            }

            Player targetPlayer = var10000;
            if (target != null && !player.hasPermission("economy.enderchest.others")) {
               player.sendMessage(CC.INSTANCE.translate("&cYou don't have permission to view other players' enderchests."));
            } else {
               (new EnderChestSeeMenu(targetPlayer)).openMenu(player);
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
