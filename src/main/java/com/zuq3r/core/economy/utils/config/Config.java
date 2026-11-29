package com.zuq3r.core.economy.utils.config;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/utils/config/Config;", "", "name", "", "pluginFolder", "Ljava/io/File;", "<init>", "(Ljava/lang/String;Ljava/io/File;)V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getConfig", "()Lorg/bukkit/configuration/file/FileConfiguration;", "configFile", "wasCreated", "", "save", "", "reload", "Economy"}
)
public final class Config {
   @NotNull
   private final String name;
   @NotNull
   private final FileConfiguration config;
   @NotNull
   private final File configFile;
   private boolean wasCreated;

   public Config(@NotNull String name, @NotNull File pluginFolder) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pluginFolder, "pluginFolder");
      super();
      this.name = name;
      this.configFile = new File(pluginFolder, this.name + ".yml");
      if (!this.configFile.exists()) {
         try {
            pluginFolder.mkdirs();
            this.wasCreated = this.configFile.createNewFile();
         } catch (IOException e) {
            System.out.println("Could not create " + this.name + ".yml in Economy plugin folder!");
            e.printStackTrace();
         }
      }

      YamlConfiguration var10001 = YamlConfiguration.loadConfiguration(this.configFile);
      Intrinsics.checkNotNullExpressionValue(var10001, "loadConfiguration(...)");
      this.config = (FileConfiguration)var10001;
   }

   @NotNull
   public final FileConfiguration getConfig() {
      return this.config;
   }

   public final void save() {
      try {
         this.config.save(this.configFile);
      } catch (IOException e) {
         System.out.println("Could not save " + this.name + ".yml in Economy plugin folder!");
         e.printStackTrace();
      }

   }

   public final void reload() {
      try {
         this.config.load(this.configFile);
      } catch (Exception e) {
         System.out.println("Could not reload " + this.name + ".yml in Economy plugin folder!");
         e.printStackTrace();
      }

   }
}
