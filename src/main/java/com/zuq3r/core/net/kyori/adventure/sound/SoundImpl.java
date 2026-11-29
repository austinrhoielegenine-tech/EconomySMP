package com.zuq3r.core.net.kyori.adventure.sound;

import java.util.Objects;
import java.util.OptionalLong;
import java.util.function.Supplier;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.util.ShadyPines;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

abstract class SoundImpl implements Sound {
   static final Sound.Emitter EMITTER_SELF = new Sound.Emitter() {
      public String toString() {
         return "SelfSoundEmitter";
      }
   };
   private final Sound.Source source;
   private final float volume;
   private final float pitch;
   private final OptionalLong seed;
   private SoundStop stop;

   SoundImpl(final Sound.@NotNull Source source, final float volume, final float pitch, final OptionalLong seed) {
      this.source = source;
      this.volume = volume;
      this.pitch = pitch;
      this.seed = seed;
   }

   public Sound.@NotNull Source source() {
      return this.source;
   }

   public float volume() {
      return this.volume;
   }

   public float pitch() {
      return this.pitch;
   }

   public @NotNull OptionalLong seed() {
      return this.seed;
   }

   public @NotNull SoundStop asStop() {
      if (this.stop == null) {
         this.stop = SoundStop.namedOnSource(this.name(), this.source());
      }

      return this.stop;
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoundImpl)) {
         return false;
      } else {
         SoundImpl var2 = (SoundImpl)other;
         return this.name().equals(var2.name()) && this.source == var2.source && ShadyPines.equals(this.volume, var2.volume) && ShadyPines.equals(this.pitch, var2.pitch) && this.seed.equals(var2.seed);
      }
   }

   public int hashCode() {
      int var1 = this.name().hashCode();
      var1 = 31 * var1 + this.source.hashCode();
      var1 = 31 * var1 + Float.hashCode(this.volume);
      var1 = 31 * var1 + Float.hashCode(this.pitch);
      var1 = 31 * var1 + this.seed.hashCode();
      return var1;
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("name", (Object)this.name()), ExaminableProperty.of("source", (Object)this.source), ExaminableProperty.of("volume", this.volume), ExaminableProperty.of("pitch", this.pitch), ExaminableProperty.of("seed", (Object)this.seed));
   }

   public String toString() {
      return Internals.toString(this);
   }

   static final class BuilderImpl implements Sound.Builder {
      private static final float DEFAULT_VOLUME = 1.0F;
      private static final float DEFAULT_PITCH = 1.0F;
      private Key eagerType;
      private Supplier<? extends Sound.Type> lazyType;
      private Sound.Source source;
      private float volume;
      private float pitch;
      private OptionalLong seed;

      BuilderImpl() {
         this.source = Sound.Source.MASTER;
         this.volume = 1.0F;
         this.pitch = 1.0F;
         this.seed = OptionalLong.empty();
      }

      BuilderImpl(final @NotNull Sound existing) {
         this.source = Sound.Source.MASTER;
         this.volume = 1.0F;
         this.pitch = 1.0F;
         this.seed = OptionalLong.empty();
         if (existing instanceof Eager) {
            this.type(((Eager)existing).name);
         } else {
            if (!(existing instanceof Lazy)) {
               throw new IllegalArgumentException("Unknown sound type " + existing + ", must be Eager or Lazy");
            }

            this.type(((Lazy)existing).supplier);
         }

         this.source(existing.source()).volume(existing.volume()).pitch(existing.pitch()).seed(existing.seed());
      }

      public Sound.@NotNull Builder type(final @NotNull Key type) {
         this.eagerType = (Key)Objects.requireNonNull(type, "type");
         this.lazyType = null;
         return this;
      }

      public Sound.@NotNull Builder type(final Sound.@NotNull Type type) {
         this.eagerType = (Key)Objects.requireNonNull(((Sound.Type)Objects.requireNonNull(type, "type")).key(), "type.key()");
         this.lazyType = null;
         return this;
      }

      public Sound.@NotNull Builder type(final @NotNull Supplier<? extends Sound.Type> typeSupplier) {
         this.lazyType = (Supplier)Objects.requireNonNull(typeSupplier, "typeSupplier");
         this.eagerType = null;
         return this;
      }

      public Sound.@NotNull Builder source(final Sound.@NotNull Source source) {
         this.source = (Sound.Source)Objects.requireNonNull(source, "source");
         return this;
      }

      public Sound.@NotNull Builder source(final Sound.Source.@NotNull Provider source) {
         return this.source(source.soundSource());
      }

      public Sound.@NotNull Builder volume(final @Range(
   from = 0L,
   to = 2147483647L
) float volume) {
         this.volume = volume;
         return this;
      }

      public Sound.@NotNull Builder pitch(final @Range(
   from = -1L,
   to = 1L
) float pitch) {
         this.pitch = pitch;
         return this;
      }

      public Sound.@NotNull Builder seed(final long seed) {
         this.seed = OptionalLong.of(seed);
         return this;
      }

      public Sound.@NotNull Builder seed(final @NotNull OptionalLong seed) {
         this.seed = (OptionalLong)Objects.requireNonNull(seed, "seed");
         return this;
      }

      public @NotNull Sound build() {
         if (this.eagerType != null) {
            return new Eager(this.eagerType, this.source, this.volume, this.pitch, this.seed);
         } else if (this.lazyType != null) {
            return new Lazy(this.lazyType, this.source, this.volume, this.pitch, this.seed);
         } else {
            throw new IllegalStateException("A sound type must be provided to build a sound");
         }
      }
   }

   static final class Eager extends SoundImpl {
      final Key name;

      Eager(final @NotNull Key name, final Sound.@NotNull Source source, final float volume, final float pitch, final OptionalLong seed) {
         super(source, volume, pitch, seed);
         this.name = name;
      }

      public @NotNull Key name() {
         return this.name;
      }
   }

   static final class Lazy extends SoundImpl {
      final Supplier<? extends Sound.Type> supplier;

      Lazy(final @NotNull Supplier<? extends Sound.Type> supplier, final Sound.@NotNull Source source, final float volume, final float pitch, final OptionalLong seed) {
         super(source, volume, pitch, seed);
         this.supplier = supplier;
      }

      public @NotNull Key name() {
         return ((Sound.Type)this.supplier.get()).key();
      }
   }
}
