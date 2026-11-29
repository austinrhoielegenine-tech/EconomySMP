package com.zuq3r.core.revxrsal.commands.brigadier;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;
import com.zuq3r.core.revxrsal.commands.util.Permutations;
import com.zuq3r.core.revxrsal.commands.util.Strings;

public final class BrigadierParser<S, A extends CommandActor> {
   private final @NotNull BrigadierConverter<A, S> converter;

   public BrigadierParser(@NotNull BrigadierConverter<A, S> var1) {
      this.converter = var1;
   }

   public static <S> void addChild(CommandNode<S> var0, CommandNode<S> var1) {
      if (var1 instanceof RootCommandNode) {
         throw new UnsupportedOperationException("Cannot add a RootCommandNode as a child to any other CommandNode");
      } else {
         CommandNode var2 = (CommandNode)Nodes.getChildren(var0).get(var1.getName());
         if (var2 != null) {
            if (var1.getCommand() != null) {
               Nodes.setCommand(var2, var1.getCommand());
            }

            Nodes.setRequirement(var2, var2.getRequirement().or(var1.getRequirement()));

            for(CommandNode var4 : var1.getChildren()) {
               addChild(var2, var4);
            }
         } else {
            Nodes.getChildren(var0).put(var1.getName(), var1);
            if (var1 instanceof LiteralCommandNode) {
               Map var5 = Nodes.getLiterals(var0);
               if (var5 != null) {
                  var5.put(var1.getName(), (LiteralCommandNode)var1);
               } else {
                  Nodes.setHasLiterals(var0, true);
               }
            } else if (var1 instanceof ArgumentCommandNode) {
               Nodes.getArguments(var0).put(var1.getName(), (ArgumentCommandNode)var1);
            }
         }

      }
   }

   @NotNull
   public LiteralCommandNode<S> createNode(@NotNull ExecutableCommand<A> var1) {
      BNode var2 = BNode.literal(var1.firstNode().name());
      var2.requires(this.createRequirement(var1.permission(), var1.lamp()));
      BNode var3 = var2;
      List var4 = var1.nodes();

      for(int var5 = 1; var5 < var4.size(); ++var5) {
         com.zuq3r.core.revxrsal.commands.node.CommandNode var6 = (com.zuq3r.core.revxrsal.commands.node.CommandNode)var4.get(var5);
         BNode var7;
         if (var6.isLiteral()) {
            var7 = BNode.literal(var6.name());
            var7.requires(this.createRequirement(var1.permission(), var1.lamp()));
         } else {
            if (!(var6 instanceof ParameterNode)) {
               throw new UnsupportedOperationException();
            }

            ParameterNode var8 = (ParameterNode)var6;
            if (var8.isSwitch() || var8.isFlag()) {
               break;
            }

            var7 = BNode.of(this.ofParameter(var8));
            if (var8.isOptional()) {
               var3.executes(this.createAction(var1));
            }
         }

         var3.then(var7);
         var3 = var7;
      }

      if (!var1.containsFlags()) {
         var3.executes(this.createAction(var1));
         return (LiteralCommandNode)var2.asBrigadierNode();
      } else {
         List var14 = Collections.filter(var1.parameters().values(), (var0) -> var0.isFlag() || var0.isSwitch());
         if (var1.flagCount() > 4) {
            ArrayList var16 = new ArrayList();

            for(ParameterNode var22 : var14) {
               if (var22.isSwitch()) {
                  BNode var24 = this.ofSwitch(var22);
                  var16.forEach((var3x) -> {
                     var3x.then(var24);
                     var3x.executes(this.createAction(var1));
                  });
                  var3.then(var24);
                  var3.executes(this.createAction(var1));
                  var16.add(var24);
               } else if (var22.isFlag()) {
                  BNode var25 = this.ofFlag(var22);
                  var16.forEach((var1x) -> var1x.then(var25));
                  if (var22.isOptional()) {
                     if (var16.isEmpty()) {
                        var3.executes(this.createAction(var1));
                     } else {
                        var16.forEach((var2x) -> var2x.executes(this.createAction(var1)));
                     }
                  }

                  var3.then(var25);
                  var16.add(var25.nextChild());
                  if (var22.isRequired()) {
                     var3 = var25.nextChild();
                  }
               }
            }

            if (!var16.isEmpty()) {
               var16.forEach((var2x) -> var2x.executes(this.createAction(var1)));
            } else {
               var3.executes(this.createAction(var1));
            }

            return (LiteralCommandNode)var2.asBrigadierNode();
         } else {
            ArrayList var15 = new ArrayList();

            for(List var20 : Permutations.generatePermutations(var14)) {
               RootCommandNode var9 = new RootCommandNode();
               var15.add(var9);
               BNode var10 = BNode.of(var9);

               for(ParameterNode var12 : var20) {
                  if (var12.isSwitch()) {
                     BNode var13 = this.ofSwitch(var12);
                     var10.then(var13);
                     var10.executes(this.createAction(var1));
                     var10 = var13;
                  } else {
                     BNode var27 = this.ofFlag(var12);
                     var10.then(var27);
                     if (var12.isOptional()) {
                        var10.executes(this.createAction(var1));
                     }

                     var10 = var27.nextChild();
                  }
               }

               var10.executes(this.createAction(var1));
            }

            for(RootCommandNode var21 : var15) {
               for(CommandNode var26 : var21.getChildren()) {
                  var3.then(var26);
               }
            }

            if (var14.stream().allMatch((var0) -> var0.isSwitch() || var0.isOptional())) {
               var3.executes(this.createAction(var1));
            }

            return (LiteralCommandNode)var2.asBrigadierNode();
         }
      }
   }

