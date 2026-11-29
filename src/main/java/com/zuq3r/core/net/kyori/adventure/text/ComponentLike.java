package com.zuq3r.core.net.kyori.adventure.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ComponentLike {
   static @NotNull List<Component> asComponents(final @NotNull List<? extends ComponentLike> likes) {
      return asComponents(likes, (Predicate)null);
   }

   @NotNull
   static List<Component> asComponents(@NotNull final List<? extends ComponentLike> likes, @Nullable final Predicate<? super Component> filter) {
      Objects.requireNonNull(likes, "likes");
      int var2 = likes.size();
      if (var2 == 0) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = null;

         for(int var4 = 0; var4 < var2; ++var4) {
            ComponentLike var5 = (ComponentLike)likes.get(var4);
            if (var5 == null) {
               throw new NullPointerException("likes[" + var4 + "]");
            }

            Component var6 = var5.asComponent();
            if (filter == null || filter.test(var6)) {
               if (var3 == null) {
                  var3 = new ArrayList(var2);
               }

               var3.add(var6);
            }
         }

         if (var3 == null) {
            return Collections.emptyList();
         } else {
            var3.trimToSize();
            return Collections.unmodifiableList(var3);
         }
      }
   }

   static @Nullable Component unbox(final @Nullable ComponentLike like) {
      return like != null ? like.asComponent() : null;
   }

   @Contract(
      pure = true
   )
   @NotNull Component asComponent();
}
