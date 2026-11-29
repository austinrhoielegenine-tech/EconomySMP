package com.zuq3r.core.net.kyori.examination.string;

import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

final class Strings {
   private Strings() {
   }

   static @NotNull String withSuffix(final String string, final char suffix) {
      return string + suffix;
   }

   static @NotNull String wrapIn(final String string, final char wrap) {
      return wrap + string + wrap;
   }

   static int maxLength(final Stream<String> strings) {
      return strings.mapToInt(String::length).max().orElse(0);
   }

   static @NotNull String repeat(final @NotNull String string, final int count) {
      if (count == 0) {
         return "";
      } else if (count == 1) {
         return string;
      } else {
         StringBuilder var2 = new StringBuilder(string.length() * count);

         for(int var3 = 0; var3 < count; ++var3) {
            var2.append(string);
         }

         return var2.toString();
      }
   }

   static @NotNull String padEnd(final @NotNull String string, final int minLength, final char padding) {
      return string.length() >= minLength ? string : String.format("%-" + minLength + "s", padding);
   }
}
