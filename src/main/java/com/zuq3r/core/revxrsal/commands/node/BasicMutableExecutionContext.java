package com.zuq3r.core.revxrsal.commands.node;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

final class BasicMutableExecutionContext<A extends CommandActor> extends BasicExecutionContext<A> implements MutableExecutionContext<A> {
   public BasicMutableExecutionContext(ExecutableCommand<A> var1, StringStream var2, A var3) {
      super(var1, var2, var3);
   }

   public void addResolvedArgument(@NotNull String var1, Object var2) {
      Object var3 = this.resolvedArguments.put(var1, var2);
      if (var3 != null) {
         throw new IllegalArgumentException("A parameter with name '" + var1 + "' already exists!");
      }
   }

   public void clearResolvedArguments() {
      this.resolvedArguments.clear();
   }
}
