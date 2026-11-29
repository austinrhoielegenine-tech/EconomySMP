package com.zuq3r.core.revxrsal.commands.command;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Cooldown;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.exception.CooldownException;
import com.zuq3r.core.revxrsal.commands.hook.PostCommandExecutedHook;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ContextParameter;
import com.zuq3r.core.revxrsal.commands.process.CommandCondition;
import com.zuq3r.core.revxrsal.commands.util.Classes;

@Internal
public final class ThreadExecutorCooldownCondition implements CommandCondition<CommandActor>, PostCommandExecutedHook<CommandActor>, ContextParameter.Factory<CommandActor> {
   private static final ScheduledExecutorService COOLDOWN_POOL = Executors.newSingleThreadScheduledExecutor();
   private final Map<UUID, Map<Integer, Long>> cooldowns = new ConcurrentHashMap();

   public void onPostExecuted(@NotNull ExecutableCommand<CommandActor> var1, @NotNull ExecutionContext<CommandActor> var2) {
      Cooldown var3 = (Cooldown)var1.annotations().get(Cooldown.class);
      if (var3 != null && var3.value() != 0L) {
         Map var4 = (Map)this.cooldowns.computeIfAbsent(var2.actor().uniqueId(), (var0) -> new ConcurrentHashMap());
         var4.put(var1.hashCode(), System.currentTimeMillis());
         COOLDOWN_POOL.schedule(() -> (Long)var4.remove(var1.hashCode()), var3.value(), var3.unit());
      }
   }

   public void test(@NotNull ExecutionContext<CommandActor> var1) {
      Cooldown var2 = (Cooldown)var1.command().annotations().get(Cooldown.class);
      if (var2 != null && var2.value() != 0L) {
         UUID var3 = var1.actor().uniqueId();
         Map var4 = (Map)this.cooldowns.get(var3);
         if (var4 != null) {
            Long var5 = (Long)var4.get(var1.command().hashCode());
            if (var5 != null) {
               long var6 = System.currentTimeMillis() - var5;
               long var8 = var2.unit().toMillis(var2.value()) - var6;
               if (var8 > 0L && var8 < 1000L) {
                  var8 = 1000L;
               }

               throw new CooldownException(var8);
            }
         }
      }
   }

   @Nullable
   public <T> ContextParameter<CommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (!CooldownHandle.class.isAssignableFrom(var4)) {
         return null;
      } else {
         Cooldown var5 = (Cooldown)var2.get(Cooldown.class);
         return (var2x, var3x) -> {
            if (var3x.command().annotations().contains(Cooldown.class)) {
               throw new IllegalArgumentException("Cannot have both @Cooldown and CooldownHandle in one command. Either put @Cooldown on the CooldownHandle parameter (@Cooldown(...) CooldownHandle handle), or remove @Cooldown entirely.");
            } else {
               return new BasicHandle(var3x.actor().uniqueId(), var3x.command().hashCode(), var5);
            }
         };
      }
   }

   private class BasicHandle implements CooldownHandle {
      private final UUID actor;
      private final int hashCode;
      private final @Nullable Cooldown cooldown;

      public BasicHandle(UUID var2, @Nullable int var3, Cooldown var4) {
         this.actor = var2;
         this.hashCode = var3;
         this.cooldown = var4;
      }

      public @NotNull CooldownHandle withCooldown(long var1, @NotNull TimeUnit var3) {
         return ThreadExecutorCooldownCondition.this.new BasicHandle(this.actor, this.hashCode, new DynamicCooldown(var1, var3));
      }

      public boolean isOnCooldown() {
         Map var1 = (Map)ThreadExecutorCooldownCondition.this.cooldowns.get(this.actor);
         if (var1 == null) {
            return false;
         } else {
            Long var2 = (Long)var1.get(this.hashCode);
            return var2 != null;
         }
      }

      public long elapsedMillis() {
         Map var1 = (Map)ThreadExecutorCooldownCondition.this.cooldowns.get(this.actor);
         if (var1 == null) {
            return 0L;
         } else {
            Long var2 = (Long)var1.get(this.hashCode);
            return var2 == null ? 0L : System.currentTimeMillis() - var2;
         }
      }

      public void cooldown() {
         if (this.cooldown == null) {
            throw new IllegalArgumentException("cooldown() can only be used if the parameter has @Cooldown on it, otherwise use cooldown(duration, unit) or other overloads.");
         } else {
            this.cooldown(this.cooldown.value(), this.cooldown.unit());
         }
      }

      public void requireNotOnCooldown() {
         if (this.cooldown == null) {
            throw new IllegalArgumentException("requireNotOnCooldown() can only be used if the parameter has @Cooldown on it, otherwise use requireNotOnCooldown(duration, unit) or other overloads.");
         } else {
            this.requireNotOnCooldown(this.cooldown.value(), this.cooldown.unit());
         }
      }

      public void requireNotOnCooldown(long var1, @NotNull TimeUnit var3) {
         long var4 = this.elapsedMillis();
         if (var4 != 0L) {
            long var6 = var3.toMillis(var1) - var4;
            if (var6 > 0L && var6 < 1000L) {
               var6 = 1000L;
            }

            throw new CooldownException(var6);
         }
      }

      public void removeCooldown() {
         Map var1 = (Map)ThreadExecutorCooldownCondition.this.cooldowns.get(this.actor);
         if (var1 != null) {
            var1.remove(this.hashCode);
         }
      }

      public void cooldown(@Range(
   from = 1L,
   to = Long.MAX_VALUE
) long var1, @NotNull TimeUnit var3) {
         Map var4 = (Map)ThreadExecutorCooldownCondition.this.cooldowns.computeIfAbsent(this.actor, (var0) -> new ConcurrentHashMap());
         var4.put(this.hashCode, System.currentTimeMillis());
         ThreadExecutorCooldownCondition.COOLDOWN_POOL.schedule(() -> (Long)var4.remove(this.hashCode), var1, var3);
      }

      public long remainingTimeMillis() {
         if (this.cooldown == null) {
            throw new IllegalArgumentException("remainingTimeMillis() can only be used if the parameter has @Cooldown on it, otherwise use remainingTimeMillis(duration, unit) or other overloads.");
         } else {
            return this.remainingTime(this.cooldown.value(), this.cooldown.unit(), TimeUnit.MILLISECONDS);
         }
      }

      public long remainingTime(@NotNull TimeUnit var1) {
         return var1.convert(this.remainingTimeMillis(), TimeUnit.MILLISECONDS);
      }

      private class DynamicCooldown implements Cooldown {
         private final long value;
         private final TimeUnit unit;

         public DynamicCooldown(long var2, TimeUnit var4) {
            this.value = var2;
            this.unit = var4;
         }

         public long value() {
            return this.value;
         }

         public TimeUnit unit() {
            return this.unit;
         }

         public Class<? extends Annotation> annotationType() {
            return Cooldown.class;
         }
      }
   }
}
