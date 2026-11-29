package com.zuq3r.core.revxrsal.commands.node.parser;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.CommandAction;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

abstract class BaseCommandNode<A extends CommandActor> implements CommandNode<A> {
   private final @NotNull String name;
   private final @Nullable CommandAction<A> action;
   private final boolean isLast;
   private Lamp<A> lamp;
   private ExecutableCommand<A> command;

   public void execute(@NotNull ExecutionContext<A> var1, @NotNull MutableStringStream var2) {
      if (this.action != null) {
         this.action.execute(var1);
      }

   }

   public @NotNull String name() {
      return this.name;
   }

   public @Nullable CommandAction<A> action() {
      return this.action;
   }

   public boolean isLast() {
      return this.isLast;
   }

   public @NotNull Lamp<A> lamp() {
      return this.lamp;
   }

   public @NotNull ExecutableCommand<A> command() {
      return this.command;
   }

   public BaseCommandNode(@NotNull String var1, @Nullable CommandAction<A> var2, boolean var3) {
      this.name = var1;
      this.action = var2;
      this.isLast = var3;
   }

   public void setLamp(Lamp<A> var1) {
      this.lamp = var1;
   }

   public void setCommand(ExecutableCommand<A> var1) {
      this.command = var1;
   }
}
