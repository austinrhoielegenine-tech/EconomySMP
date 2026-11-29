package com.org.yaml.snakeyaml.inspector;

import com.org.yaml.snakeyaml.nodes.Tag;

public interface TagInspector {
   boolean isGlobalTagAllowed(Tag var1);
}
