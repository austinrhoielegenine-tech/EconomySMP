package com.zuq3r.core.revxrsal.commands.exception;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

@ThrowableFromCommand
public class CooldownException extends RuntimeException {
   private final long timeLeft;

   public CooldownException(long var1) {
      this.timeLeft = var1;
   }

   public CooldownException(TimeUnit var1, long var2) {
      this.timeLeft = var1.toMillis(var2);
   }

   public long getTimeLeftMillis() {
      return this.timeLeft;
   }

   public long getTimeLeft(@NotNull TimeUnit var1) {
      Preconditions.notNull(var1, "unit");
      return var1.convert(this.timeLeft, TimeUnit.MILLISECONDS);
   }
}
