package com.zuq3r.core.xyz.refinedev.api.tablist.util;

import lombok.Generated;

public enum TabLatency {
   FIVE_BARS(149),
   FOUR_BARS(299),
   THREE_BARS(599),
   TWO_BARS(999),
   ONE_BAR(1001),
   NO_BAR(-1);

   private final int value;

   @Generated
   public int getValue() {
      return this.value;
   }

   @Generated
   private TabLatency(int var3) {
      this.value = var3;
   }
}
