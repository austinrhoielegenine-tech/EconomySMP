package com.zuq3r.core.revxrsal.commands.bukkit.hooks;

import java.util.List;
import java.util.StringJoiner;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitUtils;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;
import com.zuq3r.core.revxrsal.commands.util.Strings;

public final class LampCommandExecutor<A extends BukkitCommandActor> implements TabExecutor {
   private final @NotNull Lamp<A> lamp;
   private final @NotNull ActorFactory<A> actorFactory;

   public LampCommandExecutor(@NotNull Lamp<A> var1, @NotNull ActorFactory<A> var2) {
      this.lamp = var1;
      this.actorFactory = var2;
   }

   private static String ignoreAfterSpace(String var0) {
      int var1 = var0.indexOf(32);
      return var1 == -1 ? var0 : var0.substring(0, var1);
   }

   @NotNull
   private static MutableStringStream createInput(String var0, String[] var1) {
      StringJoiner var2 = new StringJoiner(" ");
      var2.add(Strings.stripNamespace(var0));

      for(String var6 : var1) {
         var2.add(var6);
      }

      return StringStream.createMutable(var2.toString());
   }

   public boolean onCommand(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      BukkitCommandActor var5 = this.actorFactory.create(var1, this.lamp);
      MutableStringStream var6 = createInput(var2.getName(), var4);
      this.lamp.dispatch(var5, (StringStream)var6);
      return true;
   }

   public @NotNull List<String> onTabComplete(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      BukkitCommandActor var5 = this.actorFactory.create(var1, this.lamp);
      MutableStringStream var6 = createInput(var2.getName(), var4);
      List var7 = this.lamp.autoCompleter().complete(var5, (StringStream)var6);
      return BukkitUtils.isBrigadierAvailable() ? var7 : Collections.map(var7, LampCommandExecutor::ignoreAfterSpace);
   }
}
