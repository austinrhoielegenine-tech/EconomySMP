package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface MutableStyleSetter<T extends MutableStyleSetter<?>> extends StyleSetter<T> {
   @Contract("_ -> this")
   default @NotNull T decorate(final @NotNull TextDecoration... decorations) {
      int var2 = 0;

      for(int var3 = decorations.length; var2 < var3; ++var2) {
         this.decorate((TextDecoration)decorations[var2]);
      }

      return (T)this;
   }

   @Contract("_ -> this")
   default @NotNull T decorations(final @NotNull Map<TextDecoration, TextDecoration.State> decorations) {
      Objects.requireNonNull(decorations, "decorations");

      for(Map.Entry var3 : decorations.entrySet()) {
         this.decoration((TextDecoration)var3.getKey(), (TextDecoration.State)var3.getValue());
      }

      return (T)this;
   }

   @Contract("_, _ -> this")
   default @NotNull T decorations(final @NotNull Set<TextDecoration> decorations, final boolean flag) {
      TextDecoration.State var3 = TextDecoration.State.byBoolean(flag);
      decorations.forEach((var2) -> this.decoration(var2, var3));
      return (T)this;
   }
}
