package com.zuq3r.core.revxrsal.commands.node.parser;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.InputParseException;
import com.zuq3r.core.revxrsal.commands.exception.UnknownParameterException;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.node.MutableExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.reflect.ktx.KotlinConstants;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;
import com.zuq3r.core.revxrsal.commands.util.Strings;

final class FlagParser<A extends CommandActor> {
   private final MutableExecutionContext<A> context;
   private final List<ParameterNode<A, Object>> parametersLeft;
   private final MutableStringStream input;
   private final List<Strings.StringRange> rangesToRemove = new ArrayList();
   private Throwable error;
   private ErrorContext<A> errorContext;

   public FlagParser(MutableExecutionContext<A> var1, MutableStringStream var2) {
      this.context = var1;
      this.parametersLeft = Collections.<ParameterNode<A, Object>>filter(var1.command().parameters().values(), (var0) -> var0.isSwitch() || var0.isFlag());
      this.input = var2;
   }

   public boolean tryParse() {
      try {
         while(this.input.hasRemaining()) {
            int var1 = this.input.position();
            if (this.input.peek() == ' ') {
               this.input.skipWhitespace();
            }

            String var2 = this.input.peekUnquotedString();
            if (var2.startsWith("--")) {
               String var12 = var2.substring("--".length());
               ParameterNode var14 = this.removeParameterNamed(var12);
               this.input.readUnquotedString();
               this.parseNext(this.context, var14);
               int var15 = this.input.position();
               this.rangesToRemove.add(new Strings.StringRange(var1, var15));
            } else if (!var2.startsWith("-")) {
               this.input.moveForward(var2.length());
            } else {
               this.input.readUnquotedString();
               char[] var3 = var2.substring("-".length()).toCharArray();

               for(char var7 : var3) {
                  ParameterNode var8 = this.removeParameterWithShorthand(var7);
                  this.parseNext(this.context, var8);
               }

               int var13 = this.input.position();
               this.rangesToRemove.add(new Strings.StringRange(var1, var13));
            }
         }

         for(ParameterNode var11 : this.parametersLeft) {
            if (var11.isSwitch()) {
               if (!KotlinConstants.isKotlinClass(var11.command().function().method().getDeclaringClass())) {
                  this.context.addResolvedArgument(var11.name(), false);
               }
            } else if (var11.isFlag()) {
               this.parseFlag(this.context, var11, StringStream.createMutable(""));
            }
         }

         return true;
      } catch (Throwable var9) {
         this.error = var9;
         return false;
      }
   }

   private void parseNext(MutableExecutionContext<A> var1, ParameterNode<A, Object> var2) {
      if (var2.isSwitch()) {
         var1.addResolvedArgument(var2.name(), true);
      } else {
         if (this.input.hasFinished() || this.input.peek() != ' ') {
            throw new InputParseException(InputParseException.Cause.EXPECTED_WHITESPACE);
         }

         this.input.skipWhitespace();
         this.parseFlag(var1, var2, this.input);
      }

   }

   private <T> void parseFlag(MutableExecutionContext<A> var1, ParameterNode<A, T> var2, MutableStringStream var3) {
      try {
         Object var4 = var2.parse(var3, var1);
         var1.addResolvedArgument(var2.name(), var4);
      } catch (Throwable var5) {
         this.errorContext = ErrorContext.<A>parsingParameter(var1, var2, var3);
         throw var5;
      }
   }

   private @NotNull ParameterNode<A, Object> removeParameterWithShorthand(char var1) {
      Iterator var2 = this.parametersLeft.iterator();

      while(var2.hasNext()) {
         ParameterNode var3 = (ParameterNode)var2.next();
         Character var4 = var3.shorthand();
         if (var4 != null && var4 == var1) {
            var2.remove();
            return var3;
         }
      }

      this.errorContext = ErrorContext.<A>unknownParameter(this.context);
      throw new UnknownParameterException(Character.toString(var1), true);
   }

   private @NotNull ParameterNode<A, Object> removeParameterNamed(String var1) {
      Iterator var2 = this.parametersLeft.iterator();

      while(var2.hasNext()) {
         ParameterNode var3 = (ParameterNode)var2.next();
         if (var3.isFlag() && Objects.equals(var3.flagName(), var1)) {
            var2.remove();
            return var3;
         }

         if (var3.isSwitch() && Objects.equals(var3.switchName(), var1)) {
            var2.remove();
            return var3;
         }
      }

      this.errorContext = ErrorContext.<A>unknownParameter(this.context);
      throw new UnknownParameterException(var1, false);
   }

   public @NotNull MutableStringStream strippedInput() {
      String var1 = Strings.removeRanges(this.input.source(), this.rangesToRemove);
      return StringStream.createMutable(var1);
   }

   public ErrorContext<A> errorContext() {
      return this.errorContext;
   }

   public Throwable error() {
      return this.error;
   }
}
