package com.zuq3r.core.revxrsal.commands.exception;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.util.Reflections;

public class RuntimeExceptionAdapter<A extends CommandActor> implements CommandExceptionHandler<A> {
   private final List<CommandExceptionHandler<A>> handlers = new ArrayList();

   public RuntimeExceptionAdapter() {
      for(Method var2 : Reflections.getAllMethods(this.getClass())) {
         if (isHandler(var2)) {
            CommandExceptionHandler var3 = this.createHandler(var2);
            this.handlers.add(var3);
         }
      }

   }

   @Contract("_ -> fail")
   private static void sneakyThrow(Throwable var0) {
      try {
         throw var0;
      } catch (Throwable var2) {
         throw var2;
      }
   }

   private static boolean isHandler(Method var0) {
      return var0.isAnnotationPresent(HandleException.class);
   }

   protected static @NotNull String fmt(@NotNull Number var0) {
      return NumberFormat.getInstance().format(var0);
   }

   private @NotNull CommandExceptionHandler<A> createHandler(Method var1) {
      HandlerParameterSupplier[] var2 = new HandlerParameterSupplier[var1.getParameterCount()];
      ArrayList var3 = new ArrayList();
      Parameter[] var4 = var1.getParameters();

      for(int var5 = 0; var5 < var4.length; ++var5) {
         Parameter var6 = var4[var5];
         Class var7 = var6.getType();
         if (Throwable.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var1x, var2x) -> var7.isAssignableFrom(var1x.getClass()));
            var2[var5] = (var0, var1x) -> var0;
         } else if (ExecutionContext.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var0, var1x) -> var1x.hasExecutionContext());
            var2[var5] = (var0, var1x) -> var1x.context();
         } else if (ErrorContext.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var1x, var2x) -> var7.isAssignableFrom(var2x.getClass()));
            var2[var5] = (var0, var1x) -> var1x;
         } else if (CommandActor.class.isAssignableFrom(var7)) {
            var2[var5] = (var0, var1x) -> var1x.actor();
         } else if (Lamp.class.isAssignableFrom(var7)) {
            var2[var5] = (var0, var1x) -> var1x.lamp();
         } else if (ExecutableCommand.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var0, var1x) -> var1x.hasExecutionContext());
            var2[var5] = (var0, var1x) -> var1x.context().command();
         } else if (CommandFunction.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var0, var1x) -> var1x.hasExecutionContext());
            var2[var5] = (var0, var1x) -> var1x.context().command().function();
         } else if (CommandParameter.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var0, var1x) -> var1x instanceof ErrorContext.ParsingParameter);
            var2[var5] = (var0, var1x) -> ((ErrorContext.ParsingParameter)var1x).parameter().parameter();
         } else if (ParameterNode.class.isAssignableFrom(var7)) {
            var3.add((HandlerPredicate)(var0, var1x) -> var1x instanceof ErrorContext.ParsingParameter);
            var2[var5] = (var0, var1x) -> ((ErrorContext.ParsingParameter)var1x).parameter();
         } else {
            if (!LiteralNode.class.isAssignableFrom(var7)) {
               throw new IllegalArgumentException("Don't know how to handle parameter of type " + var7 + " for a @HandleException function (" + var1 + ")");
            }

            var3.add((HandlerPredicate)(var0, var1x) -> var1x instanceof ErrorContext.ParsingLiteral);
            var2[var5] = (var0, var1x) -> ((ErrorContext.ParsingLiteral)var1x).literal();
         }
      }

      return (var5x, var6x) -> {
         for(HandlerPredicate var8 : var3) {
            if (!var8.test(var5x, var6x)) {
               return;
            }
         }

         Object[] var12 = new Object[var4.length];

         for(int var13 = 0; var13 < var2.length; ++var13) {
            HandlerParameterSupplier var9 = var2[var13];
            var12[var13] = var9.supply(var5x, var6x);
         }

         try {
            var1.invoke(this, var12);
         } catch (IllegalAccessException var10) {
            sneakyThrow(var10);
         } catch (InvocationTargetException var11) {
            sneakyThrow(var11.getCause());
         }

      };
   }

   public final void handleException(@NotNull Throwable var1, @NotNull ErrorContext<A> var2) {
      for(CommandExceptionHandler var4 : this.handlers) {
         var4.handleException(var1, var2);
      }

   }

   @Target({ElementType.METHOD})
   @Retention(RetentionPolicy.RUNTIME)
   public @interface HandleException {
   }

   private interface HandlerParameterSupplier<A extends CommandActor> {
      Object supply(@NotNull Throwable var1, @NotNull ErrorContext<A> var2);
   }

   private interface HandlerPredicate<A extends CommandActor> {
      boolean test(@NotNull Throwable var1, @NotNull ErrorContext<A> var2);
   }
}
