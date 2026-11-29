package com.zuq3r.core.net.kyori.adventure.bossbar;

import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public interface BossBarImplementation {
   @Internal
   static <I extends BossBarImplementation> @NotNull I get(final @NotNull BossBar bar, final @NotNull Class<I> type) {
      return (I)BossBarImpl.ImplementationAccessor.get(bar, type);
   }

   @Internal
   default @NotNull Iterable<? extends BossBarViewer> viewers() {
      return Collections.emptyList();
   }

   @Internal
   public interface Provider {
      @Internal
      @NotNull BossBarImplementation create(final @NotNull BossBar bar);
   }
}
