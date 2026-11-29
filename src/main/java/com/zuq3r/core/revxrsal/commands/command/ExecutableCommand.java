package com.zuq3r.core.revxrsal.commands.command;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.help.Help;
import com.zuq3r.core.revxrsal.commands.node.CommandAction;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.HasDescription;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.node.RequiresPermission;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public interface ExecutableCommand<A extends CommandActor> extends Comparable<ExecutableCommand<A>>, Iterable<CommandNode<A>>, RequiresPermission<A>, HasDescription {
   @NotNull Lamp<A> lamp();

   @Range(
   from = 1L,
   to = 2147483647L
) int size();

   int optionalParameters();

   int requiredInput();

   @NotNull String path();

   @NotNull String usage();

   @Nullable String description();

   @NotNull CommandFunction function();

   @NotNull CommandNode<A> lastNode();

   @NotNull LiteralNode<A> firstNode();

   @CheckReturnValue
   @NotNull Potential<A> test(@NotNull A var1, @NotNull MutableStringStream var2);

   @NotNull @Unmodifiable List<CommandNode<A>> nodes();

   @NotNull OptionalInt commandPriority();

   boolean isSecret();

   void unregister();

   default void execute(@NotNull A var1, @NotNull MutableStringStream var2) {
      this.lamp().registry().execute(var1, this, var2);
   }

   void execute(@NotNull ExecutionContext<A> var1);

   default @NotNull CommandAction<A> action() {
      return (CommandAction)Objects.requireNonNull(this.lastNode().action(), "lastNode().action() is null");
   }

   default @NotNull AnnotationList annotations() {
      return this.function().annotations();
   }

   Help.@NotNull RelatedCommands<A> relatedCommands(@Nullable A var1);

   default Help.@NotNull RelatedCommands<A> relatedCommands() {
      return this.relatedCommands((CommandActor)null);
   }

   Help.@NotNull ChildrenCommands<A> childrenCommands(@Nullable A var1);

   default Help.@NotNull ChildrenCommands<A> childrenCommands() {
      return this.childrenCommands((CommandActor)null);
   }

   Help.@NotNull SiblingCommands<A> siblingCommands(@Nullable A var1);

   default Help.@NotNull SiblingCommands<A> siblingCommands() {
      return this.siblingCommands((CommandActor)null);
   }

   @Contract(
      pure = true
   )
   @NotNull @Unmodifiable Map<String, ParameterNode<A, Object>> parameters();

   default <T> @Nullable ParameterNode<A, T> parameterOrNull(@NotNull String var1) {
      Preconditions.notNull(var1, "parameter name");
      return (ParameterNode)this.parameters().get(var1);
   }

   default <T> @NotNull ParameterNode<A, T> parameter(@NotNull String var1) {
      ParameterNode var2 = this.parameterOrNull(var1);
      return var2;
   }

   boolean isSiblingOf(@NotNull ExecutableCommand<A> var1);

   boolean isChildOf(@NotNull ExecutableCommand<A> var1);

   default boolean isParentOf(@NotNull ExecutableCommand<A> var1) {
      return var1.isChildOf(this);
   }

   default boolean isRelatedTo(@NotNull ExecutableCommand<A> var1) {
      return this.isParentOf(var1) || this.isSiblingOf(var1);
   }

   default boolean isVisibleTo(@NotNull A var1) {
      return !this.isSecret() && this.permission().isExecutableBy(var1);
   }

   boolean containsFlags();

   @Range(
   from = 0L,
   to = 2147483647L
) int flagCount();
}
