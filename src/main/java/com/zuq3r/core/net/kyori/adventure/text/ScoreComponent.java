package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScoreComponent extends BuildableComponent<ScoreComponent, Builder>, ScopedComponent<ScoreComponent> {
   @NotNull String name();

   @Contract(
      pure = true
   )
   @NotNull ScoreComponent name(final @NotNull String name);

   @NotNull String objective();

   @Contract(
      pure = true
   )
   @NotNull ScoreComponent objective(final @NotNull String objective);

   /** @deprecated */
   @Deprecated
   @Nullable String value();

   /** @deprecated */
   @Deprecated
   @Contract(
      pure = true
   )
   @NotNull ScoreComponent value(final @Nullable String value);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("name", this.name()), ExaminableProperty.of("objective", this.objective()), ExaminableProperty.of("value", this.value())), BuildableComponent.super.examinableProperties());
   }

   public interface Builder extends ComponentBuilder<ScoreComponent, Builder> {
      @Contract("_ -> this")
      @NotNull Builder name(final @NotNull String name);

      @Contract("_ -> this")
      @NotNull Builder objective(final @NotNull String objective);

      /** @deprecated */
      @Deprecated
      @Contract("_ -> this")
      @NotNull Builder value(final @Nullable String value);
   }
}
