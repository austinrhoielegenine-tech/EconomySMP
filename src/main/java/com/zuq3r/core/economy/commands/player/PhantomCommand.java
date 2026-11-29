package com.zuq3r.core.economy.commands.player;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/PhantomCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onPhantom", "", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class PhantomCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(PhantomCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"phantom"})
   public final void onPhantom(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var3 = var10000.getProfile(var10001);
         if (var3 != null) {
            Profile profile = var3;
            profile.getSettings().setDisablePhantomSpawn(!profile.getSettings().getDisablePhantomSpawn());
            String var5;
            if (profile.getSettings().getDisablePhantomSpawn()) {
               CC var4 = CC.INSTANCE;
               String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("PHANTOM.ENABLED");
               if (var10002 == null) {
                  var10002 = "&7You disabled phantoms spawning close to you";
               }

               var5 = var4.translate(var10002);
            } else {
               CC var6 = CC.INSTANCE;
               String var7 = this.getPlugin().getMessagesConfig().getConfig().getString("PHANTOM.DISABLED");
               if (var7 == null) {
                  var7 = "&7You enabled phantoms spawning close to you";
               }

               var5 = var6.translate(var7);
            }

            player.sendMessage(var5);
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
