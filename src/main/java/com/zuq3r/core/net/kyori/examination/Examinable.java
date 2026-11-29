package com.zuq3r.core.net.kyori.examination;

import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public interface Examinable {
   default @NotNull String examinableName() {
      return this.getClass().getSimpleName();
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.empty();
   }

   default <R> @NotNull R examine(final @NotNull Examiner<R> examiner) {
      return (R)examiner.examine(this);
   }
}
