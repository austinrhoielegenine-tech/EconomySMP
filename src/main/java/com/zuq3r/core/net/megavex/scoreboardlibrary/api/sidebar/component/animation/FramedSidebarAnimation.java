package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public interface FramedSidebarAnimation<T> extends SidebarAnimation<T> {
   @Unmodifiable @NotNull List<T> frames();

   int currentFrameIndex();

   void switchFrame(int var1);
}
