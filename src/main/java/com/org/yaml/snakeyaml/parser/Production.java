package com.org.yaml.snakeyaml.parser;

import com.org.yaml.snakeyaml.events.Event;

interface Production {
   Event produce();
}
