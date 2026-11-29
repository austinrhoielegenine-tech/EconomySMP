package com.zuq3r.core.revxrsal.commands.bukkit.parameters;

import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.EmptyEntitySelectorException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.MalformedEntitySelectorException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.MoreThanOneEntityException;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;
import com.zuq3r.core.revxrsal.commands.exception.CommandErrorException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

public final class EntityParameterType implements ParameterType<BukkitCommandActor, Entity> {
   private static @NotNull Entity fromSelector(@NotNull CommandSender var0, @NotNull String var1) {
      try {
         List var2 = Bukkit.selectEntities(var0, var1);
         if (var2.isEmpty()) {
            throw new EmptyEntitySelectorException(var1);
         } else if (var2.size() != 1) {
            throw new MoreThanOneEntityException(var1);
         } else {
            return (Entity)var2.get(0);
         }
      } catch (IllegalArgumentException var3) {
         throw new MalformedEntitySelectorException(var1, var3.getCause().getMessage());
      } catch (NoSuchMethodError var4) {
         throw new CommandErrorException("Entity selectors on legacy versions are not supported yet!", new Object[0]);
      }
   }

   public Entity parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<BukkitCommandActor> var2) {
      String var3 = var1.readString();
      return fromSelector(((BukkitCommandActor)var2.actor()).sender(), var3);
   }

   public @NotNull SuggestionProvider<BukkitCommandActor> defaultSuggestions() {
      return BukkitVersion.isBrigadierSupported() ? SuggestionProvider.empty() : (var0) -> Collections.map(Bukkit.getOnlinePlayers(), OfflinePlayer::getName);
   }
}
