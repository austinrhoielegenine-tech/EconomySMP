package com.zuq3r.core.economy.databases;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/zuq3r/core/economy/databases/SqlHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "type", "Lcom/zuq3r/core/economy/databases/DatabaseType;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;Lcom/zuq3r/core/economy/databases/DatabaseType;)V", "getType", "()Lcom/zuq3r/core/economy/databases/DatabaseType;", "url", "", "user", "pass", "getConnection", "Ljava/sql/Connection;", "migrate", "", "addColumnIfNotExists", "table", "column", "typeStr", "defaultValue", "addTableIfNotExists", "schema", "initSchema", "Economy"}
)
public final class SqlHandler {
   @NotNull
   private final EconomyPlugin plugin;
   @NotNull
   private final DatabaseType type;
   @NotNull
   private String url;
   @Nullable
   private final String user;
   @Nullable
   private final String pass;

   public SqlHandler(@NotNull EconomyPlugin plugin, @NotNull DatabaseType type) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      Intrinsics.checkNotNullParameter(type, "type");
      this.plugin = plugin;
      this.type = type;
      FileConfiguration cfg = this.plugin.getDatabaseConfig().getConfig();
      switch (SqlHandler.WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
         case 1:
            String var38 = cfg.getString("MYSQL.HOST");
            if (var38 == null) {
               var38 = "127.0.0.1";
            }

            String host = var38;
            int port = cfg.getInt("MYSQL.PORT", 3306);
            var38 = cfg.getString("MYSQL.DATABASE");
            if (var38 == null) {
               var38 = "economy";
            }

            String db = var38;
            String var10001 = cfg.getString("MYSQL.USER");
            if (var10001 == null) {
               var10001 = "root";
            }

            this.user = var10001;
            var10001 = cfg.getString("MYSQL.PASSWORD");
            if (var10001 == null) {
               var10001 = "";
            }

            this.pass = var10001;
            var38 = cfg.getString("MYSQL.PARAMS");
            if (var38 == null) {
               var38 = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
            }

            String params = var38;
            String serverUrl = "jdbc:mysql://" + host + ":" + port + "/?" + params;
            String dbUrl = "jdbc:mysql://" + host + ":" + port + "/" + db + "?" + params;

            try {
            try {
               DriverManager.getConnection(dbUrl, this.user, this.pass).close();
            } catch (SQLException ex) {
               var38 = ex.getMessage();
               if (!(var38 != null ? StringsKt.contains((CharSequence)var38, (CharSequence)"Unknown database", true) : false)) {
                  throw ex;
               }

               AutoCloseable var11 = (AutoCloseable)DriverManager.getConnection(serverUrl, this.user, this.pass);
               Throwable var12 = null;

               try {
                  Connection conn = (Connection)var11;
                  int var14 = 0;
                  AutoCloseable var15 = (AutoCloseable)conn.createStatement();
                  Throwable var16 = null;

                  try {
                     Statement st = (Statement)var15;
                     int var18 = 0;
                     int var36 = st.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + db + "`");
                  } catch (Throwable var29) {
                     var16 = var29;
                     throw var29;
                  } finally {
                     AutoCloseableKt.closeFinally(var15, var16);
                  }
               } catch (Throwable var31) {
                  var12 = var31;
                  throw var31;
               } finally {
                  AutoCloseableKt.closeFinally(var11, var12);
               }
            }
            } catch (SQLException outerEx) { throw sneakyThrow(outerEx); }

            this.url = dbUrl;
            break;
         case 2:
            String var10000 = cfg.getString("SQLITE.FILE");
            if (var10000 == null) {
               var10000 = (new File(this.plugin.getCUY().getDataFolder(), "data/economy.db")).getAbsolutePath();
            }

            String filePath = var10000;
            File dbFile = new File(filePath);
            File var37 = dbFile.getParentFile();
            if (var37 != null) {
               var37.mkdirs();
            }

