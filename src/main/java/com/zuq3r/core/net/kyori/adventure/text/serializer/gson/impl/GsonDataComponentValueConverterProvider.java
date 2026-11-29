package com.zuq3r.core.net.kyori.adventure.text.serializer.gson.impl;

import com.google.auto.service.AutoService;
import com.google.gson.JsonNull;
import java.util.Collections;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.text.event.DataComponentValue;
import com.zuq3r.core.net.kyori.adventure.text.event.DataComponentValueConverterRegistry;
import com.zuq3r.core.net.kyori.adventure.text.serializer.gson.GsonDataComponentValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@AutoService({DataComponentValueConverterRegistry.Provider.class})
@Internal
public final class GsonDataComponentValueConverterProvider implements DataComponentValueConverterRegistry.Provider {
   private static final Key ID = Key.key("adventure", "serializer/gson");

   public @NotNull Key id() {
      return ID;
   }

   public @NotNull Iterable<DataComponentValueConverterRegistry.Conversion<?, ?>> conversions() {
      return Collections.singletonList(DataComponentValueConverterRegistry.Conversion.convert(DataComponentValue.Removed.class, GsonDataComponentValue.class, (var0, var1) -> GsonDataComponentValue.gsonDataComponentValue(JsonNull.INSTANCE)));
   }
}
