package com.zuq3r.core.net.kyori.adventure.audience;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collector;
import com.zuq3r.core.net.kyori.adventure.bossbar.BossBar;
import com.zuq3r.core.net.kyori.adventure.chat.ChatType;
import com.zuq3r.core.net.kyori.adventure.chat.SignedMessage;
import com.zuq3r.core.net.kyori.adventure.dialog.DialogLike;
import com.zuq3r.core.net.kyori.adventure.identity.Identified;
import com.zuq3r.core.net.kyori.adventure.identity.Identity;
import com.zuq3r.core.net.kyori.adventure.inventory.Book;
import com.zuq3r.core.net.kyori.adventure.pointer.Pointered;
import com.zuq3r.core.net.kyori.adventure.resource.ResourcePackInfo;
import com.zuq3r.core.net.kyori.adventure.resource.ResourcePackInfoLike;
import com.zuq3r.core.net.kyori.adventure.resource.ResourcePackRequest;
import com.zuq3r.core.net.kyori.adventure.resource.ResourcePackRequestLike;
import com.zuq3r.core.net.kyori.adventure.sound.Sound;
import com.zuq3r.core.net.kyori.adventure.sound.SoundStop;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.kyori.adventure.title.Title;
import com.zuq3r.core.net.kyori.adventure.title.TitlePart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface Audience extends Pointered {
   static @NotNull Audience empty() {
      return EmptyAudience.INSTANCE;
   }

   static @NotNull Audience audience(final @NotNull Audience... audiences) {
      int var1 = audiences.length;
      if (var1 == 0) {
         return empty();
      } else {
         return (Audience)(var1 == 1 ? audiences[0] : audience((Iterable)Arrays.asList(audiences)));
      }
   }

   static @NotNull ForwardingAudience audience(final @NotNull Iterable<? extends Audience> audiences) {
      return () -> audiences;
   }

   static @NotNull Collector<? super Audience, ?, ForwardingAudience> toAudience() {
      return Audiences.COLLECTOR;
   }

   default @NotNull Audience filterAudience(final @NotNull Predicate<? super Audience> filter) {
      return filter.test(this) ? this : empty();
   }

   default void forEachAudience(final @NotNull Consumer<? super Audience> action) {
      action.accept(this);
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendMessage(final @NotNull ComponentLike message) {
      this.sendMessage(message.asComponent());
   }

   default void sendMessage(final @NotNull Component message) {
      this.sendMessage(message, MessageType.SYSTEM);
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void sendMessage(final @NotNull ComponentLike message, final @NotNull MessageType type) {
      this.sendMessage(message.asComponent(), type);
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void sendMessage(final @NotNull Component message, final @NotNull MessageType type) {
      this.sendMessage(Identity.nil(), message, type);
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   default void sendMessage(final @NotNull Identified source, final @NotNull ComponentLike message) {
      this.sendMessage(source, message.asComponent());
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   default void sendMessage(final @NotNull Identity source, final @NotNull ComponentLike message) {
      this.sendMessage(source, message.asComponent());
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   default void sendMessage(final @NotNull Identified source, final @NotNull Component message) {
      this.sendMessage(source, message, MessageType.CHAT);
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   default void sendMessage(final @NotNull Identity source, final @NotNull Component message) {
      this.sendMessage(source, message, MessageType.CHAT);
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void sendMessage(final @NotNull Identified source, final @NotNull ComponentLike message, final @NotNull MessageType type) {
      this.sendMessage(source, message.asComponent(), type);
   }

   /** @deprecated */
   @Deprecated
   @ForwardingAudienceOverrideNotRequired
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void sendMessage(final @NotNull Identity source, final @NotNull ComponentLike message, final @NotNull MessageType type) {
      this.sendMessage(source, message.asComponent(), type);
   }

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void sendMessage(final @NotNull Identified source, final @NotNull Component message, final @NotNull MessageType type) {
      this.sendMessage(source.identity(), message, type);
   }

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void sendMessage(final @NotNull Identity source, final @NotNull Component message, final @NotNull MessageType type) {
   }

   default void sendMessage(final @NotNull Component message, final ChatType.@NotNull Bound boundChatType) {
      this.sendMessage(message, MessageType.CHAT);
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendMessage(final @NotNull ComponentLike message, final ChatType.@NotNull Bound boundChatType) {
      this.sendMessage(message.asComponent(), boundChatType);
   }

   default void sendMessage(final @NotNull SignedMessage signedMessage, final ChatType.@NotNull Bound boundChatType) {
      Object var3 = signedMessage.unsignedContent() != null ? signedMessage.unsignedContent() : Component.text(signedMessage.message());
      if (signedMessage.isSystem()) {
         this.sendMessage((Component)var3);
      } else {
         this.sendMessage((Identity)signedMessage.identity(), (Component)var3, MessageType.CHAT);
      }

   }

   @ForwardingAudienceOverrideNotRequired
   default void deleteMessage(final @NotNull SignedMessage signedMessage) {
      if (signedMessage.canDelete()) {
         this.deleteMessage((SignedMessage.Signature)Objects.requireNonNull(signedMessage.signature()));
      }

   }

   default void deleteMessage(final SignedMessage.@NotNull Signature signature) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendActionBar(final @NotNull ComponentLike message) {
      this.sendActionBar(message.asComponent());
   }

   default void sendActionBar(final @NotNull Component message) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendPlayerListHeader(final @NotNull ComponentLike header) {
      this.sendPlayerListHeader(header.asComponent());
   }

   default void sendPlayerListHeader(final @NotNull Component header) {
      this.sendPlayerListHeaderAndFooter((Component)header, (Component)Component.empty());
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendPlayerListFooter(final @NotNull ComponentLike footer) {
      this.sendPlayerListFooter(footer.asComponent());
   }

   default void sendPlayerListFooter(final @NotNull Component footer) {
      this.sendPlayerListHeaderAndFooter((Component)Component.empty(), (Component)footer);
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendPlayerListHeaderAndFooter(final @NotNull ComponentLike header, final @NotNull ComponentLike footer) {
      this.sendPlayerListHeaderAndFooter(header.asComponent(), footer.asComponent());
   }

   default void sendPlayerListHeaderAndFooter(final @NotNull Component header, final @NotNull Component footer) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void showTitle(final @NotNull Title title) {
      Title.Times var2 = title.times();
      if (var2 != null) {
         this.sendTitlePart(TitlePart.TIMES, var2);
      }

      this.sendTitlePart(TitlePart.SUBTITLE, title.subtitle());
      this.sendTitlePart(TitlePart.TITLE, title.title());
   }

   default <T> void sendTitlePart(final @NotNull TitlePart<T> part, final @NotNull T value) {
   }

   default void clearTitle() {
   }

   default void resetTitle() {
   }

   default void showBossBar(final @NotNull BossBar bar) {
   }

   default void hideBossBar(final @NotNull BossBar bar) {
   }

   default void playSound(final @NotNull Sound sound) {
   }

   default void playSound(final @NotNull Sound sound, final double x, final double y, final double z) {
   }

   default void playSound(final @NotNull Sound sound, final Sound.@NotNull Emitter emitter) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void stopSound(final @NotNull Sound sound) {
      this.stopSound(((Sound)Objects.requireNonNull(sound, "sound")).asStop());
   }

   default void stopSound(final @NotNull SoundStop stop) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void openBook(final Book.@NotNull Builder book) {
      this.openBook(book.build());
   }

   default void openBook(final @NotNull Book book) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendResourcePacks(final @NotNull ResourcePackInfoLike first, final ResourcePackInfoLike... others) {
      this.sendResourcePacks(ResourcePackRequest.addingRequest(first, others));
   }

   @ForwardingAudienceOverrideNotRequired
   default void sendResourcePacks(final @NotNull ResourcePackRequestLike request) {
      this.sendResourcePacks(request.asResourcePackRequest());
   }

   default void sendResourcePacks(final @NotNull ResourcePackRequest request) {
   }

   @ForwardingAudienceOverrideNotRequired
   default void removeResourcePacks(final @NotNull ResourcePackRequestLike request) {
      this.removeResourcePacks(request.asResourcePackRequest());
   }

   @ForwardingAudienceOverrideNotRequired
   default void removeResourcePacks(final @NotNull ResourcePackRequest request) {
      List var2 = request.packs();
      if (var2.size() == 1) {
         this.removeResourcePacks(((ResourcePackInfo)var2.get(0)).id());
      } else if (var2.isEmpty()) {
         return;
      }

      UUID[] var3 = new UUID[var2.size() - 1];

      for(int var4 = 0; var4 < var3.length; ++var4) {
         var3[var4] = ((ResourcePackInfo)var2.get(var4 + 1)).id();
      }

      this.removeResourcePacks(((ResourcePackInfo)var2.get(0)).id(), var3);
   }

   @ForwardingAudienceOverrideNotRequired
   default void removeResourcePacks(final @NotNull ResourcePackInfoLike request, final @NotNull ResourcePackInfoLike... others) {
      UUID[] var3 = new UUID[others.length];

      for(int var4 = 0; var4 < others.length; ++var4) {
         var3[var4] = others[var4].asResourcePackInfo().id();
      }

      this.removeResourcePacks(request.asResourcePackInfo().id(), var3);
   }

   default void removeResourcePacks(final @NotNull Iterable<UUID> ids) {
      Iterator var2 = ids.iterator();
      if (var2.hasNext()) {
         UUID var3 = (UUID)var2.next();
         UUID[] var4;
         if (!var2.hasNext()) {
            var4 = new UUID[0];
         } else if (ids instanceof Collection) {
            var4 = new UUID[((Collection)ids).size() - 1];

            for(int var5 = 0; var5 < var4.length; ++var5) {
               var4[var5] = (UUID)var2.next();
            }
         } else {
            ArrayList var6 = new ArrayList();

            while(var2.hasNext()) {
               var6.add((UUID)var2.next());
            }

            var4 = (UUID[])var6.toArray(new UUID[0]);
         }

         this.removeResourcePacks(var3, var4);
      }
   }

   default void removeResourcePacks(final @NotNull UUID id, final @NotNull UUID... others) {
   }

   default void clearResourcePacks() {
   }

   default void showDialog(final @NotNull DialogLike dialog) {
   }

   default void closeDialog() {
   }
}
