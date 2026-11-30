
Fix the error on economysmp repo

Checking the economysmp repo request.
I can’t access your economysmp repo from here, so I’ll need you to bring the problem to me. Could you paste the full error message or stack trace? It’s also helpful to know what you were doing when it happened, such as building, starting the server, or running a command.

If you can, include the file or plugin code the error points to (or upload it here), plus your server software and version (Paper, Spigot, Fabric, etc.) and the Minecraft version. With that I can pinpoint the cause and give you the exact fix.

https://github.com/austinrhoielegenine-tech/EconomySMP/tree/main now

I couldn’t open that link. GitHub blocked my automated access to it, so I can’t see the repo’s files or find the error myself. Either the repo is private or the page is just off-limits to my fetcher.

Any of these will get me going:

Paste the error. The full console output or stack trace from the build or server start is the fastest route.
Upload the files. Attach the relevant source files (the main plugin class, plugin.yml, pom.xml or build.gradle), or download the repo as a ZIP and upload that.
Paste the raw file links. Links from raw.githubusercontent.com for specific files may work if the repo is public.
Please also tell me your server software and Minecraft version (Paper 1.21, for example), and whether the error happens when you compile or when the server loads the plugin.

Now

I tried again and got the same result: GitHub still blocks my access to that page, so I can’t see the repo.

The quickest way forward is to give me the files directly:

Download the repo as a ZIP. On GitHub, click the green Code button, then Download ZIP, and upload it here.
Or paste the error. The console output or stack trace is enough for me to find the problem, even without the full code.
Once I have either one, I’ll track down the bug and give you the fixed code.

Skip to content
EconomySMP
Repository navigation
Code
Issues
Pull requests
2
 (2)
