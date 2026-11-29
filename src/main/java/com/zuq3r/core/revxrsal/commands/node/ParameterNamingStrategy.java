package com.zuq3r.core.revxrsal.commands.node;

import java.lang.reflect.Parameter;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.util.BuiltInNamingStrategies;

@FunctionalInterface
public interface ParameterNamingStrategy {
   static ParameterNamingStrategy identity() {
      return Parameter::getName;
   }

   static ParameterNamingStrategy lowerCaseWithSeparator(String var0) {
      return (var1) -> BuiltInNamingStrategies.separateCamelCase(var1.getName(), var0).toLowerCase(Locale.ENGLISH);
   }

   static ParameterNamingStrategy lowerCaseWithSpace() {
      return lowerCaseWithSeparator(" ");
   }

   static ParameterNamingStrategy upperCamelCase() {
      return (var0) -> BuiltInNamingStrategies.upperCaseFirstLetter(var0.getName());
   }

   static ParameterNamingStrategy upperCamelCaseWithSpace() {
      return upperCamelCaseWithSeparator(" ");
   }

   static ParameterNamingStrategy upperCamelCaseWithSeparator(String var0) {
      return (var1) -> BuiltInNamingStrategies.upperCaseFirstLetter(BuiltInNamingStrategies.separateCamelCase(var1.getName(), var0));
   }

   @NotNull String getName(@NotNull Parameter var1);
}
