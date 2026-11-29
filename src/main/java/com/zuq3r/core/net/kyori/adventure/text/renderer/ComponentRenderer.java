package com.zuq3r.core.net.kyori.adventure.text.renderer;

import java.util.function.Function;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface ComponentRenderer<C> {
   @NotNull Component render(final @NotNull Component component, final @NotNull C context);

   default <T> ComponentRenderer<T> mapContext(final Function<T, C> transformer) {
      return (var2, var3) -> this.render(var2, transformer.apply(var3));
   }
}
