package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ShadowColorImpl implements ShadowColor, Examinable {
   static final int NONE_VALUE = 0;
   static final ShadowColorImpl NONE = new ShadowColorImpl(0);
   private final int value;

   ShadowColorImpl(final int value) {
      this.value = value;
   }

   public int value() {
      return this.value;
   }

   public boolean equals(final @Nullable Object other) {
      if (!(other instanceof ShadowColorImpl)) {
         return false;
      } else {
         ShadowColorImpl var2 = (ShadowColorImpl)other;
         return this.value == var2.value;
      }
   }

   public int hashCode() {
      return Integer.hashCode(this.value);
   }

   public String toString() {
      return Internals.toString(this);
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.value));
   }
}
