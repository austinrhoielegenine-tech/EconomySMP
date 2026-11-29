package net.kyori.adventure.internal;

import net.kyori.examination.Examinable;
import net.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public final class Internals {
   private Internals() {
   }

   public static @NotNull String toString(final @NotNull Examinable examinable) {
      return (String)examinable.examine(StringExaminer.simpleEscaping());
   }
}
