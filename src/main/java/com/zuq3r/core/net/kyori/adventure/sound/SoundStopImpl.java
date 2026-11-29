package com.zuq3r.core.net.kyori.adventure.sound;

import java.util.Objects;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class SoundStopImpl implements SoundStop {
   static final SoundStop ALL = new SoundStopImpl((Sound.Source)null) {
      public @Nullable Key sound() {
         return null;
      }
   };
   private final Sound.@Nullable Source source;

   SoundStopImpl(final Sound.@Nullable Source source) {
      this.source = source;
   }

   public Sound.@Nullable Source source() {
      return this.source;
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoundStopImpl)) {
         return false;
      } else {
         SoundStopImpl var2 = (SoundStopImpl)other;
         return Objects.equals(this.sound(), var2.sound()) && Objects.equals(this.source, var2.source);
      }
   }

   public int hashCode() {
      int var1 = Objects.hashCode(this.sound());
      var1 = 31 * var1 + Objects.hashCode(this.source);
      return var1;
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("name", (Object)this.sound()), ExaminableProperty.of("source", (Object)this.source));
   }

   public String toString() {
      return Internals.toString(this);
   }
}
