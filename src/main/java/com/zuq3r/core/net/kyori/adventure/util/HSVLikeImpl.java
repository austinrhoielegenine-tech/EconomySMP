package com.zuq3r.core.net.kyori.adventure.util;

import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import org.jetbrains.annotations.Nullable;

final class HSVLikeImpl implements HSVLike {
   private final float h;
   private final float s;
   private final float v;

   HSVLikeImpl(final float h, final float s, final float v) {
      requireInsideRange(h, "h");
      requireInsideRange(s, "s");
      requireInsideRange(v, "v");
      this.h = h;
      this.s = s;
      this.v = v;
   }

   public float h() {
      return this.h;
   }

   public float s() {
      return this.s;
   }

   public float v() {
      return this.v;
   }

   private static void requireInsideRange(final float number, final String name) throws IllegalArgumentException {
      if (number < 0.0F || 1.0F < number) {
         throw new IllegalArgumentException(name + " (" + number + ") is not inside the required range: [0,1]");
      }
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HSVLikeImpl)) {
         return false;
      } else {
         HSVLikeImpl var2 = (HSVLikeImpl)other;
         return ShadyPines.equals(var2.h, this.h) && ShadyPines.equals(var2.s, this.s) && ShadyPines.equals(var2.v, this.v);
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.h, this.s, this.v});
   }

   public String toString() {
      return Internals.toString(this);
   }
}
