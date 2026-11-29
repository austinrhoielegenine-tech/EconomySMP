package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ComponentSidebarLayout {
   private final SidebarComponent titleComponent;
   private final SidebarComponent linesComponent;

   public ComponentSidebarLayout(@NotNull SidebarComponent var1, @NotNull SidebarComponent var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      this.titleComponent = var1;
      this.linesComponent = var2;
   }

   public @NotNull SidebarComponent titleComponent() {
      return this.titleComponent;
   }

   public @NotNull SidebarComponent linesComponent() {
      return this.linesComponent;
   }

   public void apply(@NotNull Sidebar var1) {
      Preconditions.checkNotNull(var1);
      SidebarTitleDrawable var2 = new SidebarTitleDrawable();
      this.titleComponent.draw(var2);
      var1.title((ComponentLike)(var2.title == null ? Component.empty() : var2.title));
      SidebarLineDrawable var3 = new SidebarLineDrawable(var1);
      this.linesComponent.draw(var3);

      for(int var4 = var3.index; var4 < 15; ++var4) {
         var1.line(var4, (ComponentLike)null);
      }

   }

   private static class SidebarTitleDrawable implements LineDrawable {
      private Component title;

      private SidebarTitleDrawable() {
      }

      public void drawLine(@NotNull ComponentLike var1, @Nullable ScoreFormat var2) {
         Preconditions.checkNotNull(var1);
         if (this.title == null) {
            this.title = var1.asComponent();
         }

      }
   }

   private static class SidebarLineDrawable implements LineDrawable {
      private final Sidebar sidebar;
      private int index = 0;

      public SidebarLineDrawable(@NotNull Sidebar var1) {
         this.sidebar = var1;
      }

      public void drawLine(@NotNull ComponentLike var1, @Nullable ScoreFormat var2) {
         Preconditions.checkNotNull(var1);
         if (this.index < this.sidebar.maxLines()) {
            this.sidebar.line(this.index++, var1, var2);
         }

      }
   }
}
