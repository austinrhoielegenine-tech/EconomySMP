package com.zuq3r.core.economy.listeners;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.luckperms.LuckPermsUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000f\u001a\u00070\u0010¢\u0006\u0002\b\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/ChatListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "papi", "", "getPapi", "()Z", "papi$delegate", "legacySerializer", "Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;", "Lorg/jetbrains/annotations/NotNull;", "onPlayerChat", "", "event", "Lorg/bukkit/event/player/AsyncPlayerChatEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nChatListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatListener.kt\ncom/zuq3r/core/economy/listeners/ChatListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1#2:115\n1869#3,2:116\n*S KotlinDebug\n*F\n+ 1 ChatListener.kt\ncom/zuq3r/core/economy/listeners/ChatListener\n*L\n109#1:116,2\n*E\n"})
public final class ChatListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ChatListener::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy papi$delegate = LazyKt.lazy(ChatListener::papi_delegate$lambda$0);
   @NotNull
   private final LegacyComponentSerializer legacySerializer;

   public ChatListener() {
      LegacyComponentSerializer var10001 = LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build();
      Intrinsics.checkNotNullExpressionValue(var10001, "build(...)");
      this.legacySerializer = var10001;
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final boolean getPapi() {
      Lazy var1 = this.papi$delegate;
      return (Boolean)var1.getValue();
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onPlayerChat(@NotNull AsyncPlayerChatEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         if (!event.isCancelled()) {
            if (this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.CHAT-FORMAT", true)) {
               Player var10000 = event.getPlayer();
               Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
               Player player = var10000;
               ProfileManager var25 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile var26 = var25.getProfile(var10001);
               if (var26 != null) {
                  Profile profile = var26;
                  String prefix = Utilities.INSTANCE.isLuckPerms() ? LuckPermsUtils.INSTANCE.getPrefix(player) : "";
                  String var27 = event.getMessage();
                  Intrinsics.checkNotNullExpressionValue(var27, "getMessage(...)");
                  String message = var27;
                  var27 = this.getPlugin().getMainConfig().getConfig().getString("CHAT-FORMAT.CHAT");
                  if (var27 == null) {
                     var27 = "&f%prefix%%player%&7: &f%message%";
                  }

                  String format = var27;
                  var27 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(format, "%prefix%", prefix, false, 4, (Object)null);
                  String var10002 = player.getName();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                  format = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var27, "%player%", var10002, false, 4, (Object)null);
                  if (this.getPapi()) {
                     var27 = PlaceholderAPI.setPlaceholders(player, format);
                     Intrinsics.checkNotNullExpressionValue(var27, "setPlaceholders(...)");
                     format = var27;
                  }

                  String translatedFormat = CC.INSTANCE.translate(format);
                  String finalContent = com.zuq3r.core.economy.utils.KtDefaults.replace$default(translatedFormat, "%message%", message, false, 4, (Object)null);
                  CharSequence var10 = (CharSequence)translatedFormat;
                  Regex var11 = new Regex("&[0-9a-fk-orA-FK-OR]");
                  String var12 = "";
                  String escapedFormat = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var11.replace(var10, var12), "%", "%%", false, 4, (Object)null);
                  event.setFormat(com.zuq3r.core.economy.utils.KtDefaults.replace$default(escapedFormat, "%%message%%", "%2$s", false, 4, (Object)null));
                  TextComponent var31 = this.legacySerializer.deserialize(finalContent);
                  Intrinsics.checkNotNullExpressionValue(var31, "deserialize(...)");
                  TextComponent chatComponent = var31;
                  Collection var20 = (Collection)this.getPlugin().getMainConfig().getConfig().getStringList("CHAT-FORMAT.HOVER-LORE");
                  Object var32;
                  if (var20.isEmpty()) {
                     int var13 = 0;
                     String[] var14 = new String[]{"%prefix%%player%", "&7&m----------", "&#00FC00&l$ &fᴍᴏɴᴇʏ &#00FC00%money%", "&#FC0000⚔ &fᴋɪʟʟѕ &#FC0000%kills%", "&#FCE300⌚ &fᴘʟᴀʏᴛɪᴍᴇ &#FCE300%playtime%", "&#F97603☠ &fᴅᴇᴀᴛʜѕ &#F97603%deaths%", "&#A303F9★ &fѕʜᴀʀᴅѕ &#A303F9%shards%", "&7&m----------", "&7ᴄʟɪᴄᴋ ᴛᴏ ᴠɪᴇᴡ ѕᴛᴀᴛѕ"};
                     var32 = CollectionsKt.listOf(var14);
                  } else {
                     var32 = var20;
                  }

                  List hoverLore = (List)var32;
                  String it = com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)hoverLore, (CharSequence)"\n", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (a0) -> ChatListener.onPlayerChat$lambda$1(prefix, player, profile, this, (String)a0), 30, (Object)null);
                  int var16 = 0;
                  TextComponent var33 = this.legacySerializer.deserialize(it);
                  Intrinsics.checkNotNullExpressionValue(var33, "let(...)");
                  TextComponent hoverText = var33;
                  String var34 = this.getPlugin().getMainConfig().getConfig().getString("CHAT-FORMAT.CLICK-COMMAND");
                  if (var34 == null) {
                     var34 = this.getPlugin().getMainConfig().getConfig().getString("CHAT-FORMAT.COMMAND");
                     if (var34 == null) {
                        var34 = "/stats %player%";
                     }
                  }

                  String rawClickCommand = var34;
                  var10002 = player.getName();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                  var34 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(rawClickCommand, "%player%", var10002, false, 4, (Object)null);
                  var10002 = player.getName();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                  String clickCommand = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var34, "{player}", var10002, false, 4, (Object)null);
                  Component var36 = ((TextComponent)chatComponent.hoverEvent(HoverEvent.showText(hoverText))).clickEvent(ClickEvent.runCommand(clickCommand));
                  Intrinsics.checkNotNullExpressionValue(var36, "clickEvent(...)");
                  TextComponent finalComponent = (TextComponent)var36;
                  event.getRecipients().clear();
                  this.getPlugin().getFoliaScheduler().global().run((a0) -> { ChatListener.onPlayerChat$lambda$3(finalComponent, a0); });
               }
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final boolean papi_delegate$lambda$0() {
      return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
   }

   private static final CharSequence onPlayerChat$lambda$1(String $prefix, Player $player, Profile $profile, ChatListener this$0, String line) {
      CC var10000 = CC.INSTANCE;
      Intrinsics.checkNotNull(line);
      String var10001 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "%prefix%", $prefix, false, 4, (Object)null);
      String var10003 = $player.getName();
      Intrinsics.checkNotNullExpressionValue(var10003, "getName(...)");
      String processedLine = var10000.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10001, "%player%", var10003, false, 4, (Object)null), "%money%", PlayerUtils.INSTANCE.getNicestInteger($profile.getMoney()), false, 4, (Object)null), "%kills%", String.valueOf($profile.getKills()), false, 4, (Object)null), "%playtime%", PlayerUtils.INSTANCE.getPlaytime($player), false, 4, (Object)null), "%deaths%", String.valueOf($profile.getDeaths()), false, 4, (Object)null), "%shards%", PlayerUtils.INSTANCE.getNicestInteger((double)$profile.getShards()), false, 4, (Object)null));
      if (this$0.getPapi()) {
         String var6 = PlaceholderAPI.setPlaceholders($player, processedLine);
         Intrinsics.checkNotNullExpressionValue(var6, "setPlaceholders(...)");
         processedLine = var6;
      }

      return (CharSequence)processedLine;
   }

   private static final void onPlayerChat$lambda$3(TextComponent $finalComponent, TaskImplementation unusedVar) {
      Collection var10000 = Bukkit.getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
      Iterable $this$forEach$iv = (Iterable)var10000;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Player onlinePlayer = (Player)element$iv;
         int var7 = 0;
         onlinePlayer.sendMessage($finalComponent);
      }

   }
}
