package com.zuq3r.core.xyz.refinedev.api.skin.player.impl;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.skin.SkinAPI;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.skin.player.IPlayerAdapter;

public class ModernAdapter implements IPlayerAdapter {
   public CachedSkin getByPlayer(Player var1) {
      PlayerProfile var2 = var1.getPlayerProfile();
      if (var2.hasTextures() && var2.isComplete()) {
         ProfileProperty var3 = null;

         for(ProfileProperty var4 : var2.getProperties()) {
            if (var4.getName().equals("textures")) {
               var3 = var4;
               break;
            }
         }

         return var3 == null ? SkinAPI.DEFAULT : new CachedSkin(var2.getName(), var3.getValue(), var3.getSignature());
      } else {
         return SkinAPI.DEFAULT;
      }
   }
}
