package com.zuq3r.core.economy;

import com.zuq3r.core.economy.utils.SuspendFn1;
import com.zuq3r.core.economy.utils.SuspendFn2;
import com.cjcrafter.foliascheduler.FoliaCompatibility;
import com.cjcrafter.foliascheduler.ServerImplementation;
import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.google.gson.GsonBuilder;
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import java.io.File;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import com.zuq3r.core.CuyLoader;
import com.zuq3r.core.CuyPlugin;
import com.zuq3r.core.api.CuyAPI;
import net.luckperms.api.LuckPerms;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.api.IEconomyAPI;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.databases.DatabaseType;
import com.zuq3r.core.economy.databases.MongoAdapter;
import com.zuq3r.core.economy.databases.MongoHandler;
import com.zuq3r.core.economy.databases.SqlAdapter;
import com.zuq3r.core.economy.databases.SqlHandler;
import com.zuq3r.core.economy.handlers.CommandHandler;
import com.zuq3r.core.economy.handlers.ListenerHandler;
import com.zuq3r.core.economy.handlers.ManagerHandler;
import com.zuq3r.core.economy.handlers.MiscHandler;
import com.zuq3r.core.economy.handlers.PacketHandler;
import com.zuq3r.core.economy.handlers.ServiceHandler;
import com.zuq3r.core.economy.security.EconomyIntegrityGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.config.Config;
import com.zuq3r.core.economy.vault.MoneyCurrency;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.ScoreboardHandler;
import com.zuq3r.core.xyz.refinedev.api.skin.SkinAPI;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0092\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010\u0090\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010\u0091\u0001\u001a\u00030\u008e\u0001H\u0002R\u0017\u0010\u0004\u001a\u00020\u0005¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u0006\u0012\u0002\b\u00030:X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020FX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001a\u0010Q\u001a\u00020RX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001a\u0010W\u001a\u00020XX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001a\u0010]\u001a\u00020^X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010c\u001a\u00020dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001a\u0010i\u001a\u00020jX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020jX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010l\"\u0004\bq\u0010nR\u001a\u0010r\u001a\u00020jX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010l\"\u0004\bt\u0010nR\u001a\u0010u\u001a\u00020jX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010l\"\u0004\bw\u0010nR\u001a\u0010x\u001a\u00020jX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010l\"\u0004\bz\u0010nR\u001a\u0010{\u001a\u00020jX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010l\"\u0004\b}\u0010nR\u001b\u0010~\u001a\u00020jX\u0086.¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010l\"\u0005\b\u0080\u0001\u0010nR\u001d\u0010\u0081\u0001\u001a\u00020jX\u0086.¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010l\"\u0005\b\u0083\u0001\u0010nR\u001d\u0010\u0084\u0001\u001a\u00020jX\u0086.¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010l\"\u0005\b\u0086\u0001\u0010nR\u001d\u0010\u0087\u0001\u001a\u00020jX\u0086.¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010l\"\u0005\b\u0089\u0001\u0010nR\u001d\u0010\u008a\u0001\u001a\u00020jX\u0086.¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010l\"\u0005\b\u008c\u0001\u0010n¨\u0006\u0093\u0001"},
   d2 = {"Lcom/zuq3r/core/economy/EconomyPlugin;", "Lcom/zuq3r/core/CuyLoader;", "<init>", "()V", "CUY", "Lcom/zuq3r/core/CuyPlugin;", "getCUY$annotations", "getCUY", "()Lcom/zuq3r/core/CuyPlugin;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "mongoHandler", "Lcom/zuq3r/core/economy/databases/MongoHandler;", "getMongoHandler", "()Lcom/zuq3r/core/economy/databases/MongoHandler;", "setMongoHandler", "(Lcom/zuq3r/core/economy/databases/MongoHandler;)V", "databaseAdapter", "Lcom/zuq3r/core/economy/databases/DatabaseAdapter;", "getDatabaseAdapter", "()Lcom/zuq3r/core/economy/databases/DatabaseAdapter;", "managerHandler", "Lcom/zuq3r/core/economy/handlers/ManagerHandler;", "getManagerHandler", "()Lcom/zuq3r/core/economy/handlers/ManagerHandler;", "miscHandler", "Lcom/zuq3r/core/economy/handlers/MiscHandler;", "getMiscHandler", "()Lcom/zuq3r/core/economy/handlers/MiscHandler;", "setMiscHandler", "(Lcom/zuq3r/core/economy/handlers/MiscHandler;)V", "listenerHandler", "Lcom/zuq3r/core/economy/handlers/ListenerHandler;", "getListenerHandler", "()Lcom/zuq3r/core/economy/handlers/ListenerHandler;", "setListenerHandler", "(Lcom/zuq3r/core/economy/handlers/ListenerHandler;)V", "serviceHandler", "Lcom/zuq3r/core/economy/handlers/ServiceHandler;", "getServiceHandler", "()Lcom/zuq3r/core/economy/handlers/ServiceHandler;", "setServiceHandler", "(Lcom/zuq3r/core/economy/handlers/ServiceHandler;)V", "commandHandler", "Lcom/zuq3r/core/economy/handlers/CommandHandler;", "getCommandHandler", "()Lcom/zuq3r/core/economy/handlers/CommandHandler;", "setCommandHandler", "(Lcom/zuq3r/core/economy/handlers/CommandHandler;)V", "packetHandler", "Lcom/zuq3r/core/economy/handlers/PacketHandler;", "getPacketHandler", "()Lcom/zuq3r/core/economy/handlers/PacketHandler;", "setPacketHandler", "(Lcom/zuq3r/core/economy/handlers/PacketHandler;)V", "packetEventsAPI", "Lcom/github/retrooper/packetevents/PacketEventsAPI;", "getPacketEventsAPI", "()Lcom/github/retrooper/packetevents/PacketEventsAPI;", "setPacketEventsAPI", "(Lcom/github/retrooper/packetevents/PacketEventsAPI;)V", "skinAPI", "Lcom/zuq3r/core/xyz/refinedev/api/skin/SkinAPI;", "getSkinAPI", "()Lcom/zuq3r/core/xyz/refinedev/api/skin/SkinAPI;", "setSkinAPI", "(Lcom/zuq3r/core/xyz/refinedev/api/skin/SkinAPI;)V", "moneyCurrency", "Lcom/zuq3r/core/economy/vault/MoneyCurrency;", "getMoneyCurrency", "()Lcom/zuq3r/core/economy/vault/MoneyCurrency;", "setMoneyCurrency", "(Lcom/zuq3r/core/economy/vault/MoneyCurrency;)V", "economy", "Lnet/milkbowl/vault/economy/Economy;", "getEconomy", "()Lnet/milkbowl/vault/economy/Economy;", "setEconomy", "(Lnet/milkbowl/vault/economy/Economy;)V", "foliaScheduler", "Lcom/cjcrafter/foliascheduler/ServerImplementation;", "getFoliaScheduler", "()Lcom/cjcrafter/foliascheduler/ServerImplementation;", "setFoliaScheduler", "(Lcom/cjcrafter/foliascheduler/ServerImplementation;)V", "tablistHandler", "Lcom/zuq3r/core/xyz/refinedev/api/tablist/TablistHandler;", "getTablistHandler", "()Lcom/zuq3r/core/xyz/refinedev/api/tablist/TablistHandler;", "setTablistHandler", "(Lcom/zuq3r/core/xyz/refinedev/api/tablist/TablistHandler;)V", "scoreboardHandler", "Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/ScoreboardHandler;", "getScoreboardHandler", "()Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/ScoreboardHandler;", "setScoreboardHandler", "(Lcom/zuq3r/core/xyz/refinedev/api/scoreboard/ScoreboardHandler;)V", "luckPerms", "Lnet/luckperms/api/LuckPerms;", "getLuckPerms", "()Lnet/luckperms/api/LuckPerms;", "setLuckPerms", "(Lnet/luckperms/api/LuckPerms;)V", "mainConfig", "Lcom/zuq3r/core/economy/utils/config/Config;", "getMainConfig", "()Lcom/zuq3r/core/economy/utils/config/Config;", "setMainConfig", "(Lcom/zuq3r/core/economy/utils/config/Config;)V", "databaseConfig", "getDatabaseConfig", "setDatabaseConfig", "scoreboardConfig", "getScoreboardConfig", "setScoreboardConfig", "messagesConfig", "getMessagesConfig", "setMessagesConfig", "menusConfig", "getMenusConfig", "setMenusConfig", "deathMessagesConfig", "getDeathMessagesConfig", "setDeathMessagesConfig", "worthConfig", "getWorthConfig", "setWorthConfig", "billfordConfig", "getBillfordConfig", "setBillfordConfig", "shopConfig", "getShopConfig", "setShopConfig", "rtpConfig", "getRtpConfig", "setRtpConfig", "soundsConfig", "getSoundsConfig", "setSoundsConfig", "onLoad", "", "onEnable", "onDisable", "files", "Companion", "Economy"}
)
@SourceDebugExtension({"SMAP\nEconomyPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EconomyPlugin.kt\ncom/zuq3r/core/economy/EconomyPlugin\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,218:1\n1869#2:219\n1870#2:223\n29#3,3:220\n*S KotlinDebug\n*F\n+ 1 EconomyPlugin.kt\ncom/zuq3r/core/economy/EconomyPlugin\n*L\n159#1:219\n159#1:223\n160#1:220,3\n*E\n"})
public final class EconomyPlugin implements CuyLoader {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final CuyPlugin CUY;
   @NotNull
   private final CoroutineScope coroutineScope;
   public MongoHandler mongoHandler;
   public MiscHandler miscHandler;
   public ListenerHandler listenerHandler;
   public ServiceHandler serviceHandler;
   public CommandHandler commandHandler;
   public PacketHandler packetHandler;
   public PacketEventsAPI<?> packetEventsAPI;
   public SkinAPI skinAPI;
   public MoneyCurrency moneyCurrency;
   @Nullable
   private Economy economy;
   public ServerImplementation foliaScheduler;
   public TablistHandler tablistHandler;
   public ScoreboardHandler scoreboardHandler;
   public LuckPerms luckPerms;
   public Config mainConfig;
   public Config databaseConfig;
   public Config scoreboardConfig;
   public Config messagesConfig;
   public Config menusConfig;
   public Config deathMessagesConfig;
   public Config worthConfig;
   public Config billfordConfig;
   public Config shopConfig;
   public Config rtpConfig;
   public Config soundsConfig;
   public static EconomyPlugin INSTANCE;
   private static boolean initialized;

