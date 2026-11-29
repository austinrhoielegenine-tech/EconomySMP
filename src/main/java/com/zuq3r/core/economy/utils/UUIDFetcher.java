package com.zuq3r.core.economy.utils;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"},
   d2 = {"Lcom/zuq3r/core/economy/utils/UUIDFetcher;", "", "<init>", "()V", "getUUID", "Ljava/util/UUID;", "name", "", "Economy"}
)
public final class UUIDFetcher {
   @NotNull
   public static final UUIDFetcher INSTANCE = new UUIDFetcher();

   private UUIDFetcher() {
   }

   @Nullable
   public final UUID getUUID(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      OfflinePlayer var10000 = Bukkit.getOfflinePlayer(name);
      Intrinsics.checkNotNullExpressionValue(var10000, "getOfflinePlayer(...)");
      OfflinePlayer offlinePlayer = var10000;
      return !offlinePlayer.hasPlayedBefore() && !offlinePlayer.isOnline() ? null : offlinePlayer.getUniqueId();
   }
}
