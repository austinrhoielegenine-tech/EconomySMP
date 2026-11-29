package com.zuq3r.core.revxrsal.commands.exception.context;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

public interface ErrorContext<A extends CommandActor> {
   static <A extends CommandActor> @NotNull ParsingLiteral<A> parsingLiteral(@NotNull ExecutionContext<A> var0, @NotNull LiteralNode<A> var1) {
      return new ParsingLiteralContext<A>(var0, var1);
   }

   static <A extends CommandActor> @NotNull ParsingParameter<A> parsingParameter(@NotNull ExecutionContext<A> var0, @NotNull ParameterNode<A, ?> var1, @NotNull StringStream var2) {
      return new ParsingParameterContext<A>(var0, var1, var2);
   }

   static <A extends CommandActor> @NotNull ExecutingFunction<A> executingFunction(@NotNull ExecutionContext<A> var0) {
      return new ExecutingFunctionContext<A>(var0);
   }

   static <A extends CommandActor> @NotNull UnknownCommand<A> unknownCommand(@NotNull A var0) {
      return new UnknownCommandContext<A>(var0);
   }

   static <A extends CommandActor> @NotNull UnknownParameter<A> unknownParameter(@NotNull ExecutionContext<A> var0) {
      return new UnknownParameterContext<A>(var0);
   }

   default boolean hasExecutionContext() {
      return this.context() != null;
   }

   ExecutionContext<A> context();

   @NotNull A actor();

   @NotNull Lamp<A> lamp();

   default boolean isParsingLiteral() {
      return this instanceof ParsingLiteral;
   }

   default boolean isParsingParameter() {
      return this instanceof ParsingParameter;
   }

   default boolean isExecutingFunction() {
      return this instanceof ExecutingFunctionContext;
   }

   public interface UnknownCommand<A extends CommandActor> extends ErrorContext<A> {
      @Contract("-> null")
      default @Nullable ExecutionContext<A> context() {
         return null;
      }
   }

   public interface ExecutingFunction<A extends CommandActor> extends ErrorContext<A> {
      @NotNull ExecutionContext<A> context();
   }

   public interface ParsingLiteral<A extends CommandActor> extends ErrorContext<A> {
      @NotNull LiteralNode<A> literal();

      @NotNull ExecutionContext<A> context();
   }

   public interface ParsingParameter<A extends CommandActor> extends ErrorContext<A> {
      @NotNull ParameterNode<A, ?> parameter();

      @NotNull ExecutionContext<A> context();
   }

   public interface UnknownParameter<A extends CommandActor> extends ErrorContext<A> {
      @NotNull ExecutionContext<A> context();
   }
}
