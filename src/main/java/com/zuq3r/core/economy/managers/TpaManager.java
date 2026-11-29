package com.zuq3r.core.economy.managers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileSettings;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.ttl.TtlHashMap;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u0016\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u0016\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0011\u001a\u00070\u0012¢\u0006\u0002\b\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""},
   d2 = {"Lcom/zuq3r/core/economy/managers/TpaManager;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "tpaInvites", "", "Ljava/util/UUID;", "", "tpaHereInvites", "sentTpaInvites", "sentTpaHereInvites", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "addTpaInvite", "", "player", "Lorg/bukkit/entity/Player;", "target", "addTpaHereInvite", "getTpaHereInvites", "", "getTpaInvites", "acceptTpaInvite", "acceptTpaHereInvite", "getSentTpaInvites", "getSentTpaHereInvites", "cancelAllSentInvites", "Economy"}
)
public final class TpaManager {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TpaManager::plugin_delegate$lambda$0);
   @NotNull
   private final Map<UUID, List<UUID>> tpaInvites;
   @NotNull
   private final Map<UUID, List<UUID>> tpaHereInvites;
   @NotNull
   private final Map<UUID, List<UUID>> sentTpaInvites;
   @NotNull
   private final Map<UUID, List<UUID>> sentTpaHereInvites;
   @NotNull
   private final ConfigurationSection config;

   public TpaManager() {
      this.tpaInvites = new TtlHashMap<UUID, List<UUID>>(TimeUnit.SECONDS, 60L);
      this.tpaHereInvites = new TtlHashMap<UUID, List<UUID>>(TimeUnit.SECONDS, 60L);
      this.sentTpaInvites = (Map)(new HashMap());
      this.sentTpaHereInvites = (Map)(new HashMap());
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("TPA");
      if (var10001 == null) {
         throw new IllegalStateException("TPA configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void addTpaInvite(@NotNull Player player, @NotNull Player target) {
      boolean var18 = false;
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      List hereInvites = (List)this.tpaHereInvites.get(target.getUniqueId());
      if (hereInvites != null && hereInvites.contains(player.getUniqueId())) {
         CC var30;
         String var35;
         label35: {
            var30 = CC.INSTANCE;
            String var12 = this.config.getString("ALREADY-HAS-PENDING-HERE", "&cYou have already a tpa request.");
            if (var12 != null) {
               String var39 = target.getName();
               Intrinsics.checkNotNullExpressionValue(var39, "getName(...)");
               String var13 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var12, "{player}", var39, false, 4, (Object)null);
               if (var13 != null) {
                  var35 = var13;
                  break label35;
               }
            }

            var35 = "&cYou already have a request from this player.";
         }

         player.sendMessage(var30.translate(var35));
      } else {
         Object var10000 = this.tpaInvites.computeIfAbsent(target.getUniqueId(), (a0) -> TpaManager.addTpaInvite$lambda$1(tmp0, a0));
         Intrinsics.checkNotNullExpressionValue(var10000, "computeIfAbsent(...)");
         List invites = (List)var10000;
         if (invites.contains(player.getUniqueId())) {
            CC var29 = CC.INSTANCE;
            String var34 = this.config.getString("ALREADY-SENT", "&cYou have already sent the request to &6{player}.");
            Intrinsics.checkNotNull(var34);
            String var38 = target.getName();
            Intrinsics.checkNotNullExpressionValue(var38, "getName(...)");
            player.sendMessage(var29.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var34, "{player}", var38, false, 4, (Object)null)));
         } else {
            label41: {
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               invites.add(var10001);
               var10000 = this.sentTpaInvites.computeIfAbsent(player.getUniqueId(), (a0) -> TpaManager.addTpaInvite$lambda$3(tmp0, a0));
               Intrinsics.checkNotNullExpressionValue(var10000, "computeIfAbsent(...)");
               List sent = (List)var10000;
               var10001 = target.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               sent.add(var10001);
               ProfileManager var16 = this.getPlugin().getManagerHandler().getProfileManager();
               var10001 = target.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile profile = var16.getProfile(var10001);
               if (profile != null) {
                  ProfileSettings var17 = profile.getSettings();
                  if (var17 != null) {
                   var18 = var17.getTpAuto();
                     break label41;
                  }
               }

             var18 = false;
            }

            boolean tpAutoEnabled = var18;
            String var19 = target.getWorld().getName();
            Intrinsics.checkNotNullExpressionValue(var19, "getName(...)");
            boolean inDuelsWorld = StringsKt.contains((CharSequence)var19, (CharSequence)"duels", true);
            boolean inCombat = this.getPlugin().getManagerHandler().getCombatManager().isInCombat(target);
            if (tpAutoEnabled && !inDuelsWorld && !inCombat) {
               this.getPlugin().getManagerHandler().getTeleportManager().addTeleport(player, () -> TpaManager.addTpaInvite$lambda$4(target), "TPA", 0L, () -> TpaManager.addTpaInvite$lambda$5(target));
               CC var27 = CC.INSTANCE;
               String var32 = this.config.getString("YOUR-REQUEST-ACCEPTED", "&a{player} ʜᴀѕ ᴀᴄᴄᴇᴘᴛᴇᴅ ʏᴏᴜʀ ᴛᴘᴀ ʀᴇǫᴜᴇѕᴛ.");
               Intrinsics.checkNotNull(var32);
               String var36 = target.getName();
               Intrinsics.checkNotNullExpressionValue(var36, "getName(...)");
               player.sendMessage(var27.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var32, "{player}", var36, false, 4, (Object)null)));
               var27 = CC.INSTANCE;
               var32 = this.config.getString("ACCEPTED", "&aʏᴏᴜ ʜᴀᴠᴇ ᴀᴄᴄᴇᴘᴛᴇᴅ ᴛʜᴇ ᴛᴘᴀ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a{player}.");
               Intrinsics.checkNotNull(var32);
               var36 = player.getName();
               Intrinsics.checkNotNullExpressionValue(var36, "getName(...)");
               target.sendMessage(var27.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var32, "{player}", var36, false, 4, (Object)null)));
            } else {
               String var11 = this.config.getString("REQUEST-RECEIVED", "&e[&d&lᴛᴘᴀ ʀᴇǫᴜᴇѕᴛ&e] &eʏᴏᴜ ʜᴀᴠᴇ ᴀ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a&l{player}&e. &a&l(ᴄʟɪᴄᴋ ᴛᴏ ᴀᴄᴄᴇᴘᴛ)");
               if (var11 != null) {
                  String var10002 = player.getName();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
                  var19 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var11, "{player}", var10002, false, 4, (Object)null);
               } else {
                  var19 = null;
               }

               String requestMessage = var19;
               LegacyComponentSerializer var21 = LegacyComponentSerializer.legacySection();
               CC var25 = CC.INSTANCE;
               Intrinsics.checkNotNull(requestMessage);
               Component var22 = var21.deserialize(var25.translate(requestMessage)).clickEvent(ClickEvent.runCommand("/tpaaccept " + player.getName()));
               Intrinsics.checkNotNullExpressionValue(var22, "clickEvent(...)");
               Component message = var22;
               target.sendMessage(message);
               SoundUtils.playSound$default(SoundUtils.INSTANCE, target, "tpa.request-received", Sound.BLOCK_NOTE_BLOCK_CHIME, 0.0F, 0.0F, 24, (Object)null);
               var25 = CC.INSTANCE;
               String var31 = this.config.getString("INVITE-SENT", "&eʏᴏᴜ ʜᴀᴠᴇ ɪɴᴠɪᴛᴇᴅ &a{player} &eᴛᴏ ᴛᴇʟᴇᴘᴏʀᴛ.");
               Intrinsics.checkNotNull(var31);
               String var10004 = target.getName();
               Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
               player.sendMessage(var25.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var31, "{player}", var10004, false, 4, (Object)null)));
               SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "tpa.request-sent", Sound.BLOCK_NOTE_BLOCK_BIT, 0.0F, 0.0F, 24, (Object)null);
               SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "tpa.request-sent-extra", Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.0F, 0.0F, 24, (Object)null);
            }
         }
      }
   }

   public final void addTpaHereInvite(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      List normalInvites = (List)this.tpaInvites.get(target.getUniqueId());
      if (normalInvites != null && normalInvites.contains(player.getUniqueId())) {
         CC var19;
         String var22;
         label24: {
            var19 = CC.INSTANCE;
            String var8 = this.config.getString("ALREADY-HAS-PENDING-NORMAL", "&cYou have already a tpa request.");
            if (var8 != null) {
               String var24 = target.getName();
               Intrinsics.checkNotNullExpressionValue(var24, "getName(...)");
               String var9 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var8, "{player}", var24, false, 4, (Object)null);
               if (var9 != null) {
                  var22 = var9;
                  break label24;
               }
            }

            var22 = "&cYou already have a request from this player.";
         }

         player.sendMessage(var19.translate(var22));
      } else {
         Object var10000 = this.tpaHereInvites.computeIfAbsent(target.getUniqueId(), (a0) -> TpaManager.addTpaHereInvite$lambda$1(tmp0, a0));
         Intrinsics.checkNotNullExpressionValue(var10000, "computeIfAbsent(...)");
         List invites = (List)var10000;
         if (invites.contains(player.getUniqueId())) {
            CC var18 = CC.INSTANCE;
            String var21 = this.config.getString("ALREADY-SENT", "&cYou have already sent the request to &6{player}.");
            Intrinsics.checkNotNull(var21);
            String var23 = target.getName();
            Intrinsics.checkNotNullExpressionValue(var23, "getName(...)");
            player.sendMessage(var18.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var21, "{player}", var23, false, 4, (Object)null)));
         } else {
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            invites.add(var10001);
            var10000 = this.sentTpaHereInvites.computeIfAbsent(player.getUniqueId(), (a0) -> TpaManager.addTpaHereInvite$lambda$3(tmp0, a0));
            Intrinsics.checkNotNullExpressionValue(var10000, "computeIfAbsent(...)");
            List sent = (List)var10000;
            var10001 = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            sent.add(var10001);
            String var7 = this.config.getString("REQUEST-HERE-RECEIVED", "&e[&d&lᴛᴘᴀʜᴇʀᴇ ʀᴇǫᴜᴇѕᴛ&e] &eʏᴏᴜ ʜᴀᴠᴇ ᴀ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a&l{player}&e ᴛᴏ ᴛᴇʟᴇᴘᴏʀᴛ ᴛᴏ ᴛʜᴇᴍ. &a&l(ᴄʟɪᴄᴋ ᴛᴏ ᴀᴄᴄᴇᴘᴛ)");
            String var12;
            if (var7 != null) {
               String var10002 = player.getName();
               Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
               var12 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var7, "{player}", var10002, false, 4, (Object)null);
            } else {
               var12 = null;
            }

            String requestMessage = var12;
            LegacyComponentSerializer var13 = LegacyComponentSerializer.legacySection();
            CC var16 = CC.INSTANCE;
            Intrinsics.checkNotNull(requestMessage);
            Component var14 = var13.deserialize(var16.translate(requestMessage)).clickEvent(ClickEvent.runCommand("/tpaaccept " + player.getName()));
            Intrinsics.checkNotNullExpressionValue(var14, "clickEvent(...)");
            Component message = var14;
            target.sendMessage(message);
            SoundUtils.playSound$default(SoundUtils.INSTANCE, target, "tpa.request-received", Sound.BLOCK_NOTE_BLOCK_CHIME, 0.0F, 0.0F, 24, (Object)null);
            var16 = CC.INSTANCE;
            String var20 = this.config.getString("INVITE-HERE-SENT", "&eʏᴏᴜ ʜᴀᴠᴇ ɪɴᴠɪᴛᴇᴅ &a{player} &eᴛᴏ ᴛᴇʟᴇᴘᴏʀᴛ ᴛᴏ ʏᴏᴜ.");
            Intrinsics.checkNotNull(var20);
            String var10004 = target.getName();
            Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
            player.sendMessage(var16.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var20, "{player}", var10004, false, 4, (Object)null)));
            SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "tpa.request-sent", Sound.BLOCK_NOTE_BLOCK_BIT, 0.0F, 0.0F, 24, (Object)null);
         }
      }
   }

   @NotNull
   public final List<UUID> getTpaHereInvites(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = (List)this.tpaHereInvites.get(player.getUniqueId());
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   @NotNull
   public final List<UUID> getTpaInvites(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = (List)this.tpaInvites.get(player.getUniqueId());
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   public final void acceptTpaInvite(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      List invites = this.getTpaInvites(player);
      if (invites.contains(target.getUniqueId())) {
         List var10000 = (List)this.tpaInvites.get(player.getUniqueId());
         if (var10000 != null) {
            var10000.remove(target.getUniqueId());
         }

         Collection var4 = (Collection)this.tpaInvites.get(player.getUniqueId());
         if (var4 == null || var4.isEmpty()) {
            this.tpaInvites.remove(player.getUniqueId());
         }

         var10000 = (List)this.sentTpaInvites.get(target.getUniqueId());
         if (var10000 != null) {
            var10000.remove(player.getUniqueId());
         }

         var4 = (Collection)this.sentTpaInvites.get(target.getUniqueId());
         if (var4 == null || var4.isEmpty()) {
            this.sentTpaInvites.remove(target.getUniqueId());
         }

         this.getPlugin().getManagerHandler().getTeleportManager().addTeleport(target, () -> TpaManager.acceptTpaInvite$lambda$0(player), "TPA", 0L, () -> TpaManager.acceptTpaInvite$lambda$1(player));
         CC var10001 = CC.INSTANCE;
         String var10002 = this.config.getString("ACCEPTED", "&aʏᴏᴜ ʜᴀᴠᴇ ᴀᴄᴄᴇᴘᴛᴇᴅ ᴛʜᴇ ᴛᴘᴀ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a{player}.");
         Intrinsics.checkNotNull(var10002);
         String var10004 = target.getName();
         Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
         player.sendMessage(var10001.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
         var10001 = CC.INSTANCE;
         var10002 = this.config.getString("YOUR-REQUEST-ACCEPTED", "&a{player} ʜᴀѕ ᴀᴄᴄᴇᴘᴛᴇᴅ ʏᴏᴜʀ ᴛᴘᴀ ʀᴇǫᴜᴇѕᴛ.");
         Intrinsics.checkNotNull(var10002);
         var10004 = player.getName();
         Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
         target.sendMessage(var10001.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
      } else {
         CC var8 = CC.INSTANCE;
         String var10 = this.config.getString("NO-REQUEST", "&cʏᴏᴜ ʜᴀᴠᴇ ɴᴏ ᴛᴘᴀ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a{player}.");
         Intrinsics.checkNotNull(var10);
         String var12 = target.getName();
         Intrinsics.checkNotNullExpressionValue(var12, "getName(...)");
         player.sendMessage(var8.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10, "{player}", var12, false, 4, (Object)null)));
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "tpa.no-request", Sound.ENTITY_ENDER_PEARL_THROW, 0.0F, 0.0F, 24, (Object)null);
      }

   }

   public final void acceptTpaHereInvite(@NotNull Player player, @NotNull Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      List invites = this.getTpaHereInvites(player);
      if (invites.contains(target.getUniqueId())) {
         List var10000 = (List)this.tpaHereInvites.get(player.getUniqueId());
         if (var10000 != null) {
            var10000.remove(target.getUniqueId());
         }

         Collection var4 = (Collection)this.tpaHereInvites.get(player.getUniqueId());
         if (var4 == null || var4.isEmpty()) {
            this.tpaHereInvites.remove(player.getUniqueId());
         }

         var10000 = (List)this.sentTpaHereInvites.get(target.getUniqueId());
         if (var10000 != null) {
            var10000.remove(player.getUniqueId());
         }

         var4 = (Collection)this.sentTpaHereInvites.get(target.getUniqueId());
         if (var4 == null || var4.isEmpty()) {
            this.sentTpaHereInvites.remove(target.getUniqueId());
         }

         this.getPlugin().getManagerHandler().getTeleportManager().addTeleport(player, () -> TpaManager.acceptTpaHereInvite$lambda$0(target), "TPA", 0L, () -> TpaManager.acceptTpaHereInvite$lambda$1(target));
         CC var10001 = CC.INSTANCE;
         String var10002 = this.config.getString("ACCEPTED-HERE", "&aʏᴏᴜ ʜᴀᴠᴇ ᴀᴄᴄᴇᴘᴛᴇᴅ ᴛʜᴇ ᴛᴘᴀʜᴇʀᴇ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a{player}.");
         Intrinsics.checkNotNull(var10002);
         String var10004 = target.getName();
         Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
         player.sendMessage(var10001.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
         var10001 = CC.INSTANCE;
         var10002 = this.config.getString("YOUR-REQUEST-HERE-ACCEPTED", "&a{player} ʜᴀѕ ᴀᴄᴄᴇᴘᴛᴇᴅ ʏᴏᴜʀ ᴛᴘᴀʜᴇʀᴇ ʀᴇǫᴜᴇѕᴛ.");
         Intrinsics.checkNotNull(var10002);
         var10004 = player.getName();
         Intrinsics.checkNotNullExpressionValue(var10004, "getName(...)");
         target.sendMessage(var10001.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
      } else {
         CC var8 = CC.INSTANCE;
         String var10 = this.config.getString("NO-REQUEST-HERE", "&cʏᴏᴜ ʜᴀᴠᴇ ɴᴏ ᴛᴘᴀʜᴇʀᴇ ʀᴇǫᴜᴇѕᴛ ꜰʀᴏᴍ &a{player}.");
         Intrinsics.checkNotNull(var10);
         String var12 = target.getName();
         Intrinsics.checkNotNullExpressionValue(var12, "getName(...)");
         player.sendMessage(var8.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10, "{player}", var12, false, 4, (Object)null)));
      }

   }

   @NotNull
   public final List<UUID> getSentTpaInvites(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = (List)this.sentTpaInvites.get(player.getUniqueId());
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   @NotNull
   public final List<UUID> getSentTpaHereInvites(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = (List)this.sentTpaHereInvites.get(player.getUniqueId());
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   public final void cancelAllSentInvites(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List sentTpa = this.getSentTpaInvites(player);
      List sentTpaHere = this.getSentTpaHereInvites(player);

      for(UUID targetUUID : (Iterable<UUID>)(Iterable)sentTpa) {
         List var10000 = (List)this.tpaInvites.get(targetUUID);
         if (var10000 != null) {
            var10000.remove(player.getUniqueId());
         }

         Collection var6 = (Collection)this.tpaInvites.get(targetUUID);
         if (var6 == null || var6.isEmpty()) {
            this.tpaInvites.remove(targetUUID);
         }
      }

      for(UUID targetUUID : (Iterable<UUID>)(Iterable)sentTpaHere) {
         List var10 = (List)this.tpaHereInvites.get(targetUUID);
         if (var10 != null) {
            var10.remove(player.getUniqueId());
         }

         Collection var9 = (Collection)this.tpaHereInvites.get(targetUUID);
         if (var9 == null || var9.isEmpty()) {
            this.tpaHereInvites.remove(targetUUID);
         }
      }

      this.sentTpaInvites.remove(player.getUniqueId());
      this.sentTpaHereInvites.remove(player.getUniqueId());
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final List addTpaInvite$lambda$0(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (List)(new ArrayList());
   }

   private static final List addTpaInvite$lambda$1(Function1 $tmp0, Object p0) {
      return (List)$tmp0.invoke(p0);
   }

   private static final List addTpaInvite$lambda$2(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (List)(new ArrayList());
   }

   private static final List addTpaInvite$lambda$3(Function1 $tmp0, Object p0) {
      return (List)$tmp0.invoke(p0);
   }

   private static final Location addTpaInvite$lambda$4(Player $target) {
      return $target.getLocation();
   }

   private static final boolean addTpaInvite$lambda$5(Player $target) {
      boolean var1;
      if ($target.isOnline()) {
         String var10000 = $target.getWorld().getName();
         Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
         if (!StringsKt.contains((CharSequence)var10000, (CharSequence)"duels", true)) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   private static final List addTpaHereInvite$lambda$0(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (List)(new ArrayList());
   }

   private static final List addTpaHereInvite$lambda$1(Function1 $tmp0, Object p0) {
      return (List)$tmp0.invoke(p0);
   }

   private static final List addTpaHereInvite$lambda$2(UUID it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (List)(new ArrayList());
   }

   private static final List addTpaHereInvite$lambda$3(Function1 $tmp0, Object p0) {
      return (List)$tmp0.invoke(p0);
   }

   private static final Location acceptTpaInvite$lambda$0(Player $player) {
      return $player.getLocation();
   }

   private static final boolean acceptTpaInvite$lambda$1(Player $player) {
      boolean var1;
      if ($player.isOnline()) {
         String var10000 = $player.getWorld().getName();
         Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
         if (!StringsKt.contains((CharSequence)var10000, (CharSequence)"duels", true)) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   private static final Location acceptTpaHereInvite$lambda$0(Player $target) {
      return $target.getLocation();
   }

   private static final boolean acceptTpaHereInvite$lambda$1(Player $target) {
      boolean var1;
      if ($target.isOnline()) {
         String var10000 = $target.getWorld().getName();
         Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
         if (!StringsKt.contains((CharSequence)var10000, (CharSequence)"duels", true)) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }
}
