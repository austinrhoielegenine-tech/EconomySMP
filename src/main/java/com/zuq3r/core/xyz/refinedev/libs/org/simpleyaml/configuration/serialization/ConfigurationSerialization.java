package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.serialization;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class ConfigurationSerialization {
   public static final String SERIALIZED_TYPE_KEY = "==";
   private static final Map<String, Class<? extends ConfigurationSerializable>> aliases = new HashMap();
   private final Class<? extends ConfigurationSerializable> clazz;

   protected ConfigurationSerialization(Class<? extends ConfigurationSerializable> var1) {
      this.clazz = var1;
   }

   public static ConfigurationSerializable deserializeObject(Map<String, ?> var0, Class<? extends ConfigurationSerializable> var1) {
      return (new ConfigurationSerialization(var1)).deserialize(var0);
   }

   public static ConfigurationSerializable deserializeObject(Map<String, ?> var0) {
      if (var0.containsKey("==")) {
         Class var1;
         try {
            String var2 = (String)var0.get("==");
            if (var2 == null) {
               throw new IllegalArgumentException("Cannot have null alias");
            }

            var1 = getClassByAlias(var2);
            if (var1 == null) {
               throw new IllegalArgumentException("Specified class does not exist ('" + var2 + "')");
            }
         } catch (ClassCastException var3) {
            var3.fillInStackTrace();
            throw var3;
         }

         return (new ConfigurationSerialization(var1)).deserialize(var0);
      } else {
         throw new IllegalArgumentException("Args doesn't contain type key ('==')");
      }
   }

   public static void registerClass(Class<? extends ConfigurationSerializable> var0) {
      DelegateDeserialization var1 = (DelegateDeserialization)var0.getAnnotation(DelegateDeserialization.class);
      if (var1 == null) {
         registerClass(var0, getAlias(var0));
         registerClass(var0, var0.getName());
      }

   }

   public static void registerClass(Class<? extends ConfigurationSerializable> var0, String var1) {
      aliases.put(var1, var0);
   }

   public static void unregisterClass(String var0) {
      aliases.remove(var0);
   }

   public static void unregisterClass(Class<? extends ConfigurationSerializable> var0) {
      while(aliases.values().remove(var0)) {
      }

   }

   public static Class<? extends ConfigurationSerializable> getClassByAlias(String var0) {
      return (Class)aliases.get(var0);
   }

   public static String getAlias(Class<? extends ConfigurationSerializable> var0) {
      DelegateDeserialization var1 = (DelegateDeserialization)var0.getAnnotation(DelegateDeserialization.class);
      if (var1 != null && var1.value() != var0) {
         return getAlias(var1.value());
      } else {
         SerializableAs var2 = (SerializableAs)var0.getAnnotation(SerializableAs.class);
         return var2 != null ? var2.value() : var0.getName();
      }
   }

   public ConfigurationSerializable deserialize(Map<String, ?> var1) {
      Validate.notNull(var1, "Args must not be null");
      ConfigurationSerializable var2 = null;
      Method var3 = this.getMethod("deserialize", true);
      if (var3 != null) {
         var2 = this.deserializeViaMethod(var3, var1);
      }

      if (var2 == null) {
         var3 = this.getMethod("valueOf", true);
         if (var3 != null) {
            var2 = this.deserializeViaMethod(var3, var1);
         }
      }

      if (var2 == null) {
         Constructor var4 = this.getConstructor();
         if (var4 != null) {
            var2 = this.deserializeViaCtor(var4, var1);
         }
      }

      return var2;
   }

   protected Method getMethod(String var1, boolean var2) {
      try {
         Method var3 = this.clazz.getDeclaredMethod(var1, Map.class);
         if (!ConfigurationSerializable.class.isAssignableFrom(var3.getReturnType())) {
            return null;
         } else {
            return Modifier.isStatic(var3.getModifiers()) != var2 ? null : var3;
         }
      } catch (SecurityException | NoSuchMethodException var4) {
         return null;
      }
   }

   protected Constructor<? extends ConfigurationSerializable> getConstructor() {
      try {
         return this.clazz.getConstructor(Map.class);
      } catch (SecurityException | NoSuchMethodException var2) {
         return null;
      }
   }

   protected ConfigurationSerializable deserializeViaMethod(Method var1, Map<String, ?> var2) {
      try {
         ConfigurationSerializable var3 = (ConfigurationSerializable)var1.invoke((Object)null, var2);
         if (var3 != null) {
            return var3;
         }

         Logger.getLogger(ConfigurationSerialization.class.getName()).log(Level.SEVERE, "Could not call method '" + var1 + "' of " + this.clazz + " for deserialization: method returned null");
      } catch (Throwable var4) {
         Logger.getLogger(ConfigurationSerialization.class.getName()).log(Level.SEVERE, "Could not call method '" + var1.toString() + "' of " + this.clazz + " for deserialization", var4 instanceof InvocationTargetException ? var4.getCause() : var4);
      }

      return null;
   }

   protected ConfigurationSerializable deserializeViaCtor(Constructor<? extends ConfigurationSerializable> var1, Map<String, ?> var2) {
      try {
         return (ConfigurationSerializable)var1.newInstance(var2);
      } catch (Throwable var4) {
         Logger.getLogger(ConfigurationSerialization.class.getName()).log(Level.SEVERE, "Could not call constructor '" + var1.toString() + "' of " + this.clazz + " for deserialization", var4 instanceof InvocationTargetException ? var4.getCause() : var4);
         return null;
      }
   }
}
