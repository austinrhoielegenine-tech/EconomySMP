package com.zuq3r.core.revxrsal.commands.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;

public final class StackTraceSanitizer {
   private static final StackTraceSanitizer DEFAULT_SANITIZER = builder().ignoreClasses(Lamp.class).ignoreClasses(MethodHandles.class, MethodHandle.class).ignorePackage(MethodCaller.class.getPackage()).build();
   private static final StackTraceSanitizer EMPTY = new StackTraceSanitizer(java.util.Collections.emptyList());
   private final @Unmodifiable List<Predicate<StackTraceElement>> filters;

   private StackTraceSanitizer(@Unmodifiable List<Predicate<StackTraceElement>> var1) {
      this.filters = var1;
   }

   @Contract(
      pure = true
   )
   public static @NotNull StackTraceSanitizer defaultSanitizer() {
      return DEFAULT_SANITIZER;
   }

   @Contract(
      pure = true
   )
   public static @NotNull StackTraceSanitizer none() {
      return EMPTY;
   }

   @Contract("-> new")
   public static @NotNull Builder builder() {
      return new Builder();
   }

   public void sanitize(@NotNull Throwable var1) {
      if (!this.filters.isEmpty()) {
         if (var1.getCause() != null) {
            this.sanitize(var1.getCause());
         }

         ArrayList var2 = new ArrayList();
         java.util.Collections.addAll(var2, var1.getStackTrace());
         int var3 = var2.size();

         for(int var4 = 0; var4 < var2.size(); ++var4) {
            StackTraceElement var5 = (StackTraceElement)var2.get(var4);
            if (this.filters.stream().anyMatch((var1x) -> var1x.test(var5))) {
               var3 = var4;
               break;
            }
         }

         var2.subList(var3, var2.size()).clear();
         var1.setStackTrace((StackTraceElement[])var2.toArray(new StackTraceElement[0]));
      }
   }

   public static class Builder {
      private final List<Predicate<StackTraceElement>> filters = new ArrayList();

      public Builder ignoreClasses(Class<?>... var1) {
         for(Class var5 : var1) {
            this.filters.add((Predicate)(var1x) -> var1x.getClassName().equals(var5.getName()));
         }

         return this;
      }

      public Builder ignorePackage(@NotNull String var1) {
         this.filters.add((Predicate)(var1x) -> var1x.getClassName().startsWith(var1));
         return this;
      }

      public Builder ignorePackage(@NotNull Package var1) {
         this.filters.add((Predicate)(var1x) -> var1x.getClassName().startsWith(var1.getName()));
         return this;
      }

      public Builder ignoreMethod(@NotNull String var1) {
         this.filters.add((Predicate)(var1x) -> var1x.getMethodName().equals(var1));
         return this;
      }

      public Builder ignoreNativeMethods() {
         this.filters.add(StackTraceElement::isNativeMethod);
         return this;
      }

      public StackTraceSanitizer build() {
         return new StackTraceSanitizer(Collections.copyList(this.filters));
      }
   }
}
