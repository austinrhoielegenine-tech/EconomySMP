package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.util.Collection;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ConstructorAccessor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.FieldAccessor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;

public final class PacketAccessors {
   public static final Class<?> HEALTH_DISPLAY_CLASS = ReflectUtil.getOptionalClass(LegacyMinecraftClasses.server("IScoreboardCriteria$EnumScoreboardHealthDisplay"));
   public static final Object HEALTH_DISPLAY_INTEGER;
   public static final Object HEALTH_DISPLAY_HEARTS;
   private static final boolean IS_AT_LEAST_1_8;
   private static final boolean IS_AT_LEAST_1_9;
   public static final Class<?> OBJECTIVE_CLASS;
   public static final ConstructorAccessor<?> OBJECTIVE_CONSTRUCTOR;
   public static final FieldAccessor<Object, Integer> OBJECTIVE_MODE_FIELD;
   public static final FieldAccessor<Object, String> OBJECTIVE_NAME_FIELD;
   public static final FieldAccessor<Object, String> OBJECTIVE_DISPLAY_NAME_FIELD;
   public static final FieldAccessor<Object, Object> OBJECTIVE_HEALTH_DISPLAY_FIELD;
   public static final Class<?> DISPLAY_OBJECTIVE_CLASS;
   public static final ConstructorAccessor<?> DISPLAY_OBJECTIVE_CONSTRUCTOR;
   public static final FieldAccessor<Object, Integer> DISPLAY_OBJECTIVE_POSITION;
   public static final FieldAccessor<Object, String> DISPLAY_OBJECTIVE_NAME;
   public static final Class<?> SCORE_CLASS;
   public static final ConstructorAccessor<?> SCORE_CONSTRUCTOR;
   public static final FieldAccessor<Object, String> SCORE_OBJECTIVE_NAME_FIELD;
   public static final FieldAccessor<Object, Integer> SCORE_VALUE_FIELD;
   public static final Class<?> SCORE_ACTION_CLASS;
   public static final FieldAccessor<Object, Object> SCORE_ACTION_FIELD_1_8;
   public static final Object SCORE_ACTION_CHANGE_1_8;
   public static final FieldAccessor<Object, Integer> SCORE_ACTION_FIELD_1_7;
   public static final Class<?> TEAM_CLASS;
   public static final ConstructorAccessor<?> TEAM_CONSTRUCTOR;
   public static final FieldAccessor<Object, String> TEAM_NAME_FIELD;
   public static final FieldAccessor<Object, String> TEAM_DISPLAY_NAME_FIELD;
   public static final FieldAccessor<Object, String> TEAM_PREFIX_FIELD;
   public static final FieldAccessor<Object, String> TEAM_SUFFIX_FIELD;
   public static final FieldAccessor<Object, String> TEAM_NAME_TAG_VISIBILITY_FIELD;
   public static final FieldAccessor<Object, String> TEAM_COLLISION_RULE_FIELD;
   public static final FieldAccessor<Object, Integer> TEAM_COLOR_FIELD;
   public static final FieldAccessor<Object, Collection> TEAM_ENTRIES_FIELD;
   public static final FieldAccessor<Object, Integer> TEAM_MODE_FIELD;
   public static final FieldAccessor<Object, Integer> TEAM_RULES_FIELD;

   private PacketAccessors() {
   }

