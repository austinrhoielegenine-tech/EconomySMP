package com.zuq3r.core.net.kyori.adventure.text;

import java.util.Iterator;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.internal.Internals;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class JoinConfigurationImpl implements JoinConfiguration {
   static final Function<ComponentLike, Component> DEFAULT_CONVERTOR = ComponentLike::asComponent;
   static final Predicate<ComponentLike> DEFAULT_PREDICATE = (var0) -> true;
   static final JoinConfigurationImpl NULL = new JoinConfigurationImpl();
   static final JoinConfiguration STANDARD_NEW_LINES = JoinConfiguration.separator(Component.newline());
   static final JoinConfiguration STANDARD_SPACES = JoinConfiguration.separator(Component.space());
   static final JoinConfiguration STANDARD_COMMA_SEPARATED = JoinConfiguration.separator(Component.text(","));
   static final JoinConfiguration STANDARD_COMMA_SPACE_SEPARATED = JoinConfiguration.separator(Component.text(", "));
   static final JoinConfiguration STANDARD_ARRAY_LIKE = (JoinConfiguration)JoinConfiguration.builder().separator(Component.text(", ")).prefix(Component.text("[")).suffix(Component.text("]")).build();
   private final Component prefix;
   private final Component suffix;
   private final Component separator;
   private final Component lastSeparator;
   private final Component lastSeparatorIfSerial;
   private final Function<ComponentLike, Component> convertor;
   private final Predicate<ComponentLike> predicate;
   private final Style rootStyle;

   private JoinConfigurationImpl() {
      this.prefix = null;
      this.suffix = null;
      this.separator = null;
      this.lastSeparator = null;
      this.lastSeparatorIfSerial = null;
      this.convertor = DEFAULT_CONVERTOR;
      this.predicate = DEFAULT_PREDICATE;
      this.rootStyle = Style.empty();
   }

   private JoinConfigurationImpl(final @NotNull BuilderImpl builder) {
      this.prefix = ComponentLike.unbox(builder.prefix);
      this.suffix = ComponentLike.unbox(builder.suffix);
      this.separator = ComponentLike.unbox(builder.separator);
      this.lastSeparator = ComponentLike.unbox(builder.lastSeparator);
      this.lastSeparatorIfSerial = ComponentLike.unbox(builder.lastSeparatorIfSerial);
      this.convertor = builder.convertor;
      this.predicate = builder.predicate;
      this.rootStyle = builder.rootStyle;
   }

   public @Nullable Component prefix() {
      return this.prefix;
   }

   public @Nullable Component suffix() {
      return this.suffix;
   }

   public @Nullable Component separator() {
      return this.separator;
   }

   public @Nullable Component lastSeparator() {
      return this.lastSeparator;
   }

   public @Nullable Component lastSeparatorIfSerial() {
      return this.lastSeparatorIfSerial;
   }

   public @NotNull Function<ComponentLike, Component> convertor() {
      return this.convertor;
   }

   public @NotNull Predicate<ComponentLike> predicate() {
      return this.predicate;
   }

   public @NotNull Style parentStyle() {
      return this.rootStyle;
   }

   public JoinConfiguration.@NotNull Builder toBuilder() {
      return new BuilderImpl(this);
   }

   public @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("prefix", (Object)this.prefix), ExaminableProperty.of("suffix", (Object)this.suffix), ExaminableProperty.of("separator", (Object)this.separator), ExaminableProperty.of("lastSeparator", (Object)this.lastSeparator), ExaminableProperty.of("lastSeparatorIfSerial", (Object)this.lastSeparatorIfSerial), ExaminableProperty.of("convertor", (Object)this.convertor), ExaminableProperty.of("predicate", (Object)this.predicate), ExaminableProperty.of("rootStyle", (Object)this.rootStyle));
   }

   public String toString() {
      return Internals.toString(this);
   }

   @Contract(
      pure = true
   )
   static @NotNull Component join(final @NotNull JoinConfiguration config, final @NotNull Iterable<? extends ComponentLike> components) {
      Objects.requireNonNull(config, "config");
      Objects.requireNonNull(components, "components");
      Iterator var2 = components.iterator();
      if (!var2.hasNext()) {
         return singleElementJoin(config, (ComponentLike)null);
      } else {
         ComponentLike var3 = (ComponentLike)Objects.requireNonNull((ComponentLike)var2.next(), "Null elements in \"components\" are not allowed");
         int var4 = 0;
         if (!var2.hasNext()) {
            return singleElementJoin(config, var3);
         } else {
            Component var5 = config.prefix();
            Component var6 = config.suffix();
            Function var7 = config.convertor();
            Predicate var8 = config.predicate();
            Style var9 = config.parentStyle();
            boolean var10 = var9 != Style.empty();
            Component var11 = config.separator();
            boolean var12 = var11 != null;
            TextComponent.Builder var13 = var10 ? (TextComponent.Builder)Component.text().style(var9) : Component.text();
            if (var5 != null) {
               var13.append(var5);
            }

            while(var3 != null) {
               if (!var8.test(var3)) {
                  if (!var2.hasNext()) {
                     break;
                  }

                  var3 = (ComponentLike)var2.next();
               } else {
                  var13.append((Component)Objects.requireNonNull((Component)var7.apply(var3), "Null output from \"convertor\" is not allowed"));
                  ++var4;
                  if (!var2.hasNext()) {
                     var3 = null;
                  } else {
                     var3 = (ComponentLike)Objects.requireNonNull((ComponentLike)var2.next(), "Null elements in \"components\" are not allowed");
                     if (var2.hasNext()) {
                        if (var12) {
                           var13.append(var11);
                        }
                     } else {
                        Component var14 = null;
                        if (var4 > 1) {
                           var14 = config.lastSeparatorIfSerial();
                        }

                        if (var14 == null) {
                           var14 = config.lastSeparator();
                        }

                        if (var14 == null) {
                           var14 = config.separator();
                        }

                        if (var14 != null) {
                           var13.append(var14);
                        }
                     }
                  }
               }
            }

            if (var6 != null) {
               var13.append(var6);
            }

            return var13.build();
         }
      }
   }

   static @NotNull Component singleElementJoin(final @NotNull JoinConfiguration config, final @Nullable ComponentLike component) {
      Component var2 = config.prefix();
      Component var3 = config.suffix();
      Function var4 = config.convertor();
      Predicate var5 = config.predicate();
      Style var6 = config.parentStyle();
      boolean var7 = var6 != Style.empty();
      if (var2 == null && var3 == null) {
         Object var9;
         if (component != null && var5.test(component)) {
            var9 = (Component)var4.apply(component);
         } else {
            var9 = Component.empty();
         }

         return (Component)(var7 ? ((TextComponent.Builder)((TextComponent.Builder)Component.text().style(var6)).append((Component)var9)).build() : var9);
      } else {
         TextComponent.Builder var8 = Component.text();
         if (var2 != null) {
            var8.append(var2);
         }

         if (component != null && var5.test(component)) {
            var8.append((Component)var4.apply(component));
         }

         if (var3 != null) {
            var8.append(var3);
         }

         return var7 ? ((TextComponent.Builder)((TextComponent.Builder)Component.text().style(var6)).append(var8)).build() : var8.build();
      }
   }

   static final class BuilderImpl implements JoinConfiguration.Builder {
      private ComponentLike prefix;
      private ComponentLike suffix;
      private ComponentLike separator;
      private ComponentLike lastSeparator;
      private ComponentLike lastSeparatorIfSerial;
      private Function<ComponentLike, Component> convertor;
      private Predicate<ComponentLike> predicate;
      private Style rootStyle;

      BuilderImpl() {
         this(JoinConfigurationImpl.NULL);
      }

      private BuilderImpl(final @NotNull JoinConfigurationImpl joinConfig) {
         this.separator = joinConfig.separator;
         this.lastSeparator = joinConfig.lastSeparator;
         this.prefix = joinConfig.prefix;
         this.suffix = joinConfig.suffix;
         this.convertor = joinConfig.convertor;
         this.lastSeparatorIfSerial = joinConfig.lastSeparatorIfSerial;
         this.predicate = joinConfig.predicate;
         this.rootStyle = joinConfig.rootStyle;
      }

      public JoinConfiguration.@NotNull Builder prefix(final @Nullable ComponentLike prefix) {
         this.prefix = prefix;
         return this;
      }

      public JoinConfiguration.@NotNull Builder suffix(final @Nullable ComponentLike suffix) {
         this.suffix = suffix;
         return this;
      }

      public JoinConfiguration.@NotNull Builder separator(final @Nullable ComponentLike separator) {
         this.separator = separator;
         return this;
      }

      public JoinConfiguration.@NotNull Builder lastSeparator(final @Nullable ComponentLike lastSeparator) {
         this.lastSeparator = lastSeparator;
         return this;
      }

      public JoinConfiguration.@NotNull Builder lastSeparatorIfSerial(final @Nullable ComponentLike lastSeparatorIfSerial) {
         this.lastSeparatorIfSerial = lastSeparatorIfSerial;
         return this;
      }

      public JoinConfiguration.@NotNull Builder convertor(final @NotNull Function<ComponentLike, Component> convertor) {
         this.convertor = (Function)Objects.requireNonNull(convertor, "convertor");
         return this;
      }

      public JoinConfiguration.@NotNull Builder predicate(final @NotNull Predicate<ComponentLike> predicate) {
         this.predicate = (Predicate)Objects.requireNonNull(predicate, "predicate");
         return this;
      }

      public JoinConfiguration.@NotNull Builder parentStyle(final @NotNull Style parentStyle) {
         this.rootStyle = (Style)Objects.requireNonNull(parentStyle, "rootStyle");
         return this;
      }

      public @NotNull JoinConfiguration build() {
         return new JoinConfigurationImpl(this);
      }
   }
}
