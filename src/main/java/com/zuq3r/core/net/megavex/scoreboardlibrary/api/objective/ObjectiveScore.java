package com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective;

import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.Nullable;

public final class ObjectiveScore {
   private final int value;
   private final Component displayName;
   private final ScoreFormat format;

   public ObjectiveScore(int var1, @Nullable ComponentLike var2, @Nullable ScoreFormat var3) {
      this.value = var1;
      this.displayName = var2 == null ? null : var2.asComponent();
      this.format = var3;
   }

   public int value() {
      return this.value;
   }

   public @Nullable Component displayName() {
      return this.displayName;
   }

   public @Nullable ScoreFormat format() {
      return this.format;
   }

   public String toString() {
      return "ObjectiveScore{value=" + this.value + ", displayName=" + this.displayName + ", format=" + this.format + '}';
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ObjectiveScore var2 = (ObjectiveScore)var1;
         if (this.value != var2.value) {
            return false;
         } else {
            return !Objects.equals(this.displayName, var2.displayName) ? false : Objects.equals(this.format, var2.format);
         }
      } else {
         return false;
      }
   }

   public int hashCode() {
      int var1 = this.value;
      var1 = 31 * var1 + (this.displayName != null ? this.displayName.hashCode() : 0);
      var1 = 31 * var1 + (this.format != null ? this.format.hashCode() : 0);
      return var1;
   }
}
