package com.zuq3r.core.net.kyori.adventure.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import com.zuq3r.core.net.kyori.adventure.internal.properties.AdventureProperties;
import org.jetbrains.annotations.NotNull;

public final class Services {
   private static final boolean SERVICE_LOAD_FAILURES_ARE_FATAL;

   private Services() {
   }

   public static <P> @NotNull Optional<P> service(final @NotNull Class<P> type) {
      ServiceLoader var1 = Services0.loader(type);
      Iterator var2 = var1.iterator();

      while(true) {
         if (var2.hasNext()) {
            Object var3;
            try {
               var3 = var2.next();
            } catch (Throwable var5) {
               if (!SERVICE_LOAD_FAILURES_ARE_FATAL) {
                  continue;
               }

               throw new IllegalStateException("Encountered an exception loading service " + type, var5);
            }

            if (var2.hasNext()) {
               throw new IllegalStateException("Expected to find one service " + type + ", found multiple");
            }

            return Optional.of(var3);
         }

         return Optional.empty();
      }
   }

   public static <P> @NotNull Optional<P> serviceWithFallback(final @NotNull Class<P> type) {
      ServiceLoader var1 = Services0.loader(type);
      Iterator var2 = var1.iterator();
      Object var3 = null;

      while(var2.hasNext()) {
         Object var4;
         try {
            var4 = var2.next();
         } catch (Throwable var6) {
            if (!SERVICE_LOAD_FAILURES_ARE_FATAL) {
               continue;
            }

            throw new IllegalStateException("Encountered an exception loading service " + type, var6);
         }

         if (!(var4 instanceof Fallback)) {
            return Optional.of(var4);
         }

         if (var3 == null) {
            var3 = var4;
         }
      }

      return Optional.ofNullable(var3);
   }

   public static <P> Set<P> services(final Class<? extends P> clazz) {
      ServiceLoader var1 = Services0.loader(clazz);
      HashSet var2 = new HashSet();

      for(Object var4 : var1) {
         try {
            ;
         } catch (ServiceConfigurationError var6) {
            if (!SERVICE_LOAD_FAILURES_ARE_FATAL) {
               continue;
            }

            throw new IllegalStateException("Encountered an exception loading a provider for " + clazz + ": ", var6);
         }

         var2.add(var4);
      }

      return Collections.unmodifiableSet(var2);
   }

   static {
      SERVICE_LOAD_FAILURES_ARE_FATAL = Boolean.TRUE.equals(AdventureProperties.SERVICE_LOAD_FAILURES_ARE_FATAL.value());
   }

   public interface Fallback {
   }
}
