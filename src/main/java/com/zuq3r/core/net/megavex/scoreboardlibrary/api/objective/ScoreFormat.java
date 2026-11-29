package com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective;

import com.google.common.base.Preconditions;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import com.zuq3r.core.net.kyori.adventure.text.format.StyleBuilderApplicable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ScoreFormat {
   static @NotNull Blank blank() {
      return ScoreFormat.Blank.INSTANCE;
   }

   static @NotNull Fixed fixed(@NotNull ComponentLike var0) {
      Preconditions.checkNotNull(var0);
      return new Fixed(var0.asComponent());
   }

   static @NotNull Styled styled(@NotNull Style var0) {
      Preconditions.checkNotNull(var0);
      return new Styled(var0);
   }

   static @NotNull Styled styled(@NotNull StyleBuilderApplicable... var0) {
      Preconditions.checkNotNull(var0);
      return new Styled(Style.style(var0));
   }

   public static class Blank implements ScoreFormat {
      private static final Blank INSTANCE = new Blank();

      private Blank() {
      }

      public String toString() {
         return "Blank";
      }
   }

   public static class Fixed implements ScoreFormat {
      private final Component content;

      public Fixed(@NotNull Component var1) {
         this.content = var1;
      }

      public @NotNull Component content() {
         return this.content;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Fixed var2 = (Fixed)var1;
            return this.content.equals(var2.content);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.content.hashCode();
      }

      public String toString() {
         return "Fixed{content=" + this.content + "}";
      }
   }

   public static class Styled implements ScoreFormat {
      private final Style style;

      public Styled(@NotNull Style var1) {
         this.style = var1;
      }

      public @NotNull Style style() {
         return this.style;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Styled var2 = (Styled)var1;
            return this.style.equals(var2.style);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.style.hashCode();
      }

      public String toString() {
         return "Styled{style=" + this.style + "}";
      }
   }
}
