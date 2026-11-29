package com.zuq3r.core.revxrsal.commands.bukkit.brigadier;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import java.lang.reflect.Method;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierConverter;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierParser;
import com.zuq3r.core.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;

final class ByPaperLifecycle<A extends BukkitCommandActor> implements BukkitBrigadierBridge<A>, BrigadierConverter<A, CommandSourceStack> {
   private static final Method GET_LIFECYCLE_MANAGER;
   private final ArgumentTypes<A> types;
   private final ActorFactory<A> actorFactory;
   private final RootCommandNode<CommandSourceStack> root = new RootCommandNode();
   private final BrigadierParser<CommandSourceStack, A> parser = new BrigadierParser<CommandSourceStack, A>(this);

   public ByPaperLifecycle(JavaPlugin var1, ArgumentTypes<A> var2, ActorFactory<A> var3) {
      this.types = var2;
      this.actorFactory = var3;
      getLifecycleManager(var1).registerEventHandler(LifecycleEvents.COMMANDS, (var1x) -> {
         for(CommandNode var3 : this.root.getChildren()) {
            ((Commands)var1x.registrar()).register((LiteralCommandNode)var3);
         }

      });
   }

   private static LifecycleEventManager<Plugin> getLifecycleManager(JavaPlugin var0) {
      try {
         if (GET_LIFECYCLE_MANAGER == null) {
            throw new IllegalArgumentException("getLifecycleManager is not available.");
         } else {
            return (LifecycleEventManager)GET_LIFECYCLE_MANAGER.invoke(var0);
         }
      } catch (Throwable var2) {
         throw var2;
      }
   }

   public void register(ExecutableCommand<A> var1) {
      LiteralCommandNode var2 = this.parser.createNode(var1);
      BrigadierParser.addChild(this.root, var2);
   }

   public @NotNull ArgumentType<?> getArgumentType(@NotNull ParameterNode<A, ?> var1) {
      return this.types.type(var1);
   }

   public @NotNull A createActor(@NotNull CommandSourceStack var1, @NotNull Lamp<A> var2) {
      return this.actorFactory.create((CommandSender)(var1.getExecutor() == null ? var1.getSender() : var1.getExecutor()), var2);
   }

   static {
      Method var0;
      try {
         var0 = Plugin.class.getDeclaredMethod("getLifecycleManager");
      } catch (NoSuchMethodException var2) {
         var0 = null;
      }

      GET_LIFECYCLE_MANAGER = var0;
   }
}