Build
Fix SqlAdapter coroutine compilation errors #259
Annotations
1 error and 2 warnings
build
failed 29 minutes ago in 1m 56s
2s
4s
1s
4s
1m 40s
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[728,43] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[974,40] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1158,71] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1158,108] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1161,39] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1162,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1352,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1353,40] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1693,40] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[1970,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[2218,40] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[2386,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[2643,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[2812,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[3062,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[3231,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[3481,43] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[3696,40] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[3948,42] local variables referenced from an inner class must be final or effectively final
[ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/SqlAdapter.java:[4118,42] local variables referenced from an inner class must be final or effectively final
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
Error: Process completed with exit code 1.
0s
0s
0s
0s

That error means Java won’t let an anonymous inner class or lambda use a local variable that gets reassigned after it’s first set. The compiler wants every captured local to be final or effectively final (assigned once, never changed).

Given the PR title (“coroutine compilation errors”), it looks like Kotlin-style coroutine code was converted to Java. Callbacks like new Runnable() {...}, CompletableFuture.supplyAsync(() -> ...), or Bukkit.getScheduler().runTask(...) now capture variables that are modified somewhere, and that’s what’s failing on the ~20 lines you listed.

The usual fixes:

Copy the variable into a final one before the callback.
java
// Broken
int amount = 0;
if (x) amount = 100;
runAsync(() -> db.save(uuid, amount));  // error: amount is reassigned

// Fixed
final int finalAmount = amount;
runAsync(() -> db.save(uuid, finalAmount));
Assign the value once with a ternary or a helper, so the variable is never reassigned:
java
final int amount = x ? 100 : 0;
Use an AtomicReference / AtomicLong / AtomicInteger when the callback needs to modify the value (counters, results set inside the callback):
java
AtomicReference<Double> balance = new AtomicReference<>(0.0);
runAsync(() -> balance.set(db.getBalance(uuid)));
For loop variables (for (int i = ...)), copy i into a final variable inside the loop body before using it in the callback.
I can’t tell which fix applies to each line without seeing the code. Lines 728, 974, 1158, 1161, 1162, 1352, 1353 and the rest each need a look. Please upload SqlAdapter.java here (or paste the lines around those numbers, about 5 to 10 lines above and below each). I’ll then return the corrected file, so you don’t have to patch ~20 spots by hand.

my-file (1).txt
TXT
Still working on it: there’s no Java compiler here to reproduce the errors, so I’m patching each flagged spot directly and checking the result by hand.

I fixed SqlAdapter.java and saved it as SqlAdapter.java. I couldn’t compile it here (no Java compiler available), so I haven’t confirmed the build passes.

What was wrong: the file is decompiled Kotlin output. The method parameters (profile, uuid, field, limit, team, id, warp, name, bounty, cuboid, booster, portal) get reassigned by the coroutine state machine. The anonymous SuspendFn2 classes then read them, and Java doesn’t allow that.

What I changed: I fixed all 19 flagged lines across 16 spots. Just before each new SuspendFn2<...>() { I added a final copy of the captured variable, and the inner class now reads that copy. For example:

java
final Profile captured_profile_717 = profile;
Function2 var30 = new SuspendFn2<Unit>((Continuation)null) {
    ...
    Profile var4 = captured_profile_717;   // was: profile
Nothing else in the file was touched. The diff is only those added final lines and the renamed references.

Things to check:

Compiling may surface more errors that Java hadn’t reached yet, so push it and watch the next build run.
This file looks like decompiled bytecode. If you still have the original Kotlin source, fixing the problem there would be cleaner, since the decompiled output can break again.
If another build run gives you a new error, paste it and I’ll fix that too.
SqlAdapter
Code
·JAVA
How to connect u in my repo

There are two ways to connect, depending on whether you want me to read your code or work in it directly.

1. GitHub integration in chat (read your code here)

In a chat, click the “+” button in the lower left corner of the chat interface. In a Project, use the “+” in the project knowledge section and select “GitHub”. 
claude
Search your accessible repositories or paste a repository URL, then use the file browser to pick specific files and folders. For EconomySMP, select the src/ folder and pom.xml. 
claude
If I can’t reach the repo after you paste a valid URL, it is most likely private. Follow the link to Anthropic’s GitHub App and grant it access. 
claude
Only file names and contents on a specific branch are synced, not commit history or PRs. Click “Sync now” to pull in new changes. 
claude
If the “GitHub” option doesn’t show up, you may need to enable it under your connectors in Settings.
With this I can read your files and tell you what to change, but I still hand the fixes back to you as files like SqlAdapter.java. You’d commit them yourself.

2. Claude Code (works directly in your repo)
Claude Code is a separate tool that runs on your computer (terminal or desktop app) and edits files in your cloned repo, runs mvn builds, and can commit and push for you. That’s the better fit if you want build errors fixed and re-checked without copying files back and forth. I can look up the current setup steps if you’d like.

One more tip: since your build runs on GitHub Actions, you can also paste the failing log here each time, as you did, and I’ll fix whatever it points to.

https://github.com/austinrhoielegenine-tech/EconomySMP/tree/main now

I still can’t open that link, and I don’t have a GitHub tool in this chat. I searched the connector directory too, and nothing for GitHub came up. Pasting the URL won’t give me access.

The fastest options:

Use the chat’s built-in GitHub option. Click the “+” button in the lower left of the message box and look for GitHub (or “Add from GitHub”). Pick austinrhoielegenine-tech/EconomySMP and select the files. If the repo is private, you’ll be sent to GitHub to grant access. If you don’t see the option, it may not be enabled for your account, so check your connectors in Settings.
Upload the files here. Download the repo as a ZIP (green Code button, then Download ZIP) and attach it. This works right now with no setup.
Keep pasting build logs. That worked for the last fix. Paste the next failing Actions log and I’ll fix whatever it points to.
Whichever you choose, the next step is to push the fixed SqlAdapter.java and see whether the build passes. If it throws new errors, send them over.

Can u see my github reoo

No, I can’t see your GitHub repo. GitHub blocks my access to it, and I don’t have a GitHub connection in this chat. The only parts of your project I’ve seen are the SqlAdapter.java file you uploaded and the build log you pasted.

To change that, use the “+” button in the message box and look for GitHub, or upload a ZIP of the repo. Once the files are in the chat, I can read them directly.


Skip to content EconomySMP Repository navigation Code Issues Pull requests 2 (2) Build Update SqlAdapter.java #260 Annotations 1 error and 2 warnings build failed 1 minute ago in 1m 16s 1s 2s 0s 2s 1m 8s [ERROR] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r/core/economy/databases/

PASTED
Almost done: the local compile check now shows no flow errors, so I’m saving the fixed file and doing a final check before I hand it over.

I’ve updated SqlAdapter.java to fix all three kinds of errors in your last build log. This time I could check it locally with a Java compiler. It reports no flow errors, which is the category your build was failing on. The only errors it still shows come from the Kotlin, Bukkit and project libraries that aren’t installed here, and those resolve in your real build.

What was wrong and what I changed:

“variable might not have been initialized” (var22, var23, and about 90 more the build hadn’t reached yet). The edits that replaced throw varN; with sneakyThrow(varN); made the compiler think the code continues after a catch. sneakyThrow now returns a RuntimeException, and all 98 call sites use throw sneakyThrow(...), so the compiler knows the catch block always exits.
“SQLException is never thrown” (22 places). I changed each catch (SQLException e) to catch (Exception e). It rethrows runtime exceptions unchanged and wraps checked ones in IllegalStateException, as before.
“must be final or effectively final” (lines 211, 219, 416, 424, 560). Two inner methods used var27 without declaring it, so I added the local declarations. The third used the reassigned username, so it now reads a final copy.
The earlier build log only showed a slice of the errors, because the compiler hides some kinds until others are fixed. That’s why each push exposed new ones.

Push this version and run the build. If anything new shows up, paste the log and I’ll fix it. This file is decompiled Kotlin, so the original Kotlin source (if you still have it) would be the cleaner long-term fix.

SqlAdapter
Code
·JAVA

Skip to content EconomySMP Repository navigation Code Issues Pull requests 2 (2) Build Update SqlAdapter.java #261 build failed now in 1m 2s 1s 1s 0s 2s 56s [INFO] ------------------------------------------------------------- [WARNING] /home/runner/work/EconomySMP/EconomySMP/src/main/java/com/zuq3r

PASTED
SqlAdapter.java compiled this time, so that file is done. The build now fails in a different file, SqlHandler.java, and I haven’t seen it, so I can’t fix it yet. The four @Deprecated warnings are harmless and don’t stop the build.

All 8 errors are the same kind: unreported exception java.sql.SQLException; must be caught or declared to be thrown. They’re at lines 87, 90, 111, 153, 156, 214, 252 and 299. Some JDBC call at each of those lines (getConnection(), prepareStatement() or executeUpdate(), for example) throws SQLException, and the surrounding method doesn’t handle it.

There are two usual fixes:

Declare it. Add throws SQLException to the method signature. This only works if every caller can handle it too, and SqlAdapter doesn’t catch it.
Catch it. Wrap the call in try { ... } catch (SQLException e) { throw new IllegalStateException(e); }. This is the safer choice here because it doesn’t change any method signatures.
I can’t choose correctly without seeing the code. Please upload SqlHandler.java, or paste lines 80 to 160 and 205 to 305. I’ll check it with the same local compile test I used on SqlAdapter.java, so I can fix everything in one pass.


package com.zuq3r.core.economy.databases; import java.io.File; import java.sql.Connection; import java.sql.DriverManager; import java.sql.ResultSet; import java.sql.SQLException; import java.sql.Statement; import kotlin.Metadata; import kotlin.Unit; import kotlin.jdk7.AutoCloseableKt; import kotlin

PASTED
I have SqlHandler.java now, so I’m saving it, reproducing your 8 errors with the same local compile check, then fixing them.

I fixed SqlHandler.java, and it’s saved as SqlHandler.java. I reproduced your 8 unreported exception SQLException errors at the same line numbers, and after the fix the only errors left are the missing Kotlin/Bukkit libraries. Those resolve in your real build.

What was wrong: the file is decompiled Kotlin, and Kotlin has no checked exceptions. The Java output calls DriverManager.getConnection(...) and rethrows SQLException in methods that don’t declare it.

What I changed:

Wrapped the bodies of getConnection(), addColumnIfNotExists(), addTableIfNotExists() and initSchema() in try { ... } catch (SQLException e) { throw sneakyThrow(e); }.
Wrapped the MySQL “create the database if it’s missing” block in the constructor the same way.
Added a small sneakyThrow helper to the class, like the one in SqlAdapter.java.
No method signatures changed, so nothing else in the project needs editing. Errors behave the same at runtime as they did in the Kotlin version.

Replace both files in the repo with the versions I gave you (SqlAdapter.java and SqlHandler.java), push, and let the build run. SqlHandler.java may not be the last file with problems, since the compiler only reports one file’s errors at a time. If a new file fails, paste the log, and upload that file if I need it, and I’ll fix it the same way.

SqlHandler
Code
·JAVA



Claude is AI and can make mistakes.
SqlHandler
 · JAVA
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
 



