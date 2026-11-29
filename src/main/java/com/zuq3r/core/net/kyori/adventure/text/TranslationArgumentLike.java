package com.zuq3r.core.net.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface TranslationArgumentLike extends ComponentLike {
   @NotNull TranslationArgument asTranslationArgument();

   default @NotNull Component asComponent() {
      return this.asTranslationArgument().asComponent();
   }
}
