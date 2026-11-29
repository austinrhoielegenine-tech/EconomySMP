package com.zuq3r.core.revxrsal.commands.node.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.StringJoiner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.CommandPriority;
import com.zuq3r.core.revxrsal.commands.annotation.Description;
import com.zuq3r.core.revxrsal.commands.annotation.SecretCommand;
import com.zuq3r.core.revxrsal.commands.annotation.Usage;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.command.Potential;
import com.zuq3r.core.revxrsal.commands.exception.ExpectedLiteralException;
import com.zuq3r.core.revxrsal.commands.exception.InputParseException;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.help.Help;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.MutableExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.process.CommandCondition;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

final class Execution<A extends CommandActor> implements ExecutableCommand<A> {
   private final CommandFunction function;
   private final List<CommandNode<A>> nodes;
   private final @Unmodifiable Map<String, ParameterNode<A, Object>> parameters;
   private final CommandPermission<A> permission;
   private final int size;
   private final boolean isSecret;
   private final String description;
   private final String usage;
   private final OptionalInt priority;
   private final String[] siblingPath;
   private final String path;
   private final int flagCount;
   private final boolean lowPriority;
   private int optionalParameters;
   private int requiredInput;

   public Execution(CommandFunction var1, List<CommandNode<A>> var2) {
      this.function = var1;
      this.nodes = var2;
      this.parameters = this.computeParameters();
      this.size = var2.size();
      this.permission = var1.<A>lamp().createPermission(var1.annotations());

      for(CommandNode var4 : var2) {
         if (isOptional(var4)) {
            ++this.optionalParameters;
         } else {
            ++this.requiredInput;
         }
      }

      this.isSecret = var1.annotations().contains(SecretCommand.class);
      this.description = (String)var1.annotations().map(Description.class, Description::value);
      this.path = this.computePath();
      this.usage = (String)var1.annotations().mapOrGet(Usage.class, Usage::value, this::path);
      this.priority = (OptionalInt)var1.annotations().mapOr(CommandPriority.class, (var0) -> OptionalInt.of(var0.value()), OptionalInt.empty());
      this.siblingPath = this.computeSiblingPath();
      this.flagCount = Collections.count(var2, (var0) -> var0 instanceof ParameterNode && (((ParameterNode)var0).isFlag() || ((ParameterNode)var0).isSwitch()));
      this.lowPriority = var1.annotations().contains(CommandPriority.Low.class);
      if (this.lowPriority && this.priority.isPresent()) {
         throw new IllegalArgumentException("You cannot have @CommandPriority and @CommandPriority.Low on the same function!");
      }
   }

   private static boolean isOptional(@NotNull CommandNode<? extends CommandActor> var0) {
      return var0 instanceof ParameterNodeImpl && ((ParameterNode)var0).isOptional();
   }

   private @Unmodifiable Map<String, ParameterNode<A, Object>> computeParameters() {
      LinkedHashMap var1 = new LinkedHashMap();

      for(CommandNode var3 : this.nodes) {
         if (var3 instanceof ParameterNode) {
            ParameterNode var4 = (ParameterNode)var3;
            var1.put(var4.name(), var4);
         }
      }

      return java.util.Collections.unmodifiableMap(var1);
   }

   private String computePath() {
      StringJoiner var1 = new StringJoiner(" ");

      for(CommandNode var3 : this.nodes) {
         var1.add(var3.representation());
      }

      return var1.toString();
   }

   private @NotNull String[] computeSiblingPath() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;

      for(int var3 = this.nodes.size() - 1; var3 >= 0; --var3) {
         CommandNode var4 = (CommandNode)this.nodes.get(var3);
         if (var4.isLiteral()) {
            var2 = var3;
            break;
         }
      }

      if (var2 == 0) {
         CommandNode var5 = (CommandNode)this.nodes.get(0);
         if (!var5.isLiteral()) {
            throw new IllegalArgumentException("The command does not start with a literal.");
         }

         var1.add(var5.representation());
      } else {
         for(int var6 = 0; var6 < var2; ++var6) {
            CommandNode var7 = (CommandNode)this.nodes.get(var6);
            var1.add(var7.representation());
         }
      }

