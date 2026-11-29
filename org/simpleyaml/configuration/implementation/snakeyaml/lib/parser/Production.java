package org.simpleyaml.configuration.implementation.snakeyaml.lib.parser;

import org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;

interface Production {
   Event produce();
}
