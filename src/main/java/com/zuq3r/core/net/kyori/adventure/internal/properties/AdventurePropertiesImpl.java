package com.zuq3r.core.net.kyori.adventure.internal.properties;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Function;
import com.zuq3r.core.net.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

final class AdventurePropertiesImpl {
   private static final String FILESYSTEM_DIRECTORY_NAME = "config";
   private static final String FILESYSTEM_FILE_NAME = "adventure.properties";
   private static final Properties PROPERTIES = new Properties();

   private static void print(final Throwable ex) {
      ex.printStackTrace();
   }

   private AdventurePropertiesImpl() {
   }

   @VisibleForTesting
   static @NotNull String systemPropertyName(final String name) {
      return String.join(".", "net", "kyori", "adventure", name);
   }

   static <T> AdventureProperties.@NotNull Property<T> property(final @NotNull String name, final @NotNull Function<String, T> parser, final @Nullable T defaultValue, final boolean allowProviderDefaultOverride) {
      return new PropertyImpl<T>(name, parser, defaultValue, allowProviderDefaultOverride);
   }

   static {
      Path var0 = (Path)Optional.ofNullable(System.getProperty(systemPropertyName("config"))).map((var0x) -> Paths.get(var0x)).orElseGet(() -> Paths.get("config", "adventure.properties"));
      if (Files.isRegularFile(var0, new LinkOption[0])) {
         try {
            InputStream var1 = Files.newInputStream(var0);

            try {
               PROPERTIES.load(var1);
            } catch (Throwable var5) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var1 != null) {
               var1.close();
            }
         } catch (IOException var6) {
            print(var6);
         }
      }

   }

   static final class Providers {
      static final @NotNull Optional<AdventureProperties.DefaultOverrideProvider> DEFAULT_PROVIDER = Services.<AdventureProperties.DefaultOverrideProvider>service(AdventureProperties.DefaultOverrideProvider.class);
   }

   private static final class PropertyImpl<T> implements AdventureProperties.Property<T> {
      private final String name;
      private final Function<String, T> parser;
      private final @Nullable T defaultValue;
      private final boolean allowProviderDefaultOverride;
      private boolean valueCalculated;
      private @Nullable T value;

      PropertyImpl(final @NotNull String name, final @NotNull Function<String, T> parser, final @Nullable T defaultValue, final boolean allowProviderDefaultOverride) {
         this.name = name;
         this.parser = parser;
         this.defaultValue = defaultValue;
         this.allowProviderDefaultOverride = allowProviderDefaultOverride;
      }

      public @Nullable T value() {
         if (!this.valueCalculated) {
            String var1 = AdventurePropertiesImpl.systemPropertyName(this.name);
            String var2 = System.getProperty(var1, AdventurePropertiesImpl.PROPERTIES.getProperty(this.name));
            if (var2 != null) {
               this.value = (T)this.parser.apply(var2);
            }

            if (this.value == null) {
               if (this.allowProviderDefaultOverride) {
                  this.value = (T)AdventurePropertiesImpl.Providers.DEFAULT_PROVIDER.map((var1x) -> var1x.overrideDefault(this, this.defaultValue)).orElse(this.defaultValue);
               } else {
                  this.value = this.defaultValue;
               }
            }

            this.valueCalculated = true;
         }

         return this.value;
      }

      public boolean equals(final @Nullable Object that) {
         return this == that;
      }

      public int hashCode() {
         return this.name.hashCode();
      }
   }
}
