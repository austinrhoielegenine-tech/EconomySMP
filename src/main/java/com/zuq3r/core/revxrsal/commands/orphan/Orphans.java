package com.zuq3r.core.revxrsal.commands.orphan;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class Orphans {
   private final List<String> paths;

   public Orphans(List<String> var1) {
      this.paths = var1;
   }

   public static Orphans path(String... var0) {
      Preconditions.notNull(var0, "paths");
      return new Orphans(Arrays.asList(var0));
   }

   public OrphanRegistry handler(OrphanCommand var1) {
      Preconditions.notNull(var1, "orphan command");
      return new OrphanRegistry(this.paths, var1);
   }

   public List<String> paths() {
      return this.paths;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         Orphans var2 = (Orphans)var1;
         return Objects.equals(this.paths, var2.paths);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.paths});
   }

   public String toString() {
      return "Orphans[paths=" + this.paths + ']';
   }
}
