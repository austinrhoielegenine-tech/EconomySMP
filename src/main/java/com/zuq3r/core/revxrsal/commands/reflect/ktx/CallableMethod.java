package com.zuq3r.core.revxrsal.commands.reflect.ktx;

import java.lang.reflect.Method;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;

public final class CallableMethod {
   private final @NotNull Method method;
   private final @NotNull MethodCaller caller;

   public CallableMethod(@NotNull Method var1, @NotNull MethodCaller var2) {
      this.method = var1;
      this.caller = var2;
   }

   public @NotNull Method method() {
      return this.method;
   }

   public @NotNull MethodCaller caller() {
      return this.caller;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         CallableMethod var2 = (CallableMethod)var1;
         return Objects.equals(this.method, var2.method) && Objects.equals(this.caller, var2.caller);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.method, this.caller});
   }

   public String toString() {
      return "CallableMethod[method=" + this.method + ", caller=" + this.caller + ']';
   }
}
