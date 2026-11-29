package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib;

import java.util.Map;
import java.util.TimeZone;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.serializer.AnchorGenerator;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.serializer.NumberAnchorGenerator;

public class DumperOptions {
   private ScalarStyle defaultStyle;
   private FlowStyle defaultFlowStyle;
   private boolean canonical;
   private boolean allowUnicode;
   private boolean allowReadOnlyProperties;
   private int indent;
   private int indicatorIndent;
   private boolean indentWithIndicator;
   private int bestWidth;
   private boolean splitLines;
   private LineBreak lineBreak;
   private boolean explicitStart;
   private boolean explicitEnd;
   private TimeZone timeZone;
   private int maxSimpleKeyLength;
   private boolean processComments;
   private NonPrintableStyle nonPrintableStyle;
   private Version version;
   private Map<String, String> tags;
   private Boolean prettyFlow;
   private AnchorGenerator anchorGenerator;

   public DumperOptions() {
      this.defaultStyle = DumperOptions.ScalarStyle.PLAIN;
      this.defaultFlowStyle = DumperOptions.FlowStyle.AUTO;
      this.canonical = false;
      this.allowUnicode = true;
      this.allowReadOnlyProperties = false;
      this.indent = 2;
      this.indicatorIndent = 0;
      this.indentWithIndicator = false;
      this.bestWidth = 80;
      this.splitLines = true;
      this.lineBreak = DumperOptions.LineBreak.UNIX;
      this.explicitStart = false;
      this.explicitEnd = false;
      this.timeZone = null;
      this.maxSimpleKeyLength = 128;
      this.processComments = false;
      this.nonPrintableStyle = DumperOptions.NonPrintableStyle.BINARY;
      this.version = null;
      this.tags = null;
      this.prettyFlow = false;
      this.anchorGenerator = new NumberAnchorGenerator(0);
   }

   public boolean isAllowUnicode() {
      return this.allowUnicode;
   }

   public void setAllowUnicode(boolean var1) {
      this.allowUnicode = var1;
   }

   public ScalarStyle getDefaultScalarStyle() {
      return this.defaultStyle;
   }

   public void setDefaultScalarStyle(ScalarStyle var1) {
      if (var1 == null) {
         throw new NullPointerException("Use ScalarStyle enum.");
      } else {
         this.defaultStyle = var1;
      }
   }

   public void setIndent(int var1) {
      if (var1 < 1) {
         throw new YAMLException("Indent must be at least 1");
      } else if (var1 > 10) {
         throw new YAMLException("Indent must be at most 10");
      } else {
         this.indent = var1;
      }
   }

   public int getIndent() {
      return this.indent;
   }

   public void setIndicatorIndent(int var1) {
      if (var1 < 0) {
         throw new YAMLException("Indicator indent must be non-negative.");
      } else if (var1 > 9) {
         throw new YAMLException("Indicator indent must be at most Emitter.MAX_INDENT-1: 9");
      } else {
         this.indicatorIndent = var1;
      }
   }

   public int getIndicatorIndent() {
      return this.indicatorIndent;
   }

   public boolean getIndentWithIndicator() {
      return this.indentWithIndicator;
   }

   public void setIndentWithIndicator(boolean var1) {
      this.indentWithIndicator = var1;
   }

   public void setVersion(Version var1) {
      this.version = var1;
   }

   public Version getVersion() {
      return this.version;
   }

   public void setCanonical(boolean var1) {
      this.canonical = var1;
   }

   public boolean isCanonical() {
      return this.canonical;
   }

   public void setPrettyFlow(boolean var1) {
      this.prettyFlow = var1;
   }

   public boolean isPrettyFlow() {
      return this.prettyFlow;
   }

   public void setWidth(int var1) {
      this.bestWidth = var1;
   }

   public int getWidth() {
      return this.bestWidth;
   }

   public void setSplitLines(boolean var1) {
      this.splitLines = var1;
   }

   public boolean getSplitLines() {
      return this.splitLines;
   }

   public LineBreak getLineBreak() {
      return this.lineBreak;
   }

   public void setDefaultFlowStyle(FlowStyle var1) {
      if (var1 == null) {
         throw new NullPointerException("Use FlowStyle enum.");
      } else {
         this.defaultFlowStyle = var1;
      }
   }

   public FlowStyle getDefaultFlowStyle() {
      return this.defaultFlowStyle;
   }

