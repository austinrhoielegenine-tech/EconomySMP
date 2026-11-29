package com.zuq3r.core.revxrsal.commands.orphan;

import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public final class OrphanRegistry {
   private final @NotNull @Unmodifiable List<String> paths;
   private final @NotNull OrphanCommand handler;

   public OrphanRegistry(@NotNull @Unmodifiable List<String> var1, @NotNull OrphanCommand var2) {
      this.paths = var1;
      this.handler = var2;
   }

   public @NotNull @Unmodifiable List<String> paths() {
      return this.paths;
   }

   public @NotNull OrphanCommand handler() {
      return this.handler;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         OrphanRegistry var2 = (OrphanRegistry)var1;
         return Objects.equals(this.paths, var2.paths) && Objects.equals(this.handler, var2.handler);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.paths, this.handler});
   }

   public String toString() {
      return "OrphanRegistry[paths=" + this.paths + ", handler=" + this.handler + ']';
   }
}
