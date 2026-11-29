package com.zuq3r.core.xyz.refinedev.api.tablist.adapter.impl;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.tablist.adapter.TabAdapter;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabEntry;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.Skin;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.StringUtils;

public class ExampleAdapter implements TabAdapter {
   public String getHeader(Player var1) {
      return "&cRefine Development";
   }

   public String getFooter(Player var1) {
      return "&ediscord.refinedev.xyz";
   }

   public List<TabEntry> getLines(Player var1) {
      ArrayList var2 = new ArrayList();

      for(int var3 = 0; var3 < 4; ++var3) {
         int var4 = StringUtils.MINOR_VERSION > 12 ? var1.getPing() : 69;
         CachedSkin var5 = var1.isSprinting() ? Skin.getPlayer(var1) : Skin.YOUTUBE_SKIN;
         TabEntry var6 = new TabEntry(0, var3, "&#FF0000Sprinting " + var1.isSprinting() + "(" + var3 + ")", var4, var5);
         var2.add(var6);
      }

      return var2;
   }
}
