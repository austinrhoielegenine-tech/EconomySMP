package com.zuq3r.core.revxrsal.commands.parameter;

import java.util.Comparator;
import java.util.Objects;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public final class PrioritySpec {
   private static final PrioritySpec DEFAULT = new PrioritySpec((var0, var1) -> 0);
   private static final PrioritySpec LOWEST = new PrioritySpec((var0, var1) -> var0.getClass() == var1.getClass() ? 0 : 1);
   private static final PrioritySpec HIGHEST = new PrioritySpec((var0, var1) -> var0.getClass() == var1.getClass() ? 0 : -1);
   private final Comparator<ParameterType<?, ?>> comparator;

   public PrioritySpec(Comparator<ParameterType<?, ?>> var1) {
      this.comparator = var1;
   }

   @Contract("-> new")
   public static @NotNull Builder builder() {
      return new Builder();
   }

   public static @NotNull PrioritySpec lowest() {
      return LOWEST;
   }

   public static @NotNull PrioritySpec highest() {
      return HIGHEST;
   }

   public static @NotNull PrioritySpec defaultPriority() {
      return DEFAULT;
   }

   @Contract(
      pure = true,
      value = "-> new"
   )
   public @NotNull Builder toBuilder() {
      return new Builder(this.comparator);
   }

   public Comparator<ParameterType<?, ?>> comparator() {
      return this.comparator;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         PrioritySpec var2 = (PrioritySpec)var1;
         return Objects.equals(this.comparator, var2.comparator);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.comparator});
   }

   public String toString() {
      return "PrioritySpec[comparator=" + this.comparator + ']';
   }

   public static class Builder {
      private Comparator<ParameterType<?, ?>> comparator;

      public Builder() {
         this((var0, var1) -> 0);
      }

      public Builder(Comparator<ParameterType<?, ?>> var1) {
         this.comparator = var1;
      }

      public @NotNull Builder addComparator(@NotNull Comparator<ParameterType<?, ?>> var1) {
         this.comparator = var1.thenComparing(this.comparator);
         return this;
      }

      public @NotNull Builder higherThan(Class<? extends ParameterType<?, ?>> var1) {
         Comparator var2 = (var1x, var2x) -> {
            if (var1.isAssignableFrom(var2x.getClass())) {
               return -1;
            } else {
               return var1.isAssignableFrom(var1x.getClass()) ? 1 : 0;
            }
         };
         return this.addComparator(var2);
      }

      public @NotNull Builder lowerThan(Class<? extends ParameterType<?, ?>> var1) {
         Comparator var2 = (var1x, var2x) -> {
            if (var1.isAssignableFrom(var2x.getClass())) {
               return 1;
            } else {
               return var1.isAssignableFrom(var1x.getClass()) ? -1 : 0;
            }
         };
         return this.addComparator(var2);
      }

      @Contract(
         value = "-> new",
         pure = true
      )
      public @NotNull PrioritySpec build() {
         return new PrioritySpec(this.comparator);
      }
   }
}
