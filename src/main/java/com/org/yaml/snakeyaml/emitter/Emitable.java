package com.org.yaml.snakeyaml.emitter;

import java.io.IOException;
import com.org.yaml.snakeyaml.events.Event;

public interface Emitable {
   void emit(Event var1) throws IOException;
}
