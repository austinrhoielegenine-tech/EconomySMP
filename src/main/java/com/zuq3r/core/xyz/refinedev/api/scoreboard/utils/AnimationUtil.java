package com.zuq3r.core.xyz.refinedev.api.scoreboard.utils;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation.CollectionSidebarAnimation;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation.FramedSidebarAnimation;
import org.bukkit.entity.Player;

public final class AnimationUtil {
   public static FramedSidebarAnimation<Component> createAnimation(Player var0, List<String> var1) {
      ArrayList var2 = new ArrayList(var1.size());

      for(String var3 : var1) {
         var2.add(ColorUtil.translate(var3));
      }

      return new CollectionSidebarAnimation<Component>(var2);
   }

   @Generated
   private AnimationUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
