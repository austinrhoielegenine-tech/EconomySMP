package com.zuq3r.core.net.kyori.adventure.internal.properties;

import java.util.Objects;
import java.util.function.Function;
import com.zuq3r.core.net.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@Internal
public final class AdventureProperties {
   public static final Property<Boolean> DEBUG = property("debug", Boolean::parseBoolean, false);
   public static final Property<String> DEFAULT_TRANSLATION_LOCALE = property("defaultTranslationLocale", Function.identity(), (Object)null);
   public static final Property<Boolean> SERVICE_LOAD_FAILURES_ARE_FATAL;
   public static final Property<Boolean> TEXT_WARN_WHEN_LEGACY_FORMATTING_DETECTED;
   public static final Property<Integer> DEFAULT_FLATTENER_NESTING_LIMIT;

   private AdventureProperties() {
   }

   public static <T> @NotNull Property<T> property(final @NotNull String name, final @NotNull Function<String, T> parser, final @Nullable T defaultValue) {
      return property(name, parser, defaultValue, true);
   }

   public static <T> @NotNull Property<T> property(final @NotNull String name, final @NotNull Function<String, T> parser, final @Nullable T defaultValue, final boolean allowProviderDefaultOverride) {
      return AdventurePropertiesImpl.<T>property(name, parser, defaultValue, allowProviderDefaultOverride);
   }

   static {
      SERVICE_LOAD_FAILURES_ARE_FATAL = property("serviceLoadFailuresAreFatal", Boolean::parseBoolean, Boolean.TRUE, false);
      TEXT_WARN_WHEN_LEGACY_FORMATTING_DETECTED = property("text.warnWhenLegacyFormattingDetected", Boolean::parseBoolean, Boolean.FALSE);
      DEFAULT_FLATTENER_NESTING_LIMIT = property("defaultFlattenerNestingLimit", Integer::parseInt, -1);
   }

   @Internal
   @NonExtendable
   public interface Property<T> {
      @Nullable T value();

      default @NotNull T valueOr(final @NotNull T defaultValue) {
         Object var2 = this.value();
         return (T)(var2 == null ? Objects.requireNonNull(defaultValue, "defaultValue") : var2);
      }
   }

   @PlatformAPI
   @Internal
   public interface DefaultOverrideProvider {
      <T> @Nullable T overrideDefault(final @NotNull Property<T> property, final @Nullable T existingDefault);
   }
}
