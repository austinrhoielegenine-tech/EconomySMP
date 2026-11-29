package com.zuq3r.core.net.kyori.adventure.key;

import java.util.Comparator;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Key extends Comparable<Key>, Examinable, Namespaced, Keyed {
   String MINECRAFT_NAMESPACE = "minecraft";
   char DEFAULT_SEPARATOR = ':';

   static @NotNull Key key(@KeyPattern final @NotNull String string) {
      return key(string, ':');
   }

   static @NotNull Key key(final @NotNull String string, final char character) {
      Objects.requireNonNull(string, "string");
      int var2 = string.indexOf(character);
      String var3 = var2 >= 1 ? string.substring(0, var2) : "minecraft";
      String var4 = var2 >= 0 ? string.substring(var2 + 1) : string;
      return key(var3, var4);
   }

   static @NotNull Key key(final @NotNull Namespaced namespaced, @KeyPattern.Value final @NotNull String value) {
      return key(((Namespaced)Objects.requireNonNull(namespaced, "namespaced")).namespace(), value);
   }

   static @NotNull Key key(@KeyPattern.Namespace final @NotNull String namespace, @KeyPattern.Value final @NotNull String value) {
      return new KeyImpl(namespace, value);
   }

   static @NotNull Comparator<? super Key> comparator() {
      return KeyImpl.COMPARATOR;
   }

   static boolean parseable(final @Nullable String string) {
      if (string == null) {
         return false;
      } else {
         int var1 = string.indexOf(58);
         String var2 = var1 >= 1 ? string.substring(0, var1) : "minecraft";
         String var3 = var1 >= 0 ? string.substring(var1 + 1) : string;
         return parseableNamespace(var2) && parseableValue(var3);
      }
   }

   static boolean parseableNamespace(final @NotNull String namespace) {
      return !checkNamespace(namespace).isPresent();
   }

   static @NotNull OptionalInt checkNamespace(final @NotNull String namespace) {
      Objects.requireNonNull(namespace, "namespace");
      int var1 = 0;

      for(int var2 = namespace.length(); var1 < var2; ++var1) {
         if (!allowedInNamespace(namespace.charAt(var1))) {
            return OptionalInt.of(var1);
         }
      }

      return OptionalInt.empty();
   }

   static boolean parseableValue(final @NotNull String value) {
      return !checkValue(value).isPresent();
   }

   static @NotNull OptionalInt checkValue(final @NotNull String value) {
      Objects.requireNonNull(value, "value");
      int var1 = 0;

      for(int var2 = value.length(); var1 < var2; ++var1) {
         if (!allowedInValue(value.charAt(var1))) {
            return OptionalInt.of(var1);
         }
      }

      return OptionalInt.empty();
   }

   static boolean allowedInNamespace(final char character) {
      return KeyImpl.allowedInNamespace(character);
   }

   static boolean allowedInValue(final char character) {
      return KeyImpl.allowedInValue(character);
   }

   @KeyPattern.Namespace
   @NotNull String namespace();

   @KeyPattern.Value
   @NotNull String value();

   @NotNull String asString();

   default @NotNull String asMinimalString() {
      return this.namespace().equals("minecraft") ? this.value() : this.asString();
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("namespace", this.namespace()), ExaminableProperty.of("value", this.value()));
   }

   default int compareTo(final @NotNull Key that) {
      return comparator().compare(this, that);
   }

   default @NotNull Key key() {
      return this;
   }
}
