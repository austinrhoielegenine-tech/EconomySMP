package com.zuq3r.core.net.kyori.adventure.text.event;

import java.time.Duration;
import java.time.temporal.TemporalAmount;
import java.util.function.Consumer;
import java.util.function.Predicate;
import com.zuq3r.core.net.kyori.adventure.audience.Audience;
import com.zuq3r.core.net.kyori.adventure.builder.AbstractBuilder;
import com.zuq3r.core.net.kyori.adventure.permission.PermissionChecker;
import com.zuq3r.core.net.kyori.adventure.util.PlatformAPI;
import com.zuq3r.core.net.kyori.examination.Examinable;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@FunctionalInterface
public interface ClickCallback<T extends Audience> {
   Duration DEFAULT_LIFETIME = Duration.ofHours(12L);
   int UNLIMITED_USES = -1;

   @CheckReturnValue
   @Contract(
      pure = true
   )
   static <W extends Audience, N extends W> @NotNull ClickCallback<W> widen(final @NotNull ClickCallback<N> original, final @NotNull Class<N> type, final @Nullable Consumer<? super Audience> otherwise) {
      return (var3) -> {
         if (type.isInstance(var3)) {
            original.accept((Audience)type.cast(var3));
         } else if (otherwise != null) {
            otherwise.accept(var3);
         }

      };
   }

   @CheckReturnValue
   @Contract(
      pure = true
   )
   static <W extends Audience, N extends W> @NotNull ClickCallback<W> widen(final @NotNull ClickCallback<N> original, final @NotNull Class<N> type) {
      return widen(original, type, (Consumer)null);
   }

   void accept(final @NotNull T audience);

   @CheckReturnValue
   @Contract(
      pure = true
   )
   default @NotNull ClickCallback<T> filter(final @NotNull Predicate<T> filter) {
      return this.filter(filter, (Consumer)null);
   }

   @CheckReturnValue
   @Contract(
      pure = true
   )
   default @NotNull ClickCallback<T> filter(final @NotNull Predicate<T> filter, final @Nullable Consumer<? super Audience> otherwise) {
      return (var3) -> {
         if (filter.test(var3)) {
            this.accept(var3);
         } else if (otherwise != null) {
            otherwise.accept(var3);
         }

      };
   }

   @CheckReturnValue
   @Contract(
      pure = true
   )
   default @NotNull ClickCallback<T> requiringPermission(final @NotNull String permission) {
      return this.requiringPermission(permission, (Consumer)null);
   }

   @CheckReturnValue
   @Contract(
      pure = true
   )
   default @NotNull ClickCallback<T> requiringPermission(final @NotNull String permission, final @Nullable Consumer<? super Audience> otherwise) {
      return this.filter((var1) -> ((PermissionChecker)var1.getOrDefault(PermissionChecker.POINTER, ClickCallbackInternals.ALWAYS_FALSE)).test(permission), otherwise);
   }

   @NonExtendable
   public interface Options extends Examinable {
      static @NotNull Builder builder() {
         return new ClickCallbackOptionsImpl.BuilderImpl();
      }

      static @NotNull Builder builder(final @NotNull Options existing) {
         return new ClickCallbackOptionsImpl.BuilderImpl(existing);
      }

      int uses();

      @NotNull Duration lifetime();

      @NonExtendable
      public interface Builder extends AbstractBuilder<Options> {
         @NotNull Builder uses(int useCount);

         @NotNull Builder lifetime(final @NotNull TemporalAmount duration);
      }
   }

   @PlatformAPI
   @Internal
   public interface Provider {
      @NotNull ClickEvent create(final @NotNull ClickCallback<Audience> callback, final @NotNull Options options);
   }
}
