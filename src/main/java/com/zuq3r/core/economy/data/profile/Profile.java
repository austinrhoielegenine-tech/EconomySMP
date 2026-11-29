package com.zuq3r.core.economy.data.profile;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.sell.SellHistory;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010`\u001a\u00020aJ\u000e\u0010b\u001a\u00020!2\u0006\u0010c\u001a\u00020\u000fJ\t\u0010d\u001a\u00020\u0003HÆ\u0003J\u0013\u0010e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010f\u001a\u00020\t2\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010h\u001a\u00020\u001bHÖ\u0001J\t\u0010i\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\u001a\u0010)\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010,\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR\u001a\u0010/\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u00102\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR\u001a\u00105\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001a\u00108\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u001fR\u001a\u0010;\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR\u001a\u0010>\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010#\"\u0004\b@\u0010%R\u001a\u0010A\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R\u001a\u0010D\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u000b\"\u0004\bF\u0010\rR\u001a\u0010G\u001a\u00020HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010M\u001a\u00020NX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001a\u0010S\u001a\u00020TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR&\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020[0ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006j"},
   d2 = {"Lcom/zuq3r/core/economy/data/profile/Profile;", "", "uuid", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "getUuid", "()Ljava/util/UUID;", "loaded", "", "getLoaded", "()Z", "setLoaded", "(Z)V", "skinTexture", "", "getSkinTexture", "()Ljava/lang/String;", "setSkinTexture", "(Ljava/lang/String;)V", "skinSignature", "getSkinSignature", "setSkinSignature", "username", "getUsername", "setUsername", "shards", "", "getShards", "()I", "setShards", "(I)V", "money", "", "getMoney", "()D", "setMoney", "(D)V", "playtime", "getPlaytime", "setPlaytime", "kills", "getKills", "setKills", "deaths", "getDeaths", "setDeaths", "killStreak", "getKillStreak", "setKillStreak", "highestKillStreak", "getHighestKillStreak", "setHighestKillStreak", "blocksPlaced", "getBlocksPlaced", "setBlocksPlaced", "blocksBroken", "getBlocksBroken", "setBlocksBroken", "mobsKilled", "getMobsKilled", "setMobsKilled", "moneySpent", "getMoneySpent", "setMoneySpent", "moneyMade", "getMoneyMade", "setMoneyMade", "teamChat", "getTeamChat", "setTeamChat", "settings", "Lcom/zuq3r/core/economy/data/profile/ProfileSettings;", "getSettings", "()Lcom/zuq3r/core/economy/data/profile/ProfileSettings;", "setSettings", "(Lcom/zuq3r/core/economy/data/profile/ProfileSettings;)V", "homes", "Lcom/zuq3r/core/economy/data/profile/ProfileHomes;", "getHomes", "()Lcom/zuq3r/core/economy/data/profile/ProfileHomes;", "setHomes", "(Lcom/zuq3r/core/economy/data/profile/ProfileHomes;)V", "sellHistory", "Lcom/zuq3r/core/economy/data/sell/SellHistory;", "getSellHistory", "()Lcom/zuq3r/core/economy/data/sell/SellHistory;", "setSellHistory", "(Lcom/zuq3r/core/economy/data/sell/SellHistory;)V", "stats", "", "Lcom/zuq3r/core/economy/data/profile/ProgressData;", "getStats", "()Ljava/util/Map;", "setStats", "(Ljava/util/Map;)V", "getPlayer", "Lorg/bukkit/entity/Player;", "getProgressPerType", "type", "component1", "copy", "equals", "other", "hashCode", "toString", "Economy"}
)
public final class Profile {
   @NotNull
   private final UUID uuid;
   private transient boolean loaded;
   @NotNull
   private String skinTexture;
   @NotNull
   private String skinSignature;
   @NotNull
   private String username;
   private int shards;
   private double money;
   private int playtime;
   private int kills;
   private int deaths;
   private int killStreak;
   private int highestKillStreak;
   private int blocksPlaced;
   private int blocksBroken;
   private int mobsKilled;
   private double moneySpent;
   private double moneyMade;
   private boolean teamChat;
   @NotNull
   private ProfileSettings settings;
   @NotNull
   private ProfileHomes homes;
   @NotNull
   private SellHistory sellHistory;
   @NotNull
   private Map<String, ProgressData> stats;

   public Profile(@NotNull UUID uuid) {
      super();
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      this.uuid = uuid;
      this.skinTexture = "";
      this.skinSignature = "";
      this.username = "";
      this.money = EconomyPlugin.Companion.getINSTANCE().getMainConfig().getConfig().getDouble("SETTINGS.MONEY-PER-DEFAULT", (double)1000.0F);
      this.settings = new ProfileSettings();
      this.homes = new ProfileHomes();
      this.sellHistory = new SellHistory();
      this.stats = (Map)(new LinkedHashMap());
   }

   @NotNull
   public final UUID getUuid() {
      return this.uuid;
   }

   public final boolean getLoaded() {
      return this.loaded;
   }

   public final void setLoaded(boolean setValue) {
      this.loaded = setValue;
   }

   @NotNull
   public final String getSkinTexture() {
      return this.skinTexture;
   }

   public final void setSkinTexture(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.skinTexture = setValue;
   }

   @NotNull
   public final String getSkinSignature() {
      return this.skinSignature;
   }

   public final void setSkinSignature(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.skinSignature = setValue;
   }

   @NotNull
   public final String getUsername() {
      return this.username;
   }

   public final void setUsername(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.username = setValue;
   }

   public final int getShards() {
      return this.shards;
   }

   public final void setShards(int setValue) {
      this.shards = setValue;
   }

   public final double getMoney() {
      return this.money;
   }

   public final void setMoney(double setValue) {
      this.money = setValue;
   }

   public final int getPlaytime() {
      return this.playtime;
   }

   public final void setPlaytime(int setValue) {
      this.playtime = setValue;
   }

   public final int getKills() {
      return this.kills;
   }

   public final void setKills(int setValue) {
      this.kills = setValue;
   }

   public final int getDeaths() {
      return this.deaths;
   }

   public final void setDeaths(int setValue) {
      this.deaths = setValue;
   }

   public final int getKillStreak() {
      return this.killStreak;
   }

   public final void setKillStreak(int setValue) {
      this.killStreak = setValue;
   }

   public final int getHighestKillStreak() {
      return this.highestKillStreak;
   }

   public final void setHighestKillStreak(int setValue) {
      this.highestKillStreak = setValue;
   }

   public final int getBlocksPlaced() {
      return this.blocksPlaced;
   }

   public final void setBlocksPlaced(int setValue) {
      this.blocksPlaced = setValue;
   }

   public final int getBlocksBroken() {
      return this.blocksBroken;
   }

   public final void setBlocksBroken(int setValue) {
      this.blocksBroken = setValue;
   }

   public final int getMobsKilled() {
      return this.mobsKilled;
   }

   public final void setMobsKilled(int setValue) {
      this.mobsKilled = setValue;
   }

   public final double getMoneySpent() {
      return this.moneySpent;
   }

   public final void setMoneySpent(double setValue) {
      this.moneySpent = setValue;
   }

   public final double getMoneyMade() {
      return this.moneyMade;
   }

   public final void setMoneyMade(double setValue) {
      this.moneyMade = setValue;
   }

   public final boolean getTeamChat() {
      return this.teamChat;
   }

   public final void setTeamChat(boolean setValue) {
      this.teamChat = setValue;
   }

   @NotNull
   public final ProfileSettings getSettings() {
      return this.settings;
   }

   public final void setSettings(@NotNull ProfileSettings setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.settings = setValue;
   }

   @NotNull
   public final ProfileHomes getHomes() {
      return this.homes;
   }

   public final void setHomes(@NotNull ProfileHomes setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.homes = setValue;
   }

   @NotNull
   public final SellHistory getSellHistory() {
      return this.sellHistory;
   }

   public final void setSellHistory(@NotNull SellHistory setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.sellHistory = setValue;
   }

   @NotNull
   public final Map<String, ProgressData> getStats() {
      return this.stats;
   }

   public final void setStats(@NotNull Map<String, ProgressData> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.stats = setValue;
   }

   @NotNull
   public final Player getPlayer() {
      Player var10000 = Bukkit.getPlayer(this.uuid);
      Intrinsics.checkNotNull(var10000);
      return var10000;
   }

   public final double getProgressPerType(@NotNull String type) {
      Intrinsics.checkNotNullParameter(type, "type");
      ProgressData statData = (ProgressData)this.stats.get(type);
      return statData != null ? statData.getEarned() : (double)0.0F;
   }

   @NotNull
   public final UUID component1() {
      return this.uuid;
   }

   @NotNull
   public final Profile copy(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      return new Profile(uuid);
   }

   // $FF: synthetic method
   public static Profile copy$default(Profile var0, UUID var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.uuid;
      }

      return var0.copy(var1);
   }

   @NotNull
   public String toString() {
      return "Profile(uuid=" + this.uuid + ")";
   }

   public int hashCode() {
      return this.uuid.hashCode();
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Profile)) {
         return false;
      } else {
         Profile var2 = (Profile)other;
         return Intrinsics.areEqual(this.uuid, var2.uuid);
      }
   }
}
