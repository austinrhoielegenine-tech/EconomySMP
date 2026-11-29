package com.zuq3r.core.economy.commands.suggestions;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/commands/suggestions/ProfileStatsSuggestions;", "", "<init>", "()V", "provider", "Lcom/zuq3r/core/revxrsal/commands/autocomplete/SuggestionProvider;", "Lcom/zuq3r/core/revxrsal/commands/bukkit/actor/BukkitCommandActor;", "getProvider", "()Lcom/zuq3r/core/revxrsal/commands/autocomplete/SuggestionProvider;", "Economy"}
)
public final class ProfileStatsSuggestions {
   @NotNull
   public static final ProfileStatsSuggestions INSTANCE = new ProfileStatsSuggestions();
   @NotNull
   private static final SuggestionProvider<BukkitCommandActor> provider = ProfileStatsSuggestions::provider$lambda$0;

   private ProfileStatsSuggestions() {
   }

   @NotNull
   public final SuggestionProvider<BukkitCommandActor> getProvider() {
      return provider;
   }

   private static final Collection provider$lambda$0(ExecutionContext <unused var>) {
      Intrinsics.checkNotNullParameter(<unused var>, "<unused var>");
      String[] var1 = new String[]{"money", "shards", "kills", "deaths", "killstreak", "highestkillstreak", "blocksplaced", "blocksbroken", "mobskilled", "moneyspent", "moneymade", "playtime"};
      return (Collection)CollectionsKt.listOf(var1);
   }
}
