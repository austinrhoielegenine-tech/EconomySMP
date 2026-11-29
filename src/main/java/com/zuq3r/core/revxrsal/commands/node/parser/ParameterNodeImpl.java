package com.zuq3r.core.revxrsal.commands.node.parser;

import java.util.Collection;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Default;
import com.zuq3r.core.revxrsal.commands.annotation.Description;
import com.zuq3r.core.revxrsal.commands.annotation.Flag;
import com.zuq3r.core.revxrsal.commands.annotation.Length;
import com.zuq3r.core.revxrsal.commands.annotation.Sized;
import com.zuq3r.core.revxrsal.commands.annotation.Switch;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;
import com.zuq3r.core.revxrsal.commands.exception.MissingArgumentException;
import com.zuq3r.core.revxrsal.commands.exception.NoPermissionException;
import com.zuq3r.core.revxrsal.commands.node.CommandAction;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.reflect.ktx.KotlinConstants;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStreamImpl;
import com.zuq3r.core.revxrsal.commands.util.Classes;

final class ParameterNodeImpl<A extends CommandActor, T> extends BaseCommandNode<A> implements ParameterNode<A, T> {
   private final @NotNull ParameterType<A, T> type;
   private final @NotNull SuggestionProvider<A> suggestions;
   private final @NotNull CommandParameter parameter;
   private final @NotNull CommandPermission<A> permission;
   private final boolean isOptional;
   private final @Nullable Switch switchAnn;
   private final @Nullable Flag flagAnn;

   public ParameterNodeImpl(@NotNull String var1, @Nullable CommandAction<A> var2, boolean var3, @NotNull ParameterType<A, T> var4, @NotNull SuggestionProvider<A> var5, @NotNull CommandParameter var6, @NotNull CommandPermission<A> var7, boolean var8) {
      super(var1, var2, var3);
      this.type = var4;
      this.suggestions = var5;
      this.parameter = var6;
      this.permission = var7;
      this.isOptional = var8;
      this.switchAnn = (Switch)var6.getAnnotation(Switch.class);
      this.flagAnn = (Flag)var6.getAnnotation(Flag.class);
      if (this.isSwitch() && Classes.wrap(this.type()) != Boolean.class) {
         throw new IllegalArgumentException("@Switch can only be used on boolean types!");
      } else if (this.isSwitch() && this.isFlag()) {
         throw new IllegalArgumentException("A parameter cannot have @Switch and @Flag at the same time!");
      }
   }

   private static @Nullable String getDefaultValue(AnnotationList var0) {
      String var1 = (String)var0.map(Default.class, Default::value);
      if (var1 == null) {
         Sized var2 = (Sized)var0.get(Sized.class);
         if (var2 != null) {
            return var2.min() == 0 ? "" : null;
         }

         Length var3 = (Length)var0.get(Length.class);
         if (var3 != null) {
            return var3.min() == 0 ? "" : null;
         }
      }

      return var1;
   }

   public T parse(MutableStringStream var1, ExecutionContext<A> var2) {
      this.checkForPermission(var2);
      if (var1.hasFinished()) {
         if (!this.isOptional()) {
            throw new MissingArgumentException(this, var2.command());
         }

         String var3 = getDefaultValue(this.parameter.annotations());
         if (var3 == null) {
            if (KotlinConstants.isKotlinClass(var2.command().function().method().getDeclaringClass())) {
               return null;
            }

            return (T)KotlinConstants.defaultPrimitiveValue(this.parameter.type());
         }

         ((MutableStringStreamImpl)var1).extend(var3);
      }

      return this.type.parse(var1, var2);
   }

   private void checkForPermission(ExecutionContext<A> var1) {
      if (!this.permission.isExecutableBy(var1.actor())) {
         throw new NoPermissionException(this);
      }
   }

   public int compareTo(@NotNull CommandNode<A> var1) {
      if (var1 instanceof LiteralNodeImpl) {
         return 1;
      } else {
         ParameterNodeImpl var2 = (ParameterNodeImpl)var1;
         if (this.isOptional && !var2.isOptional) {
            return 1;
         } else if (var2.isOptional && !this.isOptional) {
            return -1;
         } else {
            int var3 = this.type.parsePriority().comparator().compare(this.parameterType(), var2.parameterType());
            if (var3 != 0) {
               return var3;
            } else {
               var3 = var2.parameterType().parsePriority().comparator().compare(var2.parameterType(), this.parameterType());
               return var3 == 0 ? 0 : -var3;
            }
         }
      }
   }

   public @NotNull AnnotationList annotations() {
      return this.parameter.annotations();
   }

   public boolean isOptional() {
      return this.isOptional;
   }

   public @NotNull ParameterType<A, T> parameterType() {
      return this.type;
   }

   public @NotNull SuggestionProvider<A> suggestions() {
      return this.suggestions;
   }

   public boolean isGreedy() {
      return this.parameterType().isGreedy();
   }

   public @NotNull CommandParameter parameter() {
      return this.parameter;
   }

   public @NotNull CommandPermission<A> permission() {
      return this.permission;
   }

   public @NotNull Collection<String> complete(@NotNull ExecutionContext<A> var1) {
      return this.suggestions.getSuggestions(var1);
   }

   public <L> @NotNull ParameterNode<A, L> requireParameterNode() {
      return this;
   }

   public @Nullable String description() {
      return (String)this.annotations().map(Description.class, Description::value);
   }

   public @Nullable String switchName() {
      if (this.switchAnn != null) {
         return this.switchAnn.value().isEmpty() ? this.name() : this.switchAnn.value();
      } else {
         return null;
      }
   }

   public @Nullable String flagName() {
      if (this.flagAnn != null) {
         return this.flagAnn.value().isEmpty() ? this.name() : this.flagAnn.value();
      } else {
         return null;
      }
   }

   public Character shorthand() {
      char var1;
      if (this.isFlag()) {
         var1 = this.flagAnn.shorthand();
         if (var1 == 0) {
            var1 = this.flagName().charAt(0);
         }
      } else {
         if (!this.isSwitch()) {
            return null;
         }

         var1 = this.switchAnn.shorthand();
         if (var1 == 0) {
            var1 = this.switchName().charAt(0);
         }
      }

      return var1;
   }

   public @NotNull String representation() {
      if (this.isFlag() || this.isSwitch()) {
         char var1 = (Character)Objects.requireNonNull(this.shorthand(), "shorthand() is null for a flag or switch. This is not supposed to happen!");
         if (this.isSwitch()) {
            return "[--" + this.switchName() + " | -" + var1 + "]";
         }

         if (this.isFlag()) {
            if (this.isOptional()) {
               return "[--" + this.flagName() + " <" + this.name() + "> | -" + var1 + " <" + this.name() + ">]";
            }

            return "<--" + this.flagName() + " <" + this.name() + "> | -" + var1 + " <" + this.name() + ">]";
         }
      }

      return this.isRequired() ? "<" + this.name() + ">" : "[" + this.name() + "]";
   }

   public boolean isSwitch() {
      return this.switchAnn != null;
   }

   public boolean isFlag() {
      return this.flagAnn != null;
   }

   public String toString() {
      return "ParameterNode(name=" + this.name() + ')';
   }
}
