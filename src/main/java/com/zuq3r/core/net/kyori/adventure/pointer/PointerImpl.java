package com.zuq3r.core.net.kyori.adventure.pointer;

import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PointerImpl<T> implements Pointer<T> {
   private final Class<T> type;
   private final Key key;

   PointerImpl(final Class<T> type, final Key key) {
      this.type = type;
      this.key = key;
   }

   public @NotNull Class<T> type() {
      return this.type;
   }

   public @NotNull Key key() {
      return this.key;
   }

   public String toString() {
      return Internals.toString(this);
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (other != null && this.getClass() == other.getClass()) {
         PointerImpl var2 = (PointerImpl)other;
         return this.type.equals(var2.type) && this.key.equals(var2.key);
      } else {
         return false;
      }
   }

   public int hashCode() {
      int var1 = this.type.hashCode();
      var1 = 31 * var1 + this.key.hashCode();
      return var1;
   }
}