   public void setLineBreak(LineBreak var1) {
      if (var1 == null) {
         throw new NullPointerException("Specify line break.");
      } else {
         this.lineBreak = var1;
      }
   }

   public boolean isExplicitStart() {
      return this.explicitStart;
   }

   public void setExplicitStart(boolean var1) {
      this.explicitStart = var1;
   }

   public boolean isExplicitEnd() {
      return this.explicitEnd;
   }

   public void setExplicitEnd(boolean var1) {
      this.explicitEnd = var1;
   }

   public Map<String, String> getTags() {
      return this.tags;
   }

   public void setTags(Map<String, String> var1) {
      this.tags = var1;
   }

   public boolean isAllowReadOnlyProperties() {
      return this.allowReadOnlyProperties;
   }

   public void setAllowReadOnlyProperties(boolean var1) {
      this.allowReadOnlyProperties = var1;
   }

   public TimeZone getTimeZone() {
      return this.timeZone;
   }

   public void setTimeZone(TimeZone var1) {
      this.timeZone = var1;
   }

   public AnchorGenerator getAnchorGenerator() {
      return this.anchorGenerator;
   }

   public void setAnchorGenerator(AnchorGenerator var1) {
      this.anchorGenerator = var1;
   }

   public int getMaxSimpleKeyLength() {
      return this.maxSimpleKeyLength;
   }

   public void setMaxSimpleKeyLength(int var1) {
      if (var1 > 1024) {
         throw new YAMLException("The simple key must not span more than 1024 stream characters. See https://yaml.org/spec/1.1/#id934537");
      } else {
         this.maxSimpleKeyLength = var1;
      }
   }

   public void setProcessComments(boolean var1) {
      this.processComments = var1;
   }

   public boolean isProcessComments() {
      return this.processComments;
   }

   public NonPrintableStyle getNonPrintableStyle() {
      return this.nonPrintableStyle;
   }

   public void setNonPrintableStyle(NonPrintableStyle var1) {
      this.nonPrintableStyle = var1;
   }

   public static enum ScalarStyle {
      DOUBLE_QUOTED('"'),
      SINGLE_QUOTED('\''),
      LITERAL('|'),
      FOLDED('>'),
      PLAIN((Character)null);

      private final Character styleChar;

      private ScalarStyle(Character var3) {
         this.styleChar = var3;
      }

      public Character getChar() {
         return this.styleChar;
      }

      public String toString() {
         return "Scalar style: '" + this.styleChar + "'";
      }

      public static ScalarStyle createStyle(Character var0) {
         if (var0 == null) {
            return PLAIN;
         } else {
            switch (var0) {
               case '"':
                  return DOUBLE_QUOTED;
               case '\'':
                  return SINGLE_QUOTED;
               case '>':
                  return FOLDED;
               case '|':
                  return LITERAL;
               default:
                  throw new YAMLException("Unknown scalar style character: " + var0);
            }
         }
      }
   }

   public static enum FlowStyle {
      FLOW(Boolean.TRUE),
      BLOCK(Boolean.FALSE),
      AUTO((Boolean)null);

      private final Boolean styleBoolean;

      private FlowStyle(Boolean var3) {
         this.styleBoolean = var3;
      }

      public String toString() {
         return "Flow style: '" + this.styleBoolean + "'";
      }
   }

   public static enum LineBreak {
      WIN("\r\n"),
      MAC("\r"),
      UNIX("\n");

      private final String lineBreak;

      private LineBreak(String var3) {
         this.lineBreak = var3;
      }

      public String getString() {
         return this.lineBreak;
      }

      public String toString() {
         return "Line break: " + this.name();
      }

      public static LineBreak getPlatformLineBreak() {
         String var0 = System.getProperty("line.separator");

         for(LineBreak var4 : values()) {
            if (var4.lineBreak.equals(var0)) {
               return var4;
            }
         }

         return UNIX;
      }
   }

   public static enum Version {
      V1_0(new Integer[]{1, 0}),
      V1_1(new Integer[]{1, 1});

      private final Integer[] version;

      private Version(Integer[] var3) {
         this.version = var3;
      }

      public int major() {
         return this.version[0];
      }

      public int minor() {
         return this.version[1];
      }

      public String getRepresentation() {
         return this.version[0] + "." + this.version[1];
      }

      public String toString() {
         return "Version: " + this.getRepresentation();
      }
   }

   public static enum NonPrintableStyle {
      BINARY,
      ESCAPE;
   }
}
