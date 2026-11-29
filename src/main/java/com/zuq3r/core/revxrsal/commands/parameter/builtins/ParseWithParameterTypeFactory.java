package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.ParseWith;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.parameter.BaseParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.util.InstanceCreator;

public enum ParseWithParameterTypeFactory implements ParameterType.Factory<CommandActor> {
   INSTANCE;

   public <T> @Nullable ParameterType<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      ParseWith var4 = (ParseWith)var2.get(ParseWith.class);
      if (var4 == null) {
         return null;
      } else {
         BaseParameterType var5 = (BaseParameterType)InstanceCreator.create(var4.value());
         if (var5 instanceof ParameterType) {
            ParameterType var7 = (ParameterType)var5;
            return var7;
         } else if (var5 instanceof ParameterType.Factory) {
            ParameterType.Factory var6 = (ParameterType.Factory)var5;
            return var6.create(var1, var2, var3);
         } else {
            throw new IllegalArgumentException("Don't know how to create a ParameterType from " + var5);
         }
      }
   }
}
