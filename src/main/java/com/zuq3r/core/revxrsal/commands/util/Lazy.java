package com.zuq3r.core.revxrsal.commands.util;

import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Lazy {
   private Lazy() {
      Preconditions.cannotInstantiate(Lazy.class);
   }

   public static <T> @NotNull Supplier<T> of(@NotNull Supplier<T> var0) {
      Preconditions.notNull(var0, "fetch supplier");
      return new LazySupplier<T>(var0);
   }

   static final class LazySupplier<T extends @Nullable Object> implements Supplier<T> {
      final Supplier<T> delegate;
      transient volatile boolean initialized;
      transient @Nullable T value;

      LazySupplier(Supplier<T> var1) {
         this.delegate = var1;
      }

      public T get() {
         if (!this.initialized) {
            synchronized(this) {
               if (!this.initialized) {
                  Object var2 = this.delegate.get();
                  this.value = (T)var2;
                  this.initialized = true;
                  return (T)var2;
               }
            }
         }

         return this.value;
      }

      public String toString() {
         return "Suppliers.lazy(" + (this.initialized ? "<supplier that returned " + this.value + ">" : this.delegate) + ")";
      }
   }
}
