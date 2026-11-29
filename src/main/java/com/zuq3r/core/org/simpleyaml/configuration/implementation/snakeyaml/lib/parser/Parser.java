package com.zuq3r.core.org.simpleyaml.configuration.implementation.snakeyaml.lib.parser;

import com.zuq3r.core.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;

public interface Parser {
   boolean checkEvent(Event.ID var1);

   Event peekEvent();

   Event getEvent();
}
