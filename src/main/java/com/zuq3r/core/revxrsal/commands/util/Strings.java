package com.zuq3r.core.revxrsal.commands.util;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Named;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;

public final class Strings {
   public static final Pattern SPACE = Pattern.compile(" ", 16);
   public static final Pattern SNOWFLAKE = Pattern.compile("<(@!|@|@&|#)(?<snowflake>\\d{18})>");

   private Strings() {
      Preconditions.cannotInstantiate(Strings.class);
   }

   public static @Nullable String getSnowflake(String var0) {
      Matcher var1 = SNOWFLAKE.matcher(var0);
      return var1.find() ? var1.group(2) : null;
   }

   public static Optional<String> getOverriddenName(@NotNull AnnotationList var0) {
      Named var1 = (Named)var0.get(Named.class);
      return var1 != null ? Optional.of(var1.value()) : Optional.empty();
   }

   public static @NotNull String stripNamespace(String var0, @NotNull String var1) {
      int var2 = var1.indexOf(var0 + ':');
      return var2 == -1 ? var1 : var1.substring(var0.length() + 1);
   }

   public static @NotNull String stripNamespace(@NotNull String var0) {
      int var1 = var0.indexOf(58);
      return var1 == -1 ? var0 : var0.substring(var1 + 1);
   }

   public static @NotNull String removeRanges(@NotNull String var0, @NotNull List<StringRange> var1) {
      var1.sort(Comparator.comparingInt(StringRange::start));
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for(StringRange var5 : var1) {
         if (var3 < var5.start()) {
            var2.append(var0, var3, var5.start());
         }

         var3 = var5.end();
      }

      if (var3 < var0.length()) {
         var2.append(var0, var3, var0.length());
      }

      return var2.toString();
   }

   public static final class StringRange {
      private final int start;
      private final int end;

      public StringRange(int var1, int var2) {
         this.start = var1;
         this.end = var2;
      }

      public int start() {
         return this.start;
      }

      public int end() {
         return this.end;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 != null && var1.getClass() == this.getClass()) {
            StringRange var2 = (StringRange)var1;
            return this.start == var2.start && this.end == var2.end;
         } else {
            return false;
         }
      }

      public int hashCode() {
         return Objects.hash(new Object[]{this.start, this.end});
      }

      public String toString() {
         return "StringRange[start=" + this.start + ", end=" + this.end + ']';
      }
   }
}
