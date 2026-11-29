package com.zuq3r.core.net.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.text.event.DataComponentValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface GsonDataComponentValue extends DataComponentValue {
   static GsonDataComponentValue gsonDataComponentValue(final @NotNull JsonElement data) {
      return (GsonDataComponentValue)(data instanceof JsonNull ? GsonDataComponentValueImpl.RemovedGsonComponentValueImpl.INSTANCE : new GsonDataComponentValueImpl((JsonElement)Objects.requireNonNull(data, "data")));
   }

   @NotNull JsonElement element();
}
