package com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.extensions.compactnotation;

import com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.LoaderOptions;

public class PackageCompactConstructor extends CompactConstructor {
   private final String packageName;

   public PackageCompactConstructor(String var1) {
      super(new LoaderOptions());
      this.packageName = var1;
   }

   protected Class<?> getClassForName(String var1) throws ClassNotFoundException {
      if (var1.indexOf(46) < 0) {
         try {
            Class var2 = Class.forName(this.packageName + "." + var1);
            return var2;
         } catch (ClassNotFoundException var3) {
         }
      }

      return super.getClassForName(var1);
   }
}
