package com.zuq3r.core.net.kyori.adventure.key;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.NotNull;

final class KeyImpl implements Key {
   static final Comparator<? super Key> COMPARATOR = Comparator.comparing(Key::value).thenComparing(Key::namespace);
   @RegExp
   static final String NAMESPACE_PATTERN = "[a-z0-9_\\-.]+";
   @RegExp
   static final String VALUE_PATTERN = "[a-z0-9_\\-./]+";
   private final String namespace;
   private final String value;

   KeyImpl(final @NotNull String namespace, final @NotNull String value) {
      checkError("namespace", namespace, namespace, value, Key.checkNamespace(namespace), "[a-z0-9_\\-.]+");
      checkError("value", value, namespace, value, Key.checkValue(value), "[a-z0-9_\\-./]+");
      this.namespace = (String)Objects.requireNonNull(namespace, "namespace");
      this.value = (String)Objects.requireNonNull(value, "value");
   }

   private static void checkError(final String name, final String checkPart, final String namespace, final String value, final OptionalInt index, final String pattern) {
      if (index.isPresent()) {
         int var6 = index.getAsInt();
         char var7 = checkPart.charAt(var6);
         throw new InvalidKeyException(namespace, value, String.format("Non " + pattern + " character in %s of Key[%s] at index %d ('%s', bytes: %s)", name, asString(namespace, value), var6, var7, Arrays.toString(String.valueOf(var7).getBytes(StandardCharsets.UTF_8))));
      }
   }

   static boolean allowedInNamespace(final char character) {
      return character == '_' || character == '-' || character >= 'a' && character <= 'z' || character >= '0' && character <= '9' || character == '.';
   }

   static boolean allowedInValue(final char character) {
      return character == '_' || character == '-' || character >= 'a' && character <= 'z' || character >= '0' && character <= '9' || character == '.' || character == '/';
   }

   public @NotNull String namespace() {
      return this.namespace;
   }

   public @NotNull String value() {
      return this.value;
   }

   public @NotNull String asString() {
      return asString(this.namespace, this.value);
   }

   private static @NotNull String asString(final @NotNull String namespace, final @NotNull String value) {
      return namespace + ':' + value;
   }

   public @NotNull String toString() {
      return this.asString();
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("namespace", this.namespace), ExaminableProperty.of("value", this.value));
   }

   public boolean equals(final Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Key)) {
         return false;
      } else {
         Key var2 = (Key)other;
         return Objects.equals(this.namespace, var2.namespace()) && Objects.equals(this.value, var2.value());
      }
   }

   public int hashCode() {
      int var1 = this.namespace.hashCode();
      var1 = 31 * var1 + this.value.hashCode();
      return var1;
   }

   public int compareTo(final @NotNull Key that) {
      return Key.super.compareTo(that);
   }
}
