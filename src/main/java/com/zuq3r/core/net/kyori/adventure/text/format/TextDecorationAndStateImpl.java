package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TextDecorationAndStateImpl implements TextDecorationAndState {
   private final TextDecoration decoration;
   private final TextDecoration.State state;

   TextDecorationAndStateImpl(final TextDecoration decoration, final TextDecoration.State state) {
      this.decoration = decoration;
      this.state = (TextDecoration.State)Objects.requireNonNull(state, "state");
   }

   public @NotNull TextDecoration decoration() {
      return this.decoration;
   }

   public TextDecoration.@NotNull State state() {
      return this.state;
   }

   public String toString() {
      return Internals.toString(this);
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (other != null && this.getClass() == other.getClass()) {
         TextDecorationAndStateImpl var2 = (TextDecorationAndStateImpl)other;
         return this.decoration == var2.decoration && this.state == var2.state;
      } else {
         return false;
      }
   }

   public int hashCode() {
      int var1 = this.decoration.hashCode();
      var1 = 31 * var1 + this.state.hashCode();
      return var1;
   }
}
