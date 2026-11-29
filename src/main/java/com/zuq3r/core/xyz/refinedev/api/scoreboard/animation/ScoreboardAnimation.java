package com.zuq3r.core.xyz.refinedev.api.scoreboard.animation;

import java.util.List;
import lombok.Generated;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.animation.FramedSidebarAnimation;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.utils.AnimationUtil;

public class ScoreboardAnimation {
   private final String identifier;
   private FramedSidebarAnimation<Component> component;
   private int animationSpeed;
   private int replayDelay;
   private int currentTick;
   private int delay;

   public ScoreboardAnimation(FramedSidebarAnimation<Component> var1, String var2, int var3, int var4) {
      this.component = var1;
      this.identifier = var2;
      this.animationSpeed = var3;
      this.replayDelay = var4;
      this.currentTick = 0;
      this.delay = 0;
   }

   public static ScoreboardAnimation create(Player var0, String var1, List<String> var2, int var3, int var4) {
      return new ScoreboardAnimation(AnimationUtil.createAnimation(var0, var2), var1, var3 * 50, var4 * 50);
   }

   public void tick() {
      if (this.animationSpeed >= 0) {
         if (this.delay > 0) {
            --this.delay;
         } else {
            ++this.currentTick;
            if (this.currentTick >= this.animationSpeed) {
               this.currentTick = 0;
               this.component.nextFrame();
               if (this.component.currentFrameIndex() == 0) {
                  this.delay = this.replayDelay;
               }

            }
         }
      }
   }

   public void setLines(Player var1, List<String> var2) {
      int var3 = this.component.currentFrameIndex();
      if (var2.size() == this.component.frames().size()) {
         this.component = AnimationUtil.createAnimation(var1, var2);
         this.component.switchFrame(var3);
      } else {
         this.component = AnimationUtil.createAnimation(var1, var2);
         this.component.switchFrame(0);
         this.currentTick = 0;
      }

   }

   public int hashCode() {
      return this.identifier.hashCode();
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ScoreboardAnimation)) {
         return false;
      } else {
         ScoreboardAnimation var2 = (ScoreboardAnimation)var1;
         return this.identifier.equals(var2.identifier);
      }
   }

   @Generated
   public String getIdentifier() {
      return this.identifier;
   }

   @Generated
   public FramedSidebarAnimation<Component> getComponent() {
      return this.component;
   }

   @Generated
   public int getAnimationSpeed() {
      return this.animationSpeed;
   }

   @Generated
   public int getReplayDelay() {
      return this.replayDelay;
   }

   @Generated
   public int getCurrentTick() {
      return this.currentTick;
   }

   @Generated
   public int getDelay() {
      return this.delay;
   }

   @Generated
   public void setComponent(FramedSidebarAnimation<Component> var1) {
      this.component = var1;
   }

   @Generated
   public void setAnimationSpeed(int var1) {
      this.animationSpeed = var1;
   }

   @Generated
   public void setReplayDelay(int var1) {
      this.replayDelay = var1;
   }

   @Generated
   public void setCurrentTick(int var1) {
      this.currentTick = var1;
   }

   @Generated
   public void setDelay(int var1) {
      this.delay = var1;
   }

   @Generated
   public ScoreboardAnimation(String var1) {
      this.identifier = var1;
   }
}
