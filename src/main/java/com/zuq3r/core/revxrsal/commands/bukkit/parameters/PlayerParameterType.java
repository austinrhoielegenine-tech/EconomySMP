package com.zuq3r.core.revxrsal.commands.bukkit.parameters;

import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.EmptyEntitySelectorException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.InvalidPlayerException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.MalformedEntitySelectorException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.MoreThanOneEntityException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.NonPlayerEntitiesException;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;
import com.zuq3r.core.revxrsal.commands.exception.CommandErrorException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

public final class PlayerParameterType implements ParameterType<BukkitCommandActor, Player> {
   private final boolean brigadierEnabled;

   public PlayerParameterType(boolean var1) {
      this.brigadierEnabled = var1;
   }

   private static @NotNull Player fromSelector(@NotNull CommandSender var0, @NotNull String var1) {
      try {
         List var2 = Bukkit.selectEntities(var0, var1);
         if (var2.isEmpty()) {
            throw new EmptyEntitySelectorException(var1);
         } else if (var2.size() != 1) {
            throw new MoreThanOneEntityException(var1);
         } else {
            Entity var3 = (Entity)var2.get(0);
            if (!(var3 instanceof Player)) {
               throw new NonPlayerEntitiesException(var1);
            } else {
               Player var4 = (Player)var3;
               return var4;
            }
         }
      } catch (IllegalArgumentException var5) {
         throw new MalformedEntitySelectorException(var1, var5.getCause().getMessage());
      } catch (NoSuchMethodError var6) {
         throw new CommandErrorException("Entity selectors on legacy versions are not supported yet!", new Object[0]);
      }
   }

   public Player parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<BukkitCommandActor> var2) {
      String var3 = var1.readString();
      if (BukkitVersion.isBrigadierSupported()) {
         return fromSelector(((BukkitCommandActor)var2.actor()).sender(), var3);
      } else if (!var3.equals("self") && !var3.equals("me") && !var3.equals("@s")) {
         Player var4 = Bukkit.getPlayerExact(var3);
         if (var4 != null) {
            return var4;
         } else {
            throw new InvalidPlayerException(var3);
         }
      } else {
         return ((BukkitCommandActor)var2.actor()).requirePlayer();
      }
   }

   public @NotNull SuggestionProvider<BukkitCommandActor> defaultSuggestions() {
      return BukkitVersion.isBrigadierSupported() && this.brigadierEnabled ? SuggestionProvider.empty() : (var0) -> Collections.map(Bukkit.getOnlinePlayers(), OfflinePlayer::getName);
   }
}
