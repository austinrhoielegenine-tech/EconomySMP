package com.zuq3r.core.net.kyori.adventure.text;

import java.util.Objects;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface KeybindComponent extends BuildableComponent<KeybindComponent, Builder>, ScopedComponent<KeybindComponent> {
   @NotNull String keybind();

   @Contract(
      pure = true
   )
   @NotNull KeybindComponent keybind(final @NotNull String keybind);

   @Contract(
      pure = true
   )
   default @NotNull KeybindComponent keybind(final @NotNull KeybindLike keybind) {
      return this.keybind(((KeybindLike)Objects.requireNonNull(keybind, "keybind")).asKeybind());
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("keybind", this.keybind())), BuildableComponent.super.examinableProperties());
   }

   public interface Builder extends ComponentBuilder<KeybindComponent, Builder> {
      @Contract("_ -> this")
      @NotNull Builder keybind(final @NotNull String keybind);

      @Contract(
         pure = true
      )
      default @NotNull Builder keybind(final @NotNull KeybindLike keybind) {
         return this.keybind(((KeybindLike)Objects.requireNonNull(keybind, "keybind")).asKeybind());
      }
   }

   public interface KeybindLike {
      @NotNull String asKeybind();
   }
}
