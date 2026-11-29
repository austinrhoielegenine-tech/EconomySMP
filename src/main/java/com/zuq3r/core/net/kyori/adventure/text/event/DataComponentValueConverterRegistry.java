package com.zuq3r.core.net.kyori.adventure.text.event;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.util.Services;
import com.zuq3r.core.net.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

public final class DataComponentValueConverterRegistry {
   private static final Set<Provider> PROVIDERS = Services.<Provider>services(Provider.class);

   private DataComponentValueConverterRegistry() {
   }

   public static Set<Key> knownProviders() {
      return Collections.unmodifiableSet((Set)PROVIDERS.stream().map(Provider::id).collect(Collectors.toSet()));
   }

   @NotNull
   public static <O extends DataComponentValue> O convert(@NotNull final Class<O> target, @NotNull final Key key, @NotNull final DataComponentValue in) {
      if (target.isInstance(in)) {
         return (O)(target.cast(in));
      } else {
         RegisteredConversion var3 = DataComponentValueConverterRegistry.ConversionCache.converter(in.getClass(), target);
         if (var3 == null) {
            throw new IllegalArgumentException("There is no data holder converter registered to convert from a " + in.getClass() + " instance to a " + target + " (on field " + key + ")");
         } else {
            try {
               return (O)(var3.conversion.convert(key, in));
            } catch (Exception var5) {
               throw new IllegalStateException("Failed to convert data component value of type " + in.getClass() + " to type " + target + " due to an error in a converter provided by " + var3.provider.asString() + "!", var5);
            }
         }
      }
   }

   @NonExtendable
   public interface Conversion<I, O> extends Examinable {
      static <I1, O1> @NotNull Conversion<I1, O1> convert(final @NotNull Class<I1> src, final @NotNull Class<O1> dst, final @NotNull BiFunction<Key, I1, O1> op) {
         return new DataComponentValueConversionImpl<I1, O1>((Class)Objects.requireNonNull(src, "src"), (Class)Objects.requireNonNull(dst, "dst"), (BiFunction)Objects.requireNonNull(op, "op"));
      }

      @Contract(
         pure = true
      )
      @NotNull Class<I> source();

      @Contract(
         pure = true
      )
      @NotNull Class<O> destination();

      @NotNull O convert(final @NotNull Key key, final @NotNull I input);
   }

   static final class ConversionCache {
      private static final ConcurrentMap<Class<?>, ConcurrentMap<Class<?>, RegisteredConversion>> CACHE = new ConcurrentHashMap();
      private static final Map<Class<?>, Set<RegisteredConversion>> CONVERSIONS = collectConversions();

      private static Map<Class<?>, Set<RegisteredConversion>> collectConversions() {
         ConcurrentHashMap var0 = new ConcurrentHashMap();

         for(Provider var2 : DataComponentValueConverterRegistry.PROVIDERS) {
            Key var3 = (Key)Objects.requireNonNull(var2.id(), () -> "ID of provider " + var2 + " is null");

            for(Conversion var5 : var2.conversions()) {
               ((Set)var0.computeIfAbsent(var5.source(), (var0x) -> ConcurrentHashMap.newKeySet())).add(new RegisteredConversion(var3, var5));
            }
         }

         for(Map.Entry var7 : var0.entrySet()) {
            var7.setValue(Collections.unmodifiableSet((Set)var7.getValue()));
         }

         return new ConcurrentHashMap(var0);
      }

      static RegisteredConversion compute(final Class<?> src, final Class<?> dst) {
         ArrayDeque var2 = new ArrayDeque();
         var2.add(src);

         Class var3;
         for(; (var3 = (Class)var2.poll()) != null; addSupertypes(var3, var2)) {
            Set var4 = (Set)CONVERSIONS.get(var3);
            if (var4 != null) {
               RegisteredConversion var5 = null;

               for(RegisteredConversion var7 : var4) {
                  Class var8 = var7.conversion.destination();
                  if (dst.equals(var8)) {
                     return var7;
                  }

                  if (dst.isAssignableFrom(var8) && (var5 == null || var8.isAssignableFrom(var5.conversion.destination()))) {
                     var5 = var7;
                  }
               }

               if (var5 != null) {
                  return var5;
               }
            }
         }

         return DataComponentValueConverterRegistry.RegisteredConversion.NONE;
      }

      private static void addSupertypes(final Class<?> clazz, final Deque<Class<?>> queue) {
         if (clazz.getSuperclass() != null) {
            queue.add(clazz.getSuperclass());
         }

         queue.addAll(Arrays.asList(clazz.getInterfaces()));
      }

      static @Nullable RegisteredConversion converter(final Class<? extends DataComponentValue> src, final Class<? extends DataComponentValue> dst) {
         RegisteredConversion var2 = (RegisteredConversion)((ConcurrentMap)CACHE.computeIfAbsent(src, (var0) -> new ConcurrentHashMap())).computeIfAbsent(dst, (var2x) -> compute(src, dst));
         return var2 == DataComponentValueConverterRegistry.RegisteredConversion.NONE ? null : var2;
      }
   }

   static final class RegisteredConversion {
      static final RegisteredConversion NONE = new RegisteredConversion((Key)null, (Conversion)null);
      final Key provider;
      final Conversion<?, ?> conversion;

      RegisteredConversion(final Key provider, final Conversion<?, ?> conversion) {
         this.provider = provider;
         this.conversion = conversion;
      }
   }

   public interface Provider {
      @NotNull Key id();

      @NotNull Iterable<Conversion<?, ?>> conversions();
   }
}
