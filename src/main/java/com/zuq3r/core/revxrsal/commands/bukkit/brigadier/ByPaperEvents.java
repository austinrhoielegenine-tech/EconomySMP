package com.zuq3r.core.revxrsal.commands.bukkit.brigadier;

import com.destroystokyo.paper.event.brigadier.CommandRegisteredEvent;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.util.List;
import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.command.UnknownCommandEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierConverter;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierParser;
import com.zuq3r.core.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.hooks.LampCommandExecutor;
import com.zuq3r.core.revxrsal.commands.bukkit.util.PluginCommands;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Strings;

final class ByPaperEvents<A extends BukkitCommandActor> implements BukkitBrigadierBridge<A>, BrigadierConverter<A, Object>, Listener {
   private final RootCommandNode<Object> rootNode = new RootCommandNode();
   private final String fallbackPrefix;
   private final ArgumentTypes<A> types;
   private final ActorFactory<A> actorFactory;
   private final JavaPlugin plugin;
   private final BrigadierParser<Object, A> parser = new BrigadierParser<Object, A>(this);
   private boolean unknownCommandListenerRegistered = false;

   ByPaperEvents(@NotNull JavaPlugin var1, ArgumentTypes<A> var2, @NotNull ActorFactory<A> var3) {
      this.plugin = var1;
      this.fallbackPrefix = var1.getName().toLowerCase().trim();
      this.types = var2;
      this.actorFactory = var3;
      this.registerListener(var1);
   }

   private void registerListener(Plugin var1) {
      Bukkit.getPluginManager().registerEvents(new CommandRegisterListener(), var1);
   }

   public @NotNull ArgumentType<?> getArgumentType(@NotNull ParameterNode<A, ?> var1) {
      return this.types.type(var1);
   }

   public @NotNull A createActor(@NotNull Object var1, @NotNull Lamp<A> var2) {
      return this.actorFactory.create(BrigadierUtil.getBukkitSender(var1), var2);
   }

   public void register(ExecutableCommand<A> var1) {
      Objects.requireNonNull(var1, "command");
      if (!this.unknownCommandListenerRegistered) {
         Bukkit.getPluginManager().registerEvents(new UnknownCommandListener(var1.lamp()), this.plugin);
         this.unknownCommandListenerRegistered = true;
      }

      LiteralCommandNode var2 = this.parser.createNode(var1);
      List var3 = BukkitBrigadierBridge.getAliases(PluginCommands.getCommand(this.plugin, var1.firstNode().name()));
      if (!var3.contains(var2.getLiteral())) {
         var2 = BrigadierUtil.renameLiteralNode(var2, var1.firstNode().name());
      }

      for(String var5 : var3) {
         if (var2.getLiteral().equals(var5)) {
            BrigadierParser.addChild(this.rootNode, var2);
         } else {
            LiteralCommandNode var6 = ((LiteralArgumentBuilder)LiteralArgumentBuilder.literal(var5).redirect(var2)).build();
            BrigadierParser.addChild(this.rootNode, var6);
         }
      }

   }

   public final class UnknownCommandListener implements Listener {
      private final Lamp<A> lamp;

      public UnknownCommandListener(Lamp<A> var2) {
         this.lamp = var2;
      }

      @EventHandler
      public void onUnknownCommand(UnknownCommandEvent var1) {
         if (!var1.getCommandLine().isEmpty()) {
            MutableStringStream var2 = StringStream.createMutable(Strings.stripNamespace(ByPaperEvents.this.fallbackPrefix, var1.getCommandLine()));
            if (ByPaperEvents.this.rootNode.getChild(var2.peekUnquotedString()) != null) {
               var1.setMessage((String)null);
               BukkitCommandActor var3 = ByPaperEvents.this.actorFactory.create(var1.getSender(), this.lamp);
               this.lamp.dispatch(var3, (StringStream)var2);
            }

         }
      }
   }

   public final class CommandRegisterListener implements Listener {
      @EventHandler
      public void onCommandRegistered(CommandRegisteredEvent<?> var1) {
         if (var1.getCommand() instanceof PluginCommand) {
            PluginCommand var2 = (PluginCommand)var1.getCommand();
            if (var2.getExecutor() instanceof LampCommandExecutor) {
               LiteralCommandNode var3 = (LiteralCommandNode)ByPaperEvents.this.rootNode.getChild(var1.getCommandLabel());
               if (var3 != null) {
                  var1.setLiteral(var3);
               }

            }
         }
      }
   }
}
