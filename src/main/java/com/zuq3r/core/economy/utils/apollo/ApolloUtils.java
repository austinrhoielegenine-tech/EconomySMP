package com.zuq3r.core.economy.utils.apollo;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.module.ApolloModuleManager;
import com.lunarclient.apollo.module.richpresence.RichPresenceModule;
import com.lunarclient.apollo.module.richpresence.ServerRichPresence;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/utils/apollo/ApolloUtils;", "", "<init>", "()V", "apolloModuleManager", "Lcom/lunarclient/apollo/module/ApolloModuleManager;", "kotlin.jvm.PlatformType", "serverRichPresence", "", "player", "Lorg/bukkit/entity/Player;", "playerState", "", "gameState", "gameName", "variant", "worldName", "Economy"}
)
public final class ApolloUtils {
   @NotNull
   public static final ApolloUtils INSTANCE = new ApolloUtils();
   private static final ApolloModuleManager apolloModuleManager = Apollo.getModuleManager();

   private ApolloUtils() {
   }

   public final void serverRichPresence(@NotNull Player player, @NotNull String playerState, @NotNull String gameState, @NotNull String gameName, @NotNull String variant, @NotNull String worldName) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(playerState, "playerState");
      Intrinsics.checkNotNullParameter(gameState, "gameState");
      Intrinsics.checkNotNullParameter(gameName, "gameName");
      Intrinsics.checkNotNullParameter(variant, "variant");
      Intrinsics.checkNotNullParameter(worldName, "worldName");
      Apollo.getPlayerManager().getPlayer(player.getUniqueId()).ifPresent(ApolloUtils::serverRichPresence$lambda$1);
   }

   private static final Unit serverRichPresence$lambda$0(String $gameName, String $gameState, String $playerState, String $variant, String $worldName, ApolloPlayer apolloPlayer) {
      Intrinsics.checkNotNullParameter(apolloPlayer, "apolloPlayer");
      ((RichPresenceModule)apolloModuleManager.getModule(RichPresenceModule.class)).overrideServerRichPresence((Recipients)apolloPlayer, ServerRichPresence.builder().gameName($gameName).gameState($gameState).playerState($playerState).gameVariantName($variant).mapName($worldName).subServerName("Economy").build());
      return Unit.INSTANCE;
   }

   private static final void serverRichPresence$lambda$1(Function1 $tmp0, Object p0) {
      $tmp0.invoke(p0);
   }
}
