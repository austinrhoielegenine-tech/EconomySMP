package com.zuq3r.core.revxrsal.commands.bukkit.brigadier;

import com.mojang.brigadier.arguments.ArgumentType;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Single;
import com.zuq3r.core.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.EntitySelector;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public final class BukkitArgumentTypes {
   private static final ArgumentType<?> SINGLE_PLAYER;
   private static final ArgumentType<?> PLAYERS;
   private static final ArgumentType<?> SINGLE_ENTITY;
   private static final ArgumentType<?> ENTITIES;

   @Contract(
      value = "-> new",
      pure = true
   )
   public static <A extends CommandActor> ArgumentTypes.@NotNull Builder<A> builder() {
      ArgumentTypes.Builder var0 = ArgumentTypes.builder();
      MinecraftArgumentType.UUID.getIfPresent().ifPresent((var1) -> var0.addTypeLast(UUID.class, var1));
      return var0.addTypeLast(OfflinePlayer.class, SINGLE_PLAYER).addTypeLast(Player.class, SINGLE_PLAYER).addTypeLast(Entity.class, SINGLE_ENTITY).addTypeLast(Location.class, MinecraftArgumentType.BLOCK_POS.get()).addTypeFactoryLast((var0x) -> {
         if (var0x.type() != EntitySelector.class) {
            return null;
         } else {
            Class var1 = Classes.getRawType(Classes.getFirstGeneric(var0x.fullType(), Entity.class)).asSubclass(Entity.class);
            boolean var2 = var0x.annotations().contains(Single.class);
            if (var1 == Player.class) {
               return var2 ? SINGLE_PLAYER : PLAYERS;
            } else {
               return var2 ? SINGLE_ENTITY : ENTITIES;
            }
         }
      });
   }

   static {
      SINGLE_PLAYER = MinecraftArgumentType.ENTITY.create(true, true);
      PLAYERS = MinecraftArgumentType.ENTITY.create(false, true);
      SINGLE_ENTITY = MinecraftArgumentType.ENTITY.create(true, false);
      ENTITIES = MinecraftArgumentType.ENTITY.create(false, false);
   }
}
