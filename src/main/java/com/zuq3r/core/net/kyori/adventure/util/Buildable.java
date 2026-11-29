package com.zuq3r.core.net.kyori.adventure.util;

import java.util.function.Consumer;
import com.zuq3r.core.net.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Buildable<R, B extends Buildable.Builder<R>> {
   /** @deprecated */
   @Deprecated
   @Contract(
      mutates = "param1"
   )
   static <R extends Buildable<R, B>, B extends Builder<R>> @NotNull R configureAndBuild(final @NotNull B builder, final @Nullable Consumer<? super B> consumer) {
      return (R)(AbstractBuilder.configureAndBuild(builder, consumer));
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull B toBuilder();

   /** @deprecated */
   @Deprecated
   public interface Builder<R> extends AbstractBuilder<R> {
      @Contract(
         value = "-> new",
         pure = true
      )
      @NotNull R build();
   }
}
