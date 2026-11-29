package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SelectorComponent extends BuildableComponent<SelectorComponent, Builder>, ScopedComponent<SelectorComponent> {
   @NotNull String pattern();

   @Contract(
      pure = true
   )
   @NotNull SelectorComponent pattern(final @NotNull String pattern);

   @Nullable Component separator();

   @NotNull SelectorComponent separator(final @Nullable ComponentLike separator);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("pattern", this.pattern()), ExaminableProperty.of("separator", (Object)this.separator())), BuildableComponent.super.examinableProperties());
   }

   public interface Builder extends ComponentBuilder<SelectorComponent, Builder> {
      @Contract("_ -> this")
      @NotNull Builder pattern(final @NotNull String pattern);

      @Contract("_ -> this")
      @NotNull Builder separator(final @Nullable ComponentLike separator);
   }
}
