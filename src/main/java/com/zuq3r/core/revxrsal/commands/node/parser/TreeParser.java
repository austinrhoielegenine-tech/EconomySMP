package com.zuq3r.core.revxrsal.commands.node.parser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Flag;
import com.zuq3r.core.revxrsal.commands.annotation.NotSender;
import com.zuq3r.core.revxrsal.commands.annotation.Single;
import com.zuq3r.core.revxrsal.commands.annotation.Switch;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterResolver;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.StringParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.SenderContextParameter;
import com.zuq3r.core.revxrsal.commands.process.SenderResolver;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.stream.token.LiteralToken;
import com.zuq3r.core.revxrsal.commands.stream.token.ParameterToken;
import com.zuq3r.core.revxrsal.commands.stream.token.Token;
import com.zuq3r.core.revxrsal.commands.stream.token.TokenParser;

public final class TreeParser<A extends CommandActor> {
   private final LinkedList<MutableCommandNode<A>> nodes = new LinkedList();
   private final @NotNull CommandFunction fn;
   private final Lamp<A> lamp;
   private final Map<String, CommandParameter> methodParameters;
   private final Set<String> usedLongNames = new HashSet();
   private final Set<Character> usedShortNames = new HashSet();
   private boolean requireOptionals;
   private boolean requireFlags;

   private TreeParser(@NotNull CommandFunction var1, @NotNull Lamp<A> var2) {
      this.fn = var1;
      this.methodParameters = new LinkedHashMap(var1.parametersByName());
      this.lamp = var2;
   }

   public static <A extends CommandActor> @NotNull ExecutableCommand<A> parse(@NotNull CommandFunction var0, @NotNull Lamp<A> var1, @NotNull MutableStringStream var2) {
      TreeParser var3 = new TreeParser(var0, var1);
      return var3.parse(var2);
   }

   private Execution<A> parse(@NotNull MutableStringStream var1) {
      ReflectionAction var2 = new ReflectionAction(this.fn);
      this.checkNotEmpty(var1);

      while(var1.hasRemaining()) {
         if (var1.peek() == ' ') {
            var1.moveForward();
         }

         Token var3 = TokenParser.parseNextToken(var1);
         MutableCommandNode var4 = this.generateNode(var3);
         if (this.isOptional(var4)) {
            var4.setAction(var2);
         }

         this.checkOrder(var4, var1);
         this.pushNode(var4);
      }

      if (!this.methodParameters.isEmpty()) {
         ArrayList var7 = new ArrayList();

         for(CommandParameter var5 : this.methodParameters.values()) {
            if (!this.addSenderIfFirst(var5, var2)) {
               ParameterResolver var6 = this.lamp.resolver(var5);
               if (var6.isParameterType()) {
                  var7.add(var5);
               } else if (var6.isContextParameter()) {
                  var2.addContextParameter(var5, var6.requireContextParameter());
               }
            }
         }

         for(CommandParameter var12 : var7) {
            MutableParameterNode var15 = this.createParameterNode(var12);
            if (this.isOptional(var15)) {
               var15.setAction(var2);
            }

            this.checkOrder(var15, var1);
            this.pushNode(var15);
         }
      }

      MutableCommandNode var8 = (MutableCommandNode)this.nodes.getLast();
      var8.setLast(true);
      var8.setAction(var2);
      if (this.isParameter(var8)) {
         this.setIfGreedy(this.p(var8));
      }

      ArrayList var11 = new ArrayList();

      for(MutableCommandNode var16 : this.nodes) {
         if (this.isParameter(var16) && this.p(var16).type().isGreedy() && !var16.isLast()) {
            throw new IllegalArgumentException("Found a greedy parameter (" + var16.getName() + ") in the middle of the command. Greedy parameters can only come at the end of the command.");
         }

         var11.add(var16.toNode());
      }

      Execution var14 = new Execution(this.fn, var11);
      var14.forEach((var2x) -> {
         ((BaseCommandNode)var2x).setCommand(var14);
         ((BaseCommandNode)var2x).setLamp(this.lamp);
      });
      return var14;
   }

   private boolean addSenderIfFirst(CommandParameter var1, ReflectionAction<A> var2) {
      if (var1.methodIndex() == 0 && !var1.hasAnnotation(NotSender.class) && !var1.annotations().any((var0) -> var0.annotationType().isAnnotationPresent(NotSender.ImpliesNotSender.class))) {
         for(SenderResolver var4 : this.lamp.senderResolvers()) {
            if (var4.isSenderType(var1)) {
               SenderContextParameter var5 = new SenderContextParameter(var4);
               var2.addContextParameter(var1, var5);
               return true;
            }
         }
      }

      return false;
   }

   private boolean isGreedy(MutableParameterNode<A, Object> var1) {
      return var1.isLast() && !var1.parameter().annotations().contains(Single.class);
   }

