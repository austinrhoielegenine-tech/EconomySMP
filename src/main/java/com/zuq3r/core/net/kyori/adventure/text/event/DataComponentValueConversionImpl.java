package com.zuq3r.core.net.kyori.adventure.text.event;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class DataComponentValueConversionImpl<I, O> implements DataComponentValueConverterRegistry.Conversion<I, O> {
   private final Class<I> source;
   private final Class<O> destination;
   private final BiFunction<Key, I, O> conversion;

   DataComponentValueConversionImpl(final @NotNull Class<I> source, final @NotNull Class<O> destination, final @NotNull BiFunction<Key, I, O> conversion) {
      this.source = source;
      this.destination = destination;
      this.conversion = conversion;
   }

   public @NotNull Class<I> source() {
      return this.source;
   }

   public @NotNull Class<O> destination() {
      return this.destination;
   }

   public @NotNull O convert(final @NotNull Key key, final @NotNull I input) {
      return (O)this.conversion.apply((Key)Objects.requireNonNull(key, "key"), Objects.requireNonNull(input, "input"));
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("source", (Object)this.source), ExaminableProperty.of("destination", (Object)this.destination), ExaminableProperty.of("conversion", (Object)this.conversion));
   }

   public String toString() {
      return Internals.toString(this);
   }

   public boolean equals(final Object other) {
      if (this == other) {
         return true;
      } else if (other != null && this.getClass() == other.getClass()) {
         DataComponentValueConversionImpl var2 = (DataComponentValueConversionImpl)other;
         return Objects.equals(this.source, var2.source) && Objects.equals(this.destination, var2.destination) && Objects.equals(this.conversion, var2.conversion);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.source, this.destination, this.conversion});
   }
}
