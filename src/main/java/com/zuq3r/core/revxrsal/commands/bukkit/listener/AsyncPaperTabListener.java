package com.zuq3r.core.revxrsal.commands.bukkit.listener;

import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import java.util.List;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

public final class AsyncPaperTabListener<A extends BukkitCommandActor> implements Listener {
   private final Lamp<A> lamp;
   private final ActorFactory<A> actorFactory;

   public AsyncPaperTabListener(Lamp<A> var1, ActorFactory<A> var2) {
      this.lamp = var1;
      this.actorFactory = var2;
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onAsyncTabComplete(AsyncTabCompleteEvent var1) {
      String var2 = var1.getBuffer();
      if ((var1.isCommand() || var2.startsWith("/")) && var2.indexOf(32) != -1) {
         StringStream var3 = StringStream.create(var2.startsWith("/") ? var2.substring(1) : var2);
         BukkitCommandActor var4 = this.actorFactory.create(var1.getSender(), this.lamp);

         try {
            List var5 = this.lamp.autoCompleter().complete(var4, (StringStream)var3);
            if (var5.isEmpty()) {
               return;
            }

            if (var5.size() == 1 && ((String)var5.get(0)).isEmpty()) {
               var5.set(0, " ");
            }

            for(String var7 : var5) {
               var1.getCompletions().add(var7);
            }

            var1.setHandled(true);
         } catch (Throwable var8) {
         }

      }
   }
}
