package com.net.kyori.adventure.pointer;

import java.util.stream.Stream;
import com.net.kyori.adventure.key.Key;
import com.net.kyori.examination.Examinable;
import com.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public interface Pointer<V> extends Examinable {
   static <V> @NotNull Pointer<V> pointer(final @NotNull Class<V> type, final @NotNull Key key) {
      return new PointerImpl<V>(type, key);
   }

   @NotNull Class<V> type();

   @NotNull Key key();

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("type", (Object)this.type()), ExaminableProperty.of("key", (Object)this.key()));
   }
}
