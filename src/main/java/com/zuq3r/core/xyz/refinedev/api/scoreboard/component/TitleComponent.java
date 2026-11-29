package com.zuq3r.core.xyz.refinedev.api.scoreboard.component;

import java.util.Collections;
import java.util.List;
import lombok.Generated;

public class TitleComponent {
   private final List<String> titleLines;
   private final boolean titleAnimated;
   private final int animationSpeed;
   private final int replayDelay;

   public TitleComponent(String var1) {
      this.titleLines = Collections.singletonList(var1);
      this.titleAnimated = false;
      this.animationSpeed = 0;
      this.replayDelay = 0;
   }

   public TitleComponent(List<String> var1, int var2, int var3) {
      this.titleLines = var1;
      this.titleAnimated = true;
      this.animationSpeed = var2;
      this.replayDelay = var3;
   }

   @Generated
   public List<String> getTitleLines() {
      return this.titleLines;
   }

   @Generated
   public boolean isTitleAnimated() {
      return this.titleAnimated;
   }

   @Generated
   public int getAnimationSpeed() {
      return this.animationSpeed;
   }

   @Generated
   public int getReplayDelay() {
      return this.replayDelay;
   }
}
