package com.zuq3r.core.net.kyori.adventure.audience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import com.zuq3r.core.net.kyori.adventure.bossbar.BossBar;
import com.zuq3r.core.net.kyori.adventure.chat.ChatType;
import com.zuq3r.core.net.kyori.adventure.chat.SignedMessage;
import com.zuq3r.core.net.kyori.adventure.dialog.DialogLike;
import com.zuq3r.core.net.kyori.adventure.identity.Identified;
import com.zuq3r.core.net.kyori.adventure.identity.Identity;
import com.zuq3r.core.net.kyori.adventure.inventory.Book;
import com.zuq3r.core.net.kyori.adventure.pointer.Pointer;
import com.zuq3r.core.net.kyori.adventure.pointer.Pointers;
import com.zuq3r.core.net.kyori.adventure.resource.ResourcePackRequest;
import com.zuq3r.core.net.kyori.adventure.sound.Sound;
import com.zuq3r.core.net.kyori.adventure.sound.SoundStop;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnknownNullability;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;

@FunctionalInterface
public interface ForwardingAudience extends Audience {
   @OverrideOnly
   @NotNull Iterable<? extends Audience> audiences();

   default @NotNull Pointers pointers() {
      return Pointers.empty();
   }

   @NotNull
   default Audience filterAudience(@NotNull final Predicate<? super Audience> filter) {
      ArrayList var2 = null;

      for(Audience var4 : this.audiences()) {
         if (filter.test(var4)) {
            Audience var5 = var4.filterAudience(filter);
            if (var5 != Audience.empty()) {
               if (var2 == null) {
                  var2 = new ArrayList();
               }

               var2.add(var5);
            }
         }
      }

      return (Audience)(var2 != null ? Audience.audience((Iterable)var2) : Audience.empty());
   }

   default void forEachAudience(final @NotNull Consumer<? super Audience> action) {
      for(Audience var3 : this.audiences()) {
         var3.forEachAudience(action);
      }

   }

   default void sendMessage(final @NotNull Component message) {
      for(Audience var3 : this.audiences()) {
         var3.sendMessage(message);
      }

   }

   default void sendMessage(final @NotNull Component message, final ChatType.@NotNull Bound boundChatType) {
      for(Audience var4 : this.audiences()) {
         var4.sendMessage(message, boundChatType);
      }

   }

   default void sendMessage(final @NotNull SignedMessage signedMessage, final ChatType.@NotNull Bound boundChatType) {
      for(Audience var4 : this.audiences()) {
         var4.sendMessage(signedMessage, boundChatType);
      }

   }

   default void deleteMessage(final SignedMessage.@NotNull Signature signature) {
      for(Audience var3 : this.audiences()) {
         var3.deleteMessage(signature);
      }

   }

   /** @deprecated */
   @Deprecated
   default void sendMessage(final @NotNull Identified source, final @NotNull Component message, final @NotNull MessageType type) {
      for(Audience var5 : this.audiences()) {
         var5.sendMessage(source, message, type);
      }

   }

   /** @deprecated */
   @Deprecated
   default void sendMessage(final @NotNull Identity source, final @NotNull Component message, final @NotNull MessageType type) {
      for(Audience var5 : this.audiences()) {
         var5.sendMessage(source, message, type);
      }

   }

   default void sendActionBar(final @NotNull Component message) {
      for(Audience var3 : this.audiences()) {
         var3.sendActionBar(message);
      }

   }

   default void sendPlayerListHeader(final @NotNull Component header) {
      for(Audience var3 : this.audiences()) {
         var3.sendPlayerListHeader(header);
      }

   }

   default void sendPlayerListFooter(final @NotNull Component footer) {
      for(Audience var3 : this.audiences()) {
         var3.sendPlayerListFooter(footer);
      }

   }

   default void sendPlayerListHeaderAndFooter(final @NotNull Component header, final @NotNull Component footer) {
      for(Audience var4 : this.audiences()) {
         var4.sendPlayerListHeaderAndFooter(header, footer);
      }

   }

   default <T> void sendTitlePart(final @NotNull TitlePart<T> part, final @NotNull T value) {
      for(Audience var4 : this.audiences()) {
         var4.sendTitlePart(part, value);
      }

   }

   default void clearTitle() {
      for(Audience var2 : this.audiences()) {
         var2.clearTitle();
      }

   }

   default void resetTitle() {
      for(Audience var2 : this.audiences()) {
         var2.resetTitle();
      }

   }

   default void showBossBar(final @NotNull BossBar bar) {
      for(Audience var3 : this.audiences()) {
         var3.showBossBar(bar);
      }

   }

   default void hideBossBar(final @NotNull BossBar bar) {
      for(Audience var3 : this.audiences()) {
         var3.hideBossBar(bar);
      }

   }

   default void playSound(final @NotNull Sound sound) {
      for(Audience var3 : this.audiences()) {
         var3.playSound(sound);
      }

   }

   default void playSound(final @NotNull Sound sound, final double x, final double y, final double z) {
      for(Audience var9 : this.audiences()) {
         var9.playSound(sound, x, y, z);
      }

   }

   default void playSound(final @NotNull Sound sound, final Sound.@NotNull Emitter emitter) {
      for(Audience var4 : this.audiences()) {
         var4.playSound(sound, emitter);
      }

   }

   default void stopSound(final @NotNull SoundStop stop) {
      for(Audience var3 : this.audiences()) {
         var3.stopSound(stop);
      }

   }

   default void openBook(final @NotNull Book book) {
      for(Audience var3 : this.audiences()) {
         var3.openBook(book);
      }

   }

