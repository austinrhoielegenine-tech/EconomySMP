package com.zuq3r.core.economy.commands.player;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.SoundUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/TpAutoCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onTpAuto", "", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class TpAutoCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TpAutoCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"tpauto"})
   public final void onTpAuto(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var9 = var10000.getProfile(var10001);
         if (var9 != null) {
            Profile profile = var9;
            profile.getSettings().setTpAuto(!profile.getSettings().getTpAuto());
            Player var10;
            String var12;
            if (profile.getSettings().getTpAuto()) {
               CC var11 = CC.INSTANCE;
               String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TPAUTO.ENABLED");
               if (var10002 == null) {
                  var10002 = "&7You turned on tpauto.";
               }

               String var3 = var11.translate(var10002);
               int var5 = 0;
               SoundUtils.INSTANCE.playSound(player, "tpauto.activate", Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
               var10 = player;
               var12 = var3;
            } else {
               CC var13 = CC.INSTANCE;
               String var14 = this.getPlugin().getMessagesConfig().getConfig().getString("TPAUTO.DISABLED");
               if (var14 == null) {
                  var14 = "&7You turned off tpauto.";
               }

               String var7 = var13.translate(var14);
               int var8 = 0;
               SoundUtils.INSTANCE.playSound(player, "tpauto.deactivate", Sound.BLOCK_BEACON_DEACTIVATE, 1.0F, 1.0F);
               var10 = player;
               var12 = var7;
            }

            var10.sendMessage(var12);
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
