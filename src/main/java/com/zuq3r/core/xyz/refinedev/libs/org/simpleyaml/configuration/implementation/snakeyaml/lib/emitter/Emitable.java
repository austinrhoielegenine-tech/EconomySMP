package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.emitter;

import java.io.IOException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;

public interface Emitable {
   void emit(Event var1) throws IOException;
}
