package com.zuq3r.core.xyz.refinedev.api.skin.data;

import lombok.Generated;

public class CachedSkin {
   private final String name;
   private final String value;
   private final String signature;

   public int hashCode() {
      return this.name.hashCode();
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof CachedSkin)) {
         return false;
      } else {
         CachedSkin var2 = (CachedSkin)var1;
         return var2.getName().equals(this.name) && var2.getValue().equals(this.value) && var2.getSignature().equals(this.signature);
      }
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getValue() {
      return this.value;
   }

   @Generated
   public String getSignature() {
      return this.signature;
   }

   @Generated
   public CachedSkin(String var1, String var2, String var3) {
      this.name = var1;
      this.value = var2;
      this.signature = var3;
   }
}
