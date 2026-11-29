package com.zuq3r.core.xyz.refinedev.api.tablist.setup;

import lombok.Generated;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.Skin;

public class TabEntry {
   private final int x;
   private final int y;
   private String text;
   private int ping = 0;
   private CachedSkin skin;

   public TabEntry(int var1, int var2, String var3) {
      this.skin = Skin.DEFAULT_SKIN;
      this.x = var1;
      this.y = var2;
      this.text = var3;
   }

   public TabEntry(int var1, int var2, String var3, int var4) {
      this.skin = Skin.DEFAULT_SKIN;
      this.x = var1;
      this.y = var2;
      this.text = var3;
      this.ping = var4;
   }

   public TabEntry(int var1, int var2, String var3, CachedSkin var4) {
      this.skin = Skin.DEFAULT_SKIN;
      this.x = var1;
      this.y = var2;
      this.text = var3;
      this.skin = var4;
   }

   public TabEntry(int var1, int var2, String var3, int var4, CachedSkin var5) {
      this.skin = Skin.DEFAULT_SKIN;
      this.x = var1;
      this.y = var2;
      this.text = var3;
      this.ping = var4;
      this.skin = var5;
   }

   @Generated
   public int getX() {
      return this.x;
   }

   @Generated
   public int getY() {
      return this.y;
   }

   @Generated
   public String getText() {
      return this.text;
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
   public TabEntry setText(String var1) {
      this.text = var1;
      return this;
   }

   @Generated
   public TabEntry setPing(int var1) {
      this.ping = var1;
      return this;
   }

   @Generated
   public TabEntry setSkin(CachedSkin var1) {
      this.skin = var1;
      return this;
   }
}
