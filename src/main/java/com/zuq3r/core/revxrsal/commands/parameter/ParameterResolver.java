package com.zuq3r.core.revxrsal.commands.parameter;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;

public final class ParameterResolver<A extends CommandActor, T> {
   private final Object resolver;

   private ParameterResolver(Object var1) {
      if (var1 instanceof ParameterType && var1 instanceof ContextParameter) {
         throw new IllegalArgumentException("A ParameterResolver cannot wrap an object that is both a ParameterType and a ContextParameter.");
      } else if (!(var1 instanceof ParameterType) && !(var1 instanceof ContextParameter)) {
         throw new IllegalArgumentException("A ParameterResolver cannot wrap an object that is not a ParameterType or a ContextParameter.");
      } else {
         this.resolver = var1;
      }
   }

   public static <A extends CommandActor, T> @NotNull ParameterResolver<A, T> parameterType(@NotNull ParameterType<A, T> var0) {
      return new ParameterResolver<A, T>(var0);
   }

   public static <A extends CommandActor, T> @NotNull ParameterResolver<A, T> contextParameter(@NotNull ContextParameter<A, T> var0) {
      return new ParameterResolver<A, T>(var0);
   }

   public boolean consumesInput() {
      return this.isParameterType();
   }

   public boolean isParameterType() {
      return this.resolver instanceof ParameterType;
   }

   public boolean isContextParameter() {
      return this.resolver instanceof ContextParameter;
   }

   public @NotNull ParameterType<A, T> requireParameterType() {
      return this.requireParameterType("Expected a ParameterType, received a ContextResolver (resolver: " + this.resolver + ")");
   }

   public @NotNull ParameterType<A, T> requireParameterType(Type var1) {
      return this.requireParameterType("Expected a ParameterType, received a ContextResolver (resolver: " + this.resolver + ", type: " + var1 + ")");
   }

   public @NotNull ContextParameter<A, T> requireContextParameter() {
      return this.requireContextParameter("Expected a ContextResolver, received a ParameterType (resolver: " + this.resolver + ")");
   }

   public @NotNull ContextParameter<A, T> requireContextParameter(Type var1) {
      return this.requireContextParameter("Expected a ContextResolver, received a ParameterType (resolver: " + this.resolver + ", type: " + var1 + ")");
   }

   public @NotNull ParameterType<A, T> requireParameterType(@NotNull String var1) {
      if (!this.isParameterType()) {
         throw new IllegalStateException(var1);
      } else {
         return (ParameterType)this.resolver;
      }
   }

   public @NotNull ContextParameter<A, T> requireContextParameter(@NotNull String var1) {
      if (!this.isContextParameter()) {
         throw new IllegalStateException(var1);
      } else {
         return (ContextParameter)this.resolver;
      }
   }
}
