package com.zuq3r.core.net.kyori.adventure.text.format;

import com.zuq3r.core.net.kyori.adventure.text.ComponentBuilder;
import com.zuq3r.core.net.kyori.adventure.text.ComponentBuilderApplicable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface StyleBuilderApplicable extends ComponentBuilderApplicable {
   @Contract(
      mutates = "param"
   )
   void styleApply(final Style.@NotNull Builder style);

   default void componentBuilderApply(final @NotNull ComponentBuilder<?, ?> component) {
      component.style(this::styleApply);
   }
}
