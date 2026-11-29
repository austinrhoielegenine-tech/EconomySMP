package com.zuq3r.core.xyz.refinedev.api.skin.player;

import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;

public interface IPlayerAdapter {
   CachedSkin getByPlayer(Player var1);
}