            this.url = "jdbc:sqlite:" + dbFile.getAbsolutePath();
            this.user = null;
            this.pass = null;
            break;
         default:
            throw new IllegalStateException("SqlHandler only supports MYSQL/SQLITE");
      }

      this.initSchema();
      this.migrate();
   }

   @NotNull
   public final DatabaseType getType() {
      return this.type;
   }

   @NotNull
   public final Connection getConnection() {
      try {
      Connection var10000;
      if (this.user != null) {
         var10000 = DriverManager.getConnection(this.url, this.user, this.pass);
         Intrinsics.checkNotNullExpressionValue(var10000, "getConnection(...)");
      } else {
         var10000 = DriverManager.getConnection(this.url);
         Intrinsics.checkNotNullExpressionValue(var10000, "getConnection(...)");
      }

      return var10000;
      } catch (SQLException sqlEx) { throw sneakyThrow(sqlEx); }
   }

   private final void migrate() {
      this.addColumnIfNotExists("profiles", "nightVision", this.type == DatabaseType.MYSQL ? "TINYINT(1)" : "BOOLEAN", "0");
      this.addColumnIfNotExists("profiles", "skinTexture", "TEXT", this.type == DatabaseType.MYSQL ? null : "''");
      this.addColumnIfNotExists("profiles", "skinSignature", "TEXT", this.type == DatabaseType.MYSQL ? null : "''");
      this.addColumnIfNotExists("profiles", "destroyPearlOnDeath", this.type == DatabaseType.MYSQL ? "TINYINT(1)" : "BOOLEAN", "0");
      this.addColumnIfNotExists("profiles", "randomizedCoords", this.type == DatabaseType.MYSQL ? "TINYINT(1)" : "BOOLEAN", "0");
   }

   private final void addColumnIfNotExists(String table, String column, String typeStr, String defaultValue) {
      try {
      AutoCloseable var5 = (AutoCloseable)this.getConnection();
      Throwable var6 = null;

      try {
         Connection conn = (Connection)var5;
         int var8 = 0;
         AutoCloseable var9 = (AutoCloseable)conn.getMetaData().getColumns((String)null, (String)null, table, column);
         Throwable var10 = null;

         try {
            ResultSet rs = (ResultSet)var9;
            int var12 = 0;
            if (!rs.next()) {
               AutoCloseable var13 = (AutoCloseable)conn.createStatement();
               Throwable var14 = null;

               try {
                  Statement st = (Statement)var13;
                  int var16 = 0;
                  String defaultClause = defaultValue != null ? " DEFAULT " + defaultValue : "";
                  st.executeUpdate("ALTER TABLE " + table + " ADD COLUMN " + column + " " + typeStr + defaultClause);
                  CC.INSTANCE.console("&b[SQL] &fMigrated database: added " + column + " column to " + table + " table");
                  Unit var44 = Unit.INSTANCE;
               } catch (Throwable var36) {
                  var14 = var36;
                  throw var36;
               } finally {
                  AutoCloseableKt.closeFinally(var13, var14);
               }
            }

            Unit var43 = Unit.INSTANCE;
         } catch (Throwable var38) {
            var10 = var38;
            throw var38;
         } finally {
            AutoCloseableKt.closeFinally(var9, var10);
         }

         Unit var42 = Unit.INSTANCE;
      } catch (Throwable var40) {
         var6 = var40;
         throw var40;
      } finally {
         AutoCloseableKt.closeFinally(var5, var6);
      }

      } catch (SQLException sqlEx) { throw sneakyThrow(sqlEx); }
   }

   // $FF: synthetic method
   static void addColumnIfNotExists$default(SqlHandler var0, String var1, String var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = null;
      }

      var0.addColumnIfNotExists(var1, var2, var3, var4);
   }

   private final void addTableIfNotExists(String table, String schema) {
      try {
      AutoCloseable var3 = (AutoCloseable)this.getConnection();
      Throwable var4 = null;

      try {
         Connection conn = (Connection)var3;
         int var6 = 0;
         AutoCloseable var7 = (AutoCloseable)conn.createStatement();
         Throwable var8 = null;

         try {
            Statement st = (Statement)var7;
            int var10 = 0;
            int var23 = st.executeUpdate("CREATE TABLE IF NOT EXISTS " + table + " (" + schema + ")");
         } catch (Throwable var19) {
            var8 = var19;
            throw var19;
         } finally {
            AutoCloseableKt.closeFinally(var7, var8);
         }
      } catch (Throwable var21) {
         var4 = var21;
         throw var21;
      } finally {
         AutoCloseableKt.closeFinally(var3, var4);
      }

      } catch (SQLException sqlEx) { throw sneakyThrow(sqlEx); }
   }

   private final void initSchema() {
      try {
      AutoCloseable var1 = (AutoCloseable)this.getConnection();
      Throwable var2 = null;

      try {
         Connection conn = (Connection)var1;
         int var4 = 0;
         AutoCloseable var5 = (AutoCloseable)conn.createStatement();
         Throwable var6 = null;

         try {
            Statement st = (Statement)var5;
            int var8 = 0;
            if (this.type == DatabaseType.MYSQL) {
               st.executeUpdate("CREATE TABLE IF NOT EXISTS profiles (\n  uuid VARCHAR(36) PRIMARY KEY,\n  username VARCHAR(255),\n  shards INT,\n  money DOUBLE,\n  playtime INT,\n  kills INT,\n  deaths INT,\n  killStreak INT,\n  highestKillStreak INT,\n  blocksPlaced INT,\n  blocksBroken INT,\n  mobsKilled INT,\n  moneySpent DOUBLE,\n  moneyMade DOUBLE,\n  home1 VARCHAR(255), home2 VARCHAR(255), home3 VARCHAR(255), home4 VARCHAR(255), home5 VARCHAR(255),\n  home6 VARCHAR(255), home7 VARCHAR(255), home8 VARCHAR(255), home9 VARCHAR(255), home10 VARCHAR(255),\n  showScoreboard TINYINT(1),\n  clearEntitiesMessages TINYINT(1),\n  lunarTeammates TINYINT(1),\n  chainmailOnRespawn TINYINT(1),\n  hotbarMessages TINYINT(1),\n  teamInvites TINYINT(1),\n  tpaRequests TINYINT(1),\n  tpaConfirmMenus TINYINT(1),\n  tpaHereRequests TINYINT(1),\n  payAlerts TINYINT(1),\n  bountyAlerts TINYINT(1),\n  payments TINYINT(1),\n  disableMobSpawn TINYINT(1),\n  disablePhantomSpawn TINYINT(1),\n  payConfirmMenus TINYINT(1),\n  tpAuto TINYINT(1),\n  totemParticles TINYINT(1),\n  fastCrystals TINYINT(1),\n  worthDisplay TINYINT(1),\n  nightVision TINYINT(1),\n  destroyPearlOnDeath TINYINT(1),\n  randomizedCoords TINYINT(1),\n  skinTexture TEXT,\n  skinSignature TEXT,\n  sellHistory TEXT,\n  progress TEXT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS teams (\n  id VARCHAR(64) PRIMARY KEY,\n  name VARCHAR(255),\n  leader VARCHAR(36),\n  date VARCHAR(64),\n  home VARCHAR(255),\n  pvp TINYINT(1),\n  members TEXT,\n  membersEditHome TEXT,\n  membersEditTeammates TEXT,\n  membersEditVisitHome TEXT,\n  membersEditPvp TEXT,\n  membersEditChat TEXT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS bounties (\n  id VARCHAR(64) PRIMARY KEY,\n  uuid VARCHAR(36),\n  price DOUBLE\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS warps (\n  name VARCHAR(255) PRIMARY KEY,\n  location VARCHAR(255)\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS cuboids (\n  name VARCHAR(255) PRIMARY KEY,\n  pos1 VARCHAR(255),\n  pos2 VARCHAR(255)\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS boosters (\n  uuid VARCHAR(36) PRIMARY KEY,\n  active TINYINT(1),\n  end BIGINT,\n  multiplier INT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS sell_history (\n  uuid VARCHAR(36),\n  material VARCHAR(255),\n  amount INT,\n  price DOUBLE,\n  PRIMARY KEY (uuid, material)\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS portals (\n  name VARCHAR(255) PRIMARY KEY,\n  pos1 TEXT,\n  pos2 TEXT,\n  destination TEXT\n)");
            } else {
               st.executeUpdate("CREATE TABLE IF NOT EXISTS profiles (\n  uuid TEXT PRIMARY KEY,\n  username TEXT,\n  shards INT,\n  money DOUBLE,\n  playtime INT,\n  kills INT,\n  deaths INT,\n  killStreak INT,\n  highestKillStreak INT,\n  blocksPlaced INT,\n  blocksBroken INT,\n  mobsKilled INT,\n  moneySpent DOUBLE,\n  moneyMade DOUBLE,\n  home1 TEXT, home2 TEXT, home3 TEXT, home4 TEXT, home5 TEXT,\n  home6 TEXT, home7 TEXT, home8 TEXT, home9 TEXT, home10 TEXT,\n  showScoreboard BOOLEAN,\n  clearEntitiesMessages BOOLEAN,\n  lunarTeammates BOOLEAN,\n  chainmailOnRespawn BOOLEAN,\n  hotbarMessages BOOLEAN,\n  teamInvites BOOLEAN,\n  tpaRequests BOOLEAN,\n  tpaConfirmMenus BOOLEAN,\n  tpaHereRequests BOOLEAN,\n  payAlerts BOOLEAN,\n  bountyAlerts BOOLEAN,\n  payments BOOLEAN,\n  disableMobSpawn BOOLEAN,\n  disablePhantomSpawn BOOLEAN,\n  payConfirmMenus BOOLEAN,\n  tpAuto BOOLEAN,\n  totemParticles BOOLEAN,\n  fastCrystals BOOLEAN,\n  worthDisplay BOOLEAN,\n  nightVision BOOLEAN,\n  destroyPearlOnDeath BOOLEAN,\n  randomizedCoords BOOLEAN,\n  skinTexture TEXT,\n  skinSignature TEXT,\n  sellHistory TEXT,\n  progress TEXT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS teams (\n  id TEXT PRIMARY KEY,\n  name TEXT,\n  leader TEXT,\n  date TEXT,\n  home TEXT,\n  pvp BOOLEAN,\n  members TEXT,\n  membersEditHome TEXT,\n  membersEditTeammates TEXT,\n  membersEditVisitHome TEXT,\n  membersEditPvp TEXT,\n  membersEditChat TEXT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS bounties (\n  id TEXT PRIMARY KEY,\n  uuid TEXT,\n  price DOUBLE\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS warps (\n  name TEXT PRIMARY KEY,\n  location TEXT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS cuboids (\n  name TEXT PRIMARY KEY,\n  pos1 TEXT,\n  pos2 TEXT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS boosters (\n  uuid TEXT PRIMARY KEY,\n  active BOOLEAN,\n  end BIGINT,\n  multiplier INT\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS sell_history (\n  uuid TEXT,\n  material TEXT,\n  amount INT,\n  price DOUBLE,\n  PRIMARY KEY (uuid, material)\n)");
               st.executeUpdate("CREATE TABLE IF NOT EXISTS portals (\n  name TEXT PRIMARY KEY,\n  pos1 TEXT,\n  pos2 TEXT,\n  destination TEXT\n)");
            }
         } catch (Throwable var17) {
            var6 = var17;
            throw var17;
         } finally {
            AutoCloseableKt.closeFinally(var5, var6);
         }
      } catch (Throwable var19) {
         var2 = var19;
         throw var19;
      } finally {
         AutoCloseableKt.closeFinally(var1, var2);
      }

      } catch (SQLException sqlEx) { throw sneakyThrow(sqlEx); }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException sneakyThrow(Throwable t) throws T {
      throw (T) t;
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[DatabaseType.values().length];

         try {
            var0[DatabaseType.MYSQL.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[DatabaseType.SQLITE.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
