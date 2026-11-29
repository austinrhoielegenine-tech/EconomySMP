package com.zuq3r.core.revxrsal.commands;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.annotation.dynamic.AnnotationReplacer;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.autocomplete.AutoCompleter;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProviders;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.command.PermissionConditionChecker;
import com.zuq3r.core.revxrsal.commands.command.ThreadExecutorCooldownCondition;
import com.zuq3r.core.revxrsal.commands.exception.CommandExceptionHandler;
import com.zuq3r.core.revxrsal.commands.exception.CommandInvocationException;
import com.zuq3r.core.revxrsal.commands.exception.DefaultExceptionHandler;
import com.zuq3r.core.revxrsal.commands.exception.SelfHandledException;
import com.zuq3r.core.revxrsal.commands.exception.ThrowableFromCommand;
import com.zuq3r.core.revxrsal.commands.exception.context.ErrorContext;
import com.zuq3r.core.revxrsal.commands.hook.Hooks;
import com.zuq3r.core.revxrsal.commands.ktx.KotlinFeatureRegistry;
import com.zuq3r.core.revxrsal.commands.node.CommandRegistry;
import com.zuq3r.core.revxrsal.commands.node.DispatcherSettings;
import com.zuq3r.core.revxrsal.commands.node.ParameterNamingStrategy;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.node.parser.BaseCommandRegistry;
import com.zuq3r.core.revxrsal.commands.orphan.OrphanCommand;
import com.zuq3r.core.revxrsal.commands.orphan.OrphanRegistry;
import com.zuq3r.core.revxrsal.commands.orphan.Orphans;
import com.zuq3r.core.revxrsal.commands.parameter.CommandActorSenderResolver;
import com.zuq3r.core.revxrsal.commands.parameter.LengthChecker;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterFactory;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterResolver;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterTypes;
import com.zuq3r.core.revxrsal.commands.parameter.RangeChecker;
import com.zuq3r.core.revxrsal.commands.process.CommandCondition;
import com.zuq3r.core.revxrsal.commands.process.MessageSender;
import com.zuq3r.core.revxrsal.commands.process.ParameterValidator;
import com.zuq3r.core.revxrsal.commands.process.SenderResolver;
import com.zuq3r.core.revxrsal.commands.response.CompletionStageResponseHandler;
import com.zuq3r.core.revxrsal.commands.response.OptionalResponseHandler;
import com.zuq3r.core.revxrsal.commands.response.ResponseHandler;
import com.zuq3r.core.revxrsal.commands.response.SupplierResponseHandler;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Classes;
import com.zuq3r.core.revxrsal.commands.util.Collections;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class Lamp<A extends CommandActor> {
   private final Map<Class<? extends Annotation>, Set<AnnotationReplacer<?>>> annotationReplacers;
   private final ParameterNamingStrategy parameterNamingStrategy;
   private final ParameterTypes<A> parameterTypes;
   private final SuggestionProviders<A> suggestionProviders;
   private final Hooks<A> hooks;
   private final List<SenderResolver<? super A>> senderResolvers;
   private final List<ParameterValidator<A, Object>> validators;
   private final List<CommandCondition<? super A>> commandConditions;
   private final List<ResponseHandler.Factory<? super A>> responseHandlers;
   private final List<CommandPermission.Factory<? super A>> permissionFactories;
   private final MessageSender<? super A, String> messageSender;
   private final MessageSender<? super A, String> errorSender;
   private final Map<Class<?>, Supplier<Object>> dependencies;
   private final CommandExceptionHandler<A> exceptionHandler;
   private final DispatcherSettings<A> dispatcherSettings;
   private final BaseCommandRegistry<A> tree;
   private final AutoCompleter<A> autoCompleter;

   public Lamp(Builder<A> var1) {
      this.annotationReplacers = Collections.<Class<? extends Annotation>, Set<AnnotationReplacer<?>>>copyMap(var1.annotationReplacers);
      this.senderResolvers = Collections.<SenderResolver<A>>copyList(var1.senderResolvers);
      this.validators = Collections.<ParameterValidator<A, Object>>copyList(var1.validators);
      this.responseHandlers = Collections.<ResponseHandler.Factory<A>>copyList(var1.responseHandlers);
      this.commandConditions = Collections.<CommandCondition<A>>copyList(var1.conditions);
      this.permissionFactories = Collections.<CommandPermission.Factory<A>>copyList(var1.permissionFactories);
      this.dependencies = Collections.<Class<?>, Supplier<Object>>copyMap(var1.dependencies);
      this.messageSender = var1.messageSender;
      this.errorSender = var1.errorSender;
      this.parameterNamingStrategy = var1.namingStrategy;
      this.parameterTypes = var1.parameterTypes.build();
      this.suggestionProviders = var1.suggestionProviders.build();
      this.hooks = var1.hooks.build();
      this.exceptionHandler = var1.exceptionHandler;
      this.dispatcherSettings = var1.dispatcherSettings.build();
      this.tree = new BaseCommandRegistry<A>(this);
      this.autoCompleter = AutoCompleter.<A>create(this);
   }

   public static <A extends CommandActor> @NotNull Builder<A> builder() {
      return new Builder<A>();
   }

   public <T> @NotNull ParameterResolver<A, T> resolver(@NotNull CommandParameter var1) {
      return this.resolver(var1.fullType(), var1.annotations());
   }

   public <T> @NotNull ParameterResolver<A, T> resolver(@NotNull Type var1) {
      return this.resolver(var1, AnnotationList.empty());
   }

   public <T> @NotNull ParameterResolver<A, T> resolver(@NotNull Type var1, @NotNull AnnotationList var2) {
      return this.parameterTypes.resolver(var1, var2, this);
   }

   public <T> @NotNull ParameterResolver<A, T> findNextResolver(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull ParameterFactory var3) {
      return this.parameterTypes.findNextResolver(var1, var2, var3, this);
   }

   public @NotNull SuggestionProvider<A> suggestionProvider(Type var1) {
      return this.suggestionProvider(var1, AnnotationList.empty());
   }

   public @NotNull SuggestionProvider<A> suggestionProvider(Type var1, AnnotationList var2) {
      return this.suggestionProviders.provider(var1, var2, this);
   }

   public @NotNull SuggestionProvider<A> suggestionProvider(CommandParameter var1) {
      return this.suggestionProviders.provider(var1, this);
   }

   public SuggestionProvider<A> findNextSuggestionProvider(Type var1, AnnotationList var2, SuggestionProvider.Factory<? super A> var3, Lamp<A> var4) {
      return this.suggestionProviders.findNextProvider(var1, var2, var3, var4);
   }

   public <T> @NotNull ResponseHandler<A, T> responseHandler(@NotNull Type var1, @NotNull AnnotationList var2) {
      for(ResponseHandler.Factory var4 : this.responseHandlers) {
         ResponseHandler var5 = var4.create(var1, var2, this);
         if (var5 != null) {
            return var5;
         }
      }

      return ResponseHandler.<A, T>noOp();
   }

   public @NotNull @Unmodifiable List<ExecutableCommand<A>> register(Object... var1) {
      ArrayList var2 = new ArrayList();

      for(Object var6 : var1) {
         Class var7 = var6 instanceof Class ? (Class)var6 : var6.getClass();
         if (var6 instanceof OrphanCommand) {
            throw new IllegalArgumentException("You cannot register an OrphanCommand directly! You must wrap it using Orphans.path(...).handler(OrphanCommand)");
         }

         if (var6 instanceof Orphans) {
            throw new IllegalArgumentException("You forgot to call .handler(OrphanCommand) in your Orphans.path(...)!");
         }

         if (var6 instanceof OrphanRegistry) {
            OrphanRegistry var8 = (OrphanRegistry)var6;
            var7 = var8.handler().getClass();
            OrphanCommand var9 = var8.handler();
            var2.addAll(this.tree.register(var7, var9, var8.paths()));
         } else {
            var2.addAll(this.tree.register(var7, var6));
         }
      }

      return var2;
   }

   public void unregister(@NotNull ExecutableCommand<A> var1) {
      if (this.hooks.onCommandUnregistered(var1)) {
         this.tree.unregister(var1);
      }

   }

   public void unregisterAllCommands() {
      Hooks var10001 = this.hooks;
      this.tree.unregisterIf(var10001::onCommandUnregistered);
   }

   public void unregisterIf(@NotNull Predicate<ExecutableCommand<A>> var1) {
      this.tree.unregisterIf((var2) -> var1.test(var2) && this.hooks.onCommandUnregistered(var2));
   }

   public void dispatch(@NotNull A var1, String var2) {
      MutableStringStream var3 = StringStream.createMutable(var2);
      this.tree.execute(var1, var3);
   }

   public void dispatch(@NotNull A var1, StringStream var2) {
      MutableStringStream var3 = var2.isMutable() ? (MutableStringStream)var2 : var2.toMutableCopy();
      this.tree.execute(var1, var3);
   }

   public @NotNull CommandRegistry<A> registry() {
      return this.tree;
   }

   public @Unmodifiable @NotNull Map<Class<? extends Annotation>, Set<AnnotationReplacer<?>>> annotationReplacers() {
      return this.annotationReplacers;
   }

   public @Unmodifiable @NotNull List<CommandCondition<? super A>> commandConditions() {
      return this.commandConditions;
   }

   public @NotNull ParameterNamingStrategy parameterNamingStrategy() {
      return this.parameterNamingStrategy;
   }

   public @NotNull ParameterTypes<A> parameterTypes() {
      return this.parameterTypes;
   }

   public @NotNull SuggestionProviders<A> suggestionProviders() {
      return this.suggestionProviders;
   }

   public @NotNull Hooks<A> hooks() {
      return this.hooks;
   }

   public @Unmodifiable @NotNull List<SenderResolver<? super A>> senderResolvers() {
      return this.senderResolvers;
   }

   public @Unmodifiable @NotNull List<ParameterValidator<A, Object>> parameterValidators() {
      return this.validators;
   }

   public <T> @NotNull T dependency(@NotNull Class<T> var1) {
      Supplier var2 = (Supplier)this.dependencies.get(var1);
      if (var2 == null) {
         throw new IllegalStateException("Cannot find a suitable dependency for type " + var1);
      } else {
         Object var3 = var2.get();
         return (T)var3;
      }
   }

   @Internal
   public <T> void validate(A var1, T var2, ParameterNode<A, T> var3) {
      for(ParameterValidator var5 : this.parameterValidators()) {
         var5.validate(var1, var2, var3, this);
      }

   }

   public @NotNull AutoCompleter<A> autoCompleter() {
      return this.autoCompleter;
   }

   public void handleException(@NotNull Throwable var1, @NotNull ErrorContext<A> var2) {
      Preconditions.notNull(var1, "throwable");

      try {
         if (var1 instanceof SelfHandledException) {
            SelfHandledException var3 = (SelfHandledException)var1;
            var3.handle(var2);
         }

         if (var1.getClass().isAnnotationPresent(ThrowableFromCommand.class)) {
            this.exceptionHandler.handleException(var1, var2);
         } else {
            this.dispatcherSettings.stackTraceSanitizer().sanitize(var1);
            this.exceptionHandler.handleException(new CommandInvocationException(var1), var2);
         }

      } catch (Throwable var4) {
         throw new IllegalStateException("The CommandExceptionHandler threw an exception", var4);
      }
   }

   public @NotNull CommandPermission<A> createPermission(AnnotationList var1) {
      for(CommandPermission.Factory var3 : this.permissionFactories) {
         CommandPermission var4 = var3.create(var1, this);
         if (var4 != null) {
            return var4;
         }
      }

      return CommandPermission.<A>alwaysTrue();
   }

   public @NotNull MessageSender<? super A, String> messageSender() {
      return this.messageSender;
   }

   public @NotNull MessageSender<? super A, String> errorSender() {
      return this.errorSender;
   }

   public @NotNull DispatcherSettings<A> dispatcherSettings() {
      return this.dispatcherSettings;
   }

   @Contract("_ -> this")
   public @NotNull Lamp<A> accept(@NotNull LampVisitor<A> var1) {
      var1.visit(this);
      return this;
   }

   public static class Builder<A extends CommandActor> {
      private final ParameterTypes.Builder<A> parameterTypes = ParameterTypes.<A>builder();
      private final SuggestionProviders.Builder<A> suggestionProviders = SuggestionProviders.<A>builder();
      private final Hooks.Builder<A> hooks = Hooks.<A>builder();
      private final List<ParameterValidator<A, Object>> validators = new ArrayList();
      private final List<ResponseHandler.Factory<? super A>> responseHandlers = new ArrayList();
      private final Map<Class<? extends Annotation>, Set<AnnotationReplacer<?>>> annotationReplacers = new LinkedHashMap();
      private final List<SenderResolver<? super A>> senderResolvers = new ArrayList();
      private final List<CommandCondition<? super A>> conditions = new ArrayList();
      private final List<CommandPermission.Factory<A>> permissionFactories = new ArrayList();
      private final Map<Class<?>, Supplier<Object>> dependencies = new HashMap();
      private DispatcherSettings.Builder<A> dispatcherSettings = DispatcherSettings.<A>builder();
      private MessageSender<? super A, String> messageSender = CommandActor::sendRawMessage;
      private MessageSender<? super A, String> errorSender = CommandActor::sendRawError;
      private CommandExceptionHandler<A> exceptionHandler = new DefaultExceptionHandler<A>();
      private ParameterNamingStrategy namingStrategy = ParameterNamingStrategy.lowerCaseWithSpace();

      public Builder() {
         this.parameterValidator(Number.class, RangeChecker.INSTANCE);
         this.parameterValidator(String.class, LengthChecker.INSTANCE);
         this.senderResolver(CommandActorSenderResolver.INSTANCE);
         this.responseHandler(SupplierResponseHandler.INSTANCE);
         this.responseHandler(CompletionStageResponseHandler.INSTANCE);
         this.responseHandler(OptionalResponseHandler.INSTANCE);
         this.commandCondition(PermissionConditionChecker.INSTANCE);
         ThreadExecutorCooldownCondition var1 = new ThreadExecutorCooldownCondition();
         this.commandCondition(var1);
         this.parameterTypes().addContextParameterFactoryLast(var1);
         this.hooks().onPostCommandExecuted(var1);
         this.accept(KotlinFeatureRegistry.INSTANCE);
      }

      public @NotNull Builder<A> parameterNamingStrategy(ParameterNamingStrategy var1) {
         this.namingStrategy = (ParameterNamingStrategy)Preconditions.notNull(var1, "naming strategy");
         return this;
      }

      public ParameterTypes.@NotNull Builder<A> parameterTypes() {
         return this.parameterTypes;
      }

      public @NotNull Builder<A> parameterTypes(@NotNull Consumer<ParameterTypes.Builder<A>> var1) {
         Preconditions.notNull(var1, "consumer");
         var1.accept(this.parameterTypes);
         return this;
      }

      public SuggestionProviders.@NotNull Builder<A> suggestionProviders() {
         return this.suggestionProviders;
      }

      public @NotNull Builder<A> suggestionProviders(@NotNull Consumer<SuggestionProviders.Builder<A>> var1) {
         Preconditions.notNull(var1, "consumer");
         var1.accept(this.suggestionProviders);
         return this;
      }

      public @NotNull Builder<A> dispatcherSettings(@NotNull Consumer<DispatcherSettings.Builder<A>> var1) {
         Preconditions.notNull(var1, "consumer");
         var1.accept(this.dispatcherSettings);
         return this;
      }

      public DispatcherSettings.@NotNull Builder<A> dispatcherSettings() {
         return this.dispatcherSettings;
      }

      public @NotNull Builder<A> dispatcherSettings(@NotNull DispatcherSettings<A> var1) {
         Preconditions.notNull(var1, "dispatcher settings");
         this.dispatcherSettings = var1.toBuilder();
         return this;
      }

      public Hooks.@NotNull Builder<A> hooks() {
         return this.hooks;
      }

      public @NotNull Builder<A> hooks(@NotNull Consumer<Hooks.Builder<A>> var1) {
         Preconditions.notNull(var1, "consumer");
         var1.accept(this.hooks);
         return this;
      }

      public <T extends Annotation> Builder<A> annotationReplacer(@NotNull Class<T> var1, @NotNull AnnotationReplacer<T> var2) {
         Preconditions.notNull(var1, "annotation type");
         Preconditions.notNull(var2, "annotation replacer");
         Classes.checkRetention(var1);
         ((Set)this.annotationReplacers.computeIfAbsent(var1, (var0) -> new HashSet())).add(var2);
         return this;
      }

      public Builder<A> senderResolver(@NotNull SenderResolver<? super A> var1) {
         Preconditions.notNull(var1, "sender resolver");
         this.senderResolvers.add(var1);
         return this;
      }

      public <T> Builder<A> parameterValidator(Class<T> var1, @NotNull ParameterValidator<? super A, T> var2) {
         Preconditions.notNull(var1, "type");
         Preconditions.notNull(var2, "parameter validator");
         Class var3 = Classes.wrap(var1);
         this.validators.add((ParameterValidator)(var2x, var3x, var4, var5) -> {
            if (var3.isAssignableFrom(Classes.wrap(var4.type()))) {
               var2.validate(var2x, var3x, var4, var5);
            }
         });
         return this;
      }

      public <T> Builder<A> responseHandler(Class<T> var1, @NotNull ResponseHandler<? super A, T> var2) {
         Preconditions.notNull(var1, "type");
         return this.responseHandler(ResponseHandler.Factory.forType(var1, var2));
      }

      public Builder<A> responseHandler(ResponseHandler.@NotNull Factory<? super A> var1) {
         Preconditions.notNull(var1, "response handler");
         this.responseHandlers.add(var1);
         return this;
      }

      public Builder<A> commandCondition(@NotNull CommandCondition<? super A> var1) {
         Preconditions.notNull(var1, "command condition");
         this.conditions.add(var1);
         return this;
      }

      public Builder<A> permissionFactory(CommandPermission.@NotNull Factory<? super A> var1) {
         Preconditions.notNull(var1, "permission factory");
         this.permissionFactories.add(var1);
         return this;
      }

      public <T extends Annotation> Builder<A> permissionForAnnotation(@NotNull Class<T> var1, @NotNull Function<@NotNull T, @Nullable CommandPermission<A>> var2) {
         Preconditions.notNull(var1, "annotation type");
         Preconditions.notNull(var2, "permission creator");
         this.permissionFactories.add(CommandPermission.Factory.forAnnotation(var1, var2));
         return this;
      }

      public Builder<A> exceptionHandler(@NotNull CommandExceptionHandler<A> var1) {
         Preconditions.notNull(var1, "exception handler");
         this.exceptionHandler = var1;
         return this;
      }

      public <T> Builder<A> dependency(Class<T> var1, @NotNull T var2) {
         Preconditions.notNull(var1, "dependency type");
         Preconditions.notNull(var2, "dependency");
         this.dependencies.put(var1, (Supplier)() -> var2);
         return this;
      }

      public <T> Builder<A> dependency(Class<T> var1, @NotNull Supplier<T> var2) {
         Preconditions.notNull(var1, "dependency type");
         Preconditions.notNull(var2, "dependency");
         this.dependencies.put(var1, var2);
         return this;
      }

      public Builder<A> defaultMessageSender(@NotNull MessageSender<? super A, String> var1) {
         Preconditions.notNull(var1, "message sender");
         this.messageSender = var1;
         return this;
      }

      public Builder<A> defaultErrorSender(@NotNull MessageSender<? super A, String> var1) {
         Preconditions.notNull(var1, "message sender");
         this.errorSender = var1;
         return this;
      }

      @Contract("_ -> this")
      public @NotNull Builder<A> accept(@NotNull LampBuilderVisitor<? super A> var1) {
         var1.visit(this);
         return this;
      }

      @Contract(
         pure = true,
         value = "-> new"
      )
      public Lamp<A> build() {
         return new Lamp<A>(this);
      }
   }
}
