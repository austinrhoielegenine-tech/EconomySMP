package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public final class ListParameterTypeFactory extends CollectionParameterTypeFactory {
   public static final ListParameterTypeFactory INSTANCE = new ListParameterTypeFactory();

   private ListParameterTypeFactory() {
   }

   protected boolean matchType(@NotNull Type var1, @NotNull Class<?> var2) {
      return var2 == List.class || var2 == Collection.class;
   }

   protected Type getElementType(@NotNull Type var1) {
      return Classes.getFirstGeneric(var1, String.class);
   }

   protected Object convert(List<Object> var1, Type var2) {
      return var1;
   }
}
