package com.zuq3r.core.xyz.refinedev.api.tablist.util;

import lombok.Generated;

public final class TabColumn {
   public static int getColumn(int var0) {
      if (var0 <= 20) {
         return 0;
      } else if (var0 <= 40) {
         return 1;
      } else if (var0 <= 60) {
         return 2;
      } else {
         return var0 <= 80 ? 3 : 0;
      }
   }

   @Generated
   private TabColumn() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
