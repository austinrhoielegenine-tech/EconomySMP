package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.CommandNode;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.LiteralNode;
import com.zuq3r.core.revxrsal.commands.node.MutableExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

final class SingleCommandCompleter<A extends CommandActor> {
   private final ExecutableCommand<A> command;
   private final MutableStringStream input;
   private final MutableExecutionContext<A> context;
   private final List<String> suggestions = new ArrayList();
   private int positionBeforeParsing = -1;

   public SingleCommandCompleter(A var1, ExecutableCommand<A> var2, MutableStringStream var3) {
      this.command = var2;
      this.input = var3;
      this.context = ExecutionContext.<A>createMutable(var2, var1, var3.toImmutableView());
   }

   private void rememberPosition() {
      if (this.positionBeforeParsing != -1) {
         throw new IllegalArgumentException("You already have a position remembered that you did not consume.");
      } else {
         this.positionBeforeParsing = this.input.position();
      }
   }

   private String restorePosition() {
      if (this.positionBeforeParsing == -1) {
         throw new IllegalArgumentException("You forgot to call rememberPosition() when trying to restore position.");
      } else {
         int var1 = this.input.position();
         this.input.setPosition(this.positionBeforeParsing);
         this.positionBeforeParsing = -1;
         return this.input.peek(var1 - this.positionBeforeParsing);
      }
   }

   public void complete() {
      HashMap var1 = null;

      for(CommandNode var3 : this.command.nodes()) {
         if (var3.isLiteral()) {
            CompletionResult var6 = this.completeLiteral(var3.requireLiteralNode());
            if (var6 == SingleCommandCompleter.CompletionResult.HALT) {
               break;
            }
         } else {
            ParameterNode var4 = var3.requireParameterNode();
            if (!var4.isFlag() && !var4.isSwitch()) {
               CompletionResult var5 = this.completeParameter(var4);
               if (var5 == SingleCommandCompleter.CompletionResult.HALT) {
                  break;
               }
            } else {
               (var1 == null ? (var1 = new HashMap()) : var1).put(this.universalFlagName(var4), var4);
            }
         }
      }

      if (this.command.containsFlags() && var1 != null) {
         this.completeFlags(var1);
      }
   }

   private CompletionResult completeParameter(@NotNull ParameterNode<A, Object> var1) {
      this.rememberPosition();
      if (var1.isSwitch()) {
         this.context.addResolvedArgument(var1.name(), true);
         return SingleCommandCompleter.CompletionResult.CONTINUE;
      } else {
         try {
            Object var2 = var1.parse(this.input, this.context);
            this.context.addResolvedArgument(var1.name(), var2);
            int var7 = this.input.position();
            String var4 = this.restorePosition();
            Collection var5 = var1.complete(this.context);
            this.input.setPosition(var7);
            if (this.input.hasFinished()) {
               this.filterSuggestions(var4, var5);
               return SingleCommandCompleter.CompletionResult.HALT;
            } else {
               if (this.input.peek() == ' ') {
                  this.input.skipWhitespace();
               }

               return SingleCommandCompleter.CompletionResult.CONTINUE;
            }
         } catch (Throwable var6) {
            String var3 = this.restorePosition();
            this.filterSuggestions(var3, var1.complete(this.context));
            return SingleCommandCompleter.CompletionResult.HALT;
         }
      }
   }

