package com.zuq3r.core.net.kyori.adventure.chat;

import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ChatTypeImpl implements ChatType {
   private final Key key;

   ChatTypeImpl(final @NotNull Key key) {
      this.key = key;
   }

   public @NotNull Key key() {
      return this.key;
   }

   public String toString() {
      return Internals.toString(this);
   }

   static final class BoundImpl implements ChatType.Bound {
      private final ChatType chatType;
      private final Component name;
      private final @Nullable Component target;

      BoundImpl(final ChatType chatType, final Component name, final @Nullable Component target) {
         this.chatType = chatType;
         this.name = name;
         this.target = target;
      }

      public @NotNull ChatType type() {
         return this.chatType;
      }

      public @NotNull Component name() {
         return this.name;
      }

      public @Nullable Component target() {
         return this.target;
      }

      public String toString() {
         return Internals.toString(this);
      }
   }
}
