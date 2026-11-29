package com.zuq3r.core.economy.utils;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eJ\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00152\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000eJ0\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0002J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0010\u001a&\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u000e0\u000e \u0012*\u0012\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0014\u001a&\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00150\u0015 \u0012*\u0012\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00150\u0015\u0018\u00010\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"},
   d2 = {"Lcom/zuq3r/core/economy/utils/SkullUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "profileCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/destroystokyo/paper/profile/PlayerProfile;", "fetchingNames", "", "kotlin.jvm.PlatformType", "", "fetchingUuids", "Ljava/util/UUID;", "MAX_CACHE_SIZE", "", "applySkull", "", "meta", "Lorg/bukkit/inventory/meta/SkullMeta;", "name", "uuid", "applyFromData", "texture", "signature", "addToCache", "key", "profile", "Economy"}
)
public final class SkullUtils {
   @NotNull
   public static final SkullUtils INSTANCE = new SkullUtils();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(SkullUtils::plugin_delegate$lambda$0);
   @NotNull
   private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO());
   @NotNull
   private static final ConcurrentHashMap<String, PlayerProfile> profileCache = new ConcurrentHashMap();
   private static final Set<String> fetchingNames = Collections.newSetFromMap((Map)(new ConcurrentHashMap()));
   private static final Set<UUID> fetchingUuids = Collections.newSetFromMap((Map)(new ConcurrentHashMap()));
   private static final int MAX_CACHE_SIZE = 1000;

   private SkullUtils() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void applySkull(@NotNull SkullMeta meta, @NotNull final String name) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      Intrinsics.checkNotNullParameter(name, "name");
      Player online = Bukkit.getPlayerExact(name);
      if (online != null) {
         meta.setPlayerProfile(online.getPlayerProfile());
      } else {
         String var10000 = name.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         final String cacheKey = var10000;
         PlayerProfile cachedProfile = (PlayerProfile)profileCache.get(cacheKey);
         if (cachedProfile != null) {
            meta.setPlayerProfile(cachedProfile);
         } else {
            Iterable var7 = (Iterable)this.getPlugin().getManagerHandler().getProfileManager().getAllProfiles();
            Iterator var8 = var7.iterator();

            while(true) {
               if (var8.hasNext()) {
                  Object var9 = var8.next();
                  Profile it = (Profile)var9;
                  int var11 = 0;
                  if (!StringsKt.equals(it.getUsername(), name, true)) {
                     continue;
                  }

                  var12 = var9;
                  break;
               }

               var12 = null;
               break;
            }

            Profile localProfile = (Profile)var12;
            if (localProfile != null && ((CharSequence)localProfile.getSkinTexture()).length() > 0) {
               this.applyFromData(meta, localProfile.getUuid(), name, localProfile.getSkinTexture(), localProfile.getSkinSignature());
            } else {
               if (!fetchingNames.contains(cacheKey)) {
                  fetchingNames.add(cacheKey);
                  BuildersKt.launch$default(scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);

                              try {
                                 OfflinePlayer var10000 = Bukkit.getOfflinePlayer(name);
                                 Intrinsics.checkNotNullExpressionValue(var10000, "getOfflinePlayer(...)");
                                 OfflinePlayer offlinePlayer = var10000;
                                 UUID var6 = offlinePlayer.getUniqueId();
                                 Intrinsics.checkNotNullExpressionValue(var6, "getUniqueId(...)");
                                 UUID uuid = var6;
                                 PlayerProfile var7 = Bukkit.getServer().createProfile(uuid, name);
                                 Intrinsics.checkNotNullExpressionValue(var7, "createProfile(...)");
                                 PlayerProfile paperProfile = var7;
                                 if (paperProfile.complete(false)) {
                                    SkullUtils var8 = SkullUtils.INSTANCE;
                                    String var10001 = uuid.toString();
                                    Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
                                    var8.addToCache(var10001, paperProfile);
                                    SkullUtils.INSTANCE.addToCache(cacheKey, paperProfile);
                                 }
                              } catch (Exception var5) {
                              }

                              SkullUtils.fetchingNames.remove(cacheKey);
                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }, 3, (Object)null);
               }

               meta.setOwningPlayer(Bukkit.getOfflinePlayer(name));
            }
         }
      }
   }

   public final void applySkull(@NotNull SkullMeta meta, @NotNull final UUID uuid, @Nullable final String name) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Player online = Bukkit.getPlayer(uuid);
      if (online != null) {
         meta.setPlayerProfile(online.getPlayerProfile());
      } else {
         String var10000 = uuid.toString();
         Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
         final String cacheKey = var10000;
         PlayerProfile cachedProfile = (PlayerProfile)profileCache.get(cacheKey);
         if (cachedProfile != null) {
            meta.setPlayerProfile(cachedProfile);
         } else {
            final Profile localProfile = this.getPlugin().getManagerHandler().getProfileManager().getProfile(uuid);
            if (localProfile != null && ((CharSequence)localProfile.getSkinTexture()).length() > 0) {
               String var10003 = name;
               if (name == null) {
                  var10003 = localProfile.getUsername();
               }

               this.applyFromData(meta, uuid, var10003, localProfile.getSkinTexture(), localProfile.getSkinSignature());
            } else {
               if (!fetchingUuids.contains(uuid)) {
                  fetchingUuids.add(uuid);
                  BuildersKt.launch$default(scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);

                              try {
                                 Server var10000 = Bukkit.getServer();
                                 UUID var10001 = uuid;
                                 String var10002 = name;
                                 if (var10002 == null) {
                                    Profile var10 = localProfile;
                                    var10002 = var10 != null ? var10.getUsername() : null;
                                 }

                                 PlayerProfile var6 = var10000.createProfile(var10001, var10002);
                                 Intrinsics.checkNotNullExpressionValue(var6, "createProfile(...)");
                                 PlayerProfile paperProfile = var6;
                                 if (paperProfile.complete(false)) {
                                    SkullUtils.INSTANCE.addToCache(cacheKey, paperProfile);
                                    String var7 = name;
                                    if (var7 != null) {
                                       String it = var7;
                                       int var4 = 0;
                                       SkullUtils var8 = SkullUtils.INSTANCE;
                                       String var9 = it.toLowerCase(Locale.ROOT);
                                       Intrinsics.checkNotNullExpressionValue(var9, "toLowerCase(...)");
                                       var8.addToCache(var9, paperProfile);
                                    }
                                 }
                              } catch (Exception var5) {
                              }

                              SkullUtils.fetchingUuids.remove(uuid);
                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }, 3, (Object)null);
               }

               meta.setOwningPlayer(Bukkit.getOfflinePlayer(uuid));
            }
         }
      }
   }

   // $FF: synthetic method
   public static void applySkull$default(SkullUtils var0, SkullMeta var1, UUID var2, String var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      var0.applySkull(var1, var2, var3);
   }

   private final void applyFromData(SkullMeta meta, UUID uuid, String name, String texture, String signature) {
      PlayerProfile var10000 = Bukkit.getServer().createProfile(uuid, name);
      Intrinsics.checkNotNullExpressionValue(var10000, "createProfile(...)");
      PlayerProfile paperProfile = var10000;
      paperProfile.setProperty(new ProfileProperty("textures", texture, signature));
      meta.setPlayerProfile(paperProfile);
      String var10001 = uuid.toString();
      Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
      this.addToCache(var10001, paperProfile);
      var10001 = name.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
      this.addToCache(var10001, paperProfile);
   }

   private final void addToCache(String key, PlayerProfile profile) {
      if (profileCache.size() >= 1000) {
         profileCache.clear();
      }

      ((Map)profileCache).put(key, profile);
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
