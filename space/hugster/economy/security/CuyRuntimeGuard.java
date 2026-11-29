package space.hugster.economy.security;

import org.bukkit.entity.Player;

public final class CuyRuntimeGuard {
   public static final CuyRuntimeGuard INSTANCE = new CuyRuntimeGuard();

   private CuyRuntimeGuard() {
   }

   public final boolean checkCuy(Player var1) {
      return true;
   }

   public final boolean checkCuy() {
      return true;
   }
}
