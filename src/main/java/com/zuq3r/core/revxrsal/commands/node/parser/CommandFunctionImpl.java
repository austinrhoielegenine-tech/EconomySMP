package com.zuq3r.core.revxrsal.commands.node.parser;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;
import com.zuq3r.core.revxrsal.commands.response.ResponseHandler;
import com.zuq3r.core.revxrsal.commands.util.Strings;

final class CommandFunctionImpl implements CommandFunction {
   private final @NotNull Lamp<?> lamp;
   private final @NotNull Method method;
   private final @Unmodifiable Map<String, CommandParameter> parameters;
   private final @NotNull AnnotationList annotations;
   private final MethodCaller.@NotNull BoundMethodCaller caller;
   private final @NotNull ResponseHandler<?, ?> responseHandler;

   public static @NotNull CommandFunction create(@NotNull Method var0, @NotNull AnnotationList var1, @NotNull Lamp<?> var2, MethodCaller.@NotNull BoundMethodCaller var3) {
      Parameter[] var4 = var0.getParameters();
      Map var5 = new LinkedHashMap(var4.length);

      for(int var6 = 0; var6 < var4.length; ++var6) {
         Parameter var7 = var4[var6];
         AnnotationList var8 = AnnotationList.create(var7).replaceAnnotations(var7, var2.annotationReplacers());
         String var9 = (String)Strings.getOverriddenName(var8).orElseGet(() -> var2.parameterNamingStrategy().getName(var7));
         FunctionParameter var10 = new FunctionParameter(var7, var9, var8, var6);
         var5.put(var10.name(), var10);
      }

      var5 = Collections.unmodifiableMap(var5);
      ResponseHandler var12 = var2.responseHandler(var0.getGenericReturnType(), var1);
      return new CommandFunctionImpl(var2, var0, var5, var1, var3, var12);
   }

   public <A extends CommandActor> Lamp<A> lamp() {
      return this.lamp;
   }

   public @NotNull String name() {
      return this.method.getName();
   }

   public @NotNull AnnotationList annotations() {
      return this.annotations;
   }

   public @NotNull Method method() {
      return this.method;
   }

   public @NotNull @Unmodifiable Map<String, CommandParameter> parametersByName() {
      return this.parameters;
   }

   public @NotNull CommandParameter parameter(String var1) {
      CommandParameter var2 = (CommandParameter)this.parameters.get(var1);
      return var2;
   }

   public MethodCaller.@NotNull BoundMethodCaller caller() {
      return this.caller;
   }

   public <T> T call(Object... var1) {
      return (T)this.caller.call(var1);
   }

   public <T> @NotNull ResponseHandler<?, T> responseHandler() {
      return this.responseHandler;
   }

   public String toString() {
      return "CommandFunction(" + this.method.toGenericString() + ")";
   }

   public CommandFunctionImpl(@NotNull Lamp<?> var1, @NotNull Method var2, Map<String, CommandParameter> var3, @NotNull AnnotationList var4, MethodCaller.@NotNull BoundMethodCaller var5, @NotNull ResponseHandler<?, ?> var6) {
      this.lamp = var1;
      this.method = var2;
      this.parameters = var3;
      this.annotations = var4;
      this.caller = var5;
      this.responseHandler = var6;
   }
}
