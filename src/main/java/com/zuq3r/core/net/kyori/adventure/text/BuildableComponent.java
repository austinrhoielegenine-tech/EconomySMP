package com.zuq3r.core.net.kyori.adventure.text;

import com.zuq3r.core.net.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;

public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> extends Buildable<C, B>, Component {
   @NotNull B toBuilder();
}
