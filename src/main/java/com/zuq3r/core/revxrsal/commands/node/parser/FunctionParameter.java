package com.zuq3r.core.revxrsal.commands.node.parser;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Default;
import com.zuq3r.core.revxrsal.commands.annotation.Length;
import com.zuq3r.core.revxrsal.commands.annotation.Sized;
import com.zuq3r.core.revxrsal.commands.annotation.Switch;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;

final class FunctionParameter implements CommandParameter {
   private final @NotNull Parameter parameter;
   private final @NotNull String name;
   private final @NotNull AnnotationList annotations;
   private final int methodIndex;

   FunctionParameter(@NotNull Parameter var1, @NotNull String var2, @NotNull AnnotationList var3, int var4) {
      this.parameter = var1;
      this.name = var2;
      this.annotations = var3;
      this.methodIndex = var4;
   }

   public boolean isLastInMethod() {
      return this.method().getParameterCount() == this.methodIndex + 1;
   }

   public @NotNull Method method() {
      return (Method)this.parameter.getDeclaringExecutable();
   }

   public @NotNull Class<?> type() {
      return this.parameter.getType();
   }

   public @NotNull Type fullType() {
      return this.parameter.getParameterizedType();
   }

   public @NotNull List<Type> generics() {
      Type var1 = this.parameter.getParameterizedType();
      return var1 instanceof ParameterizedType ? Arrays.asList(((ParameterizedType)var1).getActualTypeArguments()) : Collections.emptyList();
   }

   public boolean isOptional() {
      if (this.type() == Optional.class) {
         return true;
      } else if (!this.annotations.contains(com.zuq3r.core.revxrsal.commands.annotation.Optional.class) && !this.annotations.contains(Default.class) && !this.annotations.contains(Switch.class)) {
         Sized var1 = (Sized)this.annotations.get(Sized.class);
         if (var1 != null) {
            return var1.min() == 0;
         } else {
            Length var2 = (Length)this.annotations.get(Length.class);
            if (var2 != null) {
               return var2.min() == 0;
            } else {
               return false;
            }
         }
      } else {
         return true;
      }
   }

   public @NotNull Parameter parameter() {
      return this.parameter;
   }

   public @NotNull String name() {
      return this.name;
   }

   public @NotNull AnnotationList annotations() {
      return this.annotations;
   }

   public int methodIndex() {
      return this.methodIndex;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         FunctionParameter var2 = (FunctionParameter)var1;
         return Objects.equals(this.parameter, var2.parameter) && Objects.equals(this.name, var2.name) && Objects.equals(this.annotations, var2.annotations) && this.methodIndex == var2.methodIndex;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.parameter, this.name, this.annotations, this.methodIndex});
   }

   public String toString() {
      return "FunctionParameter[parameter=" + this.parameter + ", name=" + this.name + ", annotations=" + this.annotations + ", methodIndex=" + this.methodIndex + ']';
   }
}
