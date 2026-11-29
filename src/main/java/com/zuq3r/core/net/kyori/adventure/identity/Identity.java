package com.zuq3r.core.net.kyori.adventure.identity;

import java.util.Locale;
import java.util.UUID;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.pointer.Pointer;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public interface Identity extends Examinable, Identified {
   Pointer<String> NAME = Pointer.<String>pointer(String.class, Key.key("adventure", "name"));
   Pointer<UUID> UUID = Pointer.<UUID>pointer(UUID.class, Key.key("adventure", "uuid"));
   Pointer<Component> DISPLAY_NAME = Pointer.<Component>pointer(Component.class, Key.key("adventure", "display_name"));
   Pointer<Locale> LOCALE = Pointer.<Locale>pointer(Locale.class, Key.key("adventure", "locale"));

   static @NotNull Identity nil() {
      return NilIdentity.INSTANCE;
   }

   static @NotNull Identity identity(final @NotNull UUID uuid) {
      return (Identity)(uuid.equals(NilIdentity.NIL_UUID) ? NilIdentity.INSTANCE : new IdentityImpl(uuid));
   }

   @NotNull UUID uuid();

   default @NotNull Identity identity() {
      return this;
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("uuid", (Object)this.uuid()));
   }
}
