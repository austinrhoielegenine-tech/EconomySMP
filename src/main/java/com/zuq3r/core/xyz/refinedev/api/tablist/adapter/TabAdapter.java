package com.zuq3r.core.xyz.refinedev.api.tablist.adapter;

import java.util.List;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabEntry;

public interface TabAdapter {
   LegacyComponentSerializer SERIALIZER = LegacyComponentSerializer.builder().character('&').hexCharacter('#').hexColors().build();

   default String getHeader(Player var1) {
      return "";
   }

   default String getFooter(Player var1) {
      return "";
   }

   default Component getHeaderComponent(Player var1) {
      String var2 = this.getHeader(var1);
      return var2 != null && !var2.isEmpty() ? SERIALIZER.deserialize(var2) : Component.empty();
   }

   default Component getFooterComponent(Player var1) {
      String var2 = this.getFooter(var1);
      return var2 != null && !var2.isEmpty() ? SERIALIZER.deserialize(var2) : Component.empty();
   }

   List<TabEntry> getLines(Player var1);
}
