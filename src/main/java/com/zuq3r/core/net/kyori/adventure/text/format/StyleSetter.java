package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.text.event.ClickEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEventSource;
import com.zuq3r.core.net.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface StyleSetter<T extends StyleSetter<?>> {
   @NotNull T font(final @Nullable Key font);

   @NotNull T color(final @Nullable TextColor color);

   @NotNull T colorIfAbsent(final @Nullable TextColor color);

   @NotNull T shadowColor(final @Nullable ARGBLike argb);

   @NotNull T shadowColorIfAbsent(final @Nullable ARGBLike argb);

   default @NotNull T decorate(final @NotNull TextDecoration decoration) {
      return (T)this.decoration(decoration, TextDecoration.State.TRUE);
   }

   default @NotNull T decorate(final @NotNull TextDecoration... decorations) {
      EnumMap var2 = new EnumMap(TextDecoration.class);
      int var3 = 0;

      for(int var4 = decorations.length; var3 < var4; ++var3) {
         var2.put(decorations[var3], TextDecoration.State.TRUE);
      }

      return (T)this.decorations(var2);
   }

   default @NotNull T decoration(final @NotNull TextDecoration decoration, final boolean flag) {
      return (T)this.decoration(decoration, TextDecoration.State.byBoolean(flag));
   }

   @NotNull T decoration(final @NotNull TextDecoration decoration, final TextDecoration.@NotNull State state);

   @NotNull T decorationIfAbsent(final @NotNull TextDecoration decoration, final TextDecoration.@NotNull State state);

   @NotNull T decorations(final @NotNull Map<TextDecoration, TextDecoration.State> decorations);

   default @NotNull T decorations(final @NotNull Set<TextDecoration> decorations, final boolean flag) {
      return (T)this.decorations((Map)decorations.stream().collect(Collectors.toMap(Function.identity(), (var1) -> TextDecoration.State.byBoolean(flag))));
   }

   @NotNull T clickEvent(final @Nullable ClickEvent event);

   @NotNull T hoverEvent(final @Nullable HoverEventSource<?> source);

   @NotNull T insertion(final @Nullable String insertion);
}
