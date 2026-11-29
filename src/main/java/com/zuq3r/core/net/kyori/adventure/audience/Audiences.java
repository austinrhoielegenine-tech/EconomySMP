package com.zuq3r.core.net.kyori.adventure.audience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.zuq3r.core.net.kyori.adventure.resource.ResourcePackCallback;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.NotNull;

public final class Audiences {
   static final Collector<? super Audience, ?, ForwardingAudience> COLLECTOR = Collectors.collectingAndThen(Collectors.toCollection(ArrayList::new), (var0) -> Audience.audience((Iterable)Collections.unmodifiableCollection(var0)));

   private Audiences() {
   }

   public static @NotNull Consumer<? super Audience> sendingMessage(final @NotNull ComponentLike message) {
      return (var1) -> var1.sendMessage(message);
   }

   static @NotNull ResourcePackCallback unwrapCallback(final Audience forwarding, final Audience dest, final @NotNull ResourcePackCallback cb) {
      return cb == ResourcePackCallback.noOp() ? cb : (var3, var4, var5) -> cb.packEventReceived(var3, var4, var5 == dest ? forwarding : var5);
   }
}
