package com.zuq3r.core.revxrsal.commands.node.parser;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.CommandPlaceholder;
import com.zuq3r.core.revxrsal.commands.annotation.Dependency;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.command.Potential;
import com.zuq3r.core.revxrsal.commands.exception.UnknownCommandException;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.node.CommandRegistry;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCaller;
import com.zuq3r.core.revxrsal.commands.reflect.MethodCallerFactory;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.CommandPaths;
import com.zuq3r.core.revxrsal.commands.util.Reflections;

@Internal
public final class BaseCommandRegistry<A extends CommandActor> implements CommandRegistry<A> {
   private final List<ExecutableCommand<A>> children;
   private final List<ExecutableCommand<A>> unmodifiableChildren;
   private final Lamp<A> lamp;

   public BaseCommandRegistry(Lamp<A> var1, List<ExecutableCommand<A>> var2) {
      this.children = var2;
      this.lamp = var1;
      this.unmodifiableChildren = Collections.unmodifiableList(var2);
   }

   public BaseCommandRegistry(Lamp<A> var1) {
      this(var1, new ArrayList());
   }

   public List<ExecutableCommand<A>> register(@NotNull Class<?> var1, Object var2) {
      return this.register(var1, var2, (List)null);
   }

   public @NotNull @Unmodifiable List<ExecutableCommand<A>> register(@NotNull Class<?> var1, Object var2, @Nullable List<String> var3) {
      try {
         this.injectDependencies(var1, var2);
         ArrayList var4 = new ArrayList();

         for(Method var6 : Reflections.getAllMethods(var1, true)) {
            AnnotationList var7 = AnnotationList.create(var6).replaceAnnotations(var6, this.lamp.annotationReplacers());
            if (!var7.isEmpty() && this.isCommandMethod(var7)) {
               if (var3 != null && !var7.isEmpty()) {
                  if (var3.isEmpty()) {
                     throw new IllegalArgumentException("Cannot have an OrphanCommand with no paths (supplied from .path())");
                  }

                  String[] var8 = (String[])var3.toArray(new String[0]);
                  var7 = var7.withAnnotations(false, new DynamicCommand(var8));
               }

               MethodCaller.BoundMethodCaller var15 = MethodCallerFactory.defaultFactory().createFor(var6).bindTo(var2);
               CommandFunction var9 = CommandFunctionImpl.create(var6, var7, this.lamp, var15);

               for(String var11 : CommandPaths.parseCommandAnnotations(var1, var9)) {
                  MutableStringStream var12 = StringStream.createMutable(var11);
                  ExecutableCommand var13 = TreeParser.parse(var9, this.lamp, var12);
                  if (this.lamp.hooks().onCommandRegistered(var13)) {
                     this.add(var13);
                     var4.add(var13);
                  }
               }
            }
         }

         return com.zuq3r.core.revxrsal.commands.util.Collections.<ExecutableCommand<A>>copyList(var4);
      } catch (Throwable var14) {
         throw var14;
      }
   }

   private boolean isCommandMethod(AnnotationList var1) {
      return var1.contains(Command.class) || var1.contains(Subcommand.class) || var1.contains(CommandPlaceholder.class);
   }

   private void injectDependencies(Class<?> var1, Object var2) {
      for(Field var6 : var1.getDeclaredFields()) {
         if (var6.isAnnotationPresent(Dependency.class)) {
            if (!var6.isAccessible()) {
               var6.setAccessible(true);
            }

            Object var7 = this.lamp.dependency(var6.getType());

            try {
               var6.set(var2, var7);
            } catch (IllegalAccessException var9) {
               throw new IllegalStateException("Unable to inject dependency value into field " + var6.getName(), var9);
            }
         }
      }

   }

   private void add(@NotNull ExecutableCommand<A> var1) {
      this.children.add(var1);
      Collections.sort(this.children);
   }

   public void execute(@NotNull A var1, @NotNull ExecutableCommand<A> var2, @NotNull MutableStringStream var3) {
      Potential var4 = var2.test(var1, var3);
      if (var4.failed()) {
         var4.handleException();
      } else {
         var4.execute();
      }

   }

   public @NotNull Lamp<A> lamp() {
      return this.lamp;
   }

   public void execute(@NotNull A var1, @NotNull StringStream var2) {
      LinkedList var3 = new LinkedList();
      LinkedList var4 = new LinkedList();
      String var5 = var2.peekUnquotedString();

      for(ExecutableCommand var7 : this.children) {
         if (var7.firstNode().name().equalsIgnoreCase(var5)) {
            MutableStringStream var8 = var2.toMutableCopy();
            Potential var9 = var7.test(var1, var8);
            if (var3.size() >= this.lamp.dispatcherSettings().maximumFailedAttempts()) {
               break;
            }

            if (var9.successful()) {
               var3.add(var9);
            } else {
               var4.add(var9);
            }
         }
      }

      if (var3.isEmpty()) {
         if (var4.isEmpty()) {
            this.lamp.handleException(new UnknownCommandException(var5), ErrorContext.unknownCommand(var1));
         } else {
            this.lamp.dispatcherSettings().failureHandler().handleFailedAttempts(var1, Collections.unmodifiableList(var4), var2);
         }
      } else {
         Collections.sort(var3);
         ((Potential)var3.getFirst()).execute();
      }
   }

   public @NotNull @UnmodifiableView List<ExecutableCommand<A>> commands() {
      return this.unmodifiableChildren;
   }

   public void unregister(@NotNull ExecutableCommand<A> var1) {
      this.children.remove(var1);
   }

   public boolean any(@NotNull Predicate<@NotNull ExecutableCommand<A>> var1) {
      return com.zuq3r.core.revxrsal.commands.util.Collections.any(this.children, var1);
   }

   public @NotNull List<ExecutableCommand<A>> filter(@NotNull Predicate<@NotNull ExecutableCommand<A>> var1) {
      return com.zuq3r.core.revxrsal.commands.util.Collections.<ExecutableCommand<A>>filter(this.children, var1);
   }

   public void unregisterIf(@NotNull Predicate<ExecutableCommand<A>> var1) {
      this.children.removeIf(var1);
   }

   public @NotNull Iterator<ExecutableCommand<A>> iterator() {
      return com.zuq3r.core.revxrsal.commands.util.Collections.<ExecutableCommand<A>>unmodifiableIterator(this.children.iterator());
   }

   private static final class DynamicCommand implements Command {
      private final String[] value;

      private DynamicCommand(String[] var1) {
         this.value = var1;
      }

      public Class<? extends Annotation> annotationType() {
         return Command.class;
      }

      public String[] value() {
         return this.value;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 != null && var1.getClass() == this.getClass()) {
            DynamicCommand var2 = (DynamicCommand)var1;
            return Objects.equals(this.value, var2.value);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return Objects.hash(new Object[]{this.value});
      }

      public String toString() {
         return "DynamicCommand[value=" + Arrays.toString(this.value) + ']';
      }
   }
}
