package com.zuq3r.core.revxrsal.commands.bukkit.actor;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import com.zuq3r.core.net.kyori.adventure.audience.Audience;
import com.zuq3r.core.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.process.MessageSender;

final class BasicBukkitActor implements BukkitCommandActor {
   private static final UUID CONSOLE_UUID = new UUID(0L, 0L);
   private final CommandSender sender;
   private final Plugin plugin;
   private final Optional<BukkitAudiences> audiences;
   private final MessageSender<BukkitCommandActor, ComponentLike> messageSender;
   private final Lamp<BukkitCommandActor> lamp;

   BasicBukkitActor(CommandSender var1, Plugin var2, Optional<BukkitAudiences> var3, MessageSender<BukkitCommandActor, ComponentLike> var4, Lamp<BukkitCommandActor> var5) {
      this.sender = var1;
      this.plugin = var2;
      this.audiences = var3;
      this.messageSender = var4;
      this.lamp = var5;
   }

   public @NotNull CommandSender sender() {
      return this.sender;
   }

   public void reply(@NotNull ComponentLike var1) {
      if (this.messageSender == null) {
         this.audience().ifPresent((var1x) -> var1x.sendMessage(var1));
      } else {
         this.messageSender.send(this, var1);
      }

   }

   public @NotNull Optional<Audience> audience() {
      if (this.sender instanceof Audience) {
         return Optional.of((Audience)this.sender);
      } else if (!this.audiences.isPresent()) {
         return Optional.empty();
      } else {
         BukkitAudiences var1 = (BukkitAudiences)this.audiences.get();
         return Optional.of(var1.sender(this.sender()));
      }
   }

   public @NotNull UUID uniqueId() {
      if (this.isPlayer()) {
         return ((Player)this.sender).getUniqueId();
      } else {
         return this.isConsole() ? CONSOLE_UUID : UUID.nameUUIDFromBytes(this.name().getBytes(StandardCharsets.UTF_8));
      }
   }

   public Lamp<BukkitCommandActor> lamp() {
      return this.lamp;
   }

   public Plugin plugin() {
      return this.plugin;
   }

   public Optional<BukkitAudiences> audiences() {
      return this.audiences;
   }

   public MessageSender<BukkitCommandActor, ComponentLike> messageSender() {
      return this.messageSender;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         BasicBukkitActor var2 = (BasicBukkitActor)var1;
         return Objects.equals(this.sender, var2.sender) && Objects.equals(this.plugin, var2.plugin) && Objects.equals(this.audiences, var2.audiences) && Objects.equals(this.messageSender, var2.messageSender) && Objects.equals(this.lamp, var2.lamp);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.sender, this.plugin, this.audiences, this.messageSender, this.lamp});
   }

   public String toString() {
      return "BasicBukkitActor[sender=" + this.sender + ", plugin=" + this.plugin + ", audiences=" + this.audiences + ", messageSender=" + this.messageSender + ", lamp=" + this.lamp + ']';
   }
}
