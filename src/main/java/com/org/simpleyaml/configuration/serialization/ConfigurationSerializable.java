package com.org.simpleyaml.configuration.serialization;

import java.util.Map;

public interface ConfigurationSerializable {
   Map<String, Object> serialize();
}
