package com.zuq3r.core.revxrsal.commands.brigadier;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import java.util.function.Predicate;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

final class BNode<S> {
   private final CommandNode<S> node;

   private BNode(CommandNode<S> var1) {
      this.node = var1;
   }

   public static <S> @NotNull BNode<S> of(@NotNull CommandNode<S> var0) {
      Preconditions.notNull(var0, "node");
      return new BNode<S>(var0);
   }

   public static <S> @NotNull BNode<S> literal(@NotNull String var0) {
      return of(LiteralArgumentBuilder.literal(var0).build());
   }

   public @NotNull BNode<S> executes(Command<S> var1) {
      Nodes.setCommand(this.node, var1);
      return this;
   }

   public @NotNull BNode<S> requires(Predicate<S> var1) {
      Nodes.setRequirement(this.node, var1);
      return this;
   }

   public @NotNull BNode<S> suggests(SuggestionProvider<S> var1) {
      if (this.node instanceof ArgumentCommandNode) {
         ArgumentCommandNode var2 = (ArgumentCommandNode)this.node;
         Nodes.setSuggestionProvider(var2, var1);
      }

      return this;
   }

   public @NotNull BNode<S> then(@NotNull BNode<S> var1) {
      BrigadierParser.addChild(this.node, var1.node);
      return this;
   }

   public @NotNull BNode<S> then(@NotNull CommandNode<S> var1) {
      BrigadierParser.addChild(this.node, var1);
      return this;
   }

   @Contract(
      pure = true
   )
   public @NotNull CommandNode<S> asBrigadierNode() {
      return this.node;
   }

   @NotNull BNode<S> nextChild() {
      return of((CommandNode)this.node.getChildren().iterator().next());
   }

   public String toString() {
      return "BNode(" + this.node + ")";
   }
}
