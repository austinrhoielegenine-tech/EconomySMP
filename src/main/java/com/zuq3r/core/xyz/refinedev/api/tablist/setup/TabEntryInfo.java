package com.zuq3r.core.xyz.refinedev.api.tablist.setup;

import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerTeams;
import lombok.Generated;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.Skin;

public class TabEntryInfo {
   private final UserProfile profile;
   private int ping = 0;
   private CachedSkin skin;
   private String prefix;
   private String suffix;
   private WrapperPlayServerTeams.ScoreBoardTeamInfo teamInfo;

   public boolean equals(Object var1) {
      if (!(var1 instanceof TabEntryInfo)) {
         return false;
      } else {
         return var1 != this ? false : ((TabEntryInfo)var1).getProfile().equals(this.profile);
      }
   }

   public int hashCode() {
      return this.profile.getUUID().hashCode() + 645;
   }

   @Generated
   public UserProfile getProfile() {
      return this.profile;
   }

   @Generated
   public int getPing() {
      return this.ping;
   }

   @Generated
   public CachedSkin getSkin() {
      return this.skin;
   }

   @Generated
   public String getPrefix() {
      return this.prefix;
   }

   @Generated
   public String getSuffix() {
      return this.suffix;
   }

   @Generated
   public WrapperPlayServerTeams.ScoreBoardTeamInfo getTeamInfo() {
      return this.teamInfo;
   }

   @Generated
   public void setPing(int var1) {
      this.ping = var1;
   }

   @Generated
   public void setSkin(CachedSkin var1) {
      this.skin = var1;
   }

   @Generated
   public void setPrefix(String var1) {
      this.prefix = var1;
   }

   @Generated
   public void setSuffix(String var1) {
      this.suffix = var1;
   }

   @Generated
   public void setTeamInfo(WrapperPlayServerTeams.ScoreBoardTeamInfo var1) {
      this.teamInfo = var1;
   }

   @Generated
   public TabEntryInfo(UserProfile var1) {
      this.skin = Skin.DEFAULT_SKIN;
      this.prefix = "";
      this.suffix = "";
      this.teamInfo = null;
      this.profile = var1;
   }
}
