package com.zuq3r.core.revxrsal.commands.bukkit.brigadier;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.PluginCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandSendEvent;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierConverter;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierParser;
import com.zuq3r.core.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;
import com.zuq3r.core.revxrsal.commands.bukkit.util.PluginCommands;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;

final class ByReflection<A extends BukkitCommandActor> implements BukkitBrigadierBridge<A>, BrigadierConverter<A, Object> {
   private static final Field CONSOLE_FIELD;
   private static final Method GET_COMMAND_DISPATCHER_METHOD;
   private static final Method GET_BRIGADIER_DISPATCHER_METHOD;
   private final JavaPlugin plugin;
   private final ArgumentTypes<A> types;
   private final ActorFactory<A> factory;
   private final BrigadierParser<Object, A> parser = new BrigadierParser<Object, A>(this);
   private final RootCommandNode<Object> registeredNodes = new RootCommandNode();

   ByReflection(JavaPlugin var1, ArgumentTypes<A> var2, ActorFactory<A> var3) {
      this.plugin = var1;
      this.types = var2;
      this.factory = var3;
      this.plugin.getServer().getPluginManager().registerEvents(new ServerReloadListener(), this.plugin);
   }

   private CommandDispatcher<?> getDispatcher() {
      try {
         Object var1 = CONSOLE_FIELD.get(Bukkit.getServer());
         Object var2 = GET_COMMAND_DISPATCHER_METHOD.invoke(var1);
         return (CommandDispatcher)GET_BRIGADIER_DISPATCHER_METHOD.invoke(var2);
      } catch (ReflectiveOperationException var3) {
         throw new RuntimeException(var3);
      }
   }

   private void register(LiteralCommandNode<Object> var1) {
      Objects.requireNonNull(var1, "node");
      CommandDispatcher var2 = this.getDispatcher();
      RootCommandNode var3 = var2.getRoot();
      BrigadierUtil.removeChild(var3, var1.getName());
      BrigadierParser.addChild(var3, var1);
      BrigadierParser.addChild(this.registeredNodes, var1);
   }

   public void register(ExecutableCommand<A> var1) {
      Objects.requireNonNull(var1, "command");
      LiteralCommandNode var2 = this.parser.createNode(var1);
      PluginCommand var3 = PluginCommands.getCommand(this.plugin, var1.firstNode().name());
      List var4 = BukkitBrigadierBridge.getAliases(var3);
      if (!var4.contains(var2.getLiteral())) {
         var2 = BrigadierUtil.renameLiteralNode(var2, var1.firstNode().name());
      }

      for(String var6 : var4) {
         if (var2.getLiteral().equals(var6)) {
            this.register(var2);
         } else {
            this.register(((LiteralArgumentBuilder)LiteralArgumentBuilder.literal(var6).redirect(var2)).build());
         }
      }

      this.plugin.getServer().getPluginManager().registerEvents(new CommandDataSendListener(var3), this.plugin);
   }

   public @NotNull ArgumentType<?> getArgumentType(@NotNull ParameterNode<A, ?> var1) {
      return this.types.type(var1);
   }

   public @NotNull A createActor(@NotNull Object var1, @NotNull Lamp<A> var2) {
      return this.factory.create(BrigadierUtil.getBukkitSender(var1), var2);
   }

   static {
      try {
         Class var0 = BukkitVersion.findNmsClass("server.MinecraftServer", "MinecraftServer");
         Class var1 = BukkitVersion.findNmsClass("commands.CommandDispatcher", "command.CommandDispatcher", "CommandDispatcher");
         Class var2 = BukkitVersion.findOcbClass("CraftServer");
         CONSOLE_FIELD = var2.getDeclaredField("console");
         CONSOLE_FIELD.setAccessible(true);
         GET_COMMAND_DISPATCHER_METHOD = (Method)Arrays.stream(var0.getDeclaredMethods()).filter((var0x) -> var0x.getParameterCount() == 0).filter((var1x) -> var1.isAssignableFrom(var1x.getReturnType())).findFirst().orElseThrow(NoSuchMethodException::new);
         GET_COMMAND_DISPATCHER_METHOD.setAccessible(true);
         GET_BRIGADIER_DISPATCHER_METHOD = (Method)Arrays.stream(var1.getDeclaredMethods()).filter((var0x) -> var0x.getParameterCount() == 0).filter((var0x) -> CommandDispatcher.class.isAssignableFrom(var0x.getReturnType())).findFirst().orElseThrow(NoSuchMethodException::new);
         GET_BRIGADIER_DISPATCHER_METHOD.setAccessible(true);
      } catch (ReflectiveOperationException var3) {
         throw new ExceptionInInitializerError(var3);
      }
   }

   private static final class CommandDataSendListener implements Listener {
      private final Set<String> minecraftPrefixedAliases;

      CommandDataSendListener(Command var1) {
         this.minecraftPrefixedAliases = (Set)BukkitBrigadierBridge.getAliases(var1).stream().map((var0) -> "minecraft:" + var0).collect(Collectors.toSet());
      }

      @EventHandler
      public void onCommandSend(PlayerCommandSendEvent var1) {
         var1.getCommands().removeAll(this.minecraftPrefixedAliases);
      }
   }

   private final class ServerReloadListener implements Listener {
      private ServerReloadListener() {
      }

      @EventHandler
      public void onLoad(ServerLoadEvent var1) {
         CommandDispatcher var2 = ByReflection.this.getDispatcher();
         RootCommandNode var3 = var2.getRoot();

         for(CommandNode var5 : ByReflection.this.registeredNodes.getChildren()) {
            BrigadierUtil.removeChild(var3, var5.getName());
            BrigadierParser.addChild(var3, var5);
         }

      }

      @EventHandler
      public void onPluginDisable(PluginDisableEvent var1) {
         if (ByReflection.this.plugin == var1.getPlugin()) {
            CommandDispatcher var2 = ByReflection.this.getDispatcher();
            RootCommandNode var3 = var2.getRoot();

            for(CommandNode var5 : ByReflection.this.registeredNodes.getChildren()) {
               BrigadierUtil.removeChild(var3, var5.getName());
            }

         }
      }
   }
}
