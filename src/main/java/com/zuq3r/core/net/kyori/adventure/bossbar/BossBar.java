package com.zuq3r.core.net.kyori.adventure.bossbar;

import java.util.Set;
import java.util.function.Function;
import com.zuq3r.core.net.kyori.adventure.audience.Audience;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import com.zuq3r.core.net.kyori.adventure.util.Index;
import com.zuq3r.core.net.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface BossBar extends Examinable {
   float MIN_PROGRESS = 0.0F;
   float MAX_PROGRESS = 1.0F;
   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   float MIN_PERCENT = 0.0F;
   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   float MAX_PERCENT = 1.0F;

   static @NotNull BossBar bossBar(final @NotNull ComponentLike name, final float progress, final @NotNull Color color, final @NotNull Overlay overlay) {
      BossBarImpl.checkProgress(progress);
      return bossBar(name.asComponent(), progress, color, overlay);
   }

   static @NotNull BossBar bossBar(final @NotNull Component name, final float progress, final @NotNull Color color, final @NotNull Overlay overlay) {
      BossBarImpl.checkProgress(progress);
      return new BossBarImpl(name, progress, color, overlay);
   }

   static @NotNull BossBar bossBar(final @NotNull ComponentLike name, final float progress, final @NotNull Color color, final @NotNull Overlay overlay, final @NotNull Set<Flag> flags) {
      BossBarImpl.checkProgress(progress);
      return bossBar(name.asComponent(), progress, color, overlay, flags);
   }

   static @NotNull BossBar bossBar(final @NotNull Component name, final float progress, final @NotNull Color color, final @NotNull Overlay overlay, final @NotNull Set<Flag> flags) {
      BossBarImpl.checkProgress(progress);
      return new BossBarImpl(name, progress, color, overlay, flags);
   }

   @NotNull Component name();

   @Contract("_ -> this")
   default @NotNull BossBar name(final @NotNull ComponentLike name) {
      return this.name(name.asComponent());
   }

   @Contract("_ -> this")
   @NotNull BossBar name(final @NotNull Component name);

   float progress();

   @Contract("_ -> this")
   @NotNull BossBar progress(final float progress);

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default float percent() {
      return this.progress();
   }

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @Contract("_ -> this")
   default @NotNull BossBar percent(final float progress) {
      return this.progress(progress);
   }

   @NotNull Color color();

   @Contract("_ -> this")
   @NotNull BossBar color(final @NotNull Color color);

   @NotNull Overlay overlay();

   @Contract("_ -> this")
   @NotNull BossBar overlay(final @NotNull Overlay overlay);

   @UnmodifiableView @NotNull Set<Flag> flags();

   @Contract("_ -> this")
   @NotNull BossBar flags(final @NotNull Set<Flag> flags);

   boolean hasFlag(final @NotNull Flag flag);

   @Contract("_ -> this")
   @NotNull BossBar addFlag(final @NotNull Flag flag);

   @Contract("_ -> this")
   @NotNull BossBar removeFlag(final @NotNull Flag flag);

   @Contract("_ -> this")
   @NotNull BossBar addFlags(final @NotNull Flag... flags);

   @Contract("_ -> this")
   @NotNull BossBar removeFlags(final @NotNull Flag... flags);

   @Contract("_ -> this")
   @NotNull BossBar addFlags(final @NotNull Iterable<Flag> flags);

   @Contract("_ -> this")
   @NotNull BossBar removeFlags(final @NotNull Iterable<Flag> flags);

   @Contract("_ -> this")
   @NotNull BossBar addListener(final @NotNull Listener listener);

   @Contract("_ -> this")
   @NotNull BossBar removeListener(final @NotNull Listener listener);

   @UnmodifiableView @NotNull Iterable<? extends BossBarViewer> viewers();

   default @NotNull BossBar addViewer(final @NotNull Audience viewer) {
      viewer.showBossBar(this);
      return this;
   }

   default @NotNull BossBar removeViewer(final @NotNull Audience viewer) {
      viewer.hideBossBar(this);
      return this;
   }

   @OverrideOnly
   public interface Listener {
      default void bossBarNameChanged(final @NotNull BossBar bar, final @NotNull Component oldName, final @NotNull Component newName) {
      }

      default void bossBarProgressChanged(final @NotNull BossBar bar, final float oldProgress, final float newProgress) {
         this.bossBarPercentChanged(bar, oldProgress, newProgress);
      }

      /** @deprecated */
      @Deprecated
      @ScheduledForRemoval(
         inVersion = "5.0.0"
      )
      default void bossBarPercentChanged(final @NotNull BossBar bar, final float oldProgress, final float newProgress) {
      }

      default void bossBarColorChanged(final @NotNull BossBar bar, final @NotNull Color oldColor, final @NotNull Color newColor) {
      }

      default void bossBarOverlayChanged(final @NotNull BossBar bar, final @NotNull Overlay oldOverlay, final @NotNull Overlay newOverlay) {
      }

      default void bossBarFlagsChanged(final @NotNull BossBar bar, final @NotNull Set<Flag> flagsAdded, final @NotNull Set<Flag> flagsRemoved) {
      }
   }

   public static enum Color {
      PINK("pink"),
      BLUE("blue"),
      RED("red"),
      GREEN("green"),
      YELLOW("yellow"),
      PURPLE("purple"),
      WHITE("white");

      public static final Index<String, Color> NAMES = Index.create(Color.class, (Function)((var0) -> var0.name));
      private final String name;

      private Color(final String name) {
         this.name = name;
      }

      // $FF: synthetic method
      private static Color[] $values() {
         return new Color[]{PINK, BLUE, RED, GREEN, YELLOW, PURPLE, WHITE};
      }
   }

   public static enum Flag {
      DARKEN_SCREEN("darken_screen"),
      PLAY_BOSS_MUSIC("play_boss_music"),
      CREATE_WORLD_FOG("create_world_fog");

      public static final Index<String, Flag> NAMES = Index.create(Flag.class, (Function)((var0) -> var0.name));
      private final String name;

      private Flag(final String name) {
         this.name = name;
      }

      // $FF: synthetic method
      private static Flag[] $values() {
         return new Flag[]{DARKEN_SCREEN, PLAY_BOSS_MUSIC, CREATE_WORLD_FOG};
      }
   }

   public static enum Overlay {
      PROGRESS("progress"),
      NOTCHED_6("notched_6"),
      NOTCHED_10("notched_10"),
      NOTCHED_12("notched_12"),
      NOTCHED_20("notched_20");

      public static final Index<String, Overlay> NAMES = Index.create(Overlay.class, (Function)((var0) -> var0.name));
      private final String name;

      private Overlay(final String name) {
         this.name = name;
      }

      // $FF: synthetic method
      private static Overlay[] $values() {
         return new Overlay[]{PROGRESS, NOTCHED_6, NOTCHED_10, NOTCHED_12, NOTCHED_20};
      }
   }
}
