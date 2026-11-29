package com.zuq3r.core.revxrsal.commands.node.parser;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;

final class MutableParameterNode<A extends CommandActor, T> extends MutableCommandNode<A> implements Comparable<MutableParameterNode<A, Object>> {
   private @NotNull ParameterType<A, T> type;
   private @NotNull SuggestionProvider<A> suggestions = SuggestionProvider.<A>empty();
   private @NotNull CommandPermission<A> permission = CommandPermission.<A>alwaysTrue();
   private @NotNull CommandParameter parameter;
   private boolean isOptional;

   public MutableParameterNode(@NotNull String var1) {
      super(var1);
   }

   public int compareTo(@NotNull MutableParameterNode<A, Object> var1) {
      return this.type.parsePriority().comparator().compare(this.type(), var1.type());
   }

   public @NotNull ParameterNode<A, T> createNode() {
      return new ParameterNodeImpl<A, T>(this.getName(), this.getAction(), this.isLast(), this.type, this.suggestions, this.parameter, this.permission, this.isOptional);
   }

   public void setType(@NotNull ParameterType<A, T> var1) {
      this.type = var1;
      if (this.suggestions == SuggestionProvider.empty()) {
         this.suggestions = var1.defaultSuggestions();
      }

   }

   public CommandNode<A> toNode() {
      return this.createNode();
   }

   public @NotNull ParameterType<A, T> type() {
      return this.type;
   }

   public @NotNull SuggestionProvider<A> suggestions() {
      return this.suggestions;
   }

   public @NotNull CommandParameter parameter() {
      return this.parameter;
   }

   public boolean isOptional() {
      return this.isOptional;
   }

   public void setSuggestions(@NotNull SuggestionProvider<A> var1) {
      this.suggestions = var1;
   }

   public void setPermission(@NotNull CommandPermission<A> var1) {
      this.permission = var1;
   }

   public void setParameter(@NotNull CommandParameter var1) {
      this.parameter = var1;
   }

   public void setOptional(boolean var1) {
      this.isOptional = var1;
   }
}
