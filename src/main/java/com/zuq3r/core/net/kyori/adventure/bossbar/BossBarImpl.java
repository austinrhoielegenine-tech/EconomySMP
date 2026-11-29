package com.zuq3r.core.net.kyori.adventure.bossbar;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.util.Services;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

final class BossBarImpl extends HackyBossBarPlatformBridge implements BossBar {
   private final List<BossBar.Listener> listeners;
   private Component name;
   private float progress;
   private BossBar.Color color;
   private BossBar.Overlay overlay;
   private final Set<BossBar.Flag> flags;
   @Nullable BossBarImplementation implementation;

   BossBarImpl(final @NotNull Component name, final float progress, final BossBar.@NotNull Color color, final BossBar.@NotNull Overlay overlay) {
      this.listeners = new CopyOnWriteArrayList();
      this.flags = EnumSet.noneOf(BossBar.Flag.class);
      this.name = (Component)Objects.requireNonNull(name, "name");
      this.progress = progress;
      this.color = (BossBar.Color)Objects.requireNonNull(color, "color");
      this.overlay = (BossBar.Overlay)Objects.requireNonNull(overlay, "overlay");
   }

   BossBarImpl(final @NotNull Component name, final float progress, final BossBar.@NotNull Color color, final BossBar.@NotNull Overlay overlay, final @NotNull Set<BossBar.Flag> flags) {
      this(name, progress, color, overlay);
      this.flags.addAll(flags);
   }

   public @NotNull Component name() {
      return this.name;
   }

   public @NotNull BossBar name(final @NotNull Component newName) {
      Objects.requireNonNull(newName, "name");
      Component var2 = this.name;
      this.name = newName;
      this.forEachListener((var3) -> var3.bossBarNameChanged(this, var2, newName));
      return this;
   }

   public float progress() {
      return this.progress;
   }

   public @NotNull BossBar progress(final float newProgress) {
      checkProgress(newProgress);
      float var2 = this.progress;
      if (newProgress != var2) {
         this.progress = newProgress;
         this.forEachListener((var3) -> var3.bossBarProgressChanged(this, var2, newProgress));
      }

      return this;
   }

   static void checkProgress(final float progress) {
      if (progress < 0.0F || progress > 1.0F) {
         throw new IllegalArgumentException("progress must be between 0.0 and 1.0, was " + progress);
      }
   }

   public BossBar.@NotNull Color color() {
      return this.color;
   }

   public @NotNull BossBar color(final BossBar.@NotNull Color newColor) {
      Objects.requireNonNull(newColor, "color");
      BossBar.Color var2 = this.color;
      if (newColor != var2) {
         this.color = newColor;
         this.forEachListener((var3) -> var3.bossBarColorChanged(this, var2, newColor));
      }

      return this;
   }

   public BossBar.@NotNull Overlay overlay() {
      return this.overlay;
   }

   public @NotNull BossBar overlay(final BossBar.@NotNull Overlay newOverlay) {
      Objects.requireNonNull(newOverlay, "overlay");
      BossBar.Overlay var2 = this.overlay;
      if (newOverlay != var2) {
         this.overlay = newOverlay;
         this.forEachListener((var3) -> var3.bossBarOverlayChanged(this, var2, newOverlay));
      }

      return this;
   }

   public @NotNull Set<BossBar.Flag> flags() {
      return Collections.unmodifiableSet(this.flags);
   }

   public @NotNull BossBar flags(final @NotNull Set<BossBar.Flag> newFlags) {
      if (newFlags.isEmpty() && !this.flags.isEmpty()) {
         EnumSet var5 = EnumSet.copyOf(this.flags);
         this.flags.clear();
         this.forEachListener((var2x) -> var2x.bossBarFlagsChanged(this, Collections.emptySet(), var5));
      } else if (!this.flags.equals(newFlags)) {
         EnumSet var2 = EnumSet.copyOf(this.flags);
         this.flags.clear();
         this.flags.addAll(newFlags);
         EnumSet var3 = EnumSet.copyOf(newFlags);
         Objects.requireNonNull(var2);
         var3.removeIf(var2::contains);
         EnumSet var4 = EnumSet.copyOf(var2);
         Set var10001 = this.flags;
         Objects.requireNonNull(var10001);
         var4.removeIf(var10001::contains);
         this.forEachListener((var3x) -> var3x.bossBarFlagsChanged(this, var3, var4));
      }

      return this;
   }

   public boolean hasFlag(final BossBar.@NotNull Flag flag) {
      return this.flags.contains(flag);
   }

   public @NotNull BossBar addFlag(final BossBar.@NotNull Flag flag) {
      return this.editFlags(flag, Set::add, BossBarImpl::onFlagsAdded);
   }

   public @NotNull BossBar removeFlag(final BossBar.@NotNull Flag flag) {
      return this.editFlags(flag, Set::remove, BossBarImpl::onFlagsRemoved);
   }

