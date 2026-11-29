package com.zuq3r.core.economy.commands.suggestions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.ui.profile.ProfileHomeMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/commands/suggestions/AvailableHomeSuggestions;", "", "<init>", "()V", "provider", "Lcom/zuq3r/core/revxrsal/commands/autocomplete/SuggestionProvider;", "Lcom/zuq3r/core/revxrsal/commands/bukkit/actor/BukkitCommandActor;", "getProvider", "()Lcom/zuq3r/core/revxrsal/commands/autocomplete/SuggestionProvider;", "Economy"}
)
public final class AvailableHomeSuggestions {
   @NotNull
   public static final AvailableHomeSuggestions INSTANCE = new AvailableHomeSuggestions();
   @NotNull
   private static final SuggestionProvider<BukkitCommandActor> provider = AvailableHomeSuggestions::provider$lambda$0;

   private AvailableHomeSuggestions() {
   }

   @NotNull
   public final SuggestionProvider<BukkitCommandActor> getProvider() {
      return provider;
   }

   private static final Collection provider$lambda$0(ExecutionContext context) {
      Intrinsics.checkNotNullParameter(context, "context");
      CommandSender var3 = ((BukkitCommandActor)context.actor()).sender();
      Player var10000 = var3 instanceof Player ? (Player)var3 : null;
      if ((var3 instanceof Player ? (Player)var3 : null) == null) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         Player player = var10000;
         EconomyPlugin plugin = EconomyPlugin.Companion.getINSTANCE();
         ProfileManager var10 = plugin.getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var11 = var10.getProfile(var10001);
         if (var11 == null) {
            return (Collection)CollectionsKt.emptyList();
         } else {
            Profile profile = var11;
            int maxSlots = ProfileHomeMenu.Companion.calculateMaxHomeSlots(player);
            List suggestions = (List)(new ArrayList());
            int id = 1;
            if (id <= maxSlots) {
               while(true) {
                  String coords = profile.getHomes().getHomeCoords(id);
                  if (((CharSequence)coords).length() != 0) {
                     String name = profile.getHomes().getHomeName(id);
                     if (((CharSequence)name).length() > 0) {
                        suggestions.add(name);
                     } else {
                        suggestions.add(String.valueOf(id));
                     }
                  }

                  if (id == maxSlots) {
                     break;
                  }

                  ++id;
               }
            }

            return (Collection)suggestions;
         }
      }
   }
}
