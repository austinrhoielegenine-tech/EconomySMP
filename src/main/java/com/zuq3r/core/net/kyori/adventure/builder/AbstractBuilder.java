package com.zuq3r.core.net.kyori.adventure.builder;

import java.util.function.Consumer;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface AbstractBuilder<R> {
   @Contract(
      mutates = "param1"
   )
   static <R, B extends AbstractBuilder<R>> @NotNull R configureAndBuild(final @NotNull B builder, final @Nullable Consumer<? super B> consumer) {
      if (consumer != null) {
         consumer.accept(builder);
      }

      return (R)builder.build();
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull R build();
}
