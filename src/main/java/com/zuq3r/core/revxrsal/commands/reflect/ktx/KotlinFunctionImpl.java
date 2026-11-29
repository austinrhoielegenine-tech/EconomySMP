package com.zuq3r.core.revxrsal.commands.reflect.ktx;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;
import com.zuq3r.core.revxrsal.commands.util.Lazy;

final class KotlinFunctionImpl implements KotlinFunction {
   private static final String CONTEXT_PARAMETER_PREFIX = "$this$";
   private final CallableMethod mainMethod;
   private final Supplier<@Nullable CallableMethod> defaultMethod;
   private final @Unmodifiable List<Parameter> parameters;
   private final Supplier<@Unmodifiable Map<String, Parameter>> byName = Lazy.<Map<String, Parameter>>of(() -> {
      HashMap var1 = new HashMap();

      for(Parameter var3 : this.getParameters()) {
         var1.put(var3.getName(), var3);
      }

      return Collections.unmodifiableMap(var1);
   });

   public KotlinFunctionImpl(Method var1) {
      MethodCaller var2 = KotlinSingletons.getCallerForNonDefault(var1);
      this.parameters = Arrays.asList(var1.getParameters());
      this.mainMethod = new CallableMethod(var1, var2);
      this.defaultMethod = Lazy.<CallableMethod>of(() -> DefaultFunctionFinder.findDefaultFunction(var1));
   }

   private static void checkCallableStatic(@Nullable Object var0, @NotNull Method var1) {
      if (var0 == null && !Modifier.isStatic(var1.getModifiers())) {
         throw new IllegalArgumentException("The given method is not static, and no instance was provided. Either mark the function as static with @JvmStatic, or pass the object/companion object value for the instance.");
      }
   }

   public @NotNull CallableMethod getMethod() {
      return this.mainMethod;
   }

   public @Nullable CallableMethod getDefaultSyntheticMethod() {
      return (CallableMethod)this.defaultMethod.get();
   }

   public boolean isSuspend() {
      Parameter var1 = (Parameter)com.zuq3r.core.revxrsal.commands.util.Collections.getOrNull(this.parameters, this.parameters.size() - 1);
      return var1 != null && var1.getType() == KotlinConstants.continuation();
   }

   public <T> T call(@Nullable Object var1, @NotNull List<Object> var2, @NotNull Function<Parameter, Boolean> var3) {
      Map var4 = this.mapArgsToParams((var1x) -> com.zuq3r.core.revxrsal.commands.util.Collections.getOrNull(var2, var1x));
      return (T)this.callByParameters(var1, var4, var3);
   }

   public <T> T callByIndices(@Nullable Object var1, @NotNull Map<Integer, Object> var2, @NotNull Function<Parameter, Boolean> var3) {
      var2.getClass();
      Map var4 = this.mapArgsToParams(var2::get);
      return (T)this.callByParameters(var1, var4, var3);
   }

   public <T> T callByNames(@Nullable Object var1, @NotNull Map<String, Object> var2, @NotNull Function<Parameter, Boolean> var3) {
      return (T)this.callByParameters(var1, com.zuq3r.core.revxrsal.commands.util.Collections.mapKeys(var2, this::getParameter), var3);
   }

   public <T> T callByParameters(@Nullable Object var1, @NotNull Map<Parameter, Object> var2, @NotNull Function<Parameter, Boolean> var3) {
      checkCallableStatic(var1, this.mainMethod.method());
      ArrayList var4 = new ArrayList();
      int var5 = 0;
      ArrayList var6 = new ArrayList(1);
      int var7 = 0;
      boolean var8 = false;
      boolean var9 = false;

      for(Parameter var11 : this.parameters) {
         if (var7 == 0 && var11.getName().startsWith("$this$")) {
            var9 = true;
         }

         if (var7 != 0 && var7 % 32 == 0) {
            var6.add(var5);
            var5 = 0;
         }

         Object var12 = var2.get(var11);
         if (var12 != null) {
            var4.add(var12);
         } else if ((Boolean)var3.apply(var11)) {
            var5 |= 1 << var7 % 32;
            var4.add(KotlinConstants.defaultPrimitiveValue(var11.getType()));
            var8 = true;
         } else {
            if (!var11.isVarArgs()) {
               throw new IllegalArgumentException("No argument provided for a required parameter: " + var11 + ".");
            }

            var4.add(Array.newInstance(var11.getType(), 0));
         }

         ++var7;
      }

      if (!var8) {
         return (T)this.mainMethod.caller().call(var1, var4.toArray());
      } else {
         CallableMethod var13 = (CallableMethod)this.defaultMethod.get();
         if (var13 == null) {
            if (this.mainMethod.method().getParameterCount() == var4.size()) {
               return (T)this.mainMethod.caller().call(var1, var4.toArray());
            } else {
               throw new IllegalArgumentException("Unable to invoke function with default parameters. This may happen because you have an @Optional non-null primitive type (e.g. Int) with no default value using @Default or a Kotlin-default value. It may also occur if you have @Switch with no default value. (@Switch param: Boolean = ...). Either mark it as nullable, add a default value (@Optional param: Type = ...), or use @Default");
            }
         } else {
            var6.add(var5);
            if (var9) {
               var6.set(0, (Integer)var6.get(0) / 2);
            }

            var4.addAll(var6);
            var4.add((Object)null);
            return (T)var13.caller().call(var1, var4.toArray());
         }
      }
   }

   private @NotNull Map<Parameter, Object> mapArgsToParams(@NotNull Function<Integer, Object> var1) {
      HashMap var2 = new HashMap();

      for(int var3 = 0; var3 < this.parameters.size(); ++var3) {
         Parameter var4 = (Parameter)this.parameters.get(var3);
         var2.put(var4, var1.apply(var3));
      }

      return var2;
   }

   public @Unmodifiable @NotNull List<Parameter> getParameters() {
      return this.parameters;
   }

   public @Unmodifiable @NotNull Map<String, Parameter> getParametersByName() {
      return (Map)this.byName.get();
   }

   public @NotNull Parameter getParameter(@NotNull String var1) {
      Parameter var2 = (Parameter)this.getParametersByName().get(var1);
      return var2;
   }

   public @NotNull Parameter getParameter(int var1) {
      return (Parameter)this.parameters.get(var1);
   }
}
