package com.zuq3r.core.net.kyori.adventure.internal;

import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.string.StringExaminer;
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
