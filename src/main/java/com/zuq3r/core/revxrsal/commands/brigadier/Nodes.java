package com.zuq3r.core.revxrsal.commands.brigadier;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class Nodes {
   private static final Field COMMAND;
   private static final Field CHILDREN;
   private static @Nullable Field LITERALS;
   private static @Nullable Field HAS_LITERALS;
   private static final Field ARGUMENTS;
   private static final Field REQUIREMENT;
   private static final Field CUSTOM_SUGGESTIONS;

   public static <T> void setCommand(CommandNode<T> var0, Command<T> var1) {
      try {
         COMMAND.set(var0, var1);
      } catch (IllegalAccessException var3) {
         throw new RuntimeException(var3);
      }
   }

   public static <T> void setRequirement(@NotNull CommandNode<T> var0, @NotNull Predicate<T> var1) {
      try {
         REQUIREMENT.set(var0, var1);
      } catch (IllegalAccessException var3) {
         throw new RuntimeException(var3);
      }
   }

   public static <S, T> void setSuggestionProvider(ArgumentCommandNode<S, T> var0, SuggestionProvider<S> var1) {
      try {
         CUSTOM_SUGGESTIONS.set(var0, var1);
      } catch (IllegalAccessException var3) {
         throw new RuntimeException(var3);
      }
   }

   public static <S> @NotNull Map<String, CommandNode<S>> getChildren(@NotNull CommandNode<S> var0) {
      try {
         return (Map)CHILDREN.get(var0);
      } catch (IllegalAccessException var2) {
         throw new RuntimeException(var2);
      }
   }

   public static <S> @Nullable Map<String, LiteralCommandNode<S>> getLiterals(@NotNull CommandNode<S> var0) {
      if (LITERALS == null) {
         return null;
      } else {
         try {
            return (Map)LITERALS.get(var0);
         } catch (IllegalAccessException var2) {
            throw new RuntimeException(var2);
         }
      }
   }

   public static <S> @NotNull Map<String, ArgumentCommandNode<S, ?>> getArguments(@NotNull CommandNode<S> var0) {
      try {
         return (Map)ARGUMENTS.get(var0);
      } catch (IllegalAccessException var2) {
         throw new RuntimeException(var2);
      }
   }

   public static <S> void setHasLiterals(@NotNull CommandNode<S> var0, boolean var1) {
      try {
         if (HAS_LITERALS != null) {
            HAS_LITERALS.setBoolean(var0, var1);
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   static {
      try {
         COMMAND = CommandNode.class.getDeclaredField("command");
         COMMAND.setAccessible(true);
         REQUIREMENT = CommandNode.class.getDeclaredField("requirement");
         REQUIREMENT.setAccessible(true);
         CHILDREN = CommandNode.class.getDeclaredField("children");
         CHILDREN.setAccessible(true);

         try {
            LITERALS = CommandNode.class.getDeclaredField("literals");
            LITERALS.setAccessible(true);
         } catch (Throwable var1) {
            HAS_LITERALS = CommandNode.class.getDeclaredField("hasLiterals");
            HAS_LITERALS.setAccessible(true);
         }

         ARGUMENTS = CommandNode.class.getDeclaredField("arguments");
         ARGUMENTS.setAccessible(true);
         CUSTOM_SUGGESTIONS = ArgumentCommandNode.class.getDeclaredField("customSuggestions");
         CUSTOM_SUGGESTIONS.setAccessible(true);
      } catch (ReflectiveOperationException var2) {
         throw new ExceptionInInitializerError(var2);
      }
   }
}
