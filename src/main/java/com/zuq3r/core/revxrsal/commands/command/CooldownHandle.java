package com.zuq3r.core.revxrsal.commands.command;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.ApiStatus.Experimental;
import com.zuq3r.core.revxrsal.commands.exception.CooldownException;

@Experimental
public interface CooldownHandle {
   @CheckReturnValue
   @Contract(
      pure = true,
      value = "_, _ -> new"
   )
   @NotNull CooldownHandle withCooldown(long var1, @NotNull TimeUnit var3);

   boolean isOnCooldown();

   long elapsedMillis();

   void cooldown();

   void requireNotOnCooldown() throws CooldownException;

   void requireNotOnCooldown(long var1, @NotNull TimeUnit var3) throws CooldownException;

   void removeCooldown();

   default long elapsed(@NotNull TimeUnit var1) {
      return var1.convert(this.elapsedMillis(), TimeUnit.MILLISECONDS);
   }

   void cooldown(@Range(
   from = 1L,
   to = Long.MAX_VALUE
) long var1, @NotNull TimeUnit var3);

   long remainingTimeMillis();

   long remainingTime(@NotNull TimeUnit var1);

   default long remainingTimeMillis(long var1, @NotNull TimeUnit var3) {
      long var4 = var3.toMillis(var1);
      return var4 - this.elapsedMillis();
   }

   default long remainingTime(long var1, @NotNull TimeUnit var3) {
      return this.remainingTime(var1, var3, var3);
   }

   default long remainingTime(long var1, @NotNull TimeUnit var3, @NotNull TimeUnit var4) {
      long var5 = var3.toMillis(var1);
      return var4.convert(var5 - this.elapsedMillis(), TimeUnit.MILLISECONDS);
   }
}
