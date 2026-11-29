package com.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.parser;

import com.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;

public interface Parser {
   boolean checkEvent(Event.ID var1);

   Event peekEvent();

   Event getEvent();
}
