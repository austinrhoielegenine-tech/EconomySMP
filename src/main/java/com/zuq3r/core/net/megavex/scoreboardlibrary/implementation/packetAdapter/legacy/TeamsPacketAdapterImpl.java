package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class TeamsPacketAdapterImpl implements TeamsPacketAdapter {
   private final String teamName;
   private Object removePacket;

   public TeamsPacketAdapterImpl(@NotNull String var1) {
      this.teamName = var1;
   }

   public @NotNull TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1) {
      return new AdventureTeamDisplayPacketAdapter(var1);
   }

   public @NotNull TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      return new LegacyTeamDisplayPacketAdapter(var1);
   }

   private abstract class AbstractTeamDisplayPacketAdapter<C> implements TeamDisplayPacketAdapter {
      protected final ImmutableTeamProperties<C> properties;

      public AbstractTeamDisplayPacketAdapter(ImmutableTeamProperties<C> var2) {
         this.properties = var2;
      }

      public void removeTeam(@NotNull Iterable<Player> var1) {
         if (TeamsPacketAdapterImpl.this.removePacket == null) {
            TeamsPacketAdapterImpl.this.removePacket = PacketAccessors.TEAM_CONSTRUCTOR.invoke();
            PacketAccessors.TEAM_NAME_FIELD.set(TeamsPacketAdapterImpl.this.removePacket, TeamsPacketAdapterImpl.this.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(TeamsPacketAdapterImpl.this.removePacket, 1);
         }

         LegacyPacketSender.INSTANCE.sendPacket(var1, TeamsPacketAdapterImpl.this.removePacket);
      }

      public void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3) {
         Object var4 = PacketAccessors.TEAM_CONSTRUCTOR.invoke();
         PacketAccessors.TEAM_NAME_FIELD.set(var4, TeamsPacketAdapterImpl.this.teamName);
         PacketAccessors.TEAM_MODE_FIELD.set(var4, TeamConstants.mode(var1));
         PacketAccessors.TEAM_ENTRIES_FIELD.set(var4, var3);
         LegacyPacketSender.INSTANCE.sendPacket(var2, var4);
      }

      public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2) {
         LocalePacketUtil.sendLocalePackets(LegacyPacketSender.INSTANCE, var2, (var2x) -> {
            String var3 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.displayName(), var2x), 32);
            String var4 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.prefix(), var2x), 16);
            String var5 = LegacyFormatUtil.limitLegacyText(this.toLegacy(this.properties.suffix(), var2x), 16);
            Object var6 = PacketAccessors.TEAM_CONSTRUCTOR.invoke();
            PacketAccessors.TEAM_NAME_FIELD.set(var6, TeamsPacketAdapterImpl.this.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(var6, TeamConstants.mode(var1));
            PacketAccessors.TEAM_DISPLAY_NAME_FIELD.set(var6, var3);
            PacketAccessors.TEAM_PREFIX_FIELD.set(var6, var4);
            PacketAccessors.TEAM_SUFFIX_FIELD.set(var6, var5);
            PacketAccessors.TEAM_RULES_FIELD.set(var6, this.properties.packOptions());
            if (PacketAccessors.TEAM_NAME_TAG_VISIBILITY_FIELD != null) {
               PacketAccessors.TEAM_NAME_TAG_VISIBILITY_FIELD.set(var6, this.properties.nameTagVisibility().key());
            }

            NamedTextColor var7 = this.properties.playerColor();
            if (PacketAccessors.TEAM_COLOR_FIELD != null && var7 != null) {
               int var8 = ChatColorUtil.getColorIndex(var7);
               PacketAccessors.TEAM_COLOR_FIELD.set(var6, var8);
            }

            if (PacketAccessors.TEAM_COLLISION_RULE_FIELD != null) {
               PacketAccessors.TEAM_COLLISION_RULE_FIELD.set(var6, this.properties.collisionRule().key());
            }

            if (var1 == PropertiesPacketType.CREATE) {
               PacketAccessors.TEAM_ENTRIES_FIELD.set(var6, ImmutableList.copyOf(this.properties.syncedEntries()));
            }

            return var6;
         });
      }

      protected abstract @NotNull String toLegacy(@NotNull C var1, @NotNull Locale var2);
   }

   private class AdventureTeamDisplayPacketAdapter extends AbstractTeamDisplayPacketAdapter<Component> {
      public AdventureTeamDisplayPacketAdapter(ImmutableTeamProperties<Component> var2) {
         super(var2);
      }

      protected @NotNull String toLegacy(@NotNull Component var1, @NotNull Locale var2) {
         return LegacyFormatUtil.serialize(var1, var2);
      }
   }

   private class LegacyTeamDisplayPacketAdapter extends AbstractTeamDisplayPacketAdapter<String> {
      public LegacyTeamDisplayPacketAdapter(ImmutableTeamProperties<String> var2) {
         super(var2);
      }

      protected @NotNull String toLegacy(@NotNull String var1, @NotNull Locale var2) {
         return var1;
      }
   }
}
