package com.zuq3r.core.revxrsal.commands.parameter.builtins;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Values;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.ValueNotAllowedException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

@Internal
public enum ValuesParameterTypeFactory implements ParameterType.Factory<CommandActor> {
   INSTANCE;

   public <T> ParameterType<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      final Values var4 = (Values)var2.get(Values.class);
      if (var4 == null) {
         return null;
      } else {
         final ParameterType var5 = var3.findNextResolver(var1, var2, this).requireParameterType();
         final List var6 = var4.caseSensitive() ? Arrays.asList(var4.value()) : Collections.map(var4.value(), String::toUpperCase);
         if (var6.isEmpty()) {
            throw new IllegalArgumentException("@Values() must contain at least 1 value!");
         } else {
            return new ParameterType<CommandActor, T>() {
               public T parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<@NotNull CommandActor> var2) {
                  int var3 = var1.position();
                  Object var4x = var5.parse(var1, var2);
                  int var5x = var1.position();
                  var1.setPosition(var3);
                  String var6x = var1.peek(var5x - var3);
                  var1.setPosition(var5x);
                  if ((!var4.caseSensitive() || !var6.contains(var6x)) && (var4.caseSensitive() || !var6.contains(var6x.toUpperCase()))) {
                     throw new ValueNotAllowedException(var6x, Arrays.asList(var4.value()), var4.caseSensitive());
                  } else {
                     return (T)var4x;
                  }
               }

               public @NotNull SuggestionProvider<@NotNull CommandActor> defaultSuggestions() {
                  return SuggestionProvider.of(var4.value());
               }

               public @NotNull PrioritySpec parsePriority() {
                  return PrioritySpec.highest();
               }
            };
         }
      }
   }
}
