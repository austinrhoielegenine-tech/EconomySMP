package com.zuq3r.core.net.kyori.adventure.text.event;

import com.zuq3r.core.net.kyori.adventure.nbt.api.BinaryTagHolder;
import com.zuq3r.core.net.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface DataComponentValue extends Examinable {
   static @NotNull Removed removed() {
      return RemovedDataComponentValueImpl.REMOVED;
   }

   public interface Removed extends DataComponentValue {
   }

   public interface TagSerializable extends DataComponentValue {
      @NotNull BinaryTagHolder asBinaryTag();
   }
}
