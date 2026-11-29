package com.zuq3r.core.net.kyori.adventure.text;

import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public enum ComponentIteratorFlag {
   INCLUDE_HOVER_SHOW_ENTITY_NAME,
   INCLUDE_HOVER_SHOW_TEXT_COMPONENT,
   INCLUDE_TRANSLATABLE_COMPONENT_ARGUMENTS;

   // $FF: synthetic method
   private static ComponentIteratorFlag[] $values() {
      return new ComponentIteratorFlag[]{INCLUDE_HOVER_SHOW_ENTITY_NAME, INCLUDE_HOVER_SHOW_TEXT_COMPONENT, INCLUDE_TRANSLATABLE_COMPONENT_ARGUMENTS};
   }
}
