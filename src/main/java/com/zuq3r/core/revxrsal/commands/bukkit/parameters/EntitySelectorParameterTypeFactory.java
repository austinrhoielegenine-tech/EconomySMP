package com.zuq3r.core.revxrsal.commands.bukkit.parameters;

import com.google.common.collect.ForwardingList;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.EmptyEntitySelectorException;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.MalformedEntitySelectorException;
import com.zuq3r.core.revxrsal.commands.exception.CommandErrorException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Classes;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class EntitySelectorParameterTypeFactory implements ParameterType.Factory<BukkitCommandActor> {
   public <T> @Nullable ParameterType<BukkitCommandActor, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<BukkitCommandActor> var3) {
      Class var4 = Classes.getRawType(var1);
      if (var4 != EntitySelector.class) {
         return null;
      } else {
         Class var5 = Classes.getRawType(Classes.getFirstGeneric(var1, Entity.class)).asSubclass(Entity.class);
         return new EntitySelectorParameterType(var5);
      }
   }

   static final class EntitySelectorParameterType implements ParameterType<BukkitCommandActor, EntitySelector<?>> {
      private final Class<?> entityType;

      public EntitySelectorParameterType(Class<?> var1) {
         this.entityType = var1;
      }

      public EntitySelector<?> parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<BukkitCommandActor> var2) {
         String var3 = var1.readString();

         try {
            ArrayList var4 = new ArrayList(Bukkit.getServer().selectEntities(((BukkitCommandActor)var2.actor()).sender(), var3));
            var4.removeIf((var1x) -> !this.entityType.isInstance(var1x));
            if (var4.isEmpty()) {
               throw new EmptyEntitySelectorException(var3);
            } else {
               return new SelectorList(var4);
            }
         } catch (IllegalArgumentException var5) {
            throw new MalformedEntitySelectorException(var3, var5.getCause().getMessage());
         } catch (NoSuchMethodError var6) {
            throw new CommandErrorException("Entity selectors on legacy versions are not supported yet!", new Object[0]);
         }
      }
   }

   static final class SelectorList<E extends Entity> extends ForwardingList<E> implements EntitySelector<E> {
      private final List<E> entities;

      public SelectorList(List<E> var1) {
         this.entities = (List)Preconditions.notNull(var1, "entities list");
      }

      protected List<E> delegate() {
         return this.entities;
      }
   }
}
