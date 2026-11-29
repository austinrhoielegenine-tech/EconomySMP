package com.zuq3r.core.revxrsal.commands.bukkit.brigadier;

import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.brigadier.BrigadierParser;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;

final class BrigadierUtil {
   private static final Field CHILDREN_FIELD;
   private static final Field LITERALS_FIELD;
   private static final Field ARGUMENTS_FIELD;
   private static final Method GET_BUKKIT_SENDER_METHOD;
   private static final Field[] CHILDREN_FIELDS;

   public static void removeChild(RootCommandNode var0, String var1) {
      try {
         for(Field var5 : CHILDREN_FIELDS) {
            Map var6 = (Map)var5.get(var0);
            var6.remove(var1);
         }

      } catch (ReflectiveOperationException var7) {
         throw new RuntimeException(var7);
      }
   }

   public static <S> LiteralCommandNode<S> renameLiteralNode(LiteralCommandNode<S> var0, String var1) {
      LiteralCommandNode var2 = new LiteralCommandNode(var1, var0.getCommand(), var0.getRequirement(), var0.getRedirect(), var0.getRedirectModifier(), var0.isFork());

      for(CommandNode var4 : var0.getChildren()) {
         BrigadierParser.addChild(var2, var4);
      }

      return var2;
   }

   public static @NotNull CommandSender getBukkitSender(Object var0) {
      Objects.requireNonNull(var0, "commandSource");

      try {
         return (CommandSender)GET_BUKKIT_SENDER_METHOD.invoke(var0);
      } catch (ReflectiveOperationException var2) {
         throw new RuntimeException(var2);
      }
   }

   static {
      try {
         Class var0 = BukkitVersion.findNmsClass("commands.CommandSourceStack", "commands.CommandListenerWrapper", "command.CommandListenerWrapper", "CommandListenerWrapper");
         CHILDREN_FIELD = CommandNode.class.getDeclaredField("children");
         LITERALS_FIELD = CommandNode.class.getDeclaredField("literals");
         ARGUMENTS_FIELD = CommandNode.class.getDeclaredField("arguments");
         CHILDREN_FIELDS = new Field[]{CHILDREN_FIELD, LITERALS_FIELD, ARGUMENTS_FIELD};

         for(Field var4 : CHILDREN_FIELDS) {
            var4.setAccessible(true);
         }

         GET_BUKKIT_SENDER_METHOD = var0.getDeclaredMethod("getBukkitSender");
         GET_BUKKIT_SENDER_METHOD.setAccessible(true);
      } catch (ReflectiveOperationException var5) {
         throw new ExceptionInInitializerError(var5);
      }
   }
}
