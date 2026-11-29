package com.zuq3r.core.economy.managers;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bson.Document;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProgressData;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.utils.DebugUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\fJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0018J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J \u0010 \u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0006\u0010\"\u001a\u00020\u000fJ\u0006\u0010#\u001a\u00020\u000fJ\u0018\u0010$\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010%J\u0018\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010%J\u0018\u0010'\u001a\u0004\u0018\u00010\f2\u0006\u0010(\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010+R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"},
   d2 = {"Lcom/zuq3r/core/economy/managers/ProfileManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "profiles", "", "Ljava/util/UUID;", "Lcom/zuq3r/core/economy/data/profile/Profile;", "createProfile", "", "player", "Lorg/bukkit/entity/Player;", "getProfile", "uuid", "removeProfile", "profile", "deleteProfile", "getAllProfiles", "", "saveHome", "location", "Lorg/bukkit/Location;", "home", "", "getRawHome", "", "setRawHome", "value", "saveAllProfiles", "clearAllProfiles", "loadOfflineProfile", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStatsOnly", "playerExistsInDatabase", "username", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "(Lcom/zuq3r/core/economy/data/profile/Profile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "Economy"}
)
@SourceDebugExtension({"SMAP\nProfileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileManager.kt\ncom/zuq3r/core/economy/managers/ProfileManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,308:1\n216#2,2:309\n216#2,2:311\n*S KotlinDebug\n*F\n+ 1 ProfileManager.kt\ncom/zuq3r/core/economy/managers/ProfileManager\n*L\n287#1:309,2\n293#1:311,2\n*E\n"})
public final class ProfileManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ProfileManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<UUID, Profile> profiles = (Map)(new ConcurrentHashMap());

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final void createProfile(Player player) {
      UUID var10002 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10002, "getUniqueId(...)");
      Profile existing = new Profile(var10002);
      int var5 = 0;
      if (((CharSequence)existing.getUsername()).length() == 0) {
         String var10001 = player.getName();
         Intrinsics.checkNotNullExpressionValue(var10001, "getName(...)");
         existing.setUsername(var10001);
      }

      final Profile newProfile = existing;
      existing = (Profile)this.profiles.putIfAbsent(player.getUniqueId(), existing);
      if (existing == null) {
         DebugUtils var10000 = DebugUtils.INSTANCE;
         String var7 = player.getName();
         var10000.logDebug("PROFILE", "Creating new profile object for " + var7 + " (" + player.getUniqueId() + ")");
         BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProfileManager var10000 = ProfileManager.this;
                     Profile var10001 = newProfile;
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.load(var10001, var10002) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, 3, (Object)null);
      }

   }

   @Nullable
   public final Profile getProfile(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Profile cachedProfile = (Profile)this.profiles.get(uuid);
      if (cachedProfile != null) {
         return cachedProfile;
      } else {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null && player.isOnline()) {
            this.createProfile(player);
            return (Profile)this.profiles.get(uuid);
         } else {
            return null;
         }
      }
   }

   public final void removeProfile(@NotNull final Profile profile) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      DebugUtils.INSTANCE.logDebug("PROFILE", "Initiating removal/save for " + profile.getUuid() + ".");
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ProfileManager var10000 = ProfileManager.this;
                  Profile var10001 = profile;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.save(var10001, var10002) == var3) {
                     return var3;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Player player = Bukkit.getPlayer(profile.getUuid());
            if (player != null && player.isOnline()) {
               DebugUtils.INSTANCE.logDebug("PROFILE", "Profile for " + profile.getUuid() + " NOT removed from memory because player is online.");
            } else if (ProfileManager.this.profiles.remove(profile.getUuid(), profile)) {
               DebugUtils.INSTANCE.logDebug("PROFILE", "Profile for " + profile.getUuid() + " removed from memory after save.");
            } else {
               DebugUtils.INSTANCE.logDebug("PROFILE", "Profile for " + profile.getUuid() + " was already replaced or removed.");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 3, (Object)null);
   }

   public final void deleteProfile(@NotNull final UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  CoroutineContext var10000 = (CoroutineContext)Dispatchers.getIO();
                  Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              DatabaseAdapter var10000 = ProfileManager.this.getPlugin().getDatabaseAdapter();
                              UUID var10001 = uuid;
                              Continuation var10002 = (Continuation)this;
                              this.label = 1;
                              if (var10000.deleteProfile(var10001, var10002) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  };
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (BuildersKt.withContext(var10000, var10001, var10002) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ProfileManager.this.profiles.remove(uuid);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 3, (Object)null);
   }

   @NotNull
   public final Collection<Profile> getAllProfiles() {
      return this.profiles.values();
   }

   public final void saveHome(@NotNull Profile profile, @Nullable Location location, int home) {
      String var10000;
      label25: {
         Intrinsics.checkNotNullParameter(profile, "profile");
         if (location != null) {
            int var8 = 0;
            var10000 = location.getX() + "," + location.getY() + "," + location.getZ() + "," + location.getYaw() + "," + location.getPitch() + "," + location.getWorld().getName();
            if (var10000 != null) {
               break label25;
            }
         }

         var10000 = "";
      }

      String newCoords = var10000;
      if (((CharSequence)newCoords).length() == 0) {
         DebugUtils.INSTANCE.logDebug("HOME", "Deleting home " + home + " for " + profile.getUuid());
         this.setRawHome(profile, home, "");
      } else {
         DebugUtils.INSTANCE.logDebug("HOME", "Saving home " + home + " for " + profile.getUuid() + " at " + newCoords);
         String currentRaw = this.getRawHome(profile, home);
         if (StringsKt.contains$default((CharSequence)currentRaw, (CharSequence)"|", false, 2, (Object)null)) {
            String name = StringsKt.substringAfter$default(currentRaw, "|", (String)null, 2, (Object)null);
            var10000 = newCoords + "|" + name;
         } else {
            var10000 = newCoords;
         }

         String finalValue = var10000;
         this.setRawHome(profile, home, finalValue);
      }
   }

   private final String getRawHome(Profile profile, int home) {
      String var10000;
      switch (home) {
         case 1 -> var10000 = profile.getHomes().getHome1();
         case 2 -> var10000 = profile.getHomes().getHome2();
         case 3 -> var10000 = profile.getHomes().getHome3();
         case 4 -> var10000 = profile.getHomes().getHome4();
         case 5 -> var10000 = profile.getHomes().getHome5();
         case 6 -> var10000 = profile.getHomes().getHome6();
         case 7 -> var10000 = profile.getHomes().getHome7();
         case 8 -> var10000 = profile.getHomes().getHome8();
         case 9 -> var10000 = profile.getHomes().getHome9();
         case 10 -> var10000 = profile.getHomes().getHome10();
         default -> var10000 = "";
      }

      return var10000;
   }

   private final void setRawHome(Profile profile, int home, String value) {
      switch (home) {
         case 1 -> profile.getHomes().setHome1(value);
         case 2 -> profile.getHomes().setHome2(value);
         case 3 -> profile.getHomes().setHome3(value);
         case 4 -> profile.getHomes().setHome4(value);
         case 5 -> profile.getHomes().setHome5(value);
         case 6 -> profile.getHomes().setHome6(value);
         case 7 -> profile.getHomes().setHome7(value);
         case 8 -> profile.getHomes().setHome8(value);
         case 9 -> profile.getHomes().setHome9(value);
         case 10 -> profile.getHomes().setHome10(value);
      }

   }

   public final void saveAllProfiles() {
      BuildersKt.runBlocking$default((CoroutineContext)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         int I$0;
         int I$1;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Iterable $this$forEach$iv;
            ProfileManager var3;
            int $i$f$forEach;
            Iterator var5;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$forEach$iv = (Iterable)ProfileManager.this.getAllProfiles();
                  var3 = ProfileManager.this;
                  $i$f$forEach = 0;
                  var5 = $this$forEach$iv.iterator();
                  break;
               case 1:
                  int var8 = this.I$1;
                  $i$f$forEach = this.I$0;
                  Profile profile = (Profile)this.L$4;
                  Object element$iv = this.L$3;
                  var5 = (Iterator)this.L$2;
                  var3 = (ProfileManager)this.L$1;
                  $this$forEach$iv = (Iterable)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while(var5.hasNext()) {
               Object element$iv = var5.next();
               Profile profile = (Profile)element$iv;
               int var12 = 0;
               this.L$0 = SpillingKt.nullOutSpilledVariable($this$forEach$iv);
               this.L$1 = var3;
               this.L$2 = var5;
               this.L$3 = SpillingKt.nullOutSpilledVariable(element$iv);
               this.L$4 = SpillingKt.nullOutSpilledVariable(profile);
               this.I$0 = $i$f$forEach;
               this.I$1 = var12;
               this.label = 1;
               if (var3.save(profile, this) == var9) {
                  return var9;
               }
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 1, (Object)null);
   }

   public final void clearAllProfiles() {
      this.profiles.clear();
   }

   @Nullable
   public final Object loadOfflineProfile(@NotNull final UUID uuid, @NotNull Continuation<? super Profile> $completion) {
      Profile cached = (Profile)this.profiles.get(uuid);
      return cached != null ? cached : BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Profile>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var4 = ProfileManager.this.getPlugin().getDatabaseAdapter();
                  UUID var10001 = uuid;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = var4.loadProfile(var10001, var10002);
                  if (var10000 == var3) {
                     return var3;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Profile profile = (Profile)var10000;
            if (profile != null) {
               profile.setLoaded(true);
            }

            return profile;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Profile> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object loadStatsOnly(@NotNull final UUID uuid, @NotNull Continuation<? super Profile> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Profile>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var3 = ProfileManager.this.getPlugin().getDatabaseAdapter();
                  UUID var10001 = uuid;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = var3.loadStatsOnly(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Profile> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object playerExistsInDatabase(@NotNull final String username, @NotNull Continuation<? super UUID> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super UUID>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DatabaseAdapter var3 = ProfileManager.this.getPlugin().getDatabaseAdapter();
                  String var10001 = username;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = var3.playerExistsByUsername(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super UUID> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   private final Object load(final Profile profile, Continuation<? super Unit> $completion) {
      label48: {
         if ($completion instanceof Continuation $continuation) {
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label48;
            }
         }

         $continuation = new ContinuationImpl(this, $completion) {
            Object L$0;
            // $FF: synthetic field
            Object result;
            int label;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return ProfileManager.this.load((Profile)null, (Continuation)this);
            }
         };
      }

      Exception var10000;
      label41: {
         Object $result = $continuation.result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DebugUtils.INSTANCE.logDebug("STATS_LOAD", "Attempting to load stats for " + profile.getUuid());

               try {
                  CoroutineContext var10 = (CoroutineContext)Dispatchers.getIO();
                  Function2 var13 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;
                     // $FF: synthetic field
                     private Object L$0;

                     public final Object invokeSuspend(Object $result) {
                        CoroutineScope $this$withContext = (CoroutineScope)this.L$0;
                        Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              DatabaseAdapter var10 = ProfileManager.this.getPlugin().getDatabaseAdapter();
                              UUID var10001 = profile.getUuid();
                              Continuation var10002 = (Continuation)this;
                              this.L$0 = $this$withContext;
                              this.label = 1;
                              var10000 = var10.loadProfile(var10001, var10002);
                              if (var10000 == var9) {
                                 return var9;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = $result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        Profile var11 = (Profile)var10000;
                        if (var11 == null) {
                           Profile var6 = profile;
                           int var8 = 0;
                           DebugUtils.INSTANCE.logDebug("STATS_LOAD", "No data found in database for " + var6.getUuid() + ". Initializing with defaults.");
                           var6.setLoaded(true);
                           return Unit.INSTANCE;
                        } else {
                           Profile loadedData = var11;
                           String loadedStats = DebugUtils.INSTANCE.formatStats(loadedData);
                           DebugUtils var12 = DebugUtils.INSTANCE;
                           UUID var13 = profile.getUuid();
                           var12.logDebug("STATS_LOAD", "Data loaded for " + var13 + ". Summary: " + loadedStats);
                           profile.setUsername(loadedData.getUsername());
                           profile.setShards(loadedData.getShards());
                           profile.setMoney(loadedData.getMoney());
                           profile.setPlaytime(loadedData.getPlaytime());
                           profile.setKills(loadedData.getKills());
                           profile.setDeaths(loadedData.getDeaths());
                           profile.setKillStreak(loadedData.getKillStreak());
                           profile.setHighestKillStreak(loadedData.getHighestKillStreak());
                           profile.setBlocksPlaced(loadedData.getBlocksPlaced());
                           profile.setBlocksBroken(loadedData.getBlocksBroken());
                           profile.setMobsKilled(loadedData.getMobsKilled());
                           profile.setMoneySpent(loadedData.getMoneySpent());
                           profile.setMoneyMade(loadedData.getMoneyMade());
                           profile.setHomes(loadedData.getHomes());
                           profile.setSettings(loadedData.getSettings());
                           profile.setSellHistory(loadedData.getSellHistory());
                           profile.setStats(loadedData.getStats());
                           profile.setLoaded(true);
                           return Unit.INSTANCE;
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        Function2 var3 = new <anonymous constructor>($completion);
                        var3.L$0 = value;
                        return (Continuation)var3;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  };
                  $continuation.L$0 = profile;
                  $continuation.label = 1;
                  var11 = BuildersKt.withContext(var10, var13, $continuation);
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var12 = false;
                  break label41;
               }

               if (var11 == var6) {
                  return var6;
               }
               break;
            case 1:
               profile = (Profile)$continuation.L$0;

               try {
                  ResultKt.throwOnFailure($result);
                  break;
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label41;
               }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            return Unit.INSTANCE;
         } catch (Exception var7) {
            var10000 = var7;
            boolean var14 = false;
         }
      }

      Exception e = var10000;
      this.getPlugin().getCUY().getLogger().severe("CRITICAL: Failed to load profile for " + profile.getUuid() + "!");
      e.printStackTrace();
      return Unit.INSTANCE;
   }

   @Nullable
   public final Object save(@NotNull final Profile profile, @NotNull Continuation<? super Unit> $completion) {
      if (!profile.getLoaded()) {
         DebugUtils.INSTANCE.logDebug("STATS_SAVE", "Aborting save for " + profile.getUuid() + " because profile is NOT fully loaded yet. This prevents stats resets.");
         return Unit.INSTANCE;
      } else {
         String statsSummary = DebugUtils.INSTANCE.formatStats(profile);
         DebugUtils var10000 = DebugUtils.INSTANCE;
         UUID var10002 = profile.getUuid();
         var10000.logDebug("STATS_SAVE", "Attempting to save stats for " + var10002 + " | Stats: " + statsSummary);
         if (profile.getMoney() == (double)0.0F && profile.getShards() == 0) {
            DebugUtils.INSTANCE.logStatsReset(profile.getUuid(), "Unknown (Saving zero stats)", "Potential accidental reset or new player");
         }

         Document $this$save_u24lambda_u240 = new Document();
         int $this$save_u24lambda_u242 = 0;
         $this$save_u24lambda_u240.append("uuid", profile.getUuid().toString());
         $this$save_u24lambda_u240.append("username", profile.getUsername());
         $this$save_u24lambda_u240.append("shards", Boxing.boxInt(profile.getShards()));
         $this$save_u24lambda_u240.append("money", Boxing.boxDouble(profile.getMoney()));
         $this$save_u24lambda_u240.append("playtime", Boxing.boxInt(profile.getPlaytime()));
         $this$save_u24lambda_u240.append("kills", Boxing.boxInt(profile.getKills()));
         $this$save_u24lambda_u240.append("deaths", Boxing.boxInt(profile.getDeaths()));
         $this$save_u24lambda_u240.append("killStreak", Boxing.boxInt(profile.getKillStreak()));
         $this$save_u24lambda_u240.append("highestKillStreak", Boxing.boxInt(profile.getHighestKillStreak()));
         $this$save_u24lambda_u240.append("blocksPlaced", Boxing.boxInt(profile.getBlocksPlaced()));
         $this$save_u24lambda_u240.append("blocksBroken", Boxing.boxInt(profile.getBlocksBroken()));
         $this$save_u24lambda_u240.append("mobsKilled", Boxing.boxInt(profile.getMobsKilled()));
         $this$save_u24lambda_u240.append("moneySpent", Boxing.boxDouble(profile.getMoneySpent()));
         $this$save_u24lambda_u240.append("moneyMade", Boxing.boxDouble(profile.getMoneyMade()));
         Document $this$save_u24lambda_u240 = new Document();
         int soldItems = 0;
         $this$save_u24lambda_u240.append("home1", profile.getHomes().getHome1());
         $this$save_u24lambda_u240.append("home2", profile.getHomes().getHome2());
         $this$save_u24lambda_u240.append("home3", profile.getHomes().getHome3());
         $this$save_u24lambda_u240.append("home4", profile.getHomes().getHome4());
         $this$save_u24lambda_u240.append("home5", profile.getHomes().getHome5());
         $this$save_u24lambda_u240.append("home6", profile.getHomes().getHome6());
         $this$save_u24lambda_u240.append("home7", profile.getHomes().getHome7());
         $this$save_u24lambda_u240.append("home8", profile.getHomes().getHome8());
         $this$save_u24lambda_u240.append("home9", profile.getHomes().getHome9());
         $this$save_u24lambda_u240.append("home10", profile.getHomes().getHome10());
         Document $this$save_u24lambda_u241 = new Document();
         int progressDocument = 0;
         $this$save_u24lambda_u241.append("showScoreboard", Boxing.boxBoolean(profile.getSettings().getShowScoreboard()));
         $this$save_u24lambda_u241.append("clearEntitiesMessages", Boxing.boxBoolean(profile.getSettings().getClearEntitiesMessages()));
         $this$save_u24lambda_u241.append("lunarTeammates", Boxing.boxBoolean(profile.getSettings().getLunarTeammates()));
         $this$save_u24lambda_u241.append("chainmailOnRespawn", Boxing.boxBoolean(profile.getSettings().getChainmailOnRespawn()));
         $this$save_u24lambda_u241.append("hotbarMessages", Boxing.boxBoolean(profile.getSettings().getHotbarMessages()));
         $this$save_u24lambda_u241.append("teamInvites", Boxing.boxBoolean(profile.getSettings().getTeamInvites()));
         $this$save_u24lambda_u241.append("tpaRequests", Boxing.boxBoolean(profile.getSettings().getTpaRequests()));
         $this$save_u24lambda_u241.append("tpaConfirmMenus", Boxing.boxBoolean(profile.getSettings().getTpaConfirmMenus()));
         $this$save_u24lambda_u241.append("tpaHereRequests", Boxing.boxBoolean(profile.getSettings().getTpaHereRequests()));
         $this$save_u24lambda_u241.append("payAlerts", Boxing.boxBoolean(profile.getSettings().getPayAlerts()));
         $this$save_u24lambda_u241.append("bountyAlerts", Boxing.boxBoolean(profile.getSettings().getBountyAlerts()));
         $this$save_u24lambda_u241.append("payments", Boxing.boxBoolean(profile.getSettings().getPayments()));
         $this$save_u24lambda_u241.append("disableMobSpawn", Boxing.boxBoolean(profile.getSettings().getDisableMobSpawn()));
         $this$save_u24lambda_u241.append("disablePhantomSpawn", Boxing.boxBoolean(profile.getSettings().getDisablePhantomSpawn()));
         $this$save_u24lambda_u241.append("payConfirmMenus", Boxing.boxBoolean(profile.getSettings().getPayConfirmMenus()));
         $this$save_u24lambda_u241.append("tpAuto", Boxing.boxBoolean(profile.getSettings().getTpAuto()));
         $this$save_u24lambda_u241.append("totemParticles", Boxing.boxBoolean(profile.getSettings().getTotemParticles()));
         $this$save_u24lambda_u241.append("fastCrystals", Boxing.boxBoolean(profile.getSettings().getFastCrystals()));
         $this$save_u24lambda_u241.append("worthDisplay", Boxing.boxBoolean(profile.getSettings().getWorthDisplay()));
         $this$save_u24lambda_u241.append("nightVision", Boxing.boxBoolean(profile.getSettings().getNightVision()));
         Document $this$save_u24lambda_u242 = new Document();
         Document $this$save_u24lambda_u243 = $this$save_u24lambda_u242;
         int var10 = 0;
         Map $this$forEach$iv = profile.getSellHistory().getSoldItems();
         int $i$f$forEach = 0;

         for(Map.Entry element$iv : $this$forEach$iv.entrySet()) {
            int var16 = 0;
            String material = (String)element$iv.getKey();
            Document data = (Document)element$iv.getValue();
            $this$save_u24lambda_u243.append(material, data);
         }

         $this$save_u24lambda_u243 = new Document();
         Document $this$save_u24lambda_u244 = $this$save_u24lambda_u243;
         int var31 = 0;
         Map $this$forEach$iv = profile.getStats();
         int $i$f$forEach = 0;

         for(Map.Entry element$iv : $this$forEach$iv.entrySet()) {
            int var35 = 0;
            String key = (String)element$iv.getKey();
            ProgressData statData = (ProgressData)element$iv.getValue();
            Document var20 = new Document();
            int var24 = 0;
            var20.append("currentLevel", Boxing.boxInt(statData.getCurrentLevel()));
            var20.append("earned", Boxing.boxDouble(statData.getEarned()));
            Unit var25 = Unit.INSTANCE;
            $this$save_u24lambda_u244.append(key, var20);
         }

         ((Map)$this$save_u24lambda_u240).put("homes", $this$save_u24lambda_u240);
         ((Map)$this$save_u24lambda_u240).put("settings", $this$save_u24lambda_u241);
         ((Map)$this$save_u24lambda_u240).put("sellHistory", $this$save_u24lambda_u242);
         ((Map)$this$save_u24lambda_u240).put("progress", $this$save_u24lambda_u243);
         Object var37 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = ProfileManager.this.getPlugin().getDatabaseAdapter();
                     Profile var10001 = profile;
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.saveProfile(var10001, var10002) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, $completion);
         return var37 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var37 : Unit.INSTANCE;
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
