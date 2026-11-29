package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation.SidebarAnimation;
import org.jetbrains.annotations.NotNull;

public interface SidebarComponent {
   static @NotNull SidebarComponent staticLine(@NotNull ComponentLike var0) {
      Preconditions.checkNotNull(var0);
      return (var1) -> var1.drawLine(var0);
   }

   static @NotNull SidebarComponent staticLine(@NotNull ComponentLike var0, @NotNull ScoreFormat var1) {
      Preconditions.checkNotNull(var0);
      return (var2) -> var2.drawLine(var0, var1);
   }

   static @NotNull SidebarComponent blankLine() {
      return (var0) -> var0.drawLine(Component.empty());
   }

   static <T extends ComponentLike> @NotNull SidebarComponent dynamicLine(@NotNull Supplier<T> var0) {
      return (var1) -> var1.drawLine((ComponentLike)var0.get());
   }

   static <T extends ComponentLike> @NotNull SidebarComponent animatedLine(@NotNull SidebarAnimation<T> var0) {
      Preconditions.checkNotNull(var0);
      return (var1) -> var1.drawLine((ComponentLike)var0.currentFrame());
   }

   static <T extends SidebarComponent> @NotNull SidebarComponent animatedComponent(@NotNull SidebarAnimation<T> var0) {
      Preconditions.checkNotNull(var0);
      return (var1) -> ((SidebarComponent)var0.currentFrame()).draw(var1);
   }

   static @NotNull Builder builder() {
      return new Builder();
   }

   void draw(@NotNull LineDrawable var1);

   public static final class Builder {
      private final List<SidebarComponent> children;

      private Builder() {
         this.children = new ArrayList(4);
      }

      public @NotNull Builder addComponent(@NotNull SidebarComponent var1) {
         Preconditions.checkNotNull(var1);
         this.children.add(var1);
         return this;
      }

      public @NotNull Builder addStaticLine(@NotNull ComponentLike var1) {
         return this.addComponent(SidebarComponent.staticLine(var1));
      }

      public @NotNull Builder addStaticLine(@NotNull ComponentLike var1, @NotNull ScoreFormat var2) {
         return this.addComponent(SidebarComponent.staticLine(var1, var2));
      }

      public @NotNull Builder addBlankLine() {
         return this.addComponent(SidebarComponent.blankLine());
      }

      public <T extends ComponentLike> @NotNull Builder addDynamicLine(@NotNull Supplier<T> var1) {
         return this.addComponent(SidebarComponent.dynamicLine(var1));
      }

      public <T extends ComponentLike> @NotNull Builder addAnimatedLine(@NotNull SidebarAnimation<T> var1) {
         return this.addComponent(SidebarComponent.animatedLine(var1));
      }

      public <T extends SidebarComponent> @NotNull Builder addAnimatedComponent(@NotNull SidebarAnimation<T> var1) {
         return this.addComponent(SidebarComponent.animatedComponent(var1));
      }

      public @NotNull SidebarComponent build() {
         ImmutableList var1 = ImmutableList.copyOf(this.children);
         return (var1x) -> {
            UnmodifiableIterator var2 = var1.iterator();

            while(var2.hasNext()) {
               SidebarComponent var3 = (SidebarComponent)var2.next();
               var3.draw(var1x);
            }

         };
      }
   }
}
