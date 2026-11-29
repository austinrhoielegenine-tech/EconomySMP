package com.zuq3r.core.net.kyori.adventure.resource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ResourcePackInfoImpl implements ResourcePackInfo {
   private final UUID id;
   private final URI uri;
   private final String hash;

   ResourcePackInfoImpl(final @NotNull UUID id, final @NotNull URI uri, final @NotNull String hash) {
      this.id = (UUID)Objects.requireNonNull(id, "id");
      this.uri = (URI)Objects.requireNonNull(uri, "uri");
      this.hash = (String)Objects.requireNonNull(hash, "hash");
   }

   public @NotNull UUID id() {
      return this.id;
   }

   public @NotNull URI uri() {
      return this.uri;
   }

   public @NotNull String hash() {
      return this.hash;
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("id", (Object)this.id), ExaminableProperty.of("uri", (Object)this.uri), ExaminableProperty.of("hash", this.hash));
   }

   public String toString() {
      return Internals.toString(this);
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ResourcePackInfoImpl)) {
         return false;
      } else {
         ResourcePackInfoImpl var2 = (ResourcePackInfoImpl)other;
         return this.id.equals(var2.id) && this.uri.equals(var2.uri) && this.hash.equals(var2.hash);
      }
   }

   public int hashCode() {
      int var1 = this.id.hashCode();
      var1 = 31 * var1 + this.uri.hashCode();
      var1 = 31 * var1 + this.hash.hashCode();
      return var1;
   }

   static CompletableFuture<String> computeHash(final URI uri, final Executor exec) {
      CompletableFuture var2 = new CompletableFuture();
      exec.execute(() -> {
         try {
            URL var2x = uri.toURL();
            URLConnection var3 = var2x.openConnection();
            var3.addRequestProperty("User-Agent", "adventure/" + ResourcePackInfoImpl.class.getPackage().getSpecificationVersion() + " (pack-fetcher)");
            InputStream var4 = var3.getInputStream();

            try {
               MessageDigest var5 = MessageDigest.getInstance("SHA-1");
               byte[] var6 = new byte[8192];

               int var7;
               while((var7 = var4.read(var6)) != -1) {
                  var5.update(var6, 0, var7);
               }

               var2.complete(bytesToString(var5.digest()));
            } catch (Throwable var9) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var4 != null) {
               var4.close();
            }
         } catch (NoSuchAlgorithmException | IOException var10) {
            var2.completeExceptionally(var10);
         }

      });
      return var2;
   }

   static String bytesToString(final byte[] arr) {
      StringBuilder var1 = new StringBuilder(arr.length * 2);
      Formatter var2 = new Formatter(var1, Locale.ROOT);

      for(int var3 = 0; var3 < arr.length; ++var3) {
         var2.format("%02x", arr[var3] & 255);
      }

      return var1.toString();
   }

   static final class BuilderImpl implements ResourcePackInfo.Builder {
      private UUID id;
      private URI uri;
      private String hash;

      public ResourcePackInfo.@NotNull Builder id(final @NotNull UUID id) {
         this.id = (UUID)Objects.requireNonNull(id, "id");
         return this;
      }

      public ResourcePackInfo.@NotNull Builder uri(final @NotNull URI uri) {
         this.uri = (URI)Objects.requireNonNull(uri, "uri");
         if (this.id == null) {
            this.id = UUID.nameUUIDFromBytes(uri.toString().getBytes(StandardCharsets.UTF_8));
         }

         return this;
      }

      public ResourcePackInfo.@NotNull Builder hash(final @NotNull String hash) {
         this.hash = (String)Objects.requireNonNull(hash, "hash");
         return this;
      }

      public @NotNull ResourcePackInfo build() {
         return new ResourcePackInfoImpl(this.id, this.uri, this.hash);
      }

      public @NotNull CompletableFuture<ResourcePackInfo> computeHashAndBuild(final @NotNull Executor executor) {
         return ResourcePackInfoImpl.computeHash((URI)Objects.requireNonNull(this.uri, "uri"), executor).thenApply((var1) -> {
            this.hash(var1);
            return this.build();
         });
      }
   }
}
