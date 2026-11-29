package com.zuq3r.core.net.kyori.adventure.text.object;

import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ObjectContents extends Examinable {
   @Contract(
      value = "_, _ -> new",
      pure = true
   )
   static @NotNull SpriteObjectContents sprite(final @NotNull Key atlas, final @NotNull Key sprite) {
      return new SpriteObjectContentsImpl((Key)Objects.requireNonNull(atlas, "atlas"), (Key)Objects.requireNonNull(sprite, "sprite"));
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   static @NotNull SpriteObjectContents sprite(final @NotNull Key sprite) {
      return new SpriteObjectContentsImpl(SpriteObjectContents.DEFAULT_ATLAS, (Key)Objects.requireNonNull(sprite, "sprite"));
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   static PlayerHeadObjectContents.@NotNull Builder playerHead() {
      return new PlayerHeadObjectContentsImpl.BuilderImpl();
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   static @NotNull PlayerHeadObjectContents playerHead(final @NotNull String name) {
      return new PlayerHeadObjectContentsImpl(name, (UUID)null, Collections.emptyList(), true, (Key)null);
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   static @NotNull PlayerHeadObjectContents playerHead(final @NotNull UUID id) {
      return new PlayerHeadObjectContentsImpl((String)null, id, Collections.emptyList(), true, (Key)null);
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   static @NotNull PlayerHeadObjectContents playerHead(final PlayerHeadObjectContents.@NotNull SkinSource skinSource) {
      return playerHead().skin(skinSource).build();
   }
}