      return (String[])var1.toArray(new String[0]);
   }

   public @NotNull Lamp<A> lamp() {
      return this.function.<A>lamp();
   }

   public int size() {
      return this.size;
   }

   public int optionalParameters() {
      return this.optionalParameters;
   }

   public int requiredInput() {
      return this.requiredInput;
   }

   public @NotNull String path() {
      return this.path;
   }

   public @NotNull String usage() {
      return this.usage;
   }

   public @NotNull CommandPermission<A> permission() {
      return this.permission;
   }

   public @NotNull CommandFunction function() {
      return this.function;
   }

   public @NotNull CommandNode<A> lastNode() {
      return (CommandNode)this.nodes.get(this.nodes.size() - 1);
   }

   public @NotNull LiteralNodeImpl<A> firstNode() {
      return (LiteralNodeImpl)this.nodes.get(0);
   }

   public @NotNull Potential<A> test(@NotNull A var1, @NotNull MutableStringStream var2) {
      return new ParseResult<A>(this, var1, var2);
   }

   public void unregister() {
      this.lamp().unregister(this);
   }

   public void execute(@NotNull ExecutionContext<A> var1) {
      try {
         for(CommandCondition var3 : var1.lamp().commandConditions()) {
            var3.test(var1);
         }

         this.action().execute(var1);
      } catch (Throwable var4) {
         this.lamp().handleException(var4, ErrorContext.executingFunction(var1));
      }

   }

   public Help.@NotNull RelatedCommands<A> relatedCommands(@Nullable A var1) {
      return new HelpImpl.RelatedCommandsImpl<A>(Collections.filter(this.lamp().registry().commands(), (var2) -> var2 != this && !var2.isSecret() && this.isRelatedTo(var2) && (var1 == null || var2.permission().isExecutableBy(var1))));
   }

   public Help.@NotNull ChildrenCommands<A> childrenCommands(@Nullable A var1) {
      return new HelpImpl.ChildrenCommandsImpl<A>(Collections.filter(this.lamp().registry().commands(), (var2) -> var2 != this && !var2.isSecret() && this.isParentOf(var2) && (var1 == null || var2.permission().isExecutableBy(var1))));
   }

   public Help.@NotNull SiblingCommands<A> siblingCommands(@Nullable A var1) {
      return new HelpImpl.SiblingCommandsImpl<A>(Collections.filter(this.lamp().registry().commands(), (var2) -> var2 != this && !var2.isSecret() && this.isSiblingOf(var2) && (var1 == null || var2.permission().isExecutableBy(var1))));
   }

   public @NotNull @Unmodifiable Map<String, ParameterNode<A, Object>> parameters() {
      return this.parameters;
   }

   public boolean isSiblingOf(@NotNull ExecutableCommand<A> var1) {
      if (var1 == this) {
         return false;
      } else {
         String[] var2 = ((Execution)var1).siblingPath;
         return Arrays.equals(this.siblingPath, var2);
      }
   }

   public boolean isChildOf(@NotNull ExecutableCommand<A> var1) {
      if (this.size() <= var1.size()) {
         return false;
      } else {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            CommandNode var3 = (CommandNode)this.nodes.get(var2);
            CommandNode var4 = (CommandNode)var1.nodes().get(var2);
            if (!var4.representation().equals(var3.representation())) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean containsFlags() {
      return this.flagCount > 0;
   }

   public boolean isSecret() {
      return this.isSecret;
   }

   public String toString() {
      return "ExecutableCommand(path='" + this.path() + "')";
   }

   public @Nullable String description() {
      return this.description;
   }

   public @Range(
   from = 0L,
   to = 2147483647L
) int flagCount() {
      return this.flagCount;
   }

   public @NotNull @Unmodifiable List<CommandNode<A>> nodes() {
      return java.util.Collections.unmodifiableList(this.nodes);
   }

   public @NotNull OptionalInt commandPriority() {
      return this.priority;
   }

   public int compareTo(@NotNull ExecutableCommand<A> var1) {
      if (!(var1 instanceof Execution)) {
         return 0;
      } else {
         Execution var2 = (Execution)var1;
         if (this.lowPriority != var2.lowPriority) {
            return this.lowPriority ? 1 : -1;
         } else if (this.commandPriority().isPresent() && var1.commandPriority().isPresent()) {
            return Integer.compare(this.commandPriority().getAsInt(), var1.commandPriority().getAsInt());
         } else {
            int var3 = Integer.compare(this.size, var2.size);
            if (var3 != 0) {
               return var3;
            } else if (isOptional(this.lastNode()) != isOptional(var1.lastNode())) {
               return isOptional(this.lastNode()) ? 1 : -1;
            } else {
               return this.lastNode().compareTo(var1.lastNode());
            }
         }
      }
   }

   public @NotNull Iterator<CommandNode<A>> iterator() {
      return Collections.<CommandNode<A>>unmodifiableIterator(this.nodes.iterator());
   }

   static final class ParseResult<A extends CommandActor> implements Potential<A> {
      private final Execution<A> execution;
      private final MutableExecutionContext<A> context;
      private final boolean testResult;
      private MutableStringStream input;
      private boolean consumedAllInput = false;
      private @Nullable Throwable error;
      private @Nullable ErrorContext<A> errorContext;

      public ParseResult(Execution<A> var1, A var2, MutableStringStream var3) {
         this.execution = var1;
         this.context = ExecutionContext.<A>createMutable(var1, var2, var3.toImmutableCopy());
         this.input = var3;
         this.testResult = this.test();
      }

      private boolean test() {
         if (this.execution.flagCount > 0) {
            MutableStringStream var1 = this.input.toMutableCopy();
            if (!this.tryParseFlags()) {
               this.input = var1;
               return false;
            }
         }

         for(CommandNode var2 : this.execution.nodes) {
            if (!(var2 instanceof ParameterNode) || !((ParameterNode)var2).isFlag() && !((ParameterNode)var2).isSwitch()) {
               if (!this.tryParse(var2, this.input, this.context)) {
                  this.context.clearResolvedArguments();
                  return false;
               }
            } else {
               ParameterNode var3 = (ParameterNode)var2;
            }
         }

         if (!this.testConditions()) {
            return false;
         } else {
            this.consumedAllInput = this.input.hasFinished();
            return true;
         }
      }

      private boolean tryParseFlags() {
         FlagParser var1 = new FlagParser(this.context, this.input);
         if (!var1.tryParse()) {
            this.error = var1.error();
            this.errorContext = var1.errorContext();
            this.context.clearResolvedArguments();
            return false;
         } else {
            this.input = var1.strippedInput();
            return true;
         }
      }

      private boolean testConditions() {
         try {
            for(CommandCondition var2 : this.context.lamp().commandConditions()) {
               var2.test(this.context);
            }

            return true;
         } catch (Throwable var3) {
            this.error = var3;
            this.errorContext = ErrorContext.<A>executingFunction(this.context);
            return false;
         }
      }

      public boolean successful() {
         return this.testResult;
      }

      public @NotNull ExecutionContext<A> context() {
         return this.context;
      }

      public boolean failed() {
         return !this.testResult;
      }

      public void handleException() {
         if (this.error != null && this.errorContext != null) {
            this.context().lamp().handleException(this.error, this.errorContext);
         }

      }

      public @Nullable Throwable error() {
         return this.error;
      }

      public @Nullable ErrorContext<A> errorContext() {
         return this.errorContext;
      }

      public void execute() {
         if (this.error == null && this.execution.lamp().hooks().onCommandExecuted(this.execution, this.context)) {
            this.execution.lastNode().execute(this.context, this.input);
         }

      }

      public int compareTo(@NotNull Potential<A> var1) {
         if (var1.getClass() != this.getClass()) {
            return 0;
         } else {
            ParseResult var2 = (ParseResult)var1;
            if (this.consumedAllInput != var2.consumedAllInput) {
               return this.consumedAllInput ? -1 : 1;
            } else {
               return this.execution.compareTo(var2.execution);
            }
         }
      }

      private boolean tryParse(CommandNode<A> var1, MutableStringStream var2, MutableExecutionContext<A> var3) {
         if (var2.hasRemaining() && var2.peek() == ' ') {
            var2.skipWhitespace();
         }

         int var4 = var2.position();
         if (var1 instanceof LiteralNodeImpl) {
            LiteralNodeImpl var9 = (LiteralNodeImpl)var1;
            String var10 = var2.readUnquotedString();
            if (var1.name().equalsIgnoreCase(var10)) {
               this.checkForSpace(var2);
               return true;
            } else {
               var2.setPosition(var4);
               this.error = new ExpectedLiteralException(var10, var9);
               this.errorContext = ErrorContext.<A>parsingLiteral(var3, var9);
               return false;
            }
         } else {
            ParameterNodeImpl var5 = (ParameterNodeImpl)var1;

            try {
               Object var6 = var5.parse(var2, var3);
               Lamp var7 = this.execution.function().lamp();
               var3.addResolvedArgument(var5.name(), var6);
               this.checkForSpace(var2);
               return true;
            } catch (Throwable var8) {
               var2.setPosition(var4);
               this.error = var8;
               this.errorContext = ErrorContext.<A>parsingParameter(var3, var5, var2);
               return false;
            }
         }
      }

      private void checkForSpace(MutableStringStream var1) {
         if (var1.hasRemaining() && var1.peek() != ' ') {
            throw new InputParseException(InputParseException.Cause.EXPECTED_WHITESPACE);
         }
      }

      public String toString() {
         return this.successful() ? "Potential(path=" + this.execution.path() + ", success=true)" : "Potential(path=" + this.execution.path() + ", success=false, error=" + this.error + ")";
      }
   }
}
