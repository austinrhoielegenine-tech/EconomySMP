package com.zuq3r.core.revxrsal.commands.response;

import java.lang.reflect.Type;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public enum SupplierResponseHandler implements ResponseHandler.Factory<CommandActor> {
   INSTANCE;

   public <T> @Nullable ResponseHandler<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (var4 != Supplier.class) {
         return null;
      } else {
         Type var5 = Classes.getFirstGeneric(var1, Object.class);
         ResponseHandler var6 = var3.responseHandler(var5, AnnotationList.empty());
         return (var1x, var2x) -> {
            Supplier var3 = (Supplier)var1x;
            Object var4 = var3.get();
            var6.handleResponse(var4, var2x);
         };
      }
   }
}