   public EconomyPlugin() {
      this.CUY = CuyPlugin.Companion.getINSTANCE();
      CoroutineDispatcher var10001 = Dispatchers.getIO();
      CompletableJob var10002 = com.zuq3r.core.economy.utils.KtDefaults.SupervisorJob$default((Job)null, 1, (Object)null);
      Intrinsics.checkNotNull(var10002, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext");
      this.coroutineScope = CoroutineScopeKt.CoroutineScope(var10001.plus((CoroutineContext)var10002));
   }

   @NotNull
   public final CuyPlugin getCUY() {
      return this.CUY;
   }

   /** @deprecated */
   // $FF: synthetic method
   public static void getCUY$annotations() {
   }

   @NotNull
   public final CoroutineScope getCoroutineScope() {
      return this.coroutineScope;
   }

   @NotNull
   public final MongoHandler getMongoHandler() {
      MongoHandler var10000 = this.mongoHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("mongoHandler");
         return null;
      }
   }

   public final void setMongoHandler(@NotNull MongoHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.mongoHandler = setValue;
   }

   @NotNull
   public final DatabaseAdapter getDatabaseAdapter() {
      Object var1 = CuyAPI.INSTANCE.getService("databaseAdapter");
      DatabaseAdapter var10000 = var1 instanceof DatabaseAdapter ? (DatabaseAdapter)var1 : null;
      if ((var1 instanceof DatabaseAdapter ? (DatabaseAdapter)var1 : null) == null) {
         throw new IllegalStateException("DatabaseAdapter not found in CuyAPI registry!");
      } else {
         return var10000;
      }
   }

