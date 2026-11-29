package com.zuq3r.core.net.kyori.adventure.title;

import java.time.Duration;
import java.util.Objects;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnknownNullability;

final class TitleImpl implements Title {
   private final Component title;
   private final Component subtitle;
   private final Title.@Nullable Times times;

   TitleImpl(final @NotNull Component title, final @NotNull Component subtitle, final Title.@Nullable Times times) {
      this.title = (Component)Objects.requireNonNull(title, "title");
      this.subtitle = (Component)Objects.requireNonNull(subtitle, "subtitle");
      this.times = times;
   }

   public @NotNull Component title() {
      return this.title;
   }

   public @NotNull Component subtitle() {
      return this.subtitle;
   }

   public Title.@Nullable Times times() {
      return this.times;
   }

   public <T> @UnknownNullability T part(final @NotNull TitlePart<T> part) {
      Objects.requireNonNull(part, "part");
      if (part == TitlePart.TITLE) {
         return (T)this.title;
      } else if (part == TitlePart.SUBTITLE) {
         return (T)this.subtitle;
      } else if (part == TitlePart.TIMES) {
         return (T)this.times;
      } else {
         throw new IllegalArgumentException("Don't know what " + part + " is.");
      }
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (other != null && this.getClass() == other.getClass()) {
         TitleImpl var2 = (TitleImpl)other;
         return this.title.equals(var2.title) && this.subtitle.equals(var2.subtitle) && Objects.equals(this.times, var2.times);
      } else {
         return false;
      }
   }

   public int hashCode() {
      int var1 = this.title.hashCode();
      var1 = 31 * var1 + this.subtitle.hashCode();
      var1 = 31 * var1 + Objects.hashCode(this.times);
      return var1;
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("title", (Object)this.title), ExaminableProperty.of("subtitle", (Object)this.subtitle), ExaminableProperty.of("times", (Object)this.times));
   }

   public String toString() {
      return Internals.toString(this);
   }

   static class TimesImpl implements Title.Times {
      private final Duration fadeIn;
      private final Duration stay;
      private final Duration fadeOut;

      TimesImpl(final @NotNull Duration fadeIn, final @NotNull Duration stay, final @NotNull Duration fadeOut) {
         this.fadeIn = (Duration)Objects.requireNonNull(fadeIn, "fadeIn");
         this.stay = (Duration)Objects.requireNonNull(stay, "stay");
         this.fadeOut = (Duration)Objects.requireNonNull(fadeOut, "fadeOut");
      }

      public @NotNull Duration fadeIn() {
         return this.fadeIn;
      }

      public @NotNull Duration stay() {
         return this.stay;
      }

      public @NotNull Duration fadeOut() {
         return this.fadeOut;
      }

      public boolean equals(final @Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof TimesImpl)) {
            return false;
         } else {
            TimesImpl var2 = (TimesImpl)other;
            return this.fadeIn.equals(var2.fadeIn) && this.stay.equals(var2.stay) && this.fadeOut.equals(var2.fadeOut);
         }
      }

      public int hashCode() {
         int var1 = this.fadeIn.hashCode();
         var1 = 31 * var1 + this.stay.hashCode();
         var1 = 31 * var1 + this.fadeOut.hashCode();
         return var1;
      }

      public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
         return Stream.of(ExaminableProperty.of("fadeIn", (Object)this.fadeIn), ExaminableProperty.of("stay", (Object)this.stay), ExaminableProperty.of("fadeOut", (Object)this.fadeOut));
      }

      public String toString() {
         return Internals.toString(this);
      }
   }
}
