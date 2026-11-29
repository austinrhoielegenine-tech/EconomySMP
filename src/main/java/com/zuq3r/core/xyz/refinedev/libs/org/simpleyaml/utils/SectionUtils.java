package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils;

import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;

public final class SectionUtils {
   public static void convertMapsToSections(Map<?, ?> var0, ConfigurationSection var1) {
      if (var0 != null) {
         for(Map.Entry var3 : var0.entrySet()) {
            Object var4 = var3.getKey();
            String var5;
            if (var4 == null) {
               var5 = "";
            } else {
               var5 = var4.toString();
            }

            Object var6 = var3.getValue();
            if (var6 instanceof Map) {
               convertMapsToSections((Map)var6, var1.createSection(var5));
            } else {
               var1.set(var5, var6);
            }
         }

      }
   }
}
