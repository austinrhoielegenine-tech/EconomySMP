package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public final class SetParameterTypeFactory extends CollectionParameterTypeFactory {
   public static final SetParameterTypeFactory INSTANCE = new SetParameterTypeFactory();

   private SetParameterTypeFactory() {
   }

   protected boolean matchType(@NotNull Type var1, @NotNull Class<?> var2) {
      return var2 == Set.class;
   }

   protected Type getElementType(@NotNull Type var1) {
      return Classes.getFirstGeneric(var1, String.class);
   }

   protected Object convert(List<Object> var1, Type var2) {
      return new LinkedHashSet(var1);
   }

   protected boolean preventsDuplicates() {
      return true;
   }
}
