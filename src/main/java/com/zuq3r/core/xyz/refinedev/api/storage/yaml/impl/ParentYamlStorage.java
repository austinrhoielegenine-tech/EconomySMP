package com.zuq3r.core.xyz.refinedev.api.storage.yaml.impl;

import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.bukkit.plugin.java.JavaPlugin;
import com.zuq3r.core.xyz.refinedev.api.storage.annotations.ConfigValue;

public abstract class ParentYamlStorage extends StaticFieldsYamlStorage {
   private List<ChildYamlStorage> childStorages;

   public ParentYamlStorage(JavaPlugin var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public ParentYamlStorage(JavaPlugin var1, String var2) {
      super(var1, var2, false);
   }

   public void setup() {
      this.registerChildStorages();
      super.setup();
   }

   public void addChildStorage(ChildYamlStorage var1) {
      Preconditions.checkNotNull(var1, "[StorageAPI] Child Storage can not be null!");
      if (this.childStorages == null) {
         this.childStorages = new ArrayList();
      }

      this.childStorages.add(var1);
   }

   public List<Field> getConfigFields() {
      List<Field> fields = new ArrayList<>(this.getParentFields());
      if (this.childStorages != null) {
         for (ChildYamlStorage child : this.childStorages) {
            fields.addAll(child.getConfigFields());
         }
      }
      Preconditions.checkArgument(fields.stream().allMatch(field -> field.isAnnotationPresent(ConfigValue.class)), "[Storage-API] One of your field is missing annotation!");
      fields.sort(Comparator.comparingInt(field -> field.getAnnotation(ConfigValue.class).priority()));
      return fields;
   }

   public abstract List<Field> getParentFields();

   public abstract void addSeparateComments();

   public abstract void registerChildStorages();
}
