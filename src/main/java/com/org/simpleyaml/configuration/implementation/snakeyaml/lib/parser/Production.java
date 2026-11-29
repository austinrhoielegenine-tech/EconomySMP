package com.org.simpleyaml.configuration.implementation.snakeyaml.lib.parser;

import com.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;

interface Production {
   Event produce();
}
