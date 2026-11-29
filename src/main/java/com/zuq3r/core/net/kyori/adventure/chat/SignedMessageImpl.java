package com.zuq3r.core.net.kyori.adventure.chat;

import java.security.SecureRandom;
import java.time.Instant;
import com.zuq3r.core.net.kyori.adventure.identity.Identity;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SignedMessageImpl implements SignedMessage {
   static final SecureRandom RANDOM = new SecureRandom();
   private final Instant instant = Instant.now();
   private final long salt;
   private final String message;
   private final Component unsignedContent;

   SignedMessageImpl(final String message, final Component unsignedContent) {
      this.salt = RANDOM.nextLong();
      this.message = message;
      this.unsignedContent = unsignedContent;
   }

   public @NotNull Instant timestamp() {
      return this.instant;
   }

   public long salt() {
      return this.salt;
   }

   public SignedMessage.Signature signature() {
      return null;
   }

   public @Nullable Component unsignedContent() {
      return this.unsignedContent;
   }

   public @NotNull String message() {
      return this.message;
   }

   public @NotNull Identity identity() {
      return Identity.nil();
   }

   static final class SignatureImpl implements SignedMessage.Signature {
      final byte[] signature;

      SignatureImpl(final byte[] signature) {
         this.signature = signature;
      }

      public byte[] bytes() {
         return this.signature;
      }
   }
}
