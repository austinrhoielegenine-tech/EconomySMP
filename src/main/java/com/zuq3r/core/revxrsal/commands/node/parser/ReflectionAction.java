package com.zuq3r.core.revxrsal.commands.node.parser;

import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.node.CommandAction;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ContextParameter;

public final class ReflectionAction<A extends CommandActor> implements CommandAction<A> {
   private final CommandFunction function;
   private final Map<Integer, ParameterSupplier<A>> parameters = new HashMap();

   public ReflectionAction(CommandFunction var1) {
      this.function = var1;
   }

   public void execute(ExecutionContext<A> var1) {
      try {
         Object[] var2 = new Object[this.function.method().getParameterCount()];
         this.parameters.forEach((var2x, var3x) -> var2[var2x] = var3x.get(var1));
         var1.resolvedArguments().forEach((var3x, var4x) -> {
            var1.lamp().validate(var1.actor(), var4x, var1.command().parameter(var3x));
            int var5 = this.function.parameter(var3x).methodIndex();
            var2[var5] = var4x;
         });
         Object var3 = this.function.call(var2);
         if (var3 != null) {
            this.function.responseHandler().handleResponse(var3, var1);
         }

         var1.lamp().hooks().onPostCommandExecuted(var1.command(), var1);
      } catch (Throwable var4) {
         var1.lamp().handleException(var4, ErrorContext.executingFunction(var1));
      }

   }

   void addContextParameter(CommandParameter var1, ContextParameter<A, ?> var2) {
      this.parameters.put(var1.methodIndex(), (ParameterSupplier)(var2x) -> var2.resolve(var1, var2x));
   }

   private interface ParameterSupplier<A extends CommandActor> {
      Object get(@NotNull ExecutionContext<A> var1);
   }
}
