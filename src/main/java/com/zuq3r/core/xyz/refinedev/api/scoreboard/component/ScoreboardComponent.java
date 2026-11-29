package com.zuq3r.core.xyz.refinedev.api.scoreboard.component;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.ComponentSidebarLayout;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.sidebar.component.SidebarComponent;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.adapter.ScoreboardAdapter;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.animation.ScoreboardAnimation;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.utils.ColorUtil;

public class ScoreboardComponent {
   private final List<ScoreboardAnimation> animations = new ArrayList();
   private final Sidebar sidebar;
   private final Player player;
   private final ScoreboardAdapter adapter;
   private boolean hasTicked;
   private SidebarComponent title;
   private ScoreboardAnimation titleAnimation;
   private int ticks;
   private int tickSpeed;
   private final AtomicBoolean closed = new AtomicBoolean(false);

   public ScoreboardComponent(ScoreboardAdapter var1, Sidebar var2, Player var3) {
      this.sidebar = var2;
      this.adapter = var1;
      this.player = var3;
      this.setup();
   }

   public void setup() {
      this.tickSpeed = this.adapter.getLineUpdateTicks(this.player);
      TitleComponent var1 = this.adapter.getTitle(this.player);
      List var2 = var1.getTitleLines();
      Preconditions.checkArgument(!var2.isEmpty(), "Title lines cannot be empty");
      if (var1.isTitleAnimated()) {
         int var3 = var1.getAnimationSpeed();
         int var4 = var1.getReplayDelay();
         this.titleAnimation = ScoreboardAnimation.create(this.player, "title", var2, var3, var4);
         this.title = SidebarComponent.animatedLine(this.titleAnimation.getComponent());
      } else {
         this.title = SidebarComponent.staticLine(ColorUtil.translate((String)var2.get(0)));
      }

   }

   public void reload() {
      this.sidebar.removePlayer(this.player);
      this.setup();
      this.sidebar.addPlayer(this.player);
   }

   public void close() {
      this.closed.set(true);
      this.sidebar.close();
   }

   public void tickTitle() {
      if (this.titleAnimation == null) {
         TitleComponent var1 = this.adapter.getTitle(this.player);
         List var2 = var1.getTitleLines();
         if (!var1.isTitleAnimated() && !var2.isEmpty()) {
            this.title = SidebarComponent.staticLine(ColorUtil.translate((String)var2.get(0)));
         }

      }
   }

   public void tickScoreboard() {
      if (!this.closed.get() && !this.sidebar.closed()) {
         if (!this.hasTicked) {
            this.hasTicked = true;
         }

         ++this.ticks;
         if (this.ticks >= this.tickSpeed) {
            this.ticks = 0;
            this.tickTitle();
            List var1 = this.adapter.getLines(this.player);
            if (var1.isEmpty()) {
               if (this.sidebar.players().contains(this.player)) {
                  this.sidebar.removePlayer(this.player);
               }

            } else {
               if (!this.sidebar.players().contains(this.player)) {
                  this.sidebar.addPlayer(this.player);
               }

               SidebarComponent var2 = this.createComponent(var1);
               ComponentSidebarLayout var3 = new ComponentSidebarLayout(this.title, var2);
               var3.apply(this.sidebar);
            }
         }
      }
   }

   public void tickAnimation() {
      if (!this.closed.get() && !this.sidebar.closed()) {
         if (this.titleAnimation != null) {
            this.titleAnimation.tick();
         }

         if (!this.animations.isEmpty()) {
            for(ScoreboardAnimation var1 : this.animations) {
               var1.tick();
            }
         }

      }
   }

   public void addAnimation(ScoreboardAnimation var1) {
      this.animations.add(var1);
   }

   public ScoreboardAnimation getAnimation(String var1) {
      for(ScoreboardAnimation var2 : this.animations) {
         if (var2.getIdentifier().equals(var1)) {
            return var2;
         }
      }

      return null;
   }

   public void removeAnimation(ScoreboardAnimation var1) {
      this.animations.remove(var1);
   }

   private SidebarComponent createComponent(List<String> var1) {
      SidebarComponent.Builder var2 = SidebarComponent.builder();

      for(String var3 : var1) {
         if (!var3.isEmpty() && !var3.equals(" ")) {
            boolean var5 = false;
            if (!this.animations.isEmpty()) {
               for(ScoreboardAnimation var6 : this.animations) {
                  if (var3.contains(var6.getIdentifier())) {
                     var2.addAnimatedLine(var6.getComponent());
                     var5 = true;
                     break;
                  }
               }
            }

            if (!var5) {
               if (!var3.contains("<") && !var3.contains(">") && !var3.contains("%")) {
                  var2.addStaticLine(ColorUtil.translate(var3));
               } else {
                  var2.addDynamicLine(() -> ColorUtil.translate(var3));
               }
            }
         } else {
            var2.addBlankLine();
         }
      }

      return var2.build();
   }

   @Generated
   public AtomicBoolean getClosed() {
      return this.closed;
   }

   @Generated
   public List<ScoreboardAnimation> getAnimations() {
      return this.animations;
   }

   @Generated
   public Sidebar getSidebar() {
      return this.sidebar;
   }

   @Generated
   public Player getPlayer() {
      return this.player;
   }

   @Generated
   public ScoreboardAdapter getAdapter() {
      return this.adapter;
   }

   @Generated
   public boolean isHasTicked() {
      return this.hasTicked;
   }

   @Generated
   public SidebarComponent getTitle() {
      return this.title;
   }

   @Generated
   public ScoreboardAnimation getTitleAnimation() {
      return this.titleAnimation;
   }

   @Generated
   public int getTicks() {
      return this.ticks;
   }

   @Generated
   public int getTickSpeed() {
      return this.tickSpeed;
   }
}
