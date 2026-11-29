package com.zuq3r.core.xyz.refinedev.api.tablist.adapter.impl;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.tablist.adapter.TabAdapter;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabEntry;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.Skin;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.StringUtils;

public class DefaultAdapter implements TabAdapter {
   public String getHeader(Player var1) {
      return "&cTablist API";
   }

   public String getFooter(Player var1) {
      return "&eOnline: " + Bukkit.getOnlinePlayers().size();
   }

   public List<TabEntry> getLines(Player var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();

      for(Player var4 : Bukkit.getOnlinePlayers()) {
         if (!var4.equals(var1)) {
            var3.add(var4);
         }
      }

      for(int var11 = 0; var11 < var3.size(); ++var11) {
         Player var12 = (Player)var3.get(var11);
         if (var12 != null) {
            int var6 = var11 / 20;
            int var7 = var11 % 20;
            if (var6 >= 4) {
               break;
            }

            int var8 = StringUtils.MINOR_VERSION > 12 ? var12.getPing() : 69;
            CachedSkin var9 = Skin.getPlayer(var12);
            TabEntry var10 = new TabEntry(var6, var7, var12.getDisplayName(), var8, var9);
            var2.add(var10);
         }
      }

      return var2;
   }
}
