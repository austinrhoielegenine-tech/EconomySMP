package com.zuq3r.core.net.kyori.adventure.text.event;

import com.zuq3r.core.net.kyori.adventure.audience.Audience;
import com.zuq3r.core.net.kyori.adventure.permission.PermissionChecker;
import com.zuq3r.core.net.kyori.adventure.util.Services;
import com.zuq3r.core.net.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackInternals {
   static final PermissionChecker ALWAYS_FALSE;
   static final ClickCallback.Provider PROVIDER;

   private ClickCallbackInternals() {
   }

   static {
      ALWAYS_FALSE = PermissionChecker.always(TriState.FALSE);
      PROVIDER = (ClickCallback.Provider)Services.service(ClickCallback.Provider.class).orElseGet(Fallback::new);
   }

   static final class Fallback implements ClickCallback.Provider {
      public @NotNull ClickEvent create(final @NotNull ClickCallback<Audience> callback, final ClickCallback.@NotNull Options options) {
         return ClickEvent.suggestCommand("Callbacks are not supported on this platform!");
      }
   }
}
