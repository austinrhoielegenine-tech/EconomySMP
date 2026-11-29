package com.zuq3r.core.net.kyori.adventure.resource;

import java.util.UUID;
import java.util.function.BiConsumer;
import com.zuq3r.core.net.kyori.adventure.audience.Audience;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ResourcePackCallback {
   static @NotNull ResourcePackCallback noOp() {
      return ResourcePackCallbacks.NO_OP;
   }

   static @NotNull ResourcePackCallback onTerminal(final @NotNull BiConsumer<UUID, Audience> success, final @NotNull BiConsumer<UUID, Audience> failure) {
      return (var2, var3, var4) -> {
         if (var3 == ResourcePackStatus.SUCCESSFULLY_LOADED) {
            success.accept(var2, var4);
         } else if (!var3.intermediate()) {
            failure.accept(var2, var4);
         }

      };
   }

   void packEventReceived(final @NotNull UUID uuid, final @NotNull ResourcePackStatus status, final @NotNull Audience audience);
}
