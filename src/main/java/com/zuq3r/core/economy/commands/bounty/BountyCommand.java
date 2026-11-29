package com.zuq3r.core.economy.commands.bounty;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.OnlinePlayers;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.bounty.BountiesMenu;
import com.zuq3r.core.economy.ui.bounty.ConfirmBountyMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.Utilities;

@Command({"bounty", "bounties"})
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2*\u0010\u0010\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00120\u0011\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0007J\"\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/zuq3r/core/economy/commands/bounty/BountyCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getMessage", "", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "onBounty", "", "player", "Lorg/bukkit/entity/Player;", "username", "add", "amount", "Economy"}
)
@SourceDebugExtension({"SMAP\nBountyCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BountyCommand.kt\ncom/zuq3r/core/economy/commands/bounty/BountyCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,94:1\n13805#2,2:95\n*S KotlinDebug\n*F\n+ 1 BountyCommand.kt\ncom/zuq3r/core/economy/commands/bounty/BountyCommand\n*L\n26#1:95,2\n*E\n"})
public final class BountyCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(BountyCommand::plugin_delegate$lambda$0);
   @NotNull
   private final ConfigurationSection config;

   public BountyCommand() {
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("BOUNTY");
      if (var10001 == null) {
         throw new IllegalStateException("Bounty configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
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
            String key = (String)((Pair)element$iv).component1();
            String value = (String)((Pair)element$iv).component2();
            var13 = StringsKt.replace$default(var13, key, value, false, 4, (Object)null);
         }

         return CC.INSTANCE.translate(var13);
      }
   }

   @Command({"bounty", "bounties"})
   public final void onBounty(@NotNull Player player, @Optional @OnlinePlayers @Nullable String username) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (username == null) {
            (new BountiesMenu()).openMenu(player);
         } else {
            OfflinePlayer var10000 = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(username);
            if (var10000 == null) {
               BountyCommand $this$onBounty_u24lambda_u240 = this;
               int var7 = 0;
               player.sendMessage($this$onBounty_u24lambda_u240.getMessage("PLAYER-NOT-EXIST"));
            } else {
               OfflinePlayer targetPlayer = var10000;
               String var9 = targetPlayer.getUniqueId().toString();
               Intrinsics.checkNotNullExpressionValue(var9, "toString(...)");
               String targetUuid = var9;
               Bounty bounty = this.getPlugin().getManagerHandler().getBountyManager().getBounty(targetUuid);
               if (bounty != null) {
                  Pair[] $this$onBounty_u24lambda_u240 = new Pair[]{TuplesKt.to("{player}", username), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(bounty.getPrice()))};
                  player.sendMessage(this.getMessage("PLAYER-HAS-BOUNTY", $this$onBounty_u24lambda_u240));
               } else {
                  player.sendMessage(this.getMessage("NO-BOUNTY"));
               }

            }
         }
      }
   }

   @Subcommand({"add"})
   public final void add(@NotNull Player player, @OnlinePlayers @NotNull String username, @NotNull String amount) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(username, "username");
      Intrinsics.checkNotNullParameter(amount, "amount");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         OfflinePlayer var10000 = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(username);
         if (var10000 == null) {
            BountyCommand $this$add_u24lambda_u240 = this;
            int it = 0;
            player.sendMessage($this$add_u24lambda_u240.getMessage("PLAYER-NOT-EXIST"));
         } else {
            OfflinePlayer targetPlayer = var10000;
            Double amountFr = Utilities.INSTANCE.parseAmount(amount);
            if (amountFr == null) {
               player.sendMessage(CC.INSTANCE.translate("&cInvalid amount format. Use numbers with optional K, M, or B suffix (e.g. 100K, 1.5M, 2B)."));
            } else if (amountFr < (double)1.0F) {
               player.sendMessage(this.getMessage("MINIMUM-PRICE"));
            } else {
               String var10 = targetPlayer.getName();
               if (var10 != null) {
                  String it = var10;
                  int var8 = 0;
                  UUID var10002 = targetPlayer.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getUniqueId(...)");
                  (new ConfirmBountyMenu(var10002, it, amountFr)).openMenu(player);
               }

            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
