package com.zuq3r.core.net.kyori.adventure.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.text.event.ClickEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEventSource;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import com.zuq3r.core.net.kyori.adventure.text.format.TextColor;
import com.zuq3r.core.net.kyori.adventure.text.format.TextDecoration;
import com.zuq3r.core.net.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class AbstractComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> implements ComponentBuilder<C, B> {
   protected List<Component> children = Collections.emptyList();
   private @Nullable Style style;
   private Style.@Nullable Builder styleBuilder;

   protected AbstractComponentBuilder() {
   }

   protected AbstractComponentBuilder(final @NotNull C component) {
      List var2 = component.children();
      if (!var2.isEmpty()) {
         this.children = new ArrayList(var2);
      }

      if (component.hasStyling()) {
         this.style = component.style();
      }

   }

   public @NotNull B append(final @NotNull Component component) {
      if (component == Component.empty()) {
         return (B)this;
      } else {
         this.prepareChildren();
         this.children.add((Component)Objects.requireNonNull(component, "component"));
         return (B)this;
      }
   }

   public @NotNull B append(final @NotNull Component... components) {
      return (B)this.append(components);
   }

   public @NotNull B append(final @NotNull ComponentLike... components) {
      Objects.requireNonNull(components, "components");
      boolean var2 = false;
      int var3 = 0;

      for(int var4 = components.length; var3 < var4; ++var3) {
         Component var5 = ((ComponentLike)Objects.requireNonNull(components[var3], "components[?]")).asComponent();
         if (var5 != Component.empty()) {
            if (!var2) {
               this.prepareChildren();
               var2 = true;
            }

            this.children.add((Component)Objects.requireNonNull(var5, "components[?]"));
         }
      }

      return (B)this;
   }

   public @NotNull B append(final @NotNull Iterable<? extends ComponentLike> components) {
      Objects.requireNonNull(components, "components");
      boolean var2 = false;

      for(ComponentLike var4 : components) {
         Component var5 = ((ComponentLike)Objects.requireNonNull(var4, "components[?]")).asComponent();
         if (var5 != Component.empty()) {
            if (!var2) {
               this.prepareChildren();
               var2 = true;
            }

            this.children.add((Component)Objects.requireNonNull(var5, "components[?]"));
         }
      }

      return (B)this;
   }

   private void prepareChildren() {
      if (this.children == Collections.emptyList()) {
         this.children = new ArrayList();
      }

   }

   public @NotNull B applyDeep(final @NotNull Consumer<? super ComponentBuilder<?, ?>> consumer) {
      this.apply(consumer);
      if (this.children == Collections.emptyList()) {
         return (B)this;
      } else {
         ListIterator var2 = this.children.listIterator();

         while(var2.hasNext()) {
            Component var3 = (Component)var2.next();
            if (var3 instanceof BuildableComponent) {
               ComponentBuilder var4 = ((BuildableComponent)var3).toBuilder();
               var4.applyDeep(consumer);
               var2.set(var4.build());
            }
         }

         return (B)this;
      }
   }

   public @NotNull B mapChildren(final @NotNull Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function) {
      if (this.children == Collections.emptyList()) {
         return (B)this;
      } else {
         ListIterator var2 = this.children.listIterator();

         while(var2.hasNext()) {
            Component var3 = (Component)var2.next();
            if (var3 instanceof BuildableComponent) {
               BuildableComponent var4 = (BuildableComponent)Objects.requireNonNull((BuildableComponent)function.apply((BuildableComponent)var3), "mappedChild");
               if (var3 != var4) {
                  var2.set(var4);
               }
            }
         }

         return (B)this;
      }
   }

   public @NotNull B mapChildrenDeep(final @NotNull Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function) {
      if (this.children == Collections.emptyList()) {
         return (B)this;
      } else {
         ListIterator var2 = this.children.listIterator();

         while(var2.hasNext()) {
            Component var3 = (Component)var2.next();
            if (var3 instanceof BuildableComponent) {
               BuildableComponent var4 = (BuildableComponent)Objects.requireNonNull((BuildableComponent)function.apply((BuildableComponent)var3), "mappedChild");
               if (var4.children().isEmpty()) {
                  if (var3 != var4) {
                     var2.set(var4);
                  }
               } else {
                  ComponentBuilder var5 = var4.toBuilder();
                  var5.mapChildrenDeep(function);
                  var2.set(var5.build());
               }
            }
         }

         return (B)this;
      }
   }

   public @NotNull List<Component> children() {
      return Collections.unmodifiableList(this.children);
   }

   public @NotNull B style(final @NotNull Style style) {
      this.style = style;
      this.styleBuilder = null;
      return (B)this;
   }

   public @NotNull B style(final @NotNull Consumer<Style.Builder> consumer) {
      consumer.accept(this.styleBuilder());
      return (B)this;
   }

   public @NotNull B font(final @Nullable Key font) {
      this.styleBuilder().font(font);
      return (B)this;
   }

   public @NotNull B color(final @Nullable TextColor color) {
      this.styleBuilder().color(color);
      return (B)this;
   }

   public @NotNull B colorIfAbsent(final @Nullable TextColor color) {
      this.styleBuilder().colorIfAbsent(color);
      return (B)this;
   }

   public @NotNull B shadowColor(final @Nullable ARGBLike argb) {
      this.styleBuilder().shadowColor(argb);
      return (B)this;
   }

   public @NotNull B shadowColorIfAbsent(final @Nullable ARGBLike argb) {
      this.styleBuilder().shadowColorIfAbsent(argb);
      return (B)this;
   }

   public @NotNull B decoration(final @NotNull TextDecoration decoration, final TextDecoration.@NotNull State state) {
      this.styleBuilder().decoration(decoration, state);
      return (B)this;
   }

   public @NotNull B decorationIfAbsent(final @NotNull TextDecoration decoration, final TextDecoration.@NotNull State state) {
      this.styleBuilder().decorationIfAbsent(decoration, state);
      return (B)this;
   }

   public @NotNull B clickEvent(final @Nullable ClickEvent event) {
      this.styleBuilder().clickEvent(event);
      return (B)this;
   }

   public @NotNull B hoverEvent(final @Nullable HoverEventSource<?> source) {
      this.styleBuilder().hoverEvent(source);
      return (B)this;
   }

   public @NotNull B insertion(final @Nullable String insertion) {
      this.styleBuilder().insertion(insertion);
      return (B)this;
   }

   public @NotNull B mergeStyle(final @NotNull Component that, final @NotNull Set<Style.Merge> merges) {
      Style var3 = ((Component)Objects.requireNonNull(that, "that")).style();
      if (var3.isEmpty() && merges.isEmpty()) {
         return (B)this;
      } else {
         this.styleBuilder().merge(var3, merges);
         return (B)this;
      }
   }

   public @NotNull B resetStyle() {
      this.style = null;
      this.styleBuilder = null;
      return (B)this;
   }

   private Style.@NotNull Builder styleBuilder() {
      if (this.styleBuilder == null) {
         if (this.style != null) {
            this.styleBuilder = this.style.toBuilder();
            this.style = null;
         } else {
            this.styleBuilder = Style.style();
         }
      }

      return this.styleBuilder;
   }

   protected final boolean hasStyle() {
      return this.styleBuilder != null || this.style != null;
   }

   protected @NotNull Style buildStyle() {
      if (this.styleBuilder != null) {
         return this.styleBuilder.build();
      } else {
         return this.style != null ? this.style : Style.empty();
      }
   }
}