   static {
      HEALTH_DISPLAY_INTEGER = HEALTH_DISPLAY_CLASS != null ? ReflectUtil.getEnumInstance(HEALTH_DISPLAY_CLASS, "INTEGER") : null;
      HEALTH_DISPLAY_HEARTS = HEALTH_DISPLAY_CLASS != null ? ReflectUtil.getEnumInstance(HEALTH_DISPLAY_CLASS, "HEARTS") : null;
      IS_AT_LEAST_1_8 = HEALTH_DISPLAY_INTEGER != null;
      IS_AT_LEAST_1_9 = ReflectUtil.getOptionalClass(LegacyMinecraftClasses.server("ScoreboardTeamBase$EnumTeamPush")) != null;
      OBJECTIVE_CLASS = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("PacketPlayOutScoreboardObjective"));
      OBJECTIVE_CONSTRUCTOR = ReflectUtil.findConstructor(OBJECTIVE_CLASS);
      OBJECTIVE_MODE_FIELD = ReflectUtil.<Object, Integer>findFieldUnchecked(OBJECTIVE_CLASS, 0, Integer.TYPE);
      OBJECTIVE_NAME_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(OBJECTIVE_CLASS, 0, String.class);
      OBJECTIVE_DISPLAY_NAME_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(OBJECTIVE_CLASS, 1, String.class);
      OBJECTIVE_HEALTH_DISPLAY_FIELD = HEALTH_DISPLAY_CLASS != null ? ReflectUtil.findFieldUnchecked(OBJECTIVE_CLASS, 0, HEALTH_DISPLAY_CLASS) : null;
      DISPLAY_OBJECTIVE_CLASS = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("PacketPlayOutScoreboardDisplayObjective"));
      DISPLAY_OBJECTIVE_CONSTRUCTOR = ReflectUtil.findConstructor(DISPLAY_OBJECTIVE_CLASS);
      DISPLAY_OBJECTIVE_POSITION = ReflectUtil.<Object, Integer>findFieldUnchecked(DISPLAY_OBJECTIVE_CLASS, 0, Integer.TYPE);
      DISPLAY_OBJECTIVE_NAME = ReflectUtil.<Object, String>findFieldUnchecked(DISPLAY_OBJECTIVE_CLASS, 0, String.class);
      SCORE_CLASS = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("PacketPlayOutScoreboardScore"));
      SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SCORE_CLASS, String.class);
      SCORE_OBJECTIVE_NAME_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(SCORE_CLASS, 1, String.class);
      SCORE_VALUE_FIELD = ReflectUtil.<Object, Integer>findFieldUnchecked(SCORE_CLASS, 0, Integer.TYPE);
      SCORE_ACTION_CLASS = ReflectUtil.getOptionalClass(LegacyMinecraftClasses.server("PacketPlayOutScoreboardScore$EnumScoreboardAction"));
      SCORE_ACTION_FIELD_1_8 = SCORE_ACTION_CLASS != null ? ReflectUtil.findFieldUnchecked(SCORE_CLASS, 0, SCORE_ACTION_CLASS) : null;
      SCORE_ACTION_CHANGE_1_8 = SCORE_ACTION_FIELD_1_8 != null ? ReflectUtil.getEnumInstance(SCORE_ACTION_CLASS, "CHANGE") : null;
      SCORE_ACTION_FIELD_1_7 = SCORE_ACTION_CLASS == null ? ReflectUtil.findFieldUnchecked(SCORE_CLASS, 1, Integer.TYPE) : null;
      TEAM_CLASS = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("PacketPlayOutScoreboardTeam"));
      TEAM_CONSTRUCTOR = ReflectUtil.findConstructor(TEAM_CLASS);
      TEAM_NAME_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(TEAM_CLASS, 0, String.class);
      TEAM_DISPLAY_NAME_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(TEAM_CLASS, 1, String.class);
      TEAM_PREFIX_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(TEAM_CLASS, 2, String.class);
      TEAM_SUFFIX_FIELD = ReflectUtil.<Object, String>findFieldUnchecked(TEAM_CLASS, 3, String.class);
      TEAM_NAME_TAG_VISIBILITY_FIELD = IS_AT_LEAST_1_8 ? ReflectUtil.findFieldUnchecked(TEAM_CLASS, 4, String.class) : null;
      TEAM_COLLISION_RULE_FIELD = IS_AT_LEAST_1_9 ? ReflectUtil.findFieldUnchecked(TEAM_CLASS, 5, String.class) : null;
      TEAM_COLOR_FIELD = IS_AT_LEAST_1_8 ? ReflectUtil.findFieldUnchecked(TEAM_CLASS, 0, Integer.TYPE) : null;
      TEAM_ENTRIES_FIELD = ReflectUtil.<Object, Collection>findFieldUnchecked(TEAM_CLASS, 0, Collection.class);
      TEAM_MODE_FIELD = ReflectUtil.<Object, Integer>findFieldUnchecked(TEAM_CLASS, IS_AT_LEAST_1_8 ? 1 : 0, Integer.TYPE);
      TEAM_RULES_FIELD = ReflectUtil.<Object, Integer>findFieldUnchecked(TEAM_CLASS, IS_AT_LEAST_1_8 ? 2 : 1, Integer.TYPE);
   }
}
