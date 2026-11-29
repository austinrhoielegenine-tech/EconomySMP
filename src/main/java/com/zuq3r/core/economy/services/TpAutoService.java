package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/services/TpAutoService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "init", "", "update", "Economy"}
)
public final class TpAutoService {
   @NotNull
   private final EconomyPlugin plugin;

   public TpAutoService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { TpAutoService.init$lambda$0(this, a0); }, 20L, 20L);
   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         for(Player player : this.plugin.getCUY().getServer().getOnlinePlayers()) {
            ProfileManager var10000 = this.plugin.getManagerHandler().getProfileManager();
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var4 = var10000.getProfile(var10001);
            if (var4 != null) {
               Profile profile = var4;
               if (profile.getSettings().getTpAuto()) {
                  player.sendActionBar(CC.INSTANCE.translate("&aYou have tpauto on."));
               }
            }
         }

      }
   }

   private static final void init$lambda$0(TpAutoService this$0, TaskImplementation it) {
      this$0.update();
   }
}
