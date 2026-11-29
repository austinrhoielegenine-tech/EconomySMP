package com.zuq3r.core.xyz.refinedev.api.storage.yaml.impl;

import java.lang.reflect.Field;
import java.util.List;

public abstract class ChildYamlStorage {
   private final ParentYamlStorage parentStorage;

   public ChildYamlStorage(ParentYamlStorage var1) {
      this.parentStorage = var1;
   }

   public abstract List<Field> getConfigFields();

   public ParentYamlStorage getParentStorage() {
      return this.parentStorage;
   }
}
