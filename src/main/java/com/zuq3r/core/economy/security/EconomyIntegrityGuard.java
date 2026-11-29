package com.zuq3r.core.economy.security;

public final class EconomyIntegrityGuard {
   public static final EconomyIntegrityGuard INSTANCE = new EconomyIntegrityGuard();

   private EconomyIntegrityGuard() {
   }

   public final boolean runAll(Class var1) {
      return true;
   }
}
