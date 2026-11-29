package com.revxrsal.commands.parameter;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;
import com.revxrsal.commands.stream.MutableStringStream;

public final class StringParameterType implements ParameterType<CommandActor, String> {
   private static final StringParameterType GREEDY = new StringParameterType(true);
   private static final StringParameterType SINGLE = new StringParameterType(false);
   private final boolean greedy;

   private StringParameterType(boolean var1) {
      this.greedy = var1;
   }

   public static <A extends CommandActor> @NotNull ParameterType<A, String> greedy() {
      return GREEDY;
   }

   public static <A extends CommandActor> @NotNull ParameterType<A, String> single() {
      return SINGLE;
   }

   public String parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.peek() != '"' && this.greedy ? var1.consumeRemaining() : var1.readString();
   }

   public boolean isGreedy() {
      return this.greedy;
   }

   public @NotNull PrioritySpec parsePriority() {
      return PrioritySpec.lowest();
   }
}
