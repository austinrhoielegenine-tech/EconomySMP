package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.lang.reflect.Type;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.Classes;

final class ClassSuggestionProviderFactory<A extends CommandActor> implements SuggestionProvider.Factory<A> {
   private final Class<?> type;
   private final SuggestionProvider<A> provider;
   private final boolean allowSubclasses;

   ClassSuggestionProviderFactory(Class<?> var1, SuggestionProvider<A> var2, boolean var3) {
      this.type = Classes.wrap(var1);
      this.provider = var2;
      this.allowSubclasses = var3;
   }

   public @Nullable SuggestionProvider<A> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3) {
      Class var4 = Classes.wrap(Classes.getRawType(var1));
      if (this.allowSubclasses && this.type.isAssignableFrom(var4)) {
         return this.provider;
      } else {
         return this.type == var4 ? this.provider : null;
      }
   }

   public Class<?> type() {
      return this.type;
   }

   public SuggestionProvider<A> provider() {
      return this.provider;
   }

   public boolean allowSubclasses() {
      return this.allowSubclasses;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         ClassSuggestionProviderFactory var2 = (ClassSuggestionProviderFactory)var1;
         return Objects.equals(this.type, var2.type) && Objects.equals(this.provider, var2.provider) && this.allowSubclasses == var2.allowSubclasses;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.type, this.provider, this.allowSubclasses});
   }

   public String toString() {
      return "ClassSuggestionProviderFactory[type=" + this.type + ", provider=" + this.provider + ", allowSubclasses=" + this.allowSubclasses + ']';
   }
}
