package com.zuq3r.core.revxrsal.commands.bukkit.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

@Internal
public final class PluginCommands {
   private static final Constructor<PluginCommand> COMMAND_CONSTRUCTOR;
   private static final @Nullable Field KNOWN_COMMANDS;
   private static final @Nullable MethodHandle GET_PLUGIN_META;
   private static final CommandMap COMMAND_MAP;

   private PluginCommands() {
      Preconditions.cannotInstantiate(PluginCommands.class);
   }

   @CheckReturnValue
   public static @NotNull PluginCommand create(String var0, @NotNull JavaPlugin var1) {
      try {
         return create(var1.getName(), var0, var1);
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @CheckReturnValue
   public static @NotNull PluginCommand create(String var0, String var1, @NotNull JavaPlugin var2) {
      try {
         PluginCommand var3 = getCommand(var2, var1);
         if (var3 != null) {
            return var3;
         } else {
            var3 = (PluginCommand)COMMAND_CONSTRUCTOR.newInstance(var1, var2);
            COMMAND_MAP.register(var0, var3);
            return var3;
         }
      } catch (Throwable var4) {
         throw var4;
      }
   }

   public static void unregister(@NotNull PluginCommand var0, @NotNull JavaPlugin var1) {
      var0.unregister(COMMAND_MAP);
      Map var2 = getKnownCommands();
      if (var2 != null) {
         Command var3 = (Command)var2.get(var0.getName());
         if (var3 instanceof PluginCommand && ((PluginCommand)var3).getPlugin() == var1) {
            var2.remove(var0.getName());
         }
      }

   }

   private static @Nullable Map<String, Command> getKnownCommands() {
      try {
         return KNOWN_COMMANDS != null ? (Map)KNOWN_COMMANDS.get(COMMAND_MAP) : null;
      } catch (Throwable var1) {
         throw var1;
      }
   }

   @Nullable
   public static PluginCommand getCommand(@NotNull JavaPlugin var0, @NotNull String var1) {
      Object var2 = getPluginMetaOrNull(var0);
      return var2 != null && !(var2 instanceof PluginDescriptionFile) ? null : var0.getCommand(var1);
   }

   private static @Nullable Object getPluginMetaOrNull(@NotNull JavaPlugin var0) {
      try {
         return GET_PLUGIN_META == null ? null : GET_PLUGIN_META.invoke(var0);
      } catch (Throwable var2) {
         throw var2;
      }
   }

   static {
      Field var1 = null;
      MethodHandle var3 = null;

      try {
         var3 = MethodHandles.lookup().unreflect(JavaPlugin.class.getDeclaredMethod("getPluginMeta"));
      } catch (Exception var5) {
      }

      Constructor var0;
      CommandMap var2;
      try {
         var0 = PluginCommand.class.getDeclaredConstructor(String.class, Plugin.class);
         var0.setAccessible(true);
         Field var4 = Bukkit.getServer().getClass().getDeclaredField("commandMap");
         var4.setAccessible(true);
         var2 = (CommandMap)var4.get(Bukkit.getServer());
         if (var2 instanceof SimpleCommandMap) {
            var1 = SimpleCommandMap.class.getDeclaredField("knownCommands");
            var1.setAccessible(true);
         }
      } catch (NoSuchMethodException var6) {
         var6.printStackTrace();
         throw new IllegalStateException("Unable to access PluginCommand(String, Plugin) construtor!");
      } catch (IllegalAccessException | NoSuchFieldException var7) {
         ((ReflectiveOperationException)var7).printStackTrace();
         throw new IllegalStateException("Unable to access Bukkit.getServer()#commandMap!");
      }

      COMMAND_CONSTRUCTOR = var0;
      COMMAND_MAP = var2;
      KNOWN_COMMANDS = var1;
      GET_PLUGIN_META = var3;
   }
}
