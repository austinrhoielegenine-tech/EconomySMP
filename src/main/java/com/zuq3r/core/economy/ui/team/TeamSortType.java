package com.zuq3r.core.economy.ui.team;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamSortType;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "JOIN_DATE", "MONEY", "ALPHABETICALLY", "ONLINE_MEMBERS", "Economy"}
)
public enum TeamSortType {
   JOIN_DATE("Join Date"),
   MONEY("Money"),
   ALPHABETICALLY("Alphabetically"),
   ONLINE_MEMBERS("Online Members");

   @NotNull
   private final String displayName;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

   private TeamSortType(String displayName) {
      this.displayName = displayName;
   }

   @NotNull
   public final String getDisplayName() {
      return this.displayName;
   }

   @NotNull
   public static EnumEntries<TeamSortType> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final TeamSortType[] $values() {
      TeamSortType[] var0 = new TeamSortType[]{JOIN_DATE, MONEY, ALPHABETICALLY, ONLINE_MEMBERS};
      return var0;
   }
}
