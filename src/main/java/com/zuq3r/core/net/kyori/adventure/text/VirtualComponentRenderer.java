package com.zuq3r.core.net.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnknownNullability;

public interface VirtualComponentRenderer<C> {
   @UnknownNullability ComponentLike apply(final @NotNull C context);

   default @NotNull String fallbackString() {
      return "";
   }
}
