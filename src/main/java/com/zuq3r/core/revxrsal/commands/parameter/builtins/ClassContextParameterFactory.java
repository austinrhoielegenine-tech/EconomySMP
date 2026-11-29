package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.parameter.ContextParameter;
import com.zuq3r.core.revxrsal.commands.util.Classes;

@Internal
public final class ClassContextParameterFactory<A extends CommandActor, T> implements ContextParameter.Factory<A> {
   private final Class<?> type;
   private final ContextParameter<A, T> parameterType;
   private final boolean allowSubclasses;

   public ClassContextParameterFactory(Class<?> var1, ContextParameter<A, T> var2, boolean var3) {
      this.type = Classes.wrap(var1);
      this.parameterType = var2;
      this.allowSubclasses = var3;
   }

   public <L> ContextParameter<A, L> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3) {
      Class var4 = Classes.wrap(Classes.getRawType(var1));
      if (this.allowSubclasses && this.type.isAssignableFrom(var4)) {
         return this.parameterType;
      } else {
         return this.type == var4 ? this.parameterType : null;
      }
   }

   public String toString() {
      return "ClassContextParameterFactory[type=" + this.type + ", parameterType=" + this.parameterType + ", allowSubclasses=" + this.allowSubclasses + ']';
   }

   public Class<?> type() {
      return this.type;
   }

   public ContextParameter<A, T> parameterType() {
      return this.parameterType;
   }

   public boolean allowSubclasses() {
      return this.allowSubclasses;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         ClassContextParameterFactory var2 = (ClassContextParameterFactory)var1;
         return Objects.equals(this.type, var2.type) && Objects.equals(this.parameterType, var2.parameterType) && this.allowSubclasses == var2.allowSubclasses;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.type, this.parameterType, this.allowSubclasses});
   }
}