   default void sendResourcePacks(final @NotNull ResourcePackRequest request) {
      for(Audience var3 : this.audiences()) {
         var3.sendResourcePacks(request);
      }

   }

   default void removeResourcePacks(final @NotNull Iterable<UUID> ids) {
      for(Audience var3 : this.audiences()) {
         var3.removeResourcePacks(ids);
      }

   }

   default void removeResourcePacks(final @NotNull UUID id, final @NotNull UUID... others) {
      for(Audience var4 : this.audiences()) {
         var4.removeResourcePacks(id, others);
      }

   }

   default void clearResourcePacks() {
      for(Audience var2 : this.audiences()) {
         var2.clearResourcePacks();
      }

   }

   default void showDialog(final @NotNull DialogLike dialog) {
      for(Audience var3 : this.audiences()) {
         var3.showDialog(dialog);
      }

   }

   default void closeDialog() {
      for(Audience var2 : this.audiences()) {
         var2.closeDialog();
      }

   }

   public interface Single extends ForwardingAudience {
      @OverrideOnly
      @NotNull Audience audience();

      /** @deprecated */
      @Deprecated
      default @NotNull Iterable<? extends Audience> audiences() {
         return Collections.singleton(this.audience());
      }

      default <T> @NotNull Optional<T> get(final @NotNull Pointer<T> pointer) {
         return this.audience().get(pointer);
      }

      @Contract("_, null -> null; _, !null -> !null")
      default <T> @Nullable T getOrDefault(final @NotNull Pointer<T> pointer, final @Nullable T defaultValue) {
         return (T)this.audience().getOrDefault(pointer, defaultValue);
      }

      default <T> @UnknownNullability T getOrDefaultFrom(final @NotNull Pointer<T> pointer, final @NotNull Supplier<? extends T> defaultValue) {
         return (T)this.audience().getOrDefaultFrom(pointer, defaultValue);
      }

      default @NotNull Audience filterAudience(final @NotNull Predicate<? super Audience> filter) {
         Audience var2 = this.audience();
         return (Audience)(filter.test(var2) ? this : Audience.empty());
      }

      default void forEachAudience(final @NotNull Consumer<? super Audience> action) {
         this.audience().forEachAudience(action);
      }

      default @NotNull Pointers pointers() {
         return this.audience().pointers();
      }

      default void sendMessage(final @NotNull Component message) {
         this.audience().sendMessage(message);
      }

      default void sendMessage(final @NotNull Component message, final ChatType.@NotNull Bound boundChatType) {
         this.audience().sendMessage(message, boundChatType);
      }

      default void sendMessage(final @NotNull SignedMessage signedMessage, final ChatType.@NotNull Bound boundChatType) {
         this.audience().sendMessage(signedMessage, boundChatType);
      }

      default void deleteMessage(final SignedMessage.@NotNull Signature signature) {
         this.audience().deleteMessage(signature);
      }

      /** @deprecated */
      @Deprecated
      default void sendMessage(final @NotNull Identified source, final @NotNull Component message, final @NotNull MessageType type) {
         this.audience().sendMessage(source, message, type);
      }

      /** @deprecated */
      @Deprecated
      default void sendMessage(final @NotNull Identity source, final @NotNull Component message, final @NotNull MessageType type) {
         this.audience().sendMessage(source, message, type);
      }

      default void sendActionBar(final @NotNull Component message) {
         this.audience().sendActionBar(message);
      }

      default void sendPlayerListHeader(final @NotNull Component header) {
         this.audience().sendPlayerListHeader(header);
      }

      default void sendPlayerListFooter(final @NotNull Component footer) {
         this.audience().sendPlayerListFooter(footer);
      }

      default void sendPlayerListHeaderAndFooter(final @NotNull Component header, final @NotNull Component footer) {
         this.audience().sendPlayerListHeaderAndFooter(header, footer);
      }

      default <T> void sendTitlePart(final @NotNull TitlePart<T> part, final @NotNull T value) {
         this.audience().sendTitlePart(part, value);
      }

      default void clearTitle() {
         this.audience().clearTitle();
      }

      default void resetTitle() {
         this.audience().resetTitle();
      }

      default void showBossBar(final @NotNull BossBar bar) {
         this.audience().showBossBar(bar);
      }

      default void hideBossBar(final @NotNull BossBar bar) {
         this.audience().hideBossBar(bar);
      }

      default void playSound(final @NotNull Sound sound) {
         this.audience().playSound(sound);
      }

      default void playSound(final @NotNull Sound sound, final double x, final double y, final double z) {
         this.audience().playSound(sound, x, y, z);
      }

      default void playSound(final @NotNull Sound sound, final Sound.@NotNull Emitter emitter) {
         this.audience().playSound(sound, emitter);
      }

      default void stopSound(final @NotNull SoundStop stop) {
         this.audience().stopSound(stop);
      }

      default void openBook(final @NotNull Book book) {
         this.audience().openBook(book);
      }

      default void sendResourcePacks(final @NotNull ResourcePackRequest request) {
         this.audience().sendResourcePacks(request.callback(Audiences.unwrapCallback(this, this.audience(), request.callback())));
      }

      default void removeResourcePacks(final @NotNull Iterable<UUID> ids) {
         this.audience().removeResourcePacks(ids);
      }

      default void removeResourcePacks(final @NotNull UUID id, final @NotNull UUID... others) {
         this.audience().removeResourcePacks(id, others);
      }

      default void clearResourcePacks() {
         this.audience().clearResourcePacks();
      }

      default void showDialog(final @NotNull DialogLike dialog) {
         this.audience().showDialog(dialog);
      }

      default void closeDialog() {
         this.audience().closeDialog();
      }
   }
}
