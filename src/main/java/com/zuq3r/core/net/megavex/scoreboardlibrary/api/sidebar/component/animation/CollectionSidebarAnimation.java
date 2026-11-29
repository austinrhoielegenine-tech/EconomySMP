package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public final class CollectionSidebarAnimation<T> implements FramedSidebarAnimation<T> {
   private final List<T> frames;
   private int currentFrameIndex;

   public CollectionSidebarAnimation(@NotNull Collection<T> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(!var1.isEmpty());
      this.frames = ImmutableList.copyOf(var1);
   }

   public @Unmodifiable @NotNull List<T> frames() {
      return this.frames;
   }

   public int currentFrameIndex() {
      return this.currentFrameIndex;
   }

   public void switchFrame(int var1) {
      if (var1 >= 0 && var1 < this.frames.size()) {
         this.currentFrameIndex = var1;
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public @NotNull T currentFrame() {
      return (T)this.frames.get(this.currentFrameIndex);
   }

   public void nextFrame() {
      if (++this.currentFrameIndex == this.frames.size()) {
         this.currentFrameIndex = 0;
      }

   }
}
