package com.zuq3r.core.revxrsal.commands.stream;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public interface StringStream {
   static @NotNull StringStream create(@NotNull String var0, int var1) {
      return new BaseStringStream(var0, var1);
   }

   static @NotNull StringStream create(@NotNull String var0) {
      return new BaseStringStream(var0);
   }

   static @NotNull MutableStringStream createMutable(@NotNull String var0, int var1) {
      return new MutableStringStreamImpl(var0, var1);
   }

   static @NotNull MutableStringStream createMutable(@NotNull String var0) {
      return new MutableStringStreamImpl(var0);
   }

   @NotNull String source();

   int totalSize();

   int remaining();

   char peek();

   String peek(int var1);

   char peekOffset(int var1);

   boolean hasRemaining();

   boolean hasFinished();

   boolean canRead(int var1);

   int position();

   @NotNull String peekUnquotedString();

   @NotNull String peekString();

   @NotNull String peekRemaining();

   @NotNull @Unmodifiable StringStream toImmutableCopy();

   @NotNull MutableStringStream toMutableCopy();

   boolean isMutable();

   boolean isEmpty();
}
