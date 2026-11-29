package com.zuq3r.core.economy.databases;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"},
   d2 = {"Lcom/zuq3r/core/economy/databases/DatabaseType;", "", "<init>", "(Ljava/lang/String;I)V", "MONGO", "MYSQL", "SQLITE", "Economy"}
)
public enum DatabaseType {
   MONGO,
   MYSQL,
   SQLITE;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

   @NotNull
   public static EnumEntries<DatabaseType> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final DatabaseType[] $values() {
      DatabaseType[] var0 = new DatabaseType[]{MONGO, MYSQL, SQLITE};
      return var0;
   }
}
