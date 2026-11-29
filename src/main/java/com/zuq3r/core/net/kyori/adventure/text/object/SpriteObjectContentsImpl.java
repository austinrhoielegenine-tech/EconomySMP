package com.zuq3r.core.net.kyori.adventure.text.object;

import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SpriteObjectContentsImpl implements SpriteObjectContents {
   private final Key atlas;
   private final Key sprite;

   SpriteObjectContentsImpl(final @NotNull Key atlas, final @NotNull Key sprite) {
      this.atlas = atlas;
      this.sprite = sprite;
   }

   public @NotNull Key atlas() {
      return this.atlas;
   }

   public @NotNull Key sprite() {
      return this.sprite;
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SpriteObjectContents)) {
         return false;
      } else {
         SpriteObjectContentsImpl var2 = (SpriteObjectContentsImpl)other;
         return Objects.equals(this.atlas, var2.atlas()) && Objects.equals(this.sprite, var2.sprite());
      }
   }

   public int hashCode() {
      int var1 = this.atlas.hashCode();
      var1 = 31 * var1 + this.sprite.hashCode();
      return var1;
   }

   public String toString() {
      return Internals.toString(this);
   }
}
