package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective;

import java.util.Locale;
import java.util.Optional;
import com.zuq3r.core.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.RelocatedGson;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ConstructorAccessor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.jetbrains.annotations.Nullable;

public final class ScoreFormatConverter {
   private static final Object STYLE_CODEC;
   private static final Object BLANK;
   private static final ConstructorAccessor<?> STYLED_CONSTRUCTOR;
   private static final ConstructorAccessor<?> FIXED_CONSTRUCTOR;

   private ScoreFormatConverter() {
   }

   public static @Nullable Object convert(@Nullable Locale var0, @Nullable ScoreFormat var1) {
      if (var1 != null && PacketAccessors.IS_1_20_3_OR_ABOVE) {
         if (var1 == ScoreFormat.blank()) {
            return BLANK;
         } else if (var1 instanceof ScoreFormat.Styled) {
            Object var2 = RelocatedGson.convertToServerGson(GsonComponentSerializer.gson().serializer().toJsonTree(((ScoreFormat.Styled)var1).style()));
            Object var3 = PacketAccessors.CODEC_PARSE.invoke(STYLE_CODEC, PacketAccessors.JSON_OPS, var2);
            Object var4 = ((Optional)PacketAccessors.RESULT_UNWRAP_METHOD.invoke(var3)).get();
            return STYLED_CONSTRUCTOR.invoke(var4);
         } else if (var1 instanceof ScoreFormat.Fixed) {
            return FIXED_CONSTRUCTOR.invoke(ModernComponentProvider.fromAdventure(((ScoreFormat.Fixed)var1).content(), var0));
         } else {
            throw new IllegalArgumentException("Invalid score format: " + var1);
         }
      } else {
         return null;
      }
   }

   static {
      if (PacketAccessors.IS_1_20_3_OR_ABOVE) {
         STYLE_CODEC = ReflectUtil.findFieldUnchecked(PacketAccessors.STYLE_SERIALIZER_CLASS, 0, PacketAccessors.CODEC_CLASS, true).get((Object)null);
         Class var0 = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.numbers.BlankFormat");
         BLANK = ReflectUtil.findFieldUnchecked(var0, 0, var0, true).get((Object)null);
         Class var1 = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.numbers.StyledFormat");
         STYLED_CONSTRUCTOR = ReflectUtil.findConstructor(var1, PacketAccessors.STYLE_CLASS);
         Class var2 = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.numbers.FixedFormat");
         FIXED_CONSTRUCTOR = ReflectUtil.findConstructor(var2, PacketAccessors.COMPONENT_CLASS);
      } else {
         STYLE_CODEC = null;
         BLANK = null;
         STYLED_CONSTRUCTOR = null;
         FIXED_CONSTRUCTOR = null;
      }

   }
}