   private void checkOrder(MutableCommandNode<A> var1, @NotNull MutableStringStream var2) {
      if (this.requireOptionals) {
         if (this.isLiteral(var1)) {
            throw new IllegalArgumentException("Found a literal path (" + var1.getName() + ") sitting between optional parameters (full path: " + var2.source() + "). Optional parameters must all come successively at the end of the command");
         }

         if (this.isParameter(var1) && !this.isOptional(var1)) {
            throw new IllegalArgumentException("Found a non-optional parameter (" + var1.getName() + ") sitting between optional parameters (full path: " + var2.source() + "). Optional parameters must all come successively at the end of the command");
         }
      }

      if (this.requireFlags) {
         if (this.isLiteral(var1)) {
            throw new IllegalArgumentException("Found a literal path (" + var1.getName() + ") sitting between flag/switch parameters (full path: " + var2.source() + "). Flags and switches must all come successively at the end of the command");
         }

         if (this.isParameter(var1) && !this.isFlagOrSwitch(var1)) {
            throw new IllegalArgumentException("Found a non-flag parameter (" + var1.getName() + ") sitting between flags/switches parameters (full path: " + var2.source() + "). Flags and switches must all come successively at the end of the command");
         }
      }

   }

   private void checkNotEmpty(StringStream var1) {
      if (var1.hasFinished()) {
         if (var1.source().isEmpty()) {
            throw new IllegalStateException("The input is empty");
         } else {
            throw new IllegalStateException("The input has already been consumed. Called parse() twice?");
         }
      }
   }

   private void pushNode(MutableCommandNode<A> var1) {
      if (this.nodes.isEmpty() && !this.isLiteral(var1)) {
         throw new IllegalArgumentException("First node must be a literal.");
      } else {
         this.validateFlagName(var1);
         this.nodes.addLast(var1);
      }
   }

   private void validateFlagName(MutableCommandNode<A> var1) {
      if (var1 instanceof MutableParameterNode) {
         MutableParameterNode var2 = (MutableParameterNode)var1;
         Switch var3 = (Switch)var2.parameter().getAnnotation(Switch.class);
         Flag var4 = (Flag)var2.parameter().getAnnotation(Flag.class);
         if (var4 != null) {
            this.validate(var1, var4.value(), var4.shorthand());
         }

         if (var3 != null) {
            this.validate(var1, var3.value(), var3.shorthand());
         }

      }
   }

   private void validate(MutableCommandNode<A> var1, String var2, char var3) {
      String var4 = var2.isEmpty() ? var1.getName() : var2;
      Character var5 = var3 == 0 ? var4.charAt(0) : var3;
      if (!this.usedLongNames.add(var4)) {
         throw new IllegalArgumentException("Duplicate flag name: " + var2);
      } else if (!this.usedShortNames.add(var5)) {
         throw new IllegalArgumentException("Duplicate flag shorthand name: " + var5);
      }
   }

   private MutableCommandNode<A> generateNode(@NotNull Token var1) {
      if (var1 instanceof LiteralToken) {
         return this.createLiteralNode((LiteralToken)var1);
      } else if (var1 instanceof ParameterToken) {
         return this.createParameterNode((ParameterToken)var1);
      } else {
         throw new IllegalArgumentException("Don't know how to deal with token: " + var1);
      }
   }

   private @NotNull MutableLiteralNode<A> createLiteralNode(@NotNull LiteralToken var1) {
      return new MutableLiteralNode<A>(var1.value());
   }

   private boolean isParameter(@NotNull MutableCommandNode<A> var1) {
      return var1 instanceof MutableParameterNode;
   }

   private boolean isLiteral(@NotNull MutableCommandNode<A> var1) {
      return var1 instanceof MutableLiteralNode;
   }

   private boolean isOptional(MutableCommandNode<A> var1) {
      return var1 instanceof MutableParameterNode && ((MutableParameterNode)var1).isOptional();
   }

   private boolean isFlagOrSwitch(MutableCommandNode<A> var1) {
      return var1 instanceof MutableParameterNode && (((MutableParameterNode)var1).parameter().hasAnnotation(Switch.class) || ((MutableParameterNode)var1).parameter().hasAnnotation(Flag.class));
   }

   private MutableParameterNode<A, Object> p(@NotNull MutableCommandNode<A> var1) {
      return (MutableParameterNode)var1;
   }

   private @NotNull CommandParameter popParameter(@NotNull String var1) {
      CommandParameter var2 = (CommandParameter)this.methodParameters.remove(var1);
      return var2;
   }

   private MutableParameterNode<A, Object> createParameterNode(ParameterToken var1) {
      CommandParameter var2 = this.popParameter(var1.name());
      return this.createParameterNode(var2);
   }

   private MutableParameterNode<A, Object> createParameterNode(CommandParameter var1) {
      ParameterType var2 = this.lamp.resolver(var1).requireParameterType(var1.fullType());
      MutableParameterNode var3 = new MutableParameterNode(var1.name());
      var3.setType(var2);
      var3.setParameter(var1);
      if (var1.isOptional()) {
         var3.setOptional(true);
         this.requireOptionals = true;
      }

      if (var1.hasAnnotation(Flag.class) || var1.hasAnnotation(Switch.class)) {
         this.requireFlags = true;
      }

      var3.setPermission(this.lamp.createPermission(var1.annotations()));
      this.setSuggestions(var3);
      return var3;
   }

   private void setSuggestions(MutableParameterNode<A, Object> var1) {
      SuggestionProvider var2 = this.lamp.suggestionProvider(var1.parameter());
      if (var2 != SuggestionProvider.empty()) {
         var1.setSuggestions(var2);
      }

   }

   private void setIfGreedy(@NotNull MutableParameterNode<A, Object> var1) {
      if (this.isGreedy(var1) && var1.type().equals(StringParameterType.single()) && !var1.parameter().hasAnnotation(Flag.class)) {
         var1.setType(StringParameterType.greedy());
      }

   }
}
