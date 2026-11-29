package com.zuq3r.core.revxrsal.commands.reflect;

import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.reflect.ktx.KotlinConstants;

final class DefaultMethodCallerFactory implements MethodCallerFactory {
   public static final DefaultMethodCallerFactory INSTANCE = new DefaultMethodCallerFactory();

   public @NotNull MethodCaller createFor(@NotNull Method var1) throws Throwable {
      return KotlinConstants.isKotlinClass(var1.getDeclaringClass()) ? MethodCallerFactory.kotlinFunctions().createFor(var1) : MethodCallerFactory.methodHandles().createFor(var1);
   }
}
