package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface NBTComponent<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends BuildableComponent<C, B> {
   @NotNull String nbtPath();

   @Contract(
      pure = true
   )
   @NotNull C nbtPath(final @NotNull String nbtPath);

   boolean interpret();

   @Contract(
      pure = true
   )
   @NotNull C interpret(final boolean interpret);

   @Nullable Component separator();

   @NotNull C separator(final @Nullable ComponentLike separator);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("nbtPath", this.nbtPath()), ExaminableProperty.of("interpret", this.interpret()), ExaminableProperty.of("separator", (Object)this.separator())), BuildableComponent.super.examinableProperties());
   }
}
