package com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.parser;

import com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.events.Event;

public interface Parser {
   boolean checkEvent(Event.ID var1);

   Event peekEvent();

   Event getEvent();
}
