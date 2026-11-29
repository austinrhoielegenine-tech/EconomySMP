package com.zuq3r.core.revxrsal.commands.response;

import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public enum CompletionStageResponseHandler implements ResponseHandler.Factory<CommandActor> {
   INSTANCE;

   public <T> @Nullable ResponseHandler<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (var4 != CompletionStage.class && var4 != CompletableFuture.class) {
         return null;
      } else {
         Type var5 = Classes.getFirstGeneric(var1, Object.class);
         ResponseHandler var6 = var3.responseHandler(var5, AnnotationList.empty());
         return (var2x, var3x) -> {
            CompletionStage var4 = (CompletionStage)var2x;
            var4.whenComplete((var3xx, var4x) -> {
               if (var4x != null) {
                  var3.handleException(var4x, ErrorContext.executingFunction(var3x));
               } else {
                  var6.handleResponse(var3xx, var3x);
               }

            });
         };
      }
   }
}
