package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import org.jetbrains.annotations.NotNull;

public interface ConstructorAccessor<T> {
   @NotNull T invoke(Object... var1);
}
