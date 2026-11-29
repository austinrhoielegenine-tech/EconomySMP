package com.zuq3r.core.net.kyori.adventure.text;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface StorageNBTComponent extends NBTComponent<StorageNBTComponent, Builder>, ScopedComponent<StorageNBTComponent> {
   @NotNull Key storage();

   @Contract(
      pure = true
   )
   @NotNull StorageNBTComponent storage(final @NotNull Key storage);

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("storage", (Object)this.storage())), NBTComponent.super.examinableProperties());
   }

   public interface Builder extends NBTComponentBuilder<StorageNBTComponent, Builder> {
      @Contract("_ -> this")
      @NotNull Builder storage(final @NotNull Key storage);
   }
}
