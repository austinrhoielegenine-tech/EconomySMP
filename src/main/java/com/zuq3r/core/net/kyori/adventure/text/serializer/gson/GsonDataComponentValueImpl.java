package com.zuq3r.core.net.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import java.util.Objects;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.text.event.DataComponentValue;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class GsonDataComponentValueImpl implements GsonDataComponentValue {
   private final JsonElement element;

   GsonDataComponentValueImpl(final @NotNull JsonElement element) {
      this.element = element;
   }

   public @NotNull JsonElement element() {
      return this.element;
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("element", (Object)this.element));
   }

   public String toString() {
      return Internals.toString(this);
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (other != null && this.getClass() == other.getClass()) {
         GsonDataComponentValueImpl var2 = (GsonDataComponentValueImpl)other;
         return Objects.equals(this.element, var2.element);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hashCode(this.element);
   }

   static final class RemovedGsonComponentValueImpl extends GsonDataComponentValueImpl implements DataComponentValue.Removed {
      static final RemovedGsonComponentValueImpl INSTANCE = new RemovedGsonComponentValueImpl();

      private RemovedGsonComponentValueImpl() {
         super(JsonNull.INSTANCE);
      }
   }
}
