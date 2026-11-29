package com.zuq3r.core.revxrsal.commands.brigadier.types;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.zuq3r.core.revxrsal.commands.annotation.Range;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.Classes;

final class DefaultTypeFactories {
   public static final ArgumentTypeFactory<CommandActor> STRING = (var0) -> {
      if (var0.type() == String.class) {
         return var0.isGreedy() ? StringArgumentType.greedyString() : StringArgumentType.string();
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> INTEGER = (var0) -> {
      if (Classes.wrap(var0.type()) == Integer.class) {
         Range var1 = (Range)var0.annotations().get(Range.class);
         return var1 == null ? IntegerArgumentType.integer() : IntegerArgumentType.integer((int)var1.min(), (int)var1.max());
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> SHORT = (var0) -> {
      if (Classes.wrap(var0.type()) == Short.class) {
         Range var1 = (Range)var0.annotations().get(Range.class);
         return var1 == null ? IntegerArgumentType.integer(-32768, 32767) : IntegerArgumentType.integer((short)((int)var1.min()), (short)((int)var1.max()));
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> BYTE = (var0) -> {
      if (Classes.wrap(var0.type()) == Byte.class) {
         Range var1 = (Range)var0.annotations().get(Range.class);
         return var1 == null ? IntegerArgumentType.integer(-128, 127) : IntegerArgumentType.integer((byte)((int)var1.min()), (byte)((int)var1.max()));
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> LONG = (var0) -> {
      if (Classes.wrap(var0.type()) == Long.class) {
         Range var1 = (Range)var0.annotations().get(Range.class);
         return var1 == null ? LongArgumentType.longArg() : LongArgumentType.longArg((long)var1.min(), (long)var1.max());
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> DOUBLE = (var0) -> {
      if (Classes.wrap(var0.type()) == Double.class) {
         Range var1 = (Range)var0.annotations().get(Range.class);
         return var1 == null ? DoubleArgumentType.doubleArg() : DoubleArgumentType.doubleArg(var1.min(), var1.max());
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> FLOAT = (var0) -> {
      if (Classes.wrap(var0.type()) == Float.class) {
         Range var1 = (Range)var0.annotations().get(Range.class);
         return var1 == null ? FloatArgumentType.floatArg() : FloatArgumentType.floatArg((float)var1.min(), (float)var1.max());
      } else {
         return null;
      }
   };
   public static final ArgumentTypeFactory<CommandActor> BOOLEAN;
   public static final ArgumentTypeFactory<CommandActor> CHAR;

   private DefaultTypeFactories() {
   }

   static {
      BOOLEAN = ArgumentTypeFactory.<CommandActor>forType(Boolean.TYPE, BoolArgumentType.bool());
      CHAR = ArgumentTypeFactory.<CommandActor>forType(Character.TYPE, StringArgumentType.string());
   }
}
