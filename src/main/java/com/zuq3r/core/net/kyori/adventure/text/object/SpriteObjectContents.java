package com.zuq3r.core.net.kyori.adventure.text.object;

import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface SpriteObjectContents extends ObjectContents {
   Key DEFAULT_ATLAS = Key.key("minecraft:blocks");

   @NotNull Key atlas();

   @NotNull Key sprite();

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("atlas", (Object)this.atlas()), ExaminableProperty.of("sprite", (Object)this.sprite()));
   }
}
