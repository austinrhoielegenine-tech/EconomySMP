package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public final class ArrayParameterTypeFactory extends CollectionParameterTypeFactory {
   public static final ArrayParameterTypeFactory INSTANCE = new ArrayParameterTypeFactory();

   protected boolean matchType(@NotNull Type var1, @NotNull Class<?> var2) {
      Type var3 = Classes.arrayComponentType(var1);
      return var3 != null;
   }

   protected Type getElementType(@NotNull Type var1) {
      return Classes.arrayComponentType(var1);
   }

   protected Object convert(List<Object> var1, Type var2) {
      Class var3 = Classes.getRawType(var2);
      Object var4 = Array.newInstance(var3, var1.size());

      for(int var5 = 0; var5 < var1.size(); ++var5) {
         Array.set(var4, var5, var1.get(var5));
      }

      return var4;
   }
}
