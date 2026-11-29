package com.zuq3r.core.economy.data.team;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"},
   d2 = {"Lcom/zuq3r/core/economy/data/team/TeamPermission;", "", "<init>", "(Ljava/lang/String;I)V", "EDIT_HOME", "EDIT_TEAMMATES", "EDIT_VISIT_HOME", "EDIT_PVP", "SPEAK_CHAT", "Economy"}
)
public enum TeamPermission {
   EDIT_HOME,
   EDIT_TEAMMATES,
   EDIT_VISIT_HOME,
   EDIT_PVP,
   SPEAK_CHAT;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

   @NotNull
   public static EnumEntries<TeamPermission> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final TeamPermission[] $values() {
      TeamPermission[] var0 = new TeamPermission[]{EDIT_HOME, EDIT_TEAMMATES, EDIT_VISIT_HOME, EDIT_PVP, SPEAK_CHAT};
      return var0;
   }
}
