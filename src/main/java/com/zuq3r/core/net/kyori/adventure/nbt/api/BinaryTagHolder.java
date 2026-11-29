package com.zuq3r.core.net.kyori.adventure.nbt.api;

import com.zuq3r.core.net.kyori.adventure.text.event.DataComponentValue;
import com.zuq3r.core.net.kyori.adventure.util.Codec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface BinaryTagHolder extends DataComponentValue.TagSerializable {
   static <T, EX extends Exception> @NotNull BinaryTagHolder encode(final @NotNull T nbt, final @NotNull Codec<? super T, String, ?, EX> codec) throws EX {
      return new BinaryTagHolderImpl((String)codec.encode(nbt));
   }

   static @NotNull BinaryTagHolder binaryTagHolder(final @NotNull String string) {
      return new BinaryTagHolderImpl(string);
   }

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   static @NotNull BinaryTagHolder of(final @NotNull String string) {
      return new BinaryTagHolderImpl(string);
   }

   @NotNull String string();

   default @NotNull BinaryTagHolder asBinaryTag() {
      return this;
   }

   <T, DX extends Exception> @NotNull T get(final @NotNull Codec<T, String, DX, ?> codec) throws DX;
}
