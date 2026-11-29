package com.zuq3r.core.economy.sell;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\bRN\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/sell/SellInventoryManager;", "", "<init>", "()V", "processingPlayers", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "", "isProcessing", "player", "Lorg/bukkit/entity/Player;", "setProcessing", "", "processing", "Economy"}
)
public final class SellInventoryManager {
   private final ConcurrentHashMap.KeySetView<UUID, Boolean> processingPlayers = ConcurrentHashMap.newKeySet();

   public final boolean isProcessing(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.processingPlayers.contains(player.getUniqueId());
   }

   public final void setProcessing(@NotNull Player player, boolean processing) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (processing) {
         this.processingPlayers.add(player.getUniqueId());
      } else {
         this.processingPlayers.remove(player.getUniqueId());
      }

   }
}
