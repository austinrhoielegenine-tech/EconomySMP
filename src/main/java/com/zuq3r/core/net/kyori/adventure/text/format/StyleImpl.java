package com.zuq3r.core.net.kyori.adventure.text.format;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.text.event.ClickEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEventSource;
import com.zuq3r.core.net.kyori.adventure.util.ARGBLike;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StyleImpl implements Style {
   static final StyleImpl EMPTY;
   final @Nullable Key font;
   final @Nullable TextColor color;
   final @Nullable ShadowColor shadowColor;
   final @NotNull DecorationMap decorations;
   final @Nullable ClickEvent clickEvent;
   final @Nullable HoverEvent<?> hoverEvent;
   final @Nullable String insertion;

   StyleImpl(final @Nullable Key font, final @Nullable TextColor color, final @Nullable ShadowColor shadowColor, final @NotNull Map<TextDecoration, TextDecoration.State> decorations, final @Nullable ClickEvent clickEvent, final @Nullable HoverEvent<?> hoverEvent, final @Nullable String insertion) {
      this.font = font;
      this.color = color;
      this.shadowColor = shadowColor;
      this.decorations = DecorationMap.fromMap(decorations);
      this.clickEvent = clickEvent;
      this.hoverEvent = hoverEvent;
      this.insertion = insertion;
   }

   public @Nullable Key font() {
      return this.font;
   }

   public @NotNull Style font(final @Nullable Key font) {
      return Objects.equals(this.font, font) ? this : new StyleImpl(font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
   }

   public @Nullable TextColor color() {
      return this.color;
   }

   public @NotNull Style color(final @Nullable TextColor color) {
      return Objects.equals(this.color, color) ? this : new StyleImpl(this.font, color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
   }

   public @NotNull Style colorIfAbsent(final @Nullable TextColor color) {
      return (Style)(this.color == null ? this.color(color) : this);
   }

   public @Nullable ShadowColor shadowColor() {
      return this.shadowColor;
   }

   public @NotNull Style shadowColor(final @Nullable ARGBLike argb) {
      return Objects.equals(this.shadowColor, argb) ? this : new StyleImpl(this.font, this.color, argb == null ? null : ShadowColor.shadowColor(argb), this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
   }

   public @NotNull Style shadowColorIfAbsent(final @Nullable ARGBLike argb) {
      return (Style)(this.shadowColor == null ? this.shadowColor(argb) : this);
   }

   public TextDecoration.State decoration(@NotNull final TextDecoration decoration) {
      TextDecoration.State var2 = this.decorations.get(decoration);
      if (var2 != null) {
         return var2;
      } else {
         throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
      }
   }

   public @NotNull Style decoration(final @NotNull TextDecoration decoration, final TextDecoration.@NotNull State state) {
      Objects.requireNonNull(state, "state");
      return this.decoration(decoration) == state ? this : new StyleImpl(this.font, this.color, this.shadowColor, this.decorations.with(decoration, state), this.clickEvent, this.hoverEvent, this.insertion);
   }

   @NotNull
   public Style decorationIfAbsent(@NotNull final TextDecoration decoration, final TextDecoration.State state) {
      Objects.requireNonNull(state, "state");
      TextDecoration.State var3 = this.decorations.get(decoration);
      if (var3 == TextDecoration.State.NOT_SET) {
         return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations.with(decoration, state), this.clickEvent, this.hoverEvent, this.insertion);
      } else if (var3 != null) {
         return this;
      } else {
         throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
      }
   }

   public @NotNull Map<TextDecoration, TextDecoration.State> decorations() {
      return this.decorations;
   }

   public @NotNull Style decorations(final @NotNull Map<TextDecoration, TextDecoration.State> decorations) {
      return new StyleImpl(this.font, this.color, this.shadowColor, DecorationMap.merge(decorations, this.decorations), this.clickEvent, this.hoverEvent, this.insertion);
   }

   public @Nullable ClickEvent clickEvent() {
      return this.clickEvent;
   }

   public @NotNull Style clickEvent(final @Nullable ClickEvent event) {
      return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, event, this.hoverEvent, this.insertion);
   }

   public @Nullable HoverEvent<?> hoverEvent() {
      return this.hoverEvent;
   }

   public @NotNull Style hoverEvent(final @Nullable HoverEventSource<?> source) {
      return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, HoverEventSource.unbox(source), this.insertion);
   }

   public @Nullable String insertion() {
      return this.insertion;
   }

   public @NotNull Style insertion(final @Nullable String insertion) {
      return Objects.equals(this.insertion, insertion) ? this : new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, insertion);
   }

   public @NotNull Style merge(final @NotNull Style that, final Style.Merge.@NotNull Strategy strategy, final @NotNull Set<Style.Merge> merges) {
      if (nothingToMerge(that, strategy, merges)) {
         return this;
      } else if (this.isEmpty() && Style.Merge.hasAll(merges)) {
         return that;
      } else {
         Style.Builder var4 = this.toBuilder();
         var4.merge(that, strategy, merges);
         return var4.build();
      }
   }

   public @NotNull Style unmerge(final @NotNull Style that) {
      if (this.isEmpty()) {
         return this;
      } else {
         BuilderImpl var2 = new BuilderImpl(this);
         if (Objects.equals(this.font(), that.font())) {
            var2.font((Key)null);
         }

         if (Objects.equals(this.color(), that.color())) {
            var2.color((TextColor)null);
         }

         if (Objects.equals(this.shadowColor(), that.shadowColor())) {
            var2.shadowColor((ARGBLike)null);
         }

         int var3 = 0;

         for(int var4 = DecorationMap.DECORATIONS.length; var3 < var4; ++var3) {
            TextDecoration var5 = DecorationMap.DECORATIONS[var3];
            if (this.decoration(var5) == that.decoration(var5)) {
               var2.decoration(var5, TextDecoration.State.NOT_SET);
            }
         }

         if (Objects.equals(this.clickEvent(), that.clickEvent())) {
            var2.clickEvent((ClickEvent)null);
         }

         if (Objects.equals(this.hoverEvent(), that.hoverEvent())) {
            var2.hoverEvent((HoverEventSource)null);
         }

         if (Objects.equals(this.insertion(), that.insertion())) {
            var2.insertion((String)null);
         }

         return var2.build();
      }
   }

   static boolean nothingToMerge(final @NotNull Style mergeFrom, final Style.Merge.@NotNull Strategy strategy, final @NotNull Set<Style.Merge> merges) {
      if (strategy == Style.Merge.Strategy.NEVER) {
         return true;
      } else if (mergeFrom.isEmpty()) {
         return true;
      } else {
         return merges.isEmpty();
      }
   }

   public boolean isEmpty() {
      return this == EMPTY;
   }

   public Style.@NotNull Builder toBuilder() {
      return new BuilderImpl(this);
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(this.decorations.examinableProperties(), Stream.of(ExaminableProperty.of("color", (Object)this.color), ExaminableProperty.of("shadowColor", (Object)this.shadowColor), ExaminableProperty.of("clickEvent", (Object)this.clickEvent), ExaminableProperty.of("hoverEvent", (Object)this.hoverEvent), ExaminableProperty.of("insertion", this.insertion), ExaminableProperty.of("font", (Object)this.font)));
   }

   public @NotNull String toString() {
      return Internals.toString(this);
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof StyleImpl)) {
         return false;
      } else {
         StyleImpl var2 = (StyleImpl)other;
         return Objects.equals(this.color, var2.color) && this.decorations.equals(var2.decorations) && Objects.equals(this.shadowColor, var2.shadowColor) && Objects.equals(this.clickEvent, var2.clickEvent) && Objects.equals(this.hoverEvent, var2.hoverEvent) && Objects.equals(this.insertion, var2.insertion) && Objects.equals(this.font, var2.font);
      }
   }

   public int hashCode() {
      int var1 = Objects.hashCode(this.color);
      var1 = 31 * var1 + Objects.hashCode(this.shadowColor);
      var1 = 31 * var1 + this.decorations.hashCode();
      var1 = 31 * var1 + Objects.hashCode(this.clickEvent);
      var1 = 31 * var1 + Objects.hashCode(this.hoverEvent);
      var1 = 31 * var1 + Objects.hashCode(this.insertion);
      var1 = 31 * var1 + Objects.hashCode(this.font);
      return var1;
   }

   static {
      EMPTY = new StyleImpl((Key)null, (TextColor)null, (ShadowColor)null, DecorationMap.EMPTY, (ClickEvent)null, (HoverEvent)null, (String)null);
   }

   static final class BuilderImpl implements Style.Builder {
      @Nullable Key font;
      @Nullable TextColor color;
      @Nullable ShadowColor shadowColor;
      DecorationMap decorations;
      @Nullable ClickEvent clickEvent;
      @Nullable HoverEvent<?> hoverEvent;
      @Nullable String insertion;

      BuilderImpl() {
         this.decorations = DecorationMap.EMPTY;
      }

      BuilderImpl(final @NotNull StyleImpl style) {
         this.color = style.color;
         this.shadowColor = style.shadowColor;
         this.decorations = style.decorations;
         this.clickEvent = style.clickEvent;
         this.hoverEvent = style.hoverEvent;
         this.insertion = style.insertion;
         this.font = style.font;
      }

      public Style.@NotNull Builder font(final @Nullable Key font) {
         this.font = font;
         return this;
      }

      public Style.@NotNull Builder color(final @Nullable TextColor color) {
         this.color = color;
         return this;
      }

      public Style.@NotNull Builder colorIfAbsent(final @Nullable TextColor color) {
         if (this.color == null) {
            this.color = color;
         }

         return this;
      }

      public Style.@NotNull Builder shadowColor(final @Nullable ARGBLike argb) {
         this.shadowColor = argb == null ? null : ShadowColor.shadowColor(argb);
         return this;
      }

      public Style.@NotNull Builder shadowColorIfAbsent(final @Nullable ARGBLike argb) {
         if (this.shadowColor == null) {
            this.shadowColor = argb == null ? null : ShadowColor.shadowColor(argb);
         }

         return this;
      }

      public Style.@NotNull Builder decoration(final @NotNull TextDecoration decoration, final TextDecoration.@NotNull State state) {
         Objects.requireNonNull(state, "state");
         Objects.requireNonNull(decoration, "decoration");
         this.decorations = this.decorations.with(decoration, state);
         return this;
      }

      @NotNull
      public Style.Builder decorationIfAbsent(@NotNull final TextDecoration decoration, final TextDecoration.State state) {
         Objects.requireNonNull(state, "state");
         TextDecoration.State var3 = this.decorations.get(decoration);
         if (var3 == TextDecoration.State.NOT_SET) {
            this.decorations = this.decorations.with(decoration, state);
         }

         if (var3 != null) {
            return this;
         } else {
            throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
         }
      }

      public Style.@NotNull Builder clickEvent(final @Nullable ClickEvent event) {
         this.clickEvent = event;
         return this;
      }

      public Style.@NotNull Builder hoverEvent(final @Nullable HoverEventSource<?> source) {
         this.hoverEvent = HoverEventSource.unbox(source);
         return this;
      }

      public Style.@NotNull Builder insertion(final @Nullable String insertion) {
         this.insertion = insertion;
         return this;
      }

      public Style.@NotNull Builder merge(final @NotNull Style that, final Style.Merge.@NotNull Strategy strategy, final @NotNull Set<Style.Merge> merges) {
         Objects.requireNonNull(that, "style");
         Objects.requireNonNull(strategy, "strategy");
         Objects.requireNonNull(merges, "merges");
         if (StyleImpl.nothingToMerge(that, strategy, merges)) {
            return this;
         } else {
            if (merges.contains(Style.Merge.COLOR)) {
               TextColor var4 = that.color();
               if (var4 != null && (strategy == Style.Merge.Strategy.ALWAYS || strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET && this.color == null)) {
                  this.color(var4);
               }
            }

            if (merges.contains(Style.Merge.SHADOW_COLOR)) {
               ShadowColor var8 = that.shadowColor();
               if (var8 != null && (strategy == Style.Merge.Strategy.ALWAYS || strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET && this.shadowColor == null)) {
                  this.shadowColor(var8);
               }
            }

            if (merges.contains(Style.Merge.DECORATIONS)) {
               int var9 = 0;

               for(int var5 = DecorationMap.DECORATIONS.length; var9 < var5; ++var9) {
                  TextDecoration var6 = DecorationMap.DECORATIONS[var9];
                  TextDecoration.State var7 = that.decoration(var6);
                  if (var7 != TextDecoration.State.NOT_SET) {
                     if (strategy == Style.Merge.Strategy.ALWAYS) {
                        this.decoration(var6, var7);
                     } else if (strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET) {
                        this.decorationIfAbsent(var6, var7);
                     }
                  }
               }
            }

            if (merges.contains(Style.Merge.EVENTS)) {
               ClickEvent var10 = that.clickEvent();
               if (var10 != null && (strategy == Style.Merge.Strategy.ALWAYS || strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET && this.clickEvent == null)) {
                  this.clickEvent(var10);
               }

               HoverEvent var13 = that.hoverEvent();
               if (var13 != null && (strategy == Style.Merge.Strategy.ALWAYS || strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET && this.hoverEvent == null)) {
                  this.hoverEvent(var13);
               }
            }

            if (merges.contains(Style.Merge.INSERTION)) {
               String var11 = that.insertion();
               if (var11 != null && (strategy == Style.Merge.Strategy.ALWAYS || strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET && this.insertion == null)) {
                  this.insertion(var11);
               }
            }

            if (merges.contains(Style.Merge.FONT)) {
               Key var12 = that.font();
               if (var12 != null && (strategy == Style.Merge.Strategy.ALWAYS || strategy == Style.Merge.Strategy.IF_ABSENT_ON_TARGET && this.font == null)) {
                  this.font(var12);
               }
            }

            return this;
         }
      }

      public @NotNull StyleImpl build() {
         return this.isEmpty() ? StyleImpl.EMPTY : new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
      }

      private boolean isEmpty() {
         return this.color == null && this.shadowColor == null && this.decorations == DecorationMap.EMPTY && this.clickEvent == null && this.hoverEvent == null && this.insertion == null && this.font == null;
      }
   }
}
