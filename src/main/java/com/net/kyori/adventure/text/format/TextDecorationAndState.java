package com.net.kyori.adventure.text.format;

import java.util.stream.Stream;
import com.net.kyori.examination.Examinable;
import com.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface TextDecorationAndState extends Examinable, StyleBuilderApplicable {
   @NotNull TextDecoration decoration();

   TextDecoration.@NotNull State state();

   default void styleApply(final Style.@NotNull Builder style) {
      style.decoration(this.decoration(), this.state());
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("decoration", (Object)this.decoration()), ExaminableProperty.of("state", (Object)this.state()));
   }
}
