package com.zuq3r.core.economy.commands.suggestions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/commands/suggestions/OnlinePlayerSuggestions;", "", "<init>", "()V", "provider", "Lcom/zuq3r/core/revxrsal/commands/autocomplete/SuggestionProvider;", "Lcom/zuq3r/core/revxrsal/commands/bukkit/actor/BukkitCommandActor;", "getProvider", "()Lcom/zuq3r/core/revxrsal/commands/autocomplete/SuggestionProvider;", "Economy"}
)
@SourceDebugExtension({"SMAP\nOnlinePlayerSuggestions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlinePlayerSuggestions.kt\ncom/zuq3r/core/economy/commands/suggestions/OnlinePlayerSuggestions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,13:1\n1563#2:14\n1634#2,3:15\n*S KotlinDebug\n*F\n+ 1 OnlinePlayerSuggestions.kt\ncom/zuq3r/core/economy/commands/suggestions/OnlinePlayerSuggestions\n*L\n11#1:14\n11#1:15,3\n*E\n"})
public final class OnlinePlayerSuggestions {
   @NotNull
   public static final OnlinePlayerSuggestions INSTANCE = new OnlinePlayerSuggestions();
   @NotNull
   private static final SuggestionProvider<BukkitCommandActor> provider = OnlinePlayerSuggestions::provider$lambda$0;

   private OnlinePlayerSuggestions() {
   }

   @NotNull
   public final SuggestionProvider<BukkitCommandActor> getProvider() {
      return provider;
   }

   private static final Collection provider$lambda$0(ExecutionContext context) {
      Intrinsics.checkNotNullParameter(context, "context");
      Collection var10000 = EconomyPlugin.Companion.getINSTANCE().getCUY().getServer().getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
      Collection onlinePlayers = var10000;
      Iterable $this$map$iv = (Iterable)onlinePlayers;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         Player it = (Player)item$iv$iv;
         int var10 = 0;
         destination$iv$iv.add(it.getName());
      }

      return (Collection)((List)destination$iv$iv);
   }
}
