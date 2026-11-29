package com.zuq3r.core.revxrsal.commands.node.parser;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.CommandAction;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;

abstract class MutableCommandNode<A extends CommandActor> {
   private final @NotNull String name;
   private @Nullable CommandAction<A> action;
   private boolean last;

   public abstract CommandNode<A> toNode();

   public @NotNull String getName() {
      return this.name;
   }

   public @Nullable CommandAction<A> getAction() {
      return this.action;
   }

   public boolean isLast() {
      return this.last;
   }

   public void setAction(@Nullable CommandAction<A> var1) {
      this.action = var1;
   }

   public void setLast(boolean var1) {
      this.last = var1;
   }

   public String toString() {
      return "MutableCommandNode(name=" + this.getName() + ", action=" + this.getAction() + ", last=" + this.isLast() + ")";
   }

   public MutableCommandNode(@NotNull String var1) {
      this.name = var1;
   }
}
