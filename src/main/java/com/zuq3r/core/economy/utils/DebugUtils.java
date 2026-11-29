package com.zuq3r.core.economy.utils;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"},
   d2 = {"Lcom/zuq3r/core/economy/utils/DebugUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "isDebugEnabled", "", "logStatsReset", "", "uuid", "Ljava/util/UUID;", "previousStats", "", "trigger", "logDebug", "category", "message", "formatStats", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "Economy"}
)
public final class DebugUtils {
   @NotNull
   public static final DebugUtils INSTANCE = new DebugUtils();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(DebugUtils::plugin_delegate$lambda$0);

   private DebugUtils() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final boolean isDebugEnabled() {
      return this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.DEBUG", false);
   }

   public final void logStatsReset(@NotNull UUID uuid, @NotNull String previousStats, @NotNull String trigger) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(previousStats, "previousStats");
      Intrinsics.checkNotNullParameter(trigger, "trigger");
      if (this.isDebugEnabled()) {
         String message = "&c[DEBUG][STATS_RESET] &7PlayerID: &e" + uuid + " &7| PreviousStats: &b" + previousStats + " &7| Trigger: &6" + trigger;
         CC.INSTANCE.console(message);
      }
   }

   public final void logDebug(@NotNull String category, @NotNull String message) {
      Intrinsics.checkNotNullParameter(category, "category");
      Intrinsics.checkNotNullParameter(message, "message");
      if (this.isDebugEnabled()) {
         CC.INSTANCE.console("&b[DEBUG][" + category + "] &f" + message);
      }
   }

   @NotNull
   public final String formatStats(@NotNull Profile profile) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      double var10000 = profile.getMoney();
      return "Money: " + var10000 + ", Shards: " + profile.getShards() + ", Kills: " + profile.getKills() + ", Deaths: " + profile.getDeaths();
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
