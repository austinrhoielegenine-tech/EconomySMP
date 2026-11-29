package com.revxrsal.commands.node.parser;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.CommandNode;
import com.revxrsal.commands.node.LiteralNode;

class MutableLiteralNode<A extends CommandActor> extends MutableCommandNode<A> {
   public MutableLiteralNode(@NotNull String var1) {
      super(var1);
   }

   public @NotNull LiteralNode<A> createNode() {
      return new LiteralNodeImpl<A>(this.getName(), this.getAction(), this.isLast());
   }

   public CommandNode<A> toNode() {
      return this.createNode();
   }

   public String toString() {
      return "MutableLiteralNode()";
   }
}
