package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.util.Classes;

public enum OptionalParameterTypeFactory implements ParameterType.Factory<CommandActor> {
   INSTANCE;

   public <T> @Nullable ParameterType<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (var4 != Optional.class) {
         return null;
      } else {
         Type var5 = Classes.getFirstGeneric(var1, Object.class);
         ParameterType var6 = var3.resolver(var5, var2).requireParameterType();
         return (var1x, var2x) -> Optional.of(var6.parse(var1x, var2x));
      }
   }
}
