package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface EntityNBTComponent extends NBTComponent<EntityNBTComponent, Builder>, ScopedComponent<EntityNBTComponent> {
   @NotNull String selector();

   @Contract(
      pure = true
   )
   @NotNull EntityNBTComponent selector(final @NotNull String selector);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("selector", this.selector())), NBTComponent.super.examinableProperties());
   }

   public interface Builder extends NBTComponentBuilder<EntityNBTComponent, Builder> {
      @Contract("_ -> this")
      @NotNull Builder selector(final @NotNull String selector);
   }
}
