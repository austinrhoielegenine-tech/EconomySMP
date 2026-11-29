package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.parser;

import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;

class VersionTagsTuple {
   private final DumperOptions.Version version;
   private final Map<String, String> tags;

   public VersionTagsTuple(DumperOptions.Version var1, Map<String, String> var2) {
      this.version = var1;
      this.tags = var2;
   }

   public DumperOptions.Version getVersion() {
      return this.version;
   }

   public Map<String, String> getTags() {
      return this.tags;
   }

   public String toString() {
      return String.format("VersionTagsTuple<%s, %s>", this.version, this.tags);
   }
}
