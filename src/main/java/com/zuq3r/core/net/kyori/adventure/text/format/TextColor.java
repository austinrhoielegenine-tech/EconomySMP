package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.util.HSVLike;
import com.zuq3r.core.net.kyori.adventure.util.RGBLike;
import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

public interface TextColor extends Comparable<TextColor>, Examinable, RGBLike, StyleBuilderApplicable, TextFormat {
   char HEX_CHARACTER = '#';
   String HEX_PREFIX = "#";

   static @NotNull TextColor color(final int value) {
      int var1 = value & 16777215;
      NamedTextColor var2 = NamedTextColor.namedColor(var1);
      return (TextColor)(var2 != null ? var2 : new TextColorImpl(var1));
   }

   static @NotNull TextColor color(final @NotNull RGBLike rgb) {
      return rgb instanceof TextColor ? (TextColor)rgb : color(rgb.red(), rgb.green(), rgb.blue());
   }

   static @NotNull TextColor color(final @NotNull HSVLike hsv) {
      float var1 = hsv.s();
      float var2 = hsv.v();
      if (var1 == 0.0F) {
         return color(var2, var2, var2);
      } else {
         float var3 = hsv.h() * 6.0F;
         int var4 = (int)Math.floor((double)var3);
         float var5 = var3 - (float)var4;
         float var6 = var2 * (1.0F - var1);
         float var7 = var2 * (1.0F - var1 * var5);
         float var8 = var2 * (1.0F - var1 * (1.0F - var5));
         if (var4 == 0) {
            return color(var2, var8, var6);
         } else if (var4 == 1) {
            return color(var7, var2, var6);
         } else if (var4 == 2) {
            return color(var6, var2, var8);
         } else if (var4 == 3) {
            return color(var6, var7, var2);
         } else {
            return var4 == 4 ? color(var8, var6, var2) : color(var2, var6, var7);
         }
      }
   }

   static @NotNull TextColor color(final @Range(
   from = 0L,
   to = 255L
) int r, final @Range(
   from = 0L,
   to = 255L
) int g, final @Range(
   from = 0L,
   to = 255L
) int b) {
      return color((r & 255) << 16 | (g & 255) << 8 | b & 255);
   }

   static @NotNull TextColor color(final float r, final float g, final float b) {
      return color((int)(r * 255.0F), (int)(g * 255.0F), (int)(b * 255.0F));
   }

   static @Nullable TextColor fromHexString(final @NotNull String string) {
      if (string.startsWith("#")) {
         try {
            int var1 = Integer.parseInt(string.substring(1), 16);
            return color(var1);
         } catch (NumberFormatException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   static @Nullable TextColor fromCSSHexString(final @NotNull String string) {
      if (string.startsWith("#")) {
         String var1 = string.substring(1);
         if (var1.length() != 3 && var1.length() != 6) {
            return null;
         } else {
            int var2;
            try {
               var2 = Integer.parseInt(var1, 16);
            } catch (NumberFormatException var6) {
               return null;
            }

            if (var1.length() == 6) {
               return color(var2);
            } else {
               int var3 = (var2 & 3840) >> 8 | (var2 & 3840) >> 4;
               int var4 = (var2 & 240) >> 4 | var2 & 240;
               int var5 = (var2 & 15) << 4 | var2 & 15;
               return color(var3, var4, var5);
            }
         }
      } else {
         return null;
      }
   }

   int value();

   default @NotNull String asHexString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("#");
      String var2 = Integer.toHexString(this.value());

      for(int var3 = 0; var3 < 6 - var2.length(); ++var3) {
         var1.append('0');
      }

      var1.append(var2);
      return var1.toString().toUpperCase(Locale.ROOT);
   }

   default @Range(
   from = 0L,
   to = 255L
) int red() {
      return this.value() >> 16 & 255;
   }

   default @Range(
   from = 0L,
   to = 255L
) int green() {
      return this.value() >> 8 & 255;
   }

   default @Range(
   from = 0L,
   to = 255L
) int blue() {
      return this.value() & 255;
   }

   static @NotNull TextColor lerp(final float t, final @NotNull RGBLike a, final @NotNull RGBLike b) {
      float var3 = Math.min(1.0F, Math.max(0.0F, t));
      int var4 = a.red();
      int var5 = b.red();
      int var6 = a.green();
      int var7 = b.green();
      int var8 = a.blue();
      int var9 = b.blue();
      return color(Math.round((float)var4 + var3 * (float)(var5 - var4)), Math.round((float)var6 + var3 * (float)(var7 - var6)), Math.round((float)var8 + var3 * (float)(var9 - var8)));
   }

   static <C extends TextColor> @NotNull C nearestColorTo(final @NotNull List<C> values, final @NotNull TextColor any) {
      Objects.requireNonNull(any, "color");
      float var2 = Float.MAX_VALUE;
      TextColor var3 = (TextColor)values.get(0);
      int var4 = 0;

      for(int var5 = values.size(); var4 < var5; ++var4) {
         TextColor var6 = (TextColor)values.get(var4);
         float var7 = TextColorImpl.distance(any.asHSV(), var6.asHSV());
         if (var7 < var2) {
            var3 = var6;
            var2 = var7;
         }

         if (var7 == 0.0F) {
            break;
         }
      }

      return (C)var3;
   }

   default void styleApply(final Style.@NotNull Builder style) {
      style.color(this);
   }

   default int compareTo(final TextColor that) {
      return Integer.compare(this.value(), that.value());
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.asHexString()));
   }
}
