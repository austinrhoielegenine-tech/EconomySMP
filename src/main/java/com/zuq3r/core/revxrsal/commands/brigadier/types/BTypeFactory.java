package com.zuq3r.core.revxrsal.commands.brigadier.types;

import com.mojang.brigadier.arguments.ArgumentType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.brigadier.annotations.BType;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.util.InstanceCreator;

enum BTypeFactory implements ArgumentTypeFactory<CommandActor> {
   INSTANCE;

   public @Nullable ArgumentType<?> getArgumentType(@NotNull ParameterNode<CommandActor, ?> var1) {
      BType var2 = (BType)var1.annotations().get(BType.class);
      if (var2 == null) {
         return null;
      } else {
         Object var3 = InstanceCreator.create(var2.value());
         if (var3 instanceof ArgumentTypeFactory) {
            ArgumentTypeFactory var4 = (ArgumentTypeFactory)var3;
            return var4.getArgumentType(var1);
         } else if (var3 instanceof ArgumentType) {
            return (ArgumentType)var3;
         } else {
            throw new IllegalArgumentException("Don't know how to create an ArgumentType from @BType(" + var2.value().getName() + ".class)");
         }
      }
   }
}
