package com.zuq3r.core.revxrsal.commands.response;

import java.lang.reflect.Type;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public enum OptionalResponseHandler implements ResponseHandler.Factory<CommandActor> {
   INSTANCE;

   public <T> @Nullable ResponseHandler<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (var4 != Optional.class) {
         return null;
      } else {
         Type var5 = Classes.getFirstGeneric(var1, Object.class);
         ResponseHandler var6 = var3.responseHandler(var5, AnnotationList.empty());
         return (var1x, var2x) -> {
            Optional var3 = (Optional)var1x;
            var3.ifPresent((var2) -> var6.handleResponse(var2, var2x));
         };
      }
   }
}