   private <T> @NotNull ArgumentCommandNode<S, T> ofParameter(ParameterNode<A, T> var1) {
      RequiredArgumentBuilder var2 = RequiredArgumentBuilder.argument(var1.name(), this.converter.getArgumentType(var1));
      return ((RequiredArgumentBuilder)var2.suggests(this.createSuggestionProvider(var1)).requires(this.createRequirement(var1.permission(), var1.lamp()))).build();
   }

   private <T> BNode<S> ofFlag(ParameterNode<A, T> var1) {
      ArgumentCommandNode var2 = this.ofParameter(var1);
      return BNode.literal("--" + var1.flagName()).then(var2);
   }

   private @NotNull BNode<S> ofSwitch(@NotNull ParameterNode<A, ?> var1) {
      return BNode.<S>literal("--" + var1.switchName()).requires(this.createRequirement(var1.permission(), var1.lamp())).executes(this.createAction(var1.lamp()));
   }

   public @NotNull Predicate<S> createRequirement(@NotNull CommandPermission<A> var1, @NotNull Lamp<A> var2) {
      return var1 == CommandPermission.alwaysTrue() ? (var0) -> true : (var3) -> {
         CommandActor var4 = this.converter.createActor(var3, var2);
         return var1.isExecutableBy(var4);
      };
   }

   public @NotNull Command<S> createAction(@NotNull Lamp<A> var1) {
      return (var2) -> {
         MutableStringStream var3 = StringStream.createMutable(var2.getInput());
         if (var3.peekUnquotedString().contains(":")) {
            var3 = StringStream.createMutable(Strings.stripNamespace(var2.getInput()));
         }

         CommandActor var4 = this.converter.createActor(var2.getSource(), var1);
         var1.dispatch(var4, (StringStream)var3);
         return 1;
      };
   }

   public @NotNull Command<S> createAction(@NotNull ExecutableCommand<A> var1) {
      return (var2) -> {
         MutableStringStream var3 = StringStream.createMutable(var2.getInput());
         if (var3.peekUnquotedString().contains(":")) {
            var3 = StringStream.createMutable(Strings.stripNamespace(var2.getInput()));
         }

         CommandActor var4 = this.converter.createActor(var2.getSource(), var1.lamp());
         var1.execute(var4, var3);
         return 1;
      };
   }

   public @Nullable SuggestionProvider<S> createSuggestionProvider(@NotNull ParameterNode<A, ?> var1) {
      return BrigadierAdapter.createSuggestionProvider(var1, this.converter);
   }
}
