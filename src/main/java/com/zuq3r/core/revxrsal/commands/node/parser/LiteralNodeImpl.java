package com.zuq3r.core.revxrsal.commands.node.parser;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.CommandAction;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;

final class LiteralNodeImpl<A extends CommandActor> extends BaseCommandNode<A> implements LiteralNode<A> {
   public LiteralNodeImpl(@NotNull String var1, @Nullable CommandAction<A> var2, boolean var3) {
      super(var1, var2, var3);
   }

   public String toString() {
      return "LiteralNode(name='" + this.name() + "')";
   }

   public int compareTo(@NotNull CommandNode<A> var1) {
      return var1 instanceof ParameterNodeImpl ? -1 : 0;
   }
}
