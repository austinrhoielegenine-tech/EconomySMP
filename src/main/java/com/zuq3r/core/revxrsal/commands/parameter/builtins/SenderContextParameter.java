package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ContextParameter;
import com.zuq3r.core.revxrsal.commands.process.SenderResolver;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class SenderContextParameter<A extends CommandActor, T> implements ContextParameter<A, T> {
   private final SenderResolver<A> resolver;

   public SenderContextParameter(SenderResolver<A> var1) {
      this.resolver = var1;
   }

   public T resolve(@NotNull CommandParameter var1, @NotNull ExecutionContext<A> var2) {
      CommandActor var3 = var2.actor();
      Object var4 = this.resolver.getSender(var1.type(), var3, var2.command());
      Preconditions.notNull(var4, "SenderResolver#getSender()");
      return (T)var4;
   }

   public SenderResolver<A> resolver() {
      return this.resolver;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         SenderContextParameter var2 = (SenderContextParameter)var1;
         return Objects.equals(this.resolver, var2.resolver);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.resolver});
   }

   public String toString() {
      return "SenderContextParameter[resolver=" + this.resolver + ']';
   }
}