   private @NotNull BossBar editFlags(final BossBar.@NotNull Flag flag, final @NotNull BiPredicate<Set<BossBar.Flag>, BossBar.Flag> predicate, final BiConsumer<BossBarImpl, Set<BossBar.Flag>> onChange) {
      if (predicate.test(this.flags, flag)) {
         onChange.accept(this, Collections.singleton(flag));
      }

      return this;
   }

   public @NotNull BossBar addFlags(final BossBar.@NotNull Flag... flags) {
      return this.editFlags(flags, Set::add, BossBarImpl::onFlagsAdded);
   }

   public @NotNull BossBar removeFlags(final BossBar.@NotNull Flag... flags) {
      return this.editFlags(flags, Set::remove, BossBarImpl::onFlagsRemoved);
   }

   private @NotNull BossBar editFlags(final BossBar.Flag[] flags, final BiPredicate<Set<BossBar.Flag>, BossBar.Flag> predicate, final BiConsumer<BossBarImpl, Set<BossBar.Flag>> onChange) {
      if (flags.length == 0) {
         return this;
      } else {
         EnumSet var4 = null;
         int var5 = 0;

         for(int var6 = flags.length; var5 < var6; ++var5) {
            if (predicate.test(this.flags, flags[var5])) {
               if (var4 == null) {
                  var4 = EnumSet.noneOf(BossBar.Flag.class);
               }

               var4.add(flags[var5]);
            }
         }

         if (var4 != null) {
            onChange.accept(this, var4);
         }

         return this;
      }
   }

   public @NotNull BossBar addFlags(final @NotNull Iterable<BossBar.Flag> flags) {
      return this.editFlags(flags, Set::add, BossBarImpl::onFlagsAdded);
   }

   public @NotNull BossBar removeFlags(final @NotNull Iterable<BossBar.Flag> flags) {
      return this.editFlags(flags, Set::remove, BossBarImpl::onFlagsRemoved);
   }

   private @NotNull BossBar editFlags(final Iterable<BossBar.Flag> flags, final BiPredicate<Set<BossBar.Flag>, BossBar.Flag> predicate, final BiConsumer<BossBarImpl, Set<BossBar.Flag>> onChange) {
      EnumSet var4 = null;

      for(BossBar.Flag var6 : flags) {
         if (predicate.test(this.flags, var6)) {
            if (var4 == null) {
               var4 = EnumSet.noneOf(BossBar.Flag.class);
            }

            var4.add(var6);
         }
      }

      if (var4 != null) {
         onChange.accept(this, var4);
      }

      return this;
   }

   public @NotNull BossBar addListener(final BossBar.@NotNull Listener listener) {
      this.listeners.add(listener);
      return this;
   }

   public @NotNull BossBar removeListener(final BossBar.@NotNull Listener listener) {
      this.listeners.remove(listener);
      return this;
   }

   public @NotNull Iterable<? extends BossBarViewer> viewers() {
      return (Iterable<? extends BossBarViewer>)(this.implementation != null ? this.implementation.viewers() : Collections.emptyList());
   }

   private void forEachListener(final @NotNull Consumer<BossBar.Listener> consumer) {
      for(BossBar.Listener var3 : this.listeners) {
         consumer.accept(var3);
      }

   }

   private static void onFlagsAdded(final BossBarImpl bar, final Set<BossBar.Flag> flagsAdded) {
      bar.forEachListener((var2) -> var2.bossBarFlagsChanged(bar, flagsAdded, Collections.emptySet()));
   }

   private static void onFlagsRemoved(final BossBarImpl bar, final Set<BossBar.Flag> flagsRemoved) {
      bar.forEachListener((var2) -> var2.bossBarFlagsChanged(bar, Collections.emptySet(), flagsRemoved));
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("name", (Object)this.name), ExaminableProperty.of("progress", this.progress), ExaminableProperty.of("color", (Object)this.color), ExaminableProperty.of("overlay", (Object)this.overlay), ExaminableProperty.of("flags", (Object)this.flags));
   }

   public String toString() {
      return Internals.toString(this);
   }

   @Internal
   static final class ImplementationAccessor {
      private static final Optional<BossBarImplementation.Provider> SERVICE = Services.<BossBarImplementation.Provider>service(BossBarImplementation.Provider.class);

      private ImplementationAccessor() {
      }

      @NotNull
      static <I extends BossBarImplementation> I get(@NotNull final BossBar bar, @NotNull final Class<I> type) {
         BossBarImplementation var2 = ((BossBarImpl)bar).implementation;
         if (var2 == null) {
            var2 = ((BossBarImplementation.Provider)SERVICE.get()).create(bar);
            ((BossBarImpl)bar).implementation = var2;
         }

         return (I)(type.cast(var2));
      }
   }
}
