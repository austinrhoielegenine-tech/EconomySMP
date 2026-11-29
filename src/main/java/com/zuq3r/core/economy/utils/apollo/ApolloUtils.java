package com.zuq3r.core.economy.utils.apollo;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/** Optional Apollo integration. This remains a safe no-op when Apollo's rich-presence API is unavailable. */
public final class ApolloUtils {
   public static final ApolloUtils INSTANCE = new ApolloUtils();
   private ApolloUtils() {}
   public void serverRichPresence(@NotNull Player player, @NotNull String playerState, @NotNull String gameState, @NotNull String gameName, @NotNull String variant, @NotNull String worldName) {
      // Rich-presence integration disabled for compatibility with Apollo versions lacking this module.
   }
}
