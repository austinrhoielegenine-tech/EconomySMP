package com.zuq3r.core.net.kyori.adventure.pointer;

import java.util.Optional;
import java.util.function.Supplier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnknownNullability;

public interface Pointered {
   default <T> @NotNull Optional<T> get(final @NotNull Pointer<T> pointer) {
      return this.pointers().<T>get(pointer);
   }

   @Contract("_, null -> _; _, !null -> !null")
   default <T> @Nullable T getOrDefault(final @NotNull Pointer<T> pointer, final @Nullable T defaultValue) {
      return (T)this.pointers().getOrDefault(pointer, defaultValue);
   }

   default <T> @UnknownNullability T getOrDefaultFrom(final @NotNull Pointer<T> pointer, final @NotNull Supplier<? extends T> defaultValue) {
      return (T)this.pointers().getOrDefaultFrom(pointer, defaultValue);
   }

   default @NotNull Pointers pointers() {
      return Pointers.empty();
   }
}
