package com.zuq3r.core.net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface NBTComponentBuilder<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends ComponentBuilder<C, B> {
   @Contract("_ -> this")
   @NotNull B nbtPath(final @NotNull String nbtPath);

   @Contract("_ -> this")
   @NotNull B interpret(final boolean interpret);

   @Contract("_ -> this")
   @NotNull B separator(final @Nullable ComponentLike separator);
}
