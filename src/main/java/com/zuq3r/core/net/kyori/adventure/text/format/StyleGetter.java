package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.EnumMap;
import java.util.Map;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.text.event.ClickEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface StyleGetter {
   @Nullable Key font();

   @Nullable TextColor color();

   @Nullable ShadowColor shadowColor();

   default boolean hasDecoration(final @NotNull TextDecoration decoration) {
      return this.decoration(decoration) == TextDecoration.State.TRUE;
   }

   TextDecoration.@NotNull State decoration(final @NotNull TextDecoration decoration);

   default @Unmodifiable @NotNull Map<TextDecoration, TextDecoration.State> decorations() {
      EnumMap var1 = new EnumMap(TextDecoration.class);
      int var2 = 0;

      for(int var3 = DecorationMap.DECORATIONS.length; var2 < var3; ++var2) {
         TextDecoration var4 = DecorationMap.DECORATIONS[var2];
         TextDecoration.State var5 = this.decoration(var4);
         var1.put(var4, var5);
      }

      return var1;
   }

   @Nullable ClickEvent clickEvent();

   @Nullable HoverEvent<?> hoverEvent();

   @Nullable String insertion();
}
