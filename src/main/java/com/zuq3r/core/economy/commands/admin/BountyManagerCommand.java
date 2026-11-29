package com.zuq3r.core.economy.commands.admin;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.managers.BountyManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Command({"bountymanager"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\"\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\"\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0015H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001a"},
   d2 = {"Lcom/zuq3r/core/economy/commands/admin/BountyManagerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "bountyManager", "Lcom/zuq3r/core/economy/managers/BountyManager;", "getBountyManager", "()Lcom/zuq3r/core/economy/managers/BountyManager;", "bountyManager$delegate", "onDefault", "", "sender", "Lorg/bukkit/command/CommandSender;", "onSet", "username", "Lorg/bukkit/OfflinePlayer;", "amount", "", "onAdd", "onRemove", "Economy"}
)
@SourceDebugExtension({"SMAP\nBountyManagerCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BountyManagerCommand.kt\ncom/zuq3r/core/economy/commands/admin/BountyManagerCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n1869#2,2:108\n*S KotlinDebug\n*F\n+ 1 BountyManagerCommand.kt\ncom/zuq3r/core/economy/commands/admin/BountyManagerCommand\n*L\n33#1:108,2\n*E\n"})
public final class BountyManagerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(BountyManagerCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy bountyManager$delegate = LazyKt.lazy(BountyManagerCommand::bountyManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final BountyManager getBountyManager() {
      Lazy var1 = this.bountyManager$delegate;
      return (BountyManager)var1.getValue();
   }

   @Command({"bountymanager"})
   public final void onDefault(@NotNull CommandSender sender) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         String[] var3 = new String[]{"", "&b&lBounty Manager &7(Commands)", "&f/bountymanager add (player) (amount)", "&f/bountymanager set (player) (amount)", "&f/bountymanager remove (player)", ""};
         List msg = CollectionsKt.listOf(var3);
         Iterable $this$forEach$iv = (Iterable)msg;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            sender.sendMessage(CC.INSTANCE.translate(it));
         }

      }
   }

   @Subcommand({"set"})
   public final void onSet(@NotNull CommandSender sender, @OnlinePlayers @NotNull OfflinePlayer username, double amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         String var10000 = username.getName();
         if (var10000 == null) {
            var10000 = "Unknown";
         }

         String name = var10000;
         var10000 = username.getUniqueId().toString();
         Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
         String uuid = var10000;
         if (amount < (double)0.0F) {
            sender.sendMessage(CC.INSTANCE.translate("&cAmount must be zero or greater."));
         } else {
            Bounty existing = this.getBountyManager().getBounty(uuid);
            if (amount == (double)0.0F) {
               if (existing == null) {
                  sender.sendMessage(CC.INSTANCE.translate("&cNo bounty found for &a" + name));
               } else {
                  this.getBountyManager().removeBounty(existing.getId());
                  sender.sendMessage(CC.INSTANCE.translate("&eYou removed the bounty for &a" + name));
               }
            } else {
               double delta = existing != null ? amount - existing.getPrice() : amount;
               if (delta != (double)0.0F) {
                  this.getBountyManager().addBounty(uuid, delta);
               }

               sender.sendMessage(CC.INSTANCE.translate("&eYou set bounty for &a" + name + " &eto &a$" + amount));
            }
         }
      }
   }

   @Subcommand({"add"})
   public final void onAdd(@NotNull CommandSender sender, @OnlinePlayers @NotNull OfflinePlayer username, double amount) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         String var10000 = username.getName();
         if (var10000 == null) {
            var10000 = "Unknown";
         }

         String name = var10000;
         if (amount <= (double)0.0F) {
            sender.sendMessage(CC.INSTANCE.translate("&cAmount must be greater than 0."));
         } else {
            var10000 = username.getUniqueId().toString();
            Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
            String uuid = var10000;
            Bounty existing = this.getBountyManager().getBounty(uuid);
            this.getBountyManager().addBounty(uuid, amount);
            if (existing != null) {
               sender.sendMessage(CC.INSTANCE.translate("&eYou increased bounty for &a" + name + " &eby &a$" + amount));
            } else {
               sender.sendMessage(CC.INSTANCE.translate("&eYou created a bounty of &a$" + amount + " &efor &a" + name));
            }

         }
      }
   }

   @Subcommand({"remove"})
   public final void onRemove(@NotNull CommandSender sender, @OnlinePlayers @NotNull OfflinePlayer username) {
      Intrinsics.checkNotNullParameter(sender, "sender");
      Intrinsics.checkNotNullParameter(username, "username");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         String var10000 = username.getName();
         if (var10000 == null) {
            var10000 = "Unknown";
         }

         String name = var10000;
         var10000 = username.getUniqueId().toString();
         Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
         String uuid = var10000;
         Bounty bounty = this.getBountyManager().getBounty(uuid);
         if (bounty == null) {
            sender.sendMessage(CC.INSTANCE.translate("&cNo bounty found for &a" + name));
         } else {
            this.getBountyManager().removeBounty(bounty.getId());
            sender.sendMessage(CC.INSTANCE.translate("&eYou removed the bounty for &a" + name));
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final BountyManager bountyManager_delegate$lambda$0(BountyManagerCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getBountyManager();
   }
}
