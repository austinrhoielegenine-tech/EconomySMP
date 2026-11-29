package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;

public interface LoadableConfiguration {
   void loadFromString(String var1) throws IOException, InvalidConfigurationException;

   String saveToString() throws IOException;

   void load(Reader var1) throws IOException, InvalidConfigurationException;

   void save(Writer var1) throws IOException;
}
