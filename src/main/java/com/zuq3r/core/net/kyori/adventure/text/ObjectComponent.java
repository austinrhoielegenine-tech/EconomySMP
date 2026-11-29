package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.text.object.ObjectContents;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public interface ObjectComponent extends BuildableComponent<ObjectComponent, Builder>, ScopedComponent<ObjectComponent> {
   @NotNull ObjectContents contents();

   @NotNull ObjectComponent contents(@NotNull ObjectContents contents);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("contents", (Object)this.contents())), BuildableComponent.super.examinableProperties());
   }

   public interface Builder extends ComponentBuilder<ObjectComponent, Builder> {
      @NotNull Builder contents(@NotNull ObjectContents objectContents);
   }
}
