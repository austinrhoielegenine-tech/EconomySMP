package com.zuq3r.core.net.kyori.adventure.nbt.api;

import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.util.Codec;
import org.jetbrains.annotations.NotNull;

final class BinaryTagHolderImpl implements BinaryTagHolder {
   private final String string;

   BinaryTagHolderImpl(final String string) {
      this.string = (String)Objects.requireNonNull(string, "string");
   }

   public @NotNull String string() {
      return this.string;
   }

   public <T, DX extends Exception> @NotNull T get(final @NotNull Codec<T, String, DX, ?> codec) throws DX {
      return (T)codec.decode(this.string);
   }

   public int hashCode() {
      return 31 * this.string.hashCode();
   }

   public boolean equals(final Object that) {
      return !(that instanceof BinaryTagHolderImpl) ? false : this.string.equals(((BinaryTagHolderImpl)that).string);
   }

   public String toString() {
      return this.string;
   }
}
