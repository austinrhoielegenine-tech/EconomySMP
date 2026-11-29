package com.zuq3r.core.economy.commands;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableTools;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.wand.Wand;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.wipe.EconomyWipeMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.DrillUtils;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.worth.WorthCache;

@Command({"economy", "donutcore"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0014H\u0007J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0014H\u0007J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0014H\u0007J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J,\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00142\b\b\u0001\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\b\b\u0003\u0010!\u001a\u00020\u001fH\u0007J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0007J \u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001fH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006&"},
   d2 = {"Lcom/zuq3r/core/economy/commands/EconomyCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onDefault", "", "player", "Lorg/bukkit/entity/Player;", "onSetSpawn", "onAddSpawn", "onSetAfk", "onAddAfk", "onWand", "onSaveProfiles", "Lorg/bukkit/command/CommandSender;", "onSaveTeams", "onNextWilnerCommand", "onReload", "onWipe", "onCrystalDamage", "damage", "", "onAnchorDamage", "onAmethyst", "item", "", "target", "time", "onMigrateDb", "onSetWorth", "price", "type", "Economy"}
)
@SourceDebugExtension({"SMAP\nEconomyCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EconomyCommand.kt\ncom/zuq3r/core/economy/commands/EconomyCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n1869#2,2:320\n1869#2,2:322\n1869#2,2:324\n*S KotlinDebug\n*F\n+ 1 EconomyCommand.kt\ncom/zuq3r/core/economy/commands/EconomyCommand\n*L\n51#1:320,2\n111#1:322,2\n128#1:324,2\n*E\n"})
public final class EconomyCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(EconomyCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"economy", "donutcore"})
   public final void onDefault(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         String[] var3 = new String[]{"", "&b&lDonutSMP Core &7(Commands)", "&f/donutcore setSpawnLocation &7- Set the spawn location", "&f/donutcore addSpawnLocation &7- Add a spawn location", "&f/donutcore setAfkLocation &7- Set the AFK room location", "&f/donutcore addAfkLocation &7- Add an AFK room location", "&f/donutcore wand &7- Give yourself the selection wand", "&f/donutcore saveProfiles &7- Save all player profiles", "&f/donutcore saveTeams &7- Save all teams data", "&f/donutcore nextBillford &7- Move to next Billford trade state", "&f/donutcore reload &7- Reload all configuration files", "&f/donutcore wipe &7- Open the economy wipe menu", "&f/donutcore crystalDamage (damage) &7- Set end crystal damage", "&f/donutcore amethyst (item) (player) &7- Give a custom amethyst tool", ""};
         List lore = CollectionsKt.listOf(var3);
         Iterable $this$forEach$iv = (Iterable)lore;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            player.sendMessage(CC.INSTANCE.translate(it));
         }

      }
   }

   @Subcommand({"setSpawnLocation"})
   public final void onSetSpawn(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         LocationUtils var10000 = LocationUtils.INSTANCE;
         Location var10001 = player.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
         var10000.saveLocation(var10001, "LOCATIONS.SPAWN-LOCATION");
         player.sendMessage(CC.INSTANCE.translate("&a&l[Economy] &fSpawn location has been saved."));
      }
   }

   @Subcommand({"addSpawnLocation"})
   public final void onAddSpawn(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         LocationUtils var10000 = LocationUtils.INSTANCE;
         Location var10001 = player.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
         var10000.addLocation(var10001, "LOCATIONS.SPAWN-LOCATION");
         player.sendMessage(CC.INSTANCE.translate("&a&l[Economy] &fSpawn location has been added."));
      }
   }

   @Subcommand({"setAfkLocation"})
   public final void onSetAfk(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         LocationUtils var10000 = LocationUtils.INSTANCE;
         Location var10001 = player.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
         var10000.saveLocation(var10001, "LOCATIONS.AFK-LOCATION");
         player.sendMessage(CC.INSTANCE.translate("&a&l[Economy] &fAfk location has been saved."));
      }
   }

   @Subcommand({"addAfkLocation"})
   public final void onAddAfk(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         LocationUtils var10000 = LocationUtils.INSTANCE;
         Location var10001 = player.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
         var10000.addLocation(var10001, "LOCATIONS.AFK-LOCATION");
         player.sendMessage(CC.INSTANCE.translate("&a&l[Economy] &fAfk location has been added."));
      }
   }

   @Subcommand({"wand"})
   public final void onWand(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         new Wand(player);
         player.sendMessage(CC.INSTANCE.translate("&aWand &eis added in your inventory."));
      }
   }

   @Subcommand({"saveProfiles"})
   public final void onSaveProfiles(@NotNull CommandSender player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         long init = System.currentTimeMillis();
         Iterable $this$forEach$iv = (Iterable)this.getPlugin().getManagerHandler().getProfileManager().getAllProfiles();
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            final Profile profile = (Profile)element$iv;
            int var9 = 0;
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = EconomyCommand.this.getPlugin().getManagerHandler().getProfileManager();
                        Profile var10001 = profile;
                        Continuation var10002 = (Continuation)this;
                        this.label = 1;
                        if (var10000.save(var10001, var10002) == var2) {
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

         player.sendMessage(CC.INSTANCE.translate("&aAll profiles data has been saved! &7(" + (System.currentTimeMillis() - init) + "ms)"));
      }
   }

   @Subcommand({"saveTeams"})
   public final void onSaveTeams(@NotNull CommandSender player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         long init = System.currentTimeMillis();
         Iterable $this$forEach$iv = (Iterable)this.getPlugin().getManagerHandler().getTeamManager().getAllTeams();
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            final Team team = (Team)element$iv;
            int var9 = 0;
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        TeamManager var10000 = EconomyCommand.this.getPlugin().getManagerHandler().getTeamManager();
                        Team var10001 = team;
                        Continuation var10002 = (Continuation)this;
                        this.label = 1;
                        if (var10000.save(var10001, var10002) == var2) {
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

         player.sendMessage(CC.INSTANCE.translate("&aAll teams data has been saved! &7(" + (System.currentTimeMillis() - init) + "ms)"));
      }
   }

   @Subcommand({"nextBillford"})
   public final void onNextWilnerCommand(@NotNull CommandSender player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         FileConfiguration $this$onNextWilnerCommand_u24lambda_u240 = this.getPlugin().getBillfordConfig().getConfig();
         int var4 = 0;
         int currentValue = $this$onNextWilnerCommand_u24lambda_u240.getInt("CURRENT");
         int nextValue = currentValue + 1;
         int newValue = $this$onNextWilnerCommand_u24lambda_u240.contains("BILLFORD." + nextValue) ? nextValue : 1;
         $this$onNextWilnerCommand_u24lambda_u240.set("CURRENT", newValue);
         player.sendMessage(CC.INSTANCE.translate("&aBillford trade. &7(" + currentValue + " > " + newValue + ")"));
         this.getPlugin().getBillfordConfig().save();
      }
   }

   @Subcommand({"reload"})
   public final void onReload(@NotNull CommandSender player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         long init = System.currentTimeMillis();
         this.getPlugin().getBillfordConfig().reload();
         this.getPlugin().getShopConfig().reload();
         this.getPlugin().getMessagesConfig().reload();
         this.getPlugin().getMainConfig().reload();
         this.getPlugin().getMenusConfig().reload();
         this.getPlugin().getDeathMessagesConfig().reload();
         this.getPlugin().getWorthConfig().reload();
         this.getPlugin().getSoundsConfig().reload();
         this.getPlugin().getScoreboardConfig().reload();
         this.getPlugin().getRtpConfig().reload();
         WorthCache.INSTANCE.loadCache();
         player.sendMessage(CC.INSTANCE.translate("&aAll configs has been reloaded &7(" + (System.currentTimeMillis() - init) + "ms)"));
      }
   }

   @Subcommand({"wipe"})
   public final void onWipe(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         (new EconomyWipeMenu()).openMenu(player);
      }
   }

   @Subcommand({"crystalDamage"})
   public final void onCrystalDamage(@NotNull Player player, double damage) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         this.getPlugin().getMainConfig().getConfig().set("END-CRYSTAL.DAMAGE", damage);
         this.getPlugin().getMainConfig().save();
         player.sendMessage(CC.INSTANCE.translate("&eCrystal damage now: &a" + damage));
      }
   }

   @Subcommand({"anchorDamage"})
   public final void onAnchorDamage(@NotNull Player player, double damage) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         this.getPlugin().getMainConfig().getConfig().set("RESPAWN-ANCHOR.DAMAGE", damage);
         this.getPlugin().getMainConfig().save();
         player.sendMessage(CC.INSTANCE.translate("&eAnchor damage now: &a" + damage));
      }
   }

   @Subcommand({"amethyst"})
   public final void onAmethyst(@NotNull CommandSender player, @AvailableTools @NotNull String item, @NotNull Player target, @Optional @NotNull String time) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(time, "time");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         long expirationMillis = DrillUtils.INSTANCE.parseTimeToMillis(time);
         long expirationTime = System.currentTimeMillis() + expirationMillis;
         String timeString = DrillUtils.INSTANCE.formatInitialTime(expirationMillis);
         ItemStack amethystItem = DrillUtils.INSTANCE.createAmethystItem(item, expirationTime, timeString);
         if (amethystItem != null) {
            int var12 = 0;
            PlayerInventory var10000 = target.getInventory();
            ItemStack[] var13 = new ItemStack[]{amethystItem};
            var10000.addItem(var13);
            player.sendMessage(CC.INSTANCE.translate("&aYou gave an " + item + " of Amethyst that expires in " + timeString + " to " + target.getName() + "!"));
         }

      }
   }

   // $FF: synthetic method
   public static void onAmethyst$default(EconomyCommand var0, CommandSender var1, String var2, Player var3, String var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = "72h";
      }

      var0.onAmethyst(var1, var2, var3, var4);
   }

   @Subcommand({"migrate-db"})
   public final void onMigrateDb(@NotNull final Player player, @NotNull String target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         String var10000 = target.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
         final String t = var10000;
         if (!Intrinsics.areEqual(t, "MYSQL") && !Intrinsics.areEqual(t, "SQLITE")) {
            player.sendMessage(CC.INSTANCE.translate("&cUse &7mysql &cor &7sqlite"));
         } else {
            player.sendMessage(CC.INSTANCE.translate("&bStarting migration &7(MongoDB ➝ " + t + ")&b..."));
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               Object L$1;
               Object L$2;
               Object L$3;
               Object L$4;
               Object L$5;
               Object L$6;
               Object L$7;
               Object L$8;
               Object L$9;
               Object L$10;
               Object L$11;
               Object L$12;
               Object L$13;
               int I$0;
               int I$1;
               int I$2;
               int label;
               // $FF: synthetic field
               private Object L$0;

               public final Object invokeSuspend(Object param1) {
                  // $FF: Couldn't be decompiled
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  Function2 var3 = new <anonymous constructor>($completion);
                  var3.L$0 = value;
                  return (Continuation)var3;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }, 3, (Object)null);
         }
      }
   }

   @Subcommand({"setWorth"})
   public final void onSetWorth(@NotNull Player player, double price, @NotNull String type) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(type, "type");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ItemStack var10000 = player.getInventory().getItemInMainHand();
         Intrinsics.checkNotNullExpressionValue(var10000, "getItemInMainHand(...)");
         ItemStack item = var10000;
         if (Intrinsics.areEqual(item.getType().name(), "AIR")) {
            player.sendMessage(CC.INSTANCE.translate("&cHold an item in your hand."));
         } else {
            label41: {
               switch (name) {
                  case "POTION":
                  case "LINGERING_POTION":
                  case "TIPPED_ARROW":
                  case "SPLASH_POTION":
                  case "ENCHANTED_BOOK":
               }

               String var10 = type.toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var10, "toUpperCase(...)");
               String category = var10;
               String[] var9 = new String[]{"CROPS", "ORES", "MOBS", "NATURAL", "ARMOR_AND_TOOLS", "FISH", "BOOK", "POTIONS", "BLOCKS"};
               Set allowed = SetsKt.setOf(var9);
               if (!allowed.contains(category)) {
                  player.sendMessage(CC.INSTANCE.translate("&cInvalid type. Use: &7CROPS, ORES, MOBS, NATURAL, ARMOR_AND_TOOLS, FISH, BOOK, POTIONS, BLOCKS"));
                  return;
               }

               this.getPlugin().getWorthConfig().getConfig().set("TYPE." + category + "." + name, price);
               this.getPlugin().getWorthConfig().save();
               WorthCache.INSTANCE.loadCache();
               player.sendMessage(CC.INSTANCE.translate("&7Set worth &#6BF18D$" + price + " &7for &#6BF18D" + name + " &7in &#6BF18D" + category));
               return;
            }

            player.sendMessage(CC.INSTANCE.translate("&cYou cannot set worth for this item."));
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
