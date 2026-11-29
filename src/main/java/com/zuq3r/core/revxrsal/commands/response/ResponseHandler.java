package com.zuq3r.core.revxrsal.commands.response;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

public interface ResponseHandler<A extends CommandActor, T> {
   static <A extends CommandActor, T> @NotNull ResponseHandler<A, T> noOp() {
      return (var0, var1) -> {
      };
   }

   void handleResponse(T var1, ExecutionContext<A> var2);

   public interface Factory<A extends CommandActor> {
      static <A extends CommandActor, T> @NotNull Factory<A> forType(@NotNull Class<T> var0, @NotNull ResponseHandler<A, T> var1) {
         return new ClassResponseHandlerFactory(var0, var1, false);
      }

      static <A extends CommandActor, T> @NotNull Factory<A> forTypeAndSubclasses(@NotNull Class<T> var0, @NotNull ResponseHandler<A, T> var1) {
         return new ClassResponseHandlerFactory(var0, var1, true);
      }

      <T> @Nullable ResponseHandler<A, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3);
   }
}
