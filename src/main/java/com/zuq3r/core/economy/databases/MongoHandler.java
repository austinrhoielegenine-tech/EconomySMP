package com.zuq3r.core.economy.databases;

import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.connection.ClusterSettings;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bson.Document;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010%\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u0006'"},
   d2 = {"Lcom/zuq3r/core/economy/databases/MongoHandler;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "force", "", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;Z)V", "mongoClient", "Lcom/mongodb/client/MongoClient;", "mongoDatabase", "Lcom/mongodb/client/MongoDatabase;", "profileCollection", "Lcom/mongodb/client/MongoCollection;", "Lorg/bson/Document;", "getProfileCollection", "()Lcom/mongodb/client/MongoCollection;", "setProfileCollection", "(Lcom/mongodb/client/MongoCollection;)V", "teamCollection", "getTeamCollection", "setTeamCollection", "bountyCollection", "getBountyCollection", "setBountyCollection", "cuboidCollection", "getCuboidCollection", "setCuboidCollection", "warpCollection", "getWarpCollection", "setWarpCollection", "boosterCollection", "getBoosterCollection", "setBoosterCollection", "portalCollection", "getPortalCollection", "setPortalCollection", "disconnect", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nMongoHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MongoHandler.kt\ncom/zuq3r/core/economy/databases/MongoHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
public final class MongoHandler {
   @NotNull
   private final EconomyPlugin plugin;
   private final boolean force;
   private MongoClient mongoClient;
   private MongoDatabase mongoDatabase;
   public MongoCollection<Document> profileCollection;
   public MongoCollection<Document> teamCollection;
   public MongoCollection<Document> bountyCollection;
   public MongoCollection<Document> cuboidCollection;
   public MongoCollection<Document> warpCollection;
   public MongoCollection<Document> boosterCollection;
   public MongoCollection<Document> portalCollection;

   public MongoHandler(@NotNull EconomyPlugin plugin, boolean force) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.force = force;
      Logger.getLogger("org.mongodb.driver").setLevel(Level.OFF);

      try {
         FileConfiguration config = this.plugin.getDatabaseConfig().getConfig();
         String var25 = config.getString("DATABASE");
         if (var25 == null) {
            var25 = "MONGO";
         }

         String selectedDB = var25;
         if (!this.force && !Intrinsics.areEqual(selectedDB, "MONGO")) {
            throw new IllegalStateException("Database configuration error: Database type is not set to MONGO. Please check your database.yml configuration file and ensure DATABASE is set to 'MONGO'.");
         }

         var25 = config.getString("MONGODB.URI");
         if (var25 != null) {
            String it = var25;
            int var9 = 0;
            var25 = ((CharSequence)it).length() > 0 ? it : null;
         } else {
            var25 = null;
         }

         String uri = var25;
         if (uri != null) {
            MongoClient var10001 = MongoClients.create(uri);
            Intrinsics.checkNotNullExpressionValue(var10001, "create(...)");
            this.mongoClient = var10001;
         } else {
            var25 = config.getString("MONGODB.ADDRESS");
            if (var25 == null) {
               var25 = "127.0.0.1";
            }

            String address = var25;
            int port = config.getInt("MONGODB.PORT", 27017);
            boolean authEnabled = config.getBoolean("MONGODB.AUTHENTICATION.ENABLED", false);
            MongoClientSettings.Builder settingsBuilder = MongoClientSettings.builder().applyToClusterSettings((a0) -> MongoHandler._init_$lambda$1(address, port, a0));
            if (authEnabled) {
               var25 = config.getString("MONGODB.AUTHENTICATION.USERNAME");
               if (var25 == null) {
                  var25 = "admin";
               }

               String username = var25;
               var25 = config.getString("MONGODB.AUTHENTICATION.PASSWORD");
               if (var25 == null) {
                  var25 = "pass";
               }

               String password = var25;
               var25 = config.getString("MONGODB.AUTHENTICATION.DATABASE");
               if (var25 == null) {
                  var25 = "admin";
               }

               String authDb = var25;
               char[] var10002 = password.toCharArray();
               Intrinsics.checkNotNullExpressionValue(var10002, "toCharArray(...)");
               MongoCredential credential = MongoCredential.createCredential(username, authDb, var10002);
               settingsBuilder.credential(credential);
            }

            MongoClient var33 = MongoClients.create(settingsBuilder.build());
            Intrinsics.checkNotNullExpressionValue(var33, "create(...)");
            this.mongoClient = var33;
         }

         var25 = config.getString("MONGODB.DATABASE");
         if (var25 == null) {
            var25 = "Economy";
         }

         String databaseName = var25;
         MongoClient var34 = this.mongoClient;
         if (var34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoClient");
            var34 = null;
         }

         MongoDatabase var35 = var34.getDatabase(databaseName);
         Intrinsics.checkNotNullExpressionValue(var35, "getDatabase(...)");
         this.mongoDatabase = var35;
         var35 = this.mongoDatabase;
         if (var35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var35 = null;
         }

         MongoCollection var37 = var35.getCollection("profiles");
         Intrinsics.checkNotNullExpressionValue(var37, "getCollection(...)");
         this.setProfileCollection(var37);
         MongoDatabase var38 = this.mongoDatabase;
         if (var38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var38 = null;
         }

         MongoCollection var39 = var38.getCollection("teams");
         Intrinsics.checkNotNullExpressionValue(var39, "getCollection(...)");
         this.setTeamCollection(var39);
         MongoDatabase var40 = this.mongoDatabase;
         if (var40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var40 = null;
         }

         MongoCollection var41 = var40.getCollection("bounties");
         Intrinsics.checkNotNullExpressionValue(var41, "getCollection(...)");
         this.setBountyCollection(var41);
         MongoDatabase var42 = this.mongoDatabase;
         if (var42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var42 = null;
         }

         MongoCollection var43 = var42.getCollection("cuboids");
         Intrinsics.checkNotNullExpressionValue(var43, "getCollection(...)");
         this.setCuboidCollection(var43);
         MongoDatabase var44 = this.mongoDatabase;
         if (var44 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var44 = null;
         }

         MongoCollection var45 = var44.getCollection("warps");
         Intrinsics.checkNotNullExpressionValue(var45, "getCollection(...)");
         this.setWarpCollection(var45);
         MongoDatabase var46 = this.mongoDatabase;
         if (var46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var46 = null;
         }

         MongoCollection var47 = var46.getCollection("boosters");
         Intrinsics.checkNotNullExpressionValue(var47, "getCollection(...)");
         this.setBoosterCollection(var47);
         MongoDatabase var48 = this.mongoDatabase;
         if (var48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoDatabase");
            var48 = null;
         }

         MongoCollection var49 = var48.getCollection("portals");
         Intrinsics.checkNotNullExpressionValue(var49, "getCollection(...)");
         this.setPortalCollection(var49);
      } catch (Exception var14) {
         String var10000 = var14.getMessage();
         if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"connection", true) : false) {
            var10000 = "Unable to establish connection to MongoDB server. Please check if MongoDB is running and accessible at the configured address.";
         } else {
            var10000 = var14.getMessage();
            if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"authentication", true) : false) {
               var10000 = "MongoDB authentication failed. Please verify your username, password, and authentication database settings.";
            } else {
               var10000 = var14.getMessage();
               if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"timeout", true) : false) {
                  var10000 = "Connection to MongoDB timed out. The server may be overloaded or network connectivity issues exist.";
               } else {
                  var10000 = var14.getMessage();
                  if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"host", true) : false) {
                     var10000 = "MongoDB host is unreachable. Please verify the server address and port configuration.";
                  } else {
                     var10000 = var14.getMessage();
                     if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"database", true) : false) {
                        var10000 = "Unable to access the specified MongoDB database. Please check database name and permissions.";
                     } else {
                        var10000 = var14.getMessage();
                        var10000 = (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"credential", true) : false) ? "Invalid MongoDB credentials provided. Please check your username and password configuration." : "An unexpected error occurred while connecting to MongoDB. Please check your database configuration and server status.";
                     }
                  }
               }
            }
         }

         String errorMessage = var10000;
         this.plugin.getCUY().getLogger().severe("MongoDB Connection Error: " + errorMessage);
         this.plugin.getCUY().getLogger().severe("Technical details: " + var14.getMessage());
         var14.printStackTrace();
         this.plugin.getCUY().getServer().getPluginManager().disablePlugin((Plugin)this.plugin.getCUY());
      }

   }

   // $FF: synthetic method
   public MongoHandler(EconomyPlugin var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   @NotNull
   public final MongoCollection<Document> getProfileCollection() {
      MongoCollection var10000 = this.profileCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("profileCollection");
         return null;
      }
   }

   public final void setProfileCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.profileCollection = setValue;
   }

   @NotNull
   public final MongoCollection<Document> getTeamCollection() {
      MongoCollection var10000 = this.teamCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("teamCollection");
         return null;
      }
   }

   public final void setTeamCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.teamCollection = setValue;
   }

   @NotNull
   public final MongoCollection<Document> getBountyCollection() {
      MongoCollection var10000 = this.bountyCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("bountyCollection");
         return null;
      }
   }

   public final void setBountyCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.bountyCollection = setValue;
   }

   @NotNull
   public final MongoCollection<Document> getCuboidCollection() {
      MongoCollection var10000 = this.cuboidCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("cuboidCollection");
         return null;
      }
   }

   public final void setCuboidCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.cuboidCollection = setValue;
   }

   @NotNull
   public final MongoCollection<Document> getWarpCollection() {
      MongoCollection var10000 = this.warpCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("warpCollection");
         return null;
      }
   }

   public final void setWarpCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.warpCollection = setValue;
   }

   @NotNull
   public final MongoCollection<Document> getBoosterCollection() {
      MongoCollection var10000 = this.boosterCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("boosterCollection");
         return null;
      }
   }

   public final void setBoosterCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.boosterCollection = setValue;
   }

   @NotNull
   public final MongoCollection<Document> getPortalCollection() {
      MongoCollection var10000 = this.portalCollection;
      if (var10000 != null) {
         return var10000;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("portalCollection");
         return null;
      }
   }

   public final void setPortalCollection(@NotNull MongoCollection<Document> setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.portalCollection = setValue;
   }

   public final void disconnect() {
      try {
         MongoClient var7 = this.mongoClient;
         if (var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mongoClient");
            var7 = null;
         }

         var7.close();
         this.plugin.getCUY().getLogger().info("Successfully disconnected from MongoDB!");
      } catch (Exception var3) {
         String var10000 = var3.getMessage();
         if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"connection", true) : false) {
            var10000 = "Error occurred while closing MongoDB connection. The connection may have already been closed or interrupted.";
         } else {
            var10000 = var3.getMessage();
            if (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"timeout", true) : false) {
               var10000 = "MongoDB disconnection timed out. The server may be unresponsive during shutdown.";
            } else {
               var10000 = var3.getMessage();
               var10000 = (var10000 != null ? StringsKt.contains((CharSequence)var10000, (CharSequence)"network", true) : false) ? "Network error occurred during MongoDB disconnection. Connection may have been lost unexpectedly." : "An unexpected error occurred while disconnecting from MongoDB. This may not affect plugin functionality.";
            }
         }

         String errorMessage = var10000;
         this.plugin.getCUY().getLogger().severe("MongoDB Disconnection Error: " + errorMessage);
         this.plugin.getCUY().getLogger().severe("Technical details: " + var3.getMessage());
      }

   }

   private static final void _init_$lambda$1(String $address, int $port, ClusterSettings.Builder builder) {
      builder.hosts(CollectionsKt.listOf(new ServerAddress($address, $port)));
   }
}
