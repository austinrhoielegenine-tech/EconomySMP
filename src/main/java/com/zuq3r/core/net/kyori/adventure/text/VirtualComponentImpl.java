package com.zuq3r.core.net.kyori.adventure.text;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class VirtualComponentImpl<C> extends TextComponentImpl implements VirtualComponent {
   private final Class<C> contextType;
   private final VirtualComponentRenderer<C> renderer;

   static <C> VirtualComponent createVirtual(final @NotNull Class<C> contextType, final @NotNull VirtualComponentRenderer<C> renderer) {
      return createVirtual(contextType, renderer, Collections.emptyList(), Style.empty());
   }

   static <C> VirtualComponent createVirtual(final @NotNull Class<C> contextType, final @NotNull VirtualComponentRenderer<C> renderer, final List<? extends ComponentLike> children, final Style style) {
      List var4 = ComponentLike.asComponents(children, IS_NOT_EMPTY);
      return new VirtualComponentImpl(var4, style, "", contextType, renderer);
   }

   private VirtualComponentImpl(final @NotNull List<Component> children, final @NotNull Style style, final @NotNull String content, final @NotNull Class<C> contextType, final @NotNull VirtualComponentRenderer<C> renderer) {
      super(children, style, content);
      this.contextType = contextType;
      this.renderer = renderer;
   }

   VirtualComponent create0(final @NotNull List<? extends ComponentLike> children, final @NotNull Style style, final @NotNull String content) {
      return new VirtualComponentImpl(ComponentLike.asComponents(children, IS_NOT_EMPTY), style, content, this.contextType, this.renderer);
   }

   public @NotNull Class<C> contextType() {
      return this.contextType;
   }

   public @NotNull VirtualComponentRenderer<C> renderer() {
      return this.renderer;
   }

   public @NotNull String content() {
      return this.renderer.fallbackString();
   }

   public TextComponent.@NotNull Builder toBuilder() {
      return new BuilderImpl(this);
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof VirtualComponentImpl)) {
         return false;
      } else if (!super.equals(other)) {
         return false;
      } else {
         VirtualComponentImpl var2 = (VirtualComponentImpl)other;
         return Objects.equals(this.contextType, var2.contextType) && Objects.equals(this.renderer, var2.renderer);
      }
   }

   public int hashCode() {
      int var1 = super.hashCode();
      var1 = 31 * var1 + this.contextType.hashCode();
      var1 = 31 * var1 + this.renderer.hashCode();
      return var1;
   }

   static final class BuilderImpl<C> extends TextComponentImpl.BuilderImpl {
      private final Class<C> contextType;
      private final VirtualComponentRenderer<C> renderer;

      BuilderImpl(final VirtualComponentImpl<C> other) {
         super(other);
         this.contextType = other.contextType();
         this.renderer = other.renderer();
      }

      public @NotNull TextComponent build() {
         return VirtualComponentImpl.createVirtual(this.contextType, this.renderer, this.children, this.buildStyle());
      }
   }
}
