package com.zuq3r.core.revxrsal.commands.reflect;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.revxrsal.commands.annotation.Switch;
import com.zuq3r.core.revxrsal.commands.reflect.ktx.KotlinConstants;
import com.zuq3r.core.revxrsal.commands.reflect.ktx.KotlinFunction;

final class KotlinMethodCallerFactory implements MethodCallerFactory {
   public static final KotlinMethodCallerFactory INSTANCE = new KotlinMethodCallerFactory();

   public @NotNull MethodCaller createFor(@NotNull Method var1) {
      KotlinFunction var2 = KotlinFunction.wrap(var1);
      return (var1x, var2x) -> {
         ArrayList var3 = new ArrayList();
         Collections.addAll(var3, var2x);
         var3.replaceAll((var0) -> var0 == KotlinConstants.ABSENT_VALUE ? null : var0);
         return var2.call(var1x, var3, (var0) -> var0.isAnnotationPresent(Optional.class) || var0.isAnnotationPresent(Switch.class));
      };
   }
}
