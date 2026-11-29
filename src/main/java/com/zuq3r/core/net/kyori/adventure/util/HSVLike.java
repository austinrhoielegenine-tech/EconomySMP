package com.zuq3r.core.net.kyori.adventure.util;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface HSVLike extends Examinable {
   static @NotNull HSVLike hsvLike(final float h, final float s, final float v) {
      return new HSVLikeImpl(h, s, v);
   }

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   static @NotNull HSVLike of(final float h, final float s, final float v) {
      return new HSVLikeImpl(h, s, v);
   }

   static @NotNull HSVLike fromRGB(final @Range(
   from = 0L,
   to = 255L
) int red, final @Range(
   from = 0L,
   to = 255L
) int green, final @Range(
   from = 0L,
   to = 255L
) int blue) {
      float var3 = (float)red / 255.0F;
      float var4 = (float)green / 255.0F;
      float var5 = (float)blue / 255.0F;
      float var6 = Math.min(var3, Math.min(var4, var5));
      float var7 = Math.max(var3, Math.max(var4, var5));
      float var8 = var7 - var6;
      float var9;
      if (var7 != 0.0F) {
         var9 = var8 / var7;
      } else {
         var9 = 0.0F;
      }

      if (var9 == 0.0F) {
         return new HSVLikeImpl(0.0F, var9, var7);
      } else {
         float var10;
         if (var3 == var7) {
            var10 = (var4 - var5) / var8;
         } else if (var4 == var7) {
            var10 = 2.0F + (var5 - var3) / var8;
         } else {
            var10 = 4.0F + (var3 - var4) / var8;
         }

         var10 *= 60.0F;
         if (var10 < 0.0F) {
            var10 += 360.0F;
         }

         return new HSVLikeImpl(var10 / 360.0F, var9, var7);
      }
   }

   float h();

   float s();

   float v();

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("h", this.h()), ExaminableProperty.of("s", this.s()), ExaminableProperty.of("v", this.v()));
   }
}
