package com.zuq3r.core.net.kyori.adventure.text.event;

import java.util.function.UnaryOperator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface HoverEventSource<V> {
   static <V> @Nullable HoverEvent<V> unbox(final @Nullable HoverEventSource<V> source) {
      return source != null ? source.asHoverEvent() : null;
   }

   default @NotNull HoverEvent<V> asHoverEvent() {
      return this.asHoverEvent(UnaryOperator.identity());
   }

   @NotNull HoverEvent<V> asHoverEvent(final @NotNull UnaryOperator<V> op);
}
