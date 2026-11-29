package com.zuq3r.core.net.kyori.adventure.text.format;

import com.zuq3r.core.net.kyori.adventure.util.HSVLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "asHexString()"
)
final class TextColorImpl implements TextColor {
   private final int value;

   TextColorImpl(final int value) {
      this.value = value;
   }

   public int value() {
      return this.value;
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TextColorImpl)) {
         return false;
      } else {
         TextColorImpl var2 = (TextColorImpl)other;
         return this.value == var2.value;
      }
   }

   public int hashCode() {
      return this.value;
   }

   public String toString() {
      return this.asHexString();
   }

   static float distance(final @NotNull HSVLike self, final @NotNull HSVLike other) {
      float var2 = 3.0F * Math.min(Math.abs(self.h() - other.h()), 1.0F - Math.abs(self.h() - other.h()));
      float var3 = self.s() - other.s();
      float var4 = self.v() - other.v();
      return var2 * var2 + var3 * var3 + var4 * var4;
   }
}
