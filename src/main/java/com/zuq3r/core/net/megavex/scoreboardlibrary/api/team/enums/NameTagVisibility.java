package com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums;

import org.jetbrains.annotations.ApiStatus.Internal;

public enum NameTagVisibility {
   ALWAYS("always"),
   NEVER("never"),
   HIDE_FOR_OTHER_TEAMS("hideForOtherTeams"),
   HIDE_FOR_OWN_TEAM("hideForOwnTeam");

   private final String key;

   private NameTagVisibility(String var3) {
      this.key = var3;
   }

   @Internal
   public String key() {
      return this.key;
   }

   // $FF: synthetic method
   private static NameTagVisibility[] $values() {
      return new NameTagVisibility[]{ALWAYS, NEVER, HIDE_FOR_OTHER_TEAMS, HIDE_FOR_OWN_TEAM};
   }
}
