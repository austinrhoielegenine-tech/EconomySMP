package com.zuq3r.core.net.kyori.adventure.text;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEvent;
import com.zuq3r.core.net.kyori.adventure.text.event.HoverEventSource;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import com.zuq3r.core.net.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TextReplacementRenderer implements ComponentRenderer<State> {
   static final TextReplacementRenderer INSTANCE = new TextReplacementRenderer();

   private TextReplacementRenderer() {
   }

   public @NotNull Component render(final @NotNull Component component, final @NotNull State state) {
      if (!state.running) {
         return component;
      } else {
         boolean var3 = state.firstMatch;
         state.firstMatch = true;
         List var4 = component.children();
         int var5 = var4.size();
         Style var6 = component.style();
         ArrayList var7 = null;
         Object var8 = component;
         if (component instanceof TextComponent) {
            String var9 = ((TextComponent)component).content();
            Matcher var10 = state.pattern.matcher(var9);
            int var11 = 0;

            while(var10.find()) {
               PatternReplacementResult var12 = state.continuer.shouldReplace(var10, ++state.matchCount, state.replaceCount);
               if (var12 != PatternReplacementResult.CONTINUE) {
                  if (var12 == PatternReplacementResult.STOP) {
                     state.running = false;
                     break;
                  }

                  if (var10.start() == 0) {
                     if (var10.end() == var9.length()) {
                        ComponentLike var13 = (ComponentLike)state.replacement.apply(var10, (TextComponent.Builder)Component.text().content(var10.group()).style(component.style()));
                        var8 = var13 == null ? Component.empty() : var13.asComponent();
                        if (((Component)var8).style().hoverEvent() != null) {
                           var6 = var6.hoverEvent((HoverEventSource)null);
                        }

                        var8 = ((Component)var8).style(((Component)var8).style().merge(component.style(), Style.Merge.Strategy.IF_ABSENT_ON_TARGET));
                        if (var7 == null) {
                           var7 = new ArrayList(var5 + ((Component)var8).children().size());
                           var7.addAll(((Component)var8).children());
                        }
                     } else {
                        var8 = Component.text("", component.style());
                        ComponentLike var26 = (ComponentLike)state.replacement.apply(var10, Component.text().content(var10.group()));
                        if (var26 != null) {
                           if (var7 == null) {
                              var7 = new ArrayList(var5 + 1);
                           }

                           var7.add(var26.asComponent());
                        }
                     }
                  } else {
                     if (var7 == null) {
                        var7 = new ArrayList(var5 + 2);
                     }

                     if (state.firstMatch) {
                        var8 = ((TextComponent)component).content(var9.substring(0, var10.start()));
                     } else if (var11 < var10.start()) {
                        var7.add(Component.text(var9.substring(var11, var10.start())));
                     }

                     ComponentLike var27 = (ComponentLike)state.replacement.apply(var10, Component.text().content(var10.group()));
                     if (var27 != null) {
                        var7.add(var27.asComponent());
                     }
                  }

                  ++state.replaceCount;
                  state.firstMatch = false;
                  var11 = var10.end();
               }
            }

            if (var11 < var9.length() && var11 > 0) {
               if (var7 == null) {
                  var7 = new ArrayList(var5);
               }

               var7.add(Component.text(var9.substring(var11)));
            }
         } else if (component instanceof TranslatableComponent) {
            List var16 = ((TranslatableComponent)component).arguments();
            ArrayList var19 = null;
            int var22 = 0;

            for(int var24 = var16.size(); var22 < var24; ++var22) {
               TranslationArgument var28 = (TranslationArgument)var16.get(var22);
               TranslationArgument var14 = var28.value() instanceof Component ? TranslationArgument.component(this.render((Component)var28.value(), state)) : var28;
               if (var14 != var28 && var19 == null) {
                  var19 = new ArrayList(var24);
                  if (var22 > 0) {
                     var19.addAll(var16.subList(0, var22));
                  }
               }

               if (var19 != null) {
                  var19.add(var14);
               }
            }

            if (var19 != null) {
               var8 = ((TranslatableComponent)component).arguments((List)var19);
            }
         }

         if (state.running) {
            if (state.replaceInsideHoverEvents) {
               HoverEvent var17 = var6.hoverEvent();
               if (var17 != null) {
                  HoverEvent var20 = var17.withRenderedValue(this, state);
                  if (var17 != var20) {
                     var8 = ((Component)var8).style((Consumer)((var1) -> var1.hoverEvent(var20)));
                  }
               }
            }

            boolean var18 = true;

            for(int var21 = 0; var21 < var5; ++var21) {
               Component var23 = (Component)var4.get(var21);
               Component var25 = this.render(var23, state);
               if (var25 != var23) {
                  if (var7 == null) {
                     var7 = new ArrayList(var5);
                  }

                  if (var18) {
                     var7.addAll(var4.subList(0, var21));
                  }

                  var18 = false;
               }

               if (var7 != null) {
                  var7.add(var25);
                  var18 = false;
               }
            }
         } else if (var7 != null) {
            var7.addAll(var4);
         }

         state.firstMatch = var3;
         return (Component)(var7 != null ? ((Component)var8).children(var7) : var8);
      }
   }

   static final class State {
      final Pattern pattern;
      final BiFunction<MatchResult, TextComponent.Builder, @Nullable ComponentLike> replacement;
      final TextReplacementConfig.Condition continuer;
      final boolean replaceInsideHoverEvents;
      boolean running = true;
      int matchCount = 0;
      int replaceCount = 0;
      boolean firstMatch = true;

      State(final @NotNull Pattern pattern, final @NotNull BiFunction<MatchResult, TextComponent.Builder, @Nullable ComponentLike> replacement, final TextReplacementConfig.@NotNull Condition continuer, final boolean replaceInsideHoverEvents) {
         this.pattern = pattern;
         this.replacement = replacement;
         this.continuer = continuer;
         this.replaceInsideHoverEvents = replaceInsideHoverEvents;
      }
   }
}
