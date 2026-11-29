package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface TextComponent extends BuildableComponent<TextComponent, Builder>, ScopedComponent<TextComponent> {
   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   static @NotNull TextComponent ofChildren(final @NotNull ComponentLike... components) {
      return Component.textOfChildren(components);
   }

   @NotNull String content();

   @Contract(
      pure = true
   )
   @NotNull TextComponent content(final @NotNull String content);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("content", this.content())), BuildableComponent.super.examinableProperties());
   }

   public interface Builder extends ComponentBuilder<TextComponent, Builder> {
      @NotNull String content();

      @Contract("_ -> this")
      @NotNull Builder content(final @NotNull String content);
   }
}
