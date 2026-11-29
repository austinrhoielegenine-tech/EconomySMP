package com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.constructor;

import com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.LoaderOptions;

public class CustomClassLoaderConstructor extends Constructor {
   private final ClassLoader loader;

   public CustomClassLoaderConstructor(ClassLoader var1, LoaderOptions var2) {
      this(Object.class, var1, var2);
   }

   public CustomClassLoaderConstructor(Class<? extends Object> var1, ClassLoader var2, LoaderOptions var3) {
      super(var1, var3);
      if (var2 == null) {
         throw new NullPointerException("Loader must be provided.");
      } else {
         this.loader = var2;
      }
   }

   protected Class<?> getClassForName(String var1) throws ClassNotFoundException {
      return Class.forName(var1, true, this.loader);
   }
}
