package com.zuq3r.core.net.kyori.adventure.text.format;

import com.zuq3r.core.net.kyori.adventure.util.ARGBLike;
import com.zuq3r.core.net.kyori.adventure.util.RGBLike;
import org.intellij.lang.annotations.Pattern;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

public interface ShadowColor extends StyleBuilderApplicable, ARGBLike {
   static @NotNull ShadowColor lerp(final float t, final @NotNull ARGBLike a, final @NotNull ARGBLike b) {
      float var3 = Math.min(1.0F, Math.max(0.0F, t));
      int var4 = a.red();
      int var5 = b.red();
      int var6 = a.green();
      int var7 = b.green();
      int var8 = a.blue();
      int var9 = b.blue();
      int var10 = a.alpha();
      int var11 = b.alpha();
      return shadowColor(Math.round((float)var4 + var3 * (float)(var5 - var4)), Math.round((float)var6 + var3 * (float)(var7 - var6)), Math.round((float)var8 + var3 * (float)(var9 - var8)), Math.round((float)var10 + var3 * (float)(var11 - var10)));
   }

   static @NotNull ShadowColor none() {
      return ShadowColorImpl.NONE;
   }

   @Contract(
      pure = true
   )
   static @NotNull ShadowColor shadowColor(final int argb) {
      return (ShadowColor)(argb == 0 ? none() : new ShadowColorImpl(argb));
   }

   @Contract(
      pure = true
   )
   static @NotNull ShadowColor shadowColor(final @Range(
   from = 0L,
   to = 255L
) int red, final @Range(
   from = 0L,
   to = 255L
) int green, final @Range(
   from = 0L,
   to = 255L
) int blue, final @Range(
   from = 0L,
   to = 255L
) int alpha) {
      int var4 = (alpha & 255) << 24 | (red & 255) << 16 | (green & 255) << 8 | blue & 255;
      return (ShadowColor)(var4 == 0 ? none() : new ShadowColorImpl(var4));
   }

   @Contract(
      pure = true
   )
   static @NotNull ShadowColor shadowColor(final @NotNull RGBLike rgb, final @Range(
   from = 0L,
   to = 255L
) int alpha) {
      return shadowColor(rgb.red(), rgb.green(), rgb.blue(), alpha);
   }

   static @NotNull ShadowColor shadowColor(final @NotNull ARGBLike argb) {
      return argb instanceof ShadowColor ? (ShadowColor)argb : shadowColor(argb.red(), argb.green(), argb.blue(), argb.alpha());
   }

   @Contract(
      pure = true
   )
   static @Nullable ShadowColor fromHexString(@Pattern("#[0-9a-fA-F]{8}") final @NotNull String hex) {
      if (hex.length() != 9) {
         return null;
      } else if (!hex.startsWith("#")) {
         return null;
      } else {
         try {
            int var1 = Integer.parseInt(hex.substring(1, 3), 16);
            int var2 = Integer.parseInt(hex.substring(3, 5), 16);
            int var3 = Integer.parseInt(hex.substring(5, 7), 16);
            int var4 = Integer.parseInt(hex.substring(7, 9), 16);
            return new ShadowColorImpl(var4 << 24 | var1 << 16 | var2 << 8 | var3);
         } catch (NumberFormatException var5) {
            return null;
         }
      }
   }

   default @NotNull String asHexString() {
      int var1 = this.value();
      int var2 = var1 >> 24 & 255;
      int var3 = var1 >> 16 & 255;
      int var4 = var1 >> 8 & 255;
      int var5 = var1 & 255;
      return String.format("#%02X%02X%02X%02X", var3, var4, var5, var2);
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

   default @Range(
   from = 0L,
   to = 255L
) int alpha() {
      return this.value() >> 24 & 255;
   }

   int value();

   default void styleApply(final Style.@NotNull Builder style) {
      style.shadowColor(this);
   }
}
