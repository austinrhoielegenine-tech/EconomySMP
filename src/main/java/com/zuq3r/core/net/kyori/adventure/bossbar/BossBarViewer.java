package com.zuq3r.core.net.kyori.adventure.bossbar;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;

public interface BossBarViewer {
   @UnmodifiableView @NotNull Iterable<? extends BossBar> activeBossBars();
}
