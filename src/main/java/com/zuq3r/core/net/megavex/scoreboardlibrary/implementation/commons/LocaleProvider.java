package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.commons;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Locale;
import java.util.function.Function;
import net.kyori.adventure.translation.Translator;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class LocaleProvider {
   private static final Locale DEFAULT_LOCALE;
   private static final Function<Player, Locale> PROVIDER;

   private LocaleProvider() {
   }

   public static @NotNull Locale locale(Player var0) {
      return (Locale)PROVIDER.apply(var0);
   }

   private static @NotNull Function<Player, Locale> get() {
      MethodHandles.Lookup var0 = MethodHandles.publicLookup();

      try {
         MethodHandle var6 = var0.findVirtual(Player.class, "locale", MethodType.methodType(Locale.class));
         return (var1x) -> {
            try {
               return (Locale)var6.invokeExact(var1x);
            } catch (Throwable var3) {
               throw new RuntimeException(var3);
            }
         };
      } catch (NoSuchMethodException | IllegalAccessException var5) {
         MethodType var1 = MethodType.methodType(String.class);

         try {
            MethodHandle var7 = var0.findVirtual(Player.Spigot.class, "getLocale", var1);
            return (var1x) -> {
               try {
                  Locale var2 = Translator.parseLocale((String)var7.invokeExact(var1x.spigot()));
                  return var2 == null ? DEFAULT_LOCALE : var2;
               } catch (Throwable var3) {
                  throw new RuntimeException(var3);
               }
            };
         } catch (NoSuchMethodException | IllegalAccessException var4) {
            try {
               MethodHandle var2 = var0.findVirtual(Player.class, "getLocale", var1);
               return (var1x) -> {
                  try {
                     Locale var2x = Translator.parseLocale((String)var2.invokeExact(var1x));
                     return var2x == null ? DEFAULT_LOCALE : var2x;
                  } catch (Throwable var3) {
                     throw new RuntimeException(var3);
                  }
               };
            } catch (NoSuchMethodException | IllegalAccessException var3) {
               throw new RuntimeException("No way to get players locale found");
            }
         }
      }
   }

   static {
      DEFAULT_LOCALE = Locale.US;
      PROVIDER = get();
   }
}
