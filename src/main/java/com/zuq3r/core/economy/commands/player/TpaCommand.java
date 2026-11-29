package com.zuq3r.core.economy.commands.player;

import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Server;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Optional;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.tpa.TpaConfirmMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.SoundUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u001c\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/TpaCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "tpaInviteCommand", "", "player", "Lorg/bukkit/entity/Player;", "target", "tpaHereCommand", "tpaAcceptCommand", "tpaDenyCommand", "Economy"}
)
@SourceDebugExtension({"SMAP\nTpaCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TpaCommand.kt\ncom/zuq3r/core/economy/commands/player/TpaCommand\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
public final class TpaCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TpaCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"tpa"})
   public final void tpaInviteCommand(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (Intrinsics.areEqual(player, target)) {
            CC var10 = CC.INSTANCE;
            String var11 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.CANNOT-INVITE-YOURSELF");
            if (var11 == null) {
               var11 = "&cYou cannot invite yourself!";
            }

            player.sendMessage(var10.translate(var11));
         } else {
            ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var5 = var10000.getProfile(var10001);
            if (var5 != null) {
               Profile targetProfile = var5;
               if (!targetProfile.getSettings().getTpaRequests()) {
                  CC var9 = CC.INSTANCE;
                  String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.NOT-ACCEPTING-REQUESTS");
                  if (var10002 == null) {
                     var10002 = "&cThis player is not accepting requests.";
                  }

                  player.sendMessage(var9.translate(var10002));
               } else {
                  ProfileManager var6 = this.getPlugin().getManagerHandler().getProfileManager();
                  var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  Profile var7 = var6.getProfile(var10001);
                  if (var7 != null) {
                     Profile profile = var7;
                     if (profile.getSettings().getTpaConfirmMenus()) {
                        (new TpaConfirmMenu(target, false, "SENT")).openMenu(player);
                     } else {
                        this.getPlugin().getManagerHandler().getTpaManager().addTpaInvite(player, target);
                     }
                  }
               }
            }
         }
      }
   }

   @Command({"tpahere"})
   public final void tpaHereCommand(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (Intrinsics.areEqual(player, target)) {
            CC var10 = CC.INSTANCE;
            String var11 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.CANNOT-INVITE-YOURSELF");
            if (var11 == null) {
               var11 = "&cYou cannot invite yourself!";
            }

            player.sendMessage(var10.translate(var11));
         } else {
            ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var5 = var10000.getProfile(var10001);
            if (var5 != null) {
               Profile targetProfile = var5;
               if (!targetProfile.getSettings().getTpaHereRequests()) {
                  CC var9 = CC.INSTANCE;
                  String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.NOT-ACCEPTING-REQUESTS");
                  if (var10002 == null) {
                     var10002 = "&cThis player is not accepting requests.";
                  }

                  player.sendMessage(var9.translate(var10002));
               } else {
                  ProfileManager var6 = this.getPlugin().getManagerHandler().getProfileManager();
                  var10001 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                  Profile var7 = var6.getProfile(var10001);
                  if (var7 != null) {
                     Profile profile = var7;
                     if (profile.getSettings().getTpaConfirmMenus()) {
                        (new TpaConfirmMenu(target, true, "SENT")).openMenu(player);
                     } else {
                        this.getPlugin().getManagerHandler().getTpaManager().addTpaHereInvite(player, target);
                     }
                  }
               }
            }
         }
      }
   }

   @Command({"tpaaccept", "tpaccept"})
   public final void tpaAcceptCommand(@NotNull Player player, @Optional @Nullable Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var17 = var10000.getProfile(var10001);
         if (var17 != null) {
            Profile profile = var17;
            Player var18 = target;
            if (target == null) {
               TpaCommand $this$tpaAcceptCommand_u24lambda_u240 = this;
               int var7 = 0;
               UUID p0 = (UUID)CollectionsKt.firstOrNull($this$tpaAcceptCommand_u24lambda_u240.getPlugin().getManagerHandler().getTpaManager().getTpaInvites(player));
               if (p0 != null) {
                  Server var19 = $this$tpaAcceptCommand_u24lambda_u240.getPlugin().getCUY().getServer();
                  Intrinsics.checkNotNullExpressionValue(var19, "getServer(...)");
                  Server var10 = var19;
                  int var12 = 0;
                  var18 = var10.getPlayer(p0);
               } else {
                  var18 = null;
               }

               Player normalInvite = var18;
               UUID p0_164 = (UUID)CollectionsKt.firstOrNull($this$tpaAcceptCommand_u24lambda_u240.getPlugin().getManagerHandler().getTpaManager().getTpaHereInvites(player));
               if (p0_164 != null) {
                  Server var21 = $this$tpaAcceptCommand_u24lambda_u240.getPlugin().getCUY().getServer();
                  Intrinsics.checkNotNullExpressionValue(var21, "getServer(...)");
                  Server p0_168 = var21;
                  int var14 = 0;
                  var18 = p0_168.getPlayer(p0_168);
               } else {
                  var18 = null;
               }

               Player hereInvite = var18;
               var18 = normalInvite;
               if (normalInvite == null) {
                  var18 = hereInvite;
               }
            }

            Player tpaTarget = var18;
            if (tpaTarget == null) {
               CC var25 = CC.INSTANCE;
               String var27 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.NO-REQUEST");
               if (var27 == null) {
                  var27 = "&cNo teleport requests to accept.";
               }

               player.sendMessage(var25.translate(var27));
            } else {
               boolean hasNormalInvite = this.getPlugin().getManagerHandler().getTpaManager().getTpaInvites(player).contains(tpaTarget.getUniqueId());
               boolean hasHereInvite = this.getPlugin().getManagerHandler().getTpaManager().getTpaHereInvites(player).contains(tpaTarget.getUniqueId());
               if (profile.getSettings().getTpaConfirmMenus()) {
                  if (hasNormalInvite) {
                     (new TpaConfirmMenu(tpaTarget, false, "CONFIRM")).openMenu(player);
                  } else if (hasHereInvite) {
                     (new TpaConfirmMenu(tpaTarget, true, "CONFIRM")).openMenu(player);
                  } else {
                     CC var23 = CC.INSTANCE;
                     String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.NO-REQUEST");
                     Intrinsics.checkNotNull(var10002);
                     String var10004 = tpaTarget.getName();
                     Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
                     player.sendMessage(var23.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
                  }
               } else if (hasNormalInvite) {
                  this.getPlugin().getManagerHandler().getTpaManager().acceptTpaInvite(player, tpaTarget);
               } else if (hasHereInvite) {
                  this.getPlugin().getManagerHandler().getTpaManager().acceptTpaHereInvite(player, tpaTarget);
               } else {
                  CC var24 = CC.INSTANCE;
                  String var26 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.NO-REQUEST");
                  Intrinsics.checkNotNull(var26);
                  String var28 = tpaTarget.getName();
                  Intrinsics.checkNotNullExpressionValue(var28, "getName(...)");
                  player.sendMessage(var24.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var26, "{player}", var28, false, 4, (Object)null)));
               }

            }
         }
      }
   }

   @Command({"tpadeny", "tpacancel"})
   public final void tpaDenyCommand(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         List sentTpaInvites = this.getPlugin().getManagerHandler().getTpaManager().getSentTpaInvites(player);
         List sentTpaHereInvites = this.getPlugin().getManagerHandler().getTpaManager().getSentTpaHereInvites(player);
         if (sentTpaInvites.isEmpty() && sentTpaHereInvites.isEmpty()) {
            CC var4 = CC.INSTANCE;
            String var5 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.NO-SENT-REQUESTS");
            if (var5 == null) {
               var5 = "&cThis teleport request doest not exist.";
            }

            player.sendMessage(var4.translate(var5));
            SoundUtils.INSTANCE.playSound(player, "commands.error", Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
         } else {
            this.getPlugin().getManagerHandler().getTpaManager().cancelAllSentInvites(player);
            CC var10001 = CC.INSTANCE;
            String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TPA.CANCELLED-REQUESTS");
            if (var10002 == null) {
               var10002 = "&7You canceled your tpa requests.";
            }

            player.sendMessage(var10001.translate(var10002));
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