   @Contract(
      mutates = "param1"
   )
   private void completeFlags(@NotNull Map<String, ParameterNode<A, Object>> var1) {
      boolean var2 = false;

      while(this.input.hasRemaining()) {
         if (this.input.peek() == ' ') {
            this.input.skipWhitespace();
         }

         String var3 = this.input.peekUnquotedString();
         if (var3.startsWith("--")) {
            var2 = false;
            String var15 = var3.substring("--".length());
            ParameterNode var17 = (ParameterNode)var1.remove(var15);
            if (var17 == null) {
               for(ParameterNode var21 : var1.values()) {
                  if (this.universalFlagName(var21).startsWith(var15)) {
                     this.suggestions.add("--" + this.universalFlagName(var21));
                  }
               }

               return;
            }

            this.input.readUnquotedString();
            if (this.input.hasFinished()) {
               return;
            }

            if (this.input.remaining() == 1 && this.input.peek() == ' ') {
               Collection var19 = var17.complete(this.context);
               this.suggestions.addAll(var19);
               return;
            }

            this.input.skipWhitespace();
            CompletionResult var18 = this.completeParameter(var17);
            if (var18 == SingleCommandCompleter.CompletionResult.HALT) {
               return;
            }

            if (this.input.hasRemaining() && this.input.peek() == ' ') {
               this.input.skipWhitespace();
            }
         } else if (var3.startsWith("-")) {
            var2 = true;
            String var4 = var3.substring("-".length());
            char[] var5 = var4.toCharArray();
            this.input.moveForward("-".length());

            for(char var9 : var5) {
               this.input.moveForward();
               ParameterNode var10 = this.removeParameterWithShorthand(var1, var9);
               if (var10 != null) {
                  if (var10.isSwitch()) {
                     this.context.addResolvedArgument(var10.name(), true);
                  }

                  if (this.input.hasFinished()) {
                     if (var10.isFlag()) {
                        return;
                     }

                     for(ParameterNode var12 : var1.values()) {
                        if (var12.shorthand() != null) {
                           String var13 = "-" + var4 + var12.shorthand();
                           this.suggestions.add(var12.isFlag() ? var13 + ' ' : var13);
                        }
                     }

                     return;
                  }

                  if (!var10.isSwitch()) {
                     if (this.input.remaining() == 1 && this.input.peek() == ' ') {
                        Collection var22 = var10.complete(this.context);
                        this.suggestions.addAll(var22);
                        return;
                     }

                     if (this.input.hasRemaining() && this.input.peek() == ' ') {
                        this.input.skipWhitespace();
                     }

                     CompletionResult var11 = this.completeParameter(var10);
                     if (var11 == SingleCommandCompleter.CompletionResult.HALT) {
                        return;
                     }
                  }
               }
            }
         }
      }

      for(ParameterNode var16 : var1.values()) {
         if (var2) {
            this.suggestions.add("-" + var16.shorthand());
         } else {
            this.suggestions.add("--" + (var16.isSwitch() ? var16.switchName() : var16.flagName()));
         }
      }

   }

   private @Nullable ParameterNode<A, Object> removeParameterWithShorthand(Map<String, ParameterNode<A, Object>> var1, char var2) {
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         Character var5 = ((ParameterNode)var4.getValue()).shorthand();
         if (var5 != null && var5 == var2) {
            var3.remove();
            return (ParameterNode)var4.getValue();
         }
      }

      return null;
   }

   private CompletionResult completeLiteral(@NotNull LiteralNode<A> var1) {
      String var2 = this.input.readUnquotedString();
      if (this.input.hasFinished()) {
         if (var1.name().startsWith(var2)) {
            this.suggestions.add(var1.name());
         }

         return SingleCommandCompleter.CompletionResult.HALT;
      } else if (!var1.name().equalsIgnoreCase(var2)) {
         return SingleCommandCompleter.CompletionResult.HALT;
      } else if (this.input.hasRemaining() && this.input.peek() == ' ') {
         this.input.skipWhitespace();
         return SingleCommandCompleter.CompletionResult.CONTINUE;
      } else {
         return SingleCommandCompleter.CompletionResult.HALT;
      }
   }

   private void filterSuggestions(String var1, @NotNull Collection<String> var2) {
      for(String var4 : var2) {
         if (var4.toLowerCase().startsWith(var1.toLowerCase())) {
            this.suggestions.add(getRemainingContent(var4, var1));
         }
      }

   }

   private String universalFlagName(@NotNull ParameterNode<A, Object> var1) {
      if (var1.isSwitch()) {
         return var1.switchName();
      } else {
         return var1.isFlag() ? var1.flagName() : var1.name();
      }
   }

   public @NotNull List<String> suggestions() {
      return this.suggestions;
   }

   private static String getRemainingContent(String var0, String var1) {
      int var2 = var1.length();
      int var3 = var0.lastIndexOf(32, var2 - 1);
      return var0.substring(var3 + 1);
   }

   private static enum CompletionResult {
      HALT,
      CONTINUE;
   }
}
