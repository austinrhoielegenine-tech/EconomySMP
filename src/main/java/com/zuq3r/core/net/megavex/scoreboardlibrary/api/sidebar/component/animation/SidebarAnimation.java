package com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation;

import org.jetbrains.annotations.NotNull;

public interface SidebarAnimation<T> {
   @NotNull T currentFrame();

   void nextFrame();
}
