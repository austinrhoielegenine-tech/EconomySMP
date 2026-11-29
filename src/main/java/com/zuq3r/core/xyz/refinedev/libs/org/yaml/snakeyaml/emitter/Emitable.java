package com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.emitter;

import java.io.IOException;
import com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.events.Event;

public interface Emitable {
   void emit(Event var1) throws IOException;
}
