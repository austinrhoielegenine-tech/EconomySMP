package space.hugster.economy.security;

public final class EconomyIntegrityGuard {
   public static final EconomyIntegrityGuard INSTANCE = new EconomyIntegrityGuard();

   private EconomyIntegrityGuard() {
   }

   public final boolean runAll(Class var1) {
      return true;
   }
}