   @NotNull
   public final ManagerHandler getManagerHandler() {
      Object var1 = CuyAPI.INSTANCE.getService("managerHandler");
      ManagerHandler var10000 = var1 instanceof ManagerHandler ? (ManagerHandler)var1 : null;
      if ((var1 instanceof ManagerHandler ? (ManagerHandler)var1 : null) == null) {
         throw new IllegalStateException("ManagerHandler not found in CuyAPI registry!");
      } else {
         return var10000;
      }
   }

   @NotNull
   public final MiscHandler getMiscHandler() {
      MiscHandler var10000 = this.miscHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("miscHandler");
         return null;
      }
   }

   public final void setMiscHandler(@NotNull MiscHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.miscHandler = setValue;
   }

   @NotNull
   public final ListenerHandler getListenerHandler() {
      ListenerHandler var10000 = this.listenerHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("listenerHandler");
         return null;
      }
   }

   public final void setListenerHandler(@NotNull ListenerHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.listenerHandler = setValue;
   }

   @NotNull
   public final ServiceHandler getServiceHandler() {
      ServiceHandler var10000 = this.serviceHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("serviceHandler");
         return null;
      }
   }

   public final void setServiceHandler(@NotNull ServiceHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.serviceHandler = setValue;
   }

   @NotNull
   public final CommandHandler getCommandHandler() {
      CommandHandler var10000 = this.commandHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("commandHandler");
         return null;
      }
   }

   public final void setCommandHandler(@NotNull CommandHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.commandHandler = setValue;
   }

   @NotNull
   public final PacketHandler getPacketHandler() {
      PacketHandler var10000 = this.packetHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("packetHandler");
         return null;
      }
   }

   public final void setPacketHandler(@NotNull PacketHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.packetHandler = setValue;
   }

   @NotNull
   public final PacketEventsAPI<?> getPacketEventsAPI() {
      PacketEventsAPI var10000 = this.packetEventsAPI;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("packetEventsAPI");
         return null;
      }
   }

   public final void setPacketEventsAPI(@NotNull PacketEventsAPI<?> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.packetEventsAPI = setValue;
   }

   @NotNull
   public final SkinAPI getSkinAPI() {
      SkinAPI var10000 = this.skinAPI;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("skinAPI");
         return null;
      }
   }

   public final void setSkinAPI(@NotNull SkinAPI setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.skinAPI = setValue;
   }

   @NotNull
   public final MoneyCurrency getMoneyCurrency() {
      MoneyCurrency var10000 = this.moneyCurrency;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("moneyCurrency");
         return null;
      }
   }

   public final void setMoneyCurrency(@NotNull MoneyCurrency setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.moneyCurrency = setValue;
   }

   @Nullable
   public final Economy getEconomy() {
      return this.economy;
   }

   public final void setEconomy(@Nullable Economy setValue) {
      this.economy = setValue;
   }

   @NotNull
   public final ServerImplementation getFoliaScheduler() {
      ServerImplementation var10000 = this.foliaScheduler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("foliaScheduler");
         return null;
      }
   }

   public final void setFoliaScheduler(@NotNull ServerImplementation setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.foliaScheduler = setValue;
   }

   @NotNull
   public final TablistHandler getTablistHandler() {
      TablistHandler var10000 = this.tablistHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("tablistHandler");
         return null;
      }
   }

   public final void setTablistHandler(@NotNull TablistHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.tablistHandler = setValue;
   }

   @NotNull
   public final ScoreboardHandler getScoreboardHandler() {
      ScoreboardHandler var10000 = this.scoreboardHandler;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("scoreboardHandler");
         return null;
      }
   }

   public final void setScoreboardHandler(@NotNull ScoreboardHandler setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.scoreboardHandler = setValue;
   }

   @NotNull
   public final LuckPerms getLuckPerms() {
      LuckPerms var10000 = this.luckPerms;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("luckPerms");
         return null;
      }
   }

   public final void setLuckPerms(@NotNull LuckPerms setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.luckPerms = setValue;
   }

   @NotNull
   public final Config getMainConfig() {
      Config var10000 = this.mainConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("mainConfig");
         return null;
      }
   }

   public final void setMainConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.mainConfig = setValue;
   }

   @NotNull
   public final Config getDatabaseConfig() {
      Config var10000 = this.databaseConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("databaseConfig");
         return null;
      }
   }

   public final void setDatabaseConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.databaseConfig = setValue;
   }

   @NotNull
   public final Config getScoreboardConfig() {
      Config var10000 = this.scoreboardConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("scoreboardConfig");
         return null;
      }
   }

   public final void setScoreboardConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.scoreboardConfig = setValue;
   }

   @NotNull
   public final Config getMessagesConfig() {
      Config var10000 = this.messagesConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("messagesConfig");
         return null;
      }
   }

   public final void setMessagesConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.messagesConfig = setValue;
   }

   @NotNull
   public final Config getMenusConfig() {
      Config var10000 = this.menusConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("menusConfig");
         return null;
      }
   }

   public final void setMenusConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.menusConfig = setValue;
   }

   @NotNull
   public final Config getDeathMessagesConfig() {
      Config var10000 = this.deathMessagesConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("deathMessagesConfig");
         return null;
      }
   }

   public final void setDeathMessagesConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.deathMessagesConfig = setValue;
   }

   @NotNull
   public final Config getWorthConfig() {
      Config var10000 = this.worthConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("worthConfig");
         return null;
      }
   }

   public final void setWorthConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.worthConfig = setValue;
   }

   @NotNull
   public final Config getBillfordConfig() {
      Config var10000 = this.billfordConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("billfordConfig");
         return null;
      }
   }

   public final void setBillfordConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.billfordConfig = setValue;
   }

   @NotNull
   public final Config getShopConfig() {
      Config var10000 = this.shopConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("shopConfig");
         return null;
      }
   }

   public final void setShopConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.shopConfig = setValue;
   }

   @NotNull
   public final Config getRtpConfig() {
      Config var10000 = this.rtpConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("rtpConfig");
         return null;
      }
   }

   public final void setRtpConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.rtpConfig = setValue;
   }

   @NotNull
   public final Config getSoundsConfig() {
      Config var10000 = this.soundsConfig;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("soundsConfig");
         return null;
      }
   }

   public final void setSoundsConfig(@NotNull Config setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.soundsConfig = setValue;
   }

   public void onLoad() {
      PacketEvents.setAPI(SpigotPacketEventsBuilder.build((Plugin)this.CUY));
      PacketEventsAPI var10001 = PacketEvents.getAPI();
      Intrinsics.checkNotNullExpressionValue(var10001, "getAPI(...)");
      this.setPacketEventsAPI(var10001);
      this.getPacketEventsAPI().load();
   }

   public void onEnable() {
      Companion.setINSTANCE(this);
      if (!EconomyIntegrityGuard.INSTANCE.runAll(this.getClass())) {
         this.CUY.getServer().getPluginManager().disablePlugin((Plugin)this.CUY);
      } else {
         this.files();
         this.setSkinAPI(new SkinAPI((Plugin)this.CUY, (new GsonBuilder()).serializeNulls().disableHtmlEscaping().create()));
         ServerImplementation var10001 = (new FoliaCompatibility((Plugin)this.CUY)).getServerImplementation();
         Intrinsics.checkNotNullExpressionValue(var10001, "getServerImplementation(...)");
         this.setFoliaScheduler(var10001);
         CC.INSTANCE.console("&7&m----------------------------------");
         CC.INSTANCE.console("&b&lEconomy SMP");
         CC.INSTANCE.console(" &eInformation:");
         CC.INSTANCE.console("  &fAuthor: &aZuq3r");
         CC.INSTANCE.console("  &fVersion: &a4.2.6");
         CC.INSTANCE.console("  &fSpigot: &a" + this.CUY.getServer().getVersion());
         CC.INSTANCE.console(" ");
         CC.INSTANCE.console(" &eModules:");
         Ref.ObjectRef localDatabaseAdapter = new Ref.ObjectRef();
         Ref.ObjectRef localManagerHandler = new Ref.ObjectRef();
         Pair[] var4 = new Pair[]{TuplesKt.to("MiscHandler", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$0(this))), TuplesKt.to("DatabaseAdapter", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$1(this, localDatabaseAdapter))), TuplesKt.to("ManagerHandler", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$2(localManagerHandler))), TuplesKt.to("PacketHandler", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$3(this))), TuplesKt.to("ListenerHandler", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$4(this))), TuplesKt.to("ServiceHandler", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$5(this))), TuplesKt.to("CommandHandler", (kotlin.jvm.functions.Function0)(() -> EconomyPlugin.onEnable$lambda$6(this)))};
         List moduleLoadTimes = CollectionsKt.listOf(var4);
         Iterable $this$forEach$iv = (Iterable)moduleLoadTimes;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Pair var8 = (Pair)element$iv;
            int var9 = 0;
            String moduleName = (String)var8.component1();
            Function0 initializer = (Function0)var8.component2();
            int $i$f$measureTimeMillis = 0;
            long start$iv = System.currentTimeMillis();
            int var15 = 0;
            initializer.invoke();
            long loadTime = System.currentTimeMillis() - start$iv;
            CC.INSTANCE.console("  &f" + moduleName + " &7loaded in &a" + loadTime + "ms");
         }

         CC.INSTANCE.console("&7&m----------------------------------");
         CuyAPI.INSTANCE.setEconomyAPI(new IEconomyAPI());
         initialized = true;
      }
   }

   public void onDisable() {
      if (initialized) {
         try {
            com.zuq3r.core.economy.utils.KtDefaults.runBlocking$default((CoroutineContext)null, new SuspendFn2<Unit>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        EconomyPlugin.this.getManagerHandler().getProfileManager().saveAllProfiles();
                        EconomyPlugin.this.getManagerHandler().getTeamManager().saveAllTeams();
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }, 1, (Object)null);
            if (this.scoreboardHandler != null) {
               this.getScoreboardHandler().unload();
            }

            if (this.tablistHandler != null) {
               this.getTablistHandler().unload();
            }

            if (this.mongoHandler != null) {
               this.getMongoHandler().disconnect();
            }

            PacketEvents.getAPI().getEventManager().unregisterAllListeners();
            PacketEvents.getAPI().terminate();
         } catch (Exception ex) {
            ex.printStackTrace();
         }

      }
   }

   private final void files() {
      File economyFolder = new File(this.CUY.getDataFolder().getParentFile(), "Economy");
      File dataFolder = new File(this.CUY.getDataFolder(), "data");
      if (!dataFolder.exists()) {
         dataFolder.mkdirs();
      }

      if (!economyFolder.exists()) {
         economyFolder.mkdirs();
      }

      this.setMainConfig(new Config("config", economyFolder));
      this.setDatabaseConfig(new Config("database", economyFolder));
      this.setScoreboardConfig(new Config("scoreboard", economyFolder));
      this.setMessagesConfig(new Config("messages", economyFolder));
      this.setMenusConfig(new Config("menus", economyFolder));
      this.setDeathMessagesConfig(new Config("death-messages", economyFolder));
      this.setWorthConfig(new Config("worth", economyFolder));
      this.setBillfordConfig(new Config("billford", economyFolder));
      this.setShopConfig(new Config("shop/shop", economyFolder));
      this.setRtpConfig(new Config("rtp", economyFolder));
      this.setSoundsConfig(new Config("sounds", economyFolder));
   }

   private static final Unit onEnable$lambda$0(EconomyPlugin this$0) {
      this$0.setMiscHandler(new MiscHandler(this$0));
      return Unit.INSTANCE;
   }

   private static final Unit onEnable$lambda$1(EconomyPlugin this$0, Ref.ObjectRef $localDatabaseAdapter) {
      String var7;
      label31: {
         FileConfiguration cfg = this$0.getDatabaseConfig().getConfig();
         var7 = cfg.getString("DATABASE");
         if (var7 != null) {
            var7 = var7.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var7, "toUpperCase(...)");
            if (var7 != null) {
               break label31;
            }
         }

         var7 = "MONGO";
      }

      String selected = var7;
      DatabaseAdapter var10001;
      label26: {
         switch (selected) {
            case "SQLITE":
               SqlHandler sqlHandler = new SqlHandler(this$0, DatabaseType.SQLITE);
               var10001 = new SqlAdapter(sqlHandler);
               break label26;
            case "MONGO":
               this$0.setMongoHandler(new MongoHandler(this$0, false, 2, (DefaultConstructorMarker)null));
               var10001 = new MongoAdapter(this$0.getMongoHandler());
               break label26;
            case "MYSQL":
               SqlHandler sqlHandler_700 = new SqlHandler(this$0, DatabaseType.MYSQL);
               var10001 = new SqlAdapter(sqlHandler_700);
               break label26;
         }

         this$0.setMongoHandler(new MongoHandler(this$0, false, 2, (DefaultConstructorMarker)null));
         var10001 = new MongoAdapter(this$0.getMongoHandler());
      }

      $localDatabaseAdapter.element = var10001;
      CuyAPI var8 = CuyAPI.INSTANCE;
      Object var10002 = $localDatabaseAdapter.element;
      Intrinsics.checkNotNull(var10002);
      var8.registerService("databaseAdapter", var10002);
      return Unit.INSTANCE;
   }

   private static final Unit onEnable$lambda$2(Ref.ObjectRef $localManagerHandler) {
      $localManagerHandler.element = new ManagerHandler();
      CuyAPI var10000 = CuyAPI.INSTANCE;
      Object var10002 = $localManagerHandler.element;
      Intrinsics.checkNotNull(var10002);
      var10000.registerService("managerHandler", var10002);
      return Unit.INSTANCE;
   }

   private static final Unit onEnable$lambda$3(EconomyPlugin this$0) {
      this$0.setPacketHandler(new PacketHandler(this$0));
      return Unit.INSTANCE;
   }

   private static final Unit onEnable$lambda$4(EconomyPlugin this$0) {
      this$0.setListenerHandler(new ListenerHandler(this$0));
      return Unit.INSTANCE;
   }

   private static final Unit onEnable$lambda$5(EconomyPlugin this$0) {
      this$0.setServiceHandler(new ServiceHandler(this$0));
      return Unit.INSTANCE;
   }

   private static final Unit onEnable$lambda$6(EconomyPlugin this$0) {
      this$0.setCommandHandler(new CommandHandler(this$0));
      return Unit.INSTANCE;
   }

   @NotNull
   public static final EconomyPlugin getINSTANCE() {
      return Companion.getINSTANCE();
   }

   public static final void setINSTANCE(@NotNull EconomyPlugin setValue) {
      Companion.setINSTANCE(setValue);
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/zuq3r/core/economy/EconomyPlugin$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getINSTANCE$annotations", "getINSTANCE", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "setINSTANCE", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "initialized", "", "Economy"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final EconomyPlugin getINSTANCE() {
         EconomyPlugin var10000 = EconomyPlugin.INSTANCE;
         if (var10000 != null) {
            return var10000;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            return null;
         }
      }

      public final void setINSTANCE(@NotNull EconomyPlugin setValue) {
         Intrinsics.checkNotNullParameter(setValue, "setValue");
         EconomyPlugin.INSTANCE = setValue;
      }

      /** @deprecated */
      // $FF: synthetic method
      @JvmStatic
      public static void getINSTANCE$annotations() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
