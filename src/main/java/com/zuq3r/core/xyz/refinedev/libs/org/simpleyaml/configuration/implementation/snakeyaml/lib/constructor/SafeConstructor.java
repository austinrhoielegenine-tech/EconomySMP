package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.constructor;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.LoaderOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.external.biz.base64Coder.Base64Coder;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeId;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.ScalarNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.SequenceNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;

public class SafeConstructor extends BaseConstructor {
   public static final ConstructUndefined undefinedConstructor = new ConstructUndefined();
   private static final Map<String, Boolean> BOOL_VALUES = new HashMap();
   private static final int[][] RADIX_MAX;
   private static final Pattern TIMESTAMP_REGEXP;
   private static final Pattern YMD_REGEXP;

   public SafeConstructor(LoaderOptions var1) {
      super(var1);
      this.yamlConstructors.put(Tag.NULL, new ConstructYamlNull());
      this.yamlConstructors.put(Tag.BOOL, new ConstructYamlBool());
      this.yamlConstructors.put(Tag.INT, new ConstructYamlInt());
      this.yamlConstructors.put(Tag.FLOAT, new ConstructYamlFloat());
      this.yamlConstructors.put(Tag.BINARY, new ConstructYamlBinary());
      this.yamlConstructors.put(Tag.TIMESTAMP, new ConstructYamlTimestamp());
      this.yamlConstructors.put(Tag.OMAP, new ConstructYamlOmap());
      this.yamlConstructors.put(Tag.PAIRS, new ConstructYamlPairs());
      this.yamlConstructors.put(Tag.SET, new ConstructYamlSet());
      this.yamlConstructors.put(Tag.STR, new ConstructYamlStr());
      this.yamlConstructors.put(Tag.SEQ, new ConstructYamlSeq());
      this.yamlConstructors.put(Tag.MAP, new ConstructYamlMap());
      this.yamlConstructors.put((Object)null, undefinedConstructor);
      this.yamlClassConstructors.put(NodeId.scalar, undefinedConstructor);
      this.yamlClassConstructors.put(NodeId.sequence, undefinedConstructor);
      this.yamlClassConstructors.put(NodeId.mapping, undefinedConstructor);
   }

   protected void flattenMapping(MappingNode var1) {
      this.flattenMapping(var1, false);
   }

   protected void flattenMapping(MappingNode var1, boolean var2) {
      this.processDuplicateKeys(var1, var2);
      if (var1.isMerged()) {
         var1.setValue(this.mergeNode(var1, true, new HashMap(), new ArrayList(), var2));
      }

   }

   protected void processDuplicateKeys(MappingNode var1) {
      this.processDuplicateKeys(var1, false);
   }

   protected void processDuplicateKeys(MappingNode var1, boolean var2) {
      List var3 = var1.getValue();
      HashMap var4 = new HashMap(var3.size());
      TreeSet var5 = new TreeSet();
      int var6 = 0;

      for(NodeTuple var8 : var3) {
         Node var9 = var8.getKeyNode();
         if (!var9.getTag().equals(Tag.MERGE)) {
            if (var2) {
               if (!(var9 instanceof ScalarNode)) {
                  throw new YAMLException("Keys must be scalars but found: " + var9);
               }

               var9.setType(String.class);
               var9.setTag(Tag.STR);
            }

            Object var10 = this.constructObject(var9);
            if (var10 != null && !var2 && var9.isTwoStepsConstruction()) {
               if (!this.loadingConfig.getAllowRecursiveKeys()) {
                  throw new YAMLException("Recursive key for mapping is detected but it is not configured to be allowed.");
               }

               try {
                  var10.hashCode();
               } catch (Exception var12) {
                  throw new ConstructorException("while constructing a mapping", var1.getStartMark(), "found unacceptable key " + var10, var8.getKeyNode().getStartMark(), var12);
               }
            }

            Integer var11 = (Integer)var4.put(var10, var6);
            if (var11 != null) {
               if (!this.isAllowDuplicateKeys()) {
                  throw new DuplicateKeyException(var1.getStartMark(), var10, var8.getKeyNode().getStartMark());
               }

               var5.add(var11);
            }
         }

         ++var6;
      }

      Iterator var13 = var5.descendingIterator();

      while(var13.hasNext()) {
         var3.remove((Integer)var13.next());
      }

   }

   private List<NodeTuple> mergeNode(MappingNode var1, boolean var2, Map<Object, Integer> var3, List<NodeTuple> var4, boolean var5) {
      Iterator var6 = var1.getValue().iterator();

      while(var6.hasNext()) {
         NodeTuple var7 = (NodeTuple)var6.next();
         Node var8 = var7.getKeyNode();
         Node var9 = var7.getValueNode();
         if (var8.getTag().equals(Tag.MERGE)) {
            var6.remove();
            switch (var9.getNodeId()) {
               case mapping:
                  MappingNode var16 = (MappingNode)var9;
                  this.mergeNode(var16, false, var3, var4, var5);
                  break;
               case sequence:
                  SequenceNode var11 = (SequenceNode)var9;

                  for(Node var14 : var11.getValue()) {
                     if (!(var14 instanceof MappingNode)) {
                        throw new ConstructorException("while constructing a mapping", var1.getStartMark(), "expected a mapping for merging, but found " + var14.getNodeId(), var14.getStartMark());
                     }

                     MappingNode var15 = (MappingNode)var14;
                     this.mergeNode(var15, false, var3, var4, var5);
                  }
                  break label1;
               default:
                  throw new ConstructorException("while constructing a mapping", var1.getStartMark(), "expected a mapping or list of mappings for merging, but found " + var9.getNodeId(), var9.getStartMark());
            }
         } else {
            if (var5) {
               if (!(var8 instanceof ScalarNode)) {
                  throw new YAMLException("Keys must be scalars but found: " + var8);
               }

               var8.setType(String.class);
               var8.setTag(Tag.STR);
            }

            Object var10 = this.constructObject(var8);
            if (!var3.containsKey(var10)) {
               var4.add(var7);
               var3.put(var10, var4.size() - 1);
            } else if (var2) {
               var4.set((Integer)var3.get(var10), var7);
            }
         }
      }

      return var4;
   }

   protected void constructMapping2ndStep(MappingNode var1, Map<Object, Object> var2) {
      this.flattenMapping(var1);
      super.constructMapping2ndStep(var1, var2);
   }

   protected void constructSet2ndStep(MappingNode var1, Set<Object> var2) {
      this.flattenMapping(var1);
      super.constructSet2ndStep(var1, var2);
   }

   private static int maxLen(int var0, int var1) {
      return Integer.toString(var0, var1).length();
   }

   private static int maxLen(long var0, int var2) {
      return Long.toString(var0, var2).length();
   }

   private Number createNumber(int var1, String var2, int var3) {
      int var4 = var2 != null ? var2.length() : 0;
      if (var1 < 0) {
         var2 = "-" + var2;
      }

      int[] var5 = var3 < RADIX_MAX.length ? RADIX_MAX[var3] : null;
      if (var5 != null) {
         boolean var6 = var4 > var5[0];
         if (var6) {
            if (var4 > var5[1]) {
               return new BigInteger(var2, var3);
            }

            return createLongOrBigInteger(var2, var3);
         }
      }

      Object var9;
      try {
         var9 = Integer.valueOf(var2, var3);
      } catch (NumberFormatException var8) {
         var9 = createLongOrBigInteger(var2, var3);
      }

      return (Number)var9;
   }

   protected static Number createLongOrBigInteger(String var0, int var1) {
      try {
         return Long.valueOf(var0, var1);
      } catch (NumberFormatException var3) {
         return new BigInteger(var0, var1);
      }
   }

   static {
      BOOL_VALUES.put("yes", Boolean.TRUE);
      BOOL_VALUES.put("no", Boolean.FALSE);
      BOOL_VALUES.put("true", Boolean.TRUE);
      BOOL_VALUES.put("false", Boolean.FALSE);
      BOOL_VALUES.put("on", Boolean.TRUE);
      BOOL_VALUES.put("off", Boolean.FALSE);
      RADIX_MAX = new int[17][2];
      int[] var0 = new int[]{2, 8, 10, 16};

      for(int var4 : var0) {
         RADIX_MAX[var4] = new int[]{maxLen(Integer.MAX_VALUE, var4), maxLen(Long.MAX_VALUE, var4)};
      }

      TIMESTAMP_REGEXP = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)(?:(?:[Tt]|[ \t]+)([0-9][0-9]?):([0-9][0-9]):([0-9][0-9])(?:\\.([0-9]*))?(?:[ \t]*(?:Z|([-+][0-9][0-9]?)(?::([0-9][0-9])?)?))?)?$");
      YMD_REGEXP = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)$");
   }

   public class ConstructYamlNull extends AbstractConstruct {
      public Object construct(Node var1) {
         if (var1 != null) {
            SafeConstructor.this.constructScalar((ScalarNode)var1);
         }

         return null;
      }
   }

   public class ConstructYamlBool extends AbstractConstruct {
      public Object construct(Node var1) {
         String var2 = SafeConstructor.this.constructScalar((ScalarNode)var1);
         return SafeConstructor.BOOL_VALUES.get(var2.toLowerCase());
      }
   }

   public class ConstructYamlInt extends AbstractConstruct {
      public Object construct(Node var1) {
         String var2 = SafeConstructor.this.constructScalar((ScalarNode)var1).replaceAll("_", "");
         if (var2.isEmpty()) {
            throw new ConstructorException("while constructing an int", var1.getStartMark(), "found empty value", var1.getStartMark());
         } else {
            byte var3 = 1;
            char var4 = var2.charAt(0);
            if (var4 == '-') {
               var3 = -1;
               var2 = var2.substring(1);
            } else if (var4 == '+') {
               var2 = var2.substring(1);
            }

            byte var5 = 10;
            if ("0".equals(var2)) {
               return 0;
            } else {
               if (var2.startsWith("0b")) {
                  var2 = var2.substring(2);
                  var5 = 2;
               } else if (var2.startsWith("0x")) {
                  var2 = var2.substring(2);
                  var5 = 16;
               } else {
                  if (!var2.startsWith("0")) {
                     if (var2.indexOf(58) == -1) {
                        return SafeConstructor.this.createNumber(var3, var2, 10);
                     }

                     String[] var6 = var2.split(":");
                     int var7 = 1;
                     int var8 = 0;
                     int var9 = 0;

                     for(int var10 = var6.length; var9 < var10; ++var9) {
                        var8 = (int)((long)var8 + Long.parseLong(var6[var10 - var9 - 1]) * (long)var7);
                        var7 *= 60;
                     }

                     return SafeConstructor.this.createNumber(var3, String.valueOf(var8), 10);
                  }

                  var2 = var2.substring(1);
                  var5 = 8;
               }

               return SafeConstructor.this.createNumber(var3, var2, var5);
            }
         }
      }
   }

   public class ConstructYamlFloat extends AbstractConstruct {
      public Object construct(Node var1) {
         String var2 = SafeConstructor.this.constructScalar((ScalarNode)var1).replaceAll("_", "");
         if (var2.isEmpty()) {
            throw new ConstructorException("while constructing a float", var1.getStartMark(), "found empty value", var1.getStartMark());
         } else {
            byte var3 = 1;
            char var4 = var2.charAt(0);
            if (var4 == '-') {
               var3 = -1;
               var2 = var2.substring(1);
            } else if (var4 == '+') {
               var2 = var2.substring(1);
            }

            String var5 = var2.toLowerCase();
            if (".inf".equals(var5)) {
               return var3 == -1 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
            } else if (".nan".equals(var5)) {
               return Double.NaN;
            } else if (var2.indexOf(58) == -1) {
               Double var12 = Double.valueOf(var2);
               return var12 * (double)var3;
            } else {
               String[] var6 = var2.split(":");
               int var7 = 1;
               double var8 = (double)0.0F;
               int var10 = 0;

               for(int var11 = var6.length; var10 < var11; ++var10) {
                  var8 += Double.parseDouble(var6[var11 - var10 - 1]) * (double)var7;
                  var7 *= 60;
               }

               return (double)var3 * var8;
            }
         }
      }
   }

   public class ConstructYamlBinary extends AbstractConstruct {
      public Object construct(Node var1) {
         String var2 = SafeConstructor.this.constructScalar((ScalarNode)var1).replaceAll("\\s", "");
         byte[] var3 = Base64Coder.decode(var2.toCharArray());
         return var3;
      }
   }

   public static class ConstructYamlTimestamp extends AbstractConstruct {
      private Calendar calendar;

      public Calendar getCalendar() {
         return this.calendar;
      }

      public Object construct(Node var1) {
         ScalarNode var2 = (ScalarNode)var1;
         String var3 = var2.getValue();
         Matcher var4 = SafeConstructor.YMD_REGEXP.matcher(var3);
         if (var4.matches()) {
            String var21 = var4.group(1);
            String var22 = var4.group(2);
            String var23 = var4.group(3);
            this.calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            this.calendar.clear();
            this.calendar.set(1, Integer.parseInt(var21));
            this.calendar.set(2, Integer.parseInt(var22) - 1);
            this.calendar.set(5, Integer.parseInt(var23));
            return this.calendar.getTime();
         } else {
            var4 = SafeConstructor.TIMESTAMP_REGEXP.matcher(var3);
            if (!var4.matches()) {
               throw new YAMLException("Unexpected timestamp: " + var3);
            } else {
               String var5 = var4.group(1);
               String var6 = var4.group(2);
               String var7 = var4.group(3);
               String var8 = var4.group(4);
               String var9 = var4.group(5);
               String var10 = var4.group(6);
               String var11 = var4.group(7);
               if (var11 != null) {
                  var10 = var10 + "." + var11;
               }

               double var12 = Double.parseDouble(var10);
               int var14 = (int)Math.round(Math.floor(var12));
               int var15 = (int)Math.round((var12 - (double)var14) * (double)1000.0F);
               String var16 = var4.group(8);
               String var17 = var4.group(9);
               TimeZone var18;
               if (var16 != null) {
                  String var19 = var17 != null ? ":" + var17 : "00";
                  var18 = TimeZone.getTimeZone("GMT" + var16 + var19);
               } else {
                  var18 = TimeZone.getTimeZone("UTC");
               }

               this.calendar = Calendar.getInstance(var18);
               this.calendar.set(1, Integer.parseInt(var5));
               this.calendar.set(2, Integer.parseInt(var6) - 1);
               this.calendar.set(5, Integer.parseInt(var7));
               this.calendar.set(11, Integer.parseInt(var8));
               this.calendar.set(12, Integer.parseInt(var9));
               this.calendar.set(13, var14);
               this.calendar.set(14, var15);
               return this.calendar.getTime();
            }
         }
      }
   }

   public class ConstructYamlOmap extends AbstractConstruct {
      public Object construct(Node var1) {
         LinkedHashMap var2 = new LinkedHashMap();
         if (!(var1 instanceof SequenceNode)) {
            throw new ConstructorException("while constructing an ordered map", var1.getStartMark(), "expected a sequence, but found " + var1.getNodeId(), var1.getStartMark());
         } else {
            SequenceNode var3 = (SequenceNode)var1;

            for(Node var5 : var3.getValue()) {
               if (!(var5 instanceof MappingNode)) {
                  throw new ConstructorException("while constructing an ordered map", var1.getStartMark(), "expected a mapping of length 1, but found " + var5.getNodeId(), var5.getStartMark());
               }

               MappingNode var6 = (MappingNode)var5;
               if (var6.getValue().size() != 1) {
                  throw new ConstructorException("while constructing an ordered map", var1.getStartMark(), "expected a single mapping item, but found " + var6.getValue().size() + " items", var6.getStartMark());
               }

               Node var7 = ((NodeTuple)var6.getValue().get(0)).getKeyNode();
               Node var8 = ((NodeTuple)var6.getValue().get(0)).getValueNode();
               Object var9 = SafeConstructor.this.constructObject(var7);
               Object var10 = SafeConstructor.this.constructObject(var8);
               var2.put(var9, var10);
            }

            return var2;
         }
      }
   }

   public class ConstructYamlPairs extends AbstractConstruct {
      public Object construct(Node var1) {
         if (!(var1 instanceof SequenceNode)) {
            throw new ConstructorException("while constructing pairs", var1.getStartMark(), "expected a sequence, but found " + var1.getNodeId(), var1.getStartMark());
         } else {
            SequenceNode var2 = (SequenceNode)var1;
            ArrayList var3 = new ArrayList(var2.getValue().size());

            for(Node var5 : var2.getValue()) {
               if (!(var5 instanceof MappingNode)) {
                  throw new ConstructorException("while constructingpairs", var1.getStartMark(), "expected a mapping of length 1, but found " + var5.getNodeId(), var5.getStartMark());
               }

               MappingNode var6 = (MappingNode)var5;
               if (var6.getValue().size() != 1) {
                  throw new ConstructorException("while constructing pairs", var1.getStartMark(), "expected a single mapping item, but found " + var6.getValue().size() + " items", var6.getStartMark());
               }

               Node var7 = ((NodeTuple)var6.getValue().get(0)).getKeyNode();
               Node var8 = ((NodeTuple)var6.getValue().get(0)).getValueNode();
               Object var9 = SafeConstructor.this.constructObject(var7);
               Object var10 = SafeConstructor.this.constructObject(var8);
               var3.add(new Object[]{var9, var10});
            }

            return var3;
         }
      }
   }

   public class ConstructYamlSet implements Construct {
      public Object construct(Node var1) {
         if (var1.isTwoStepsConstruction()) {
            return SafeConstructor.this.constructedObjects.containsKey(var1) ? SafeConstructor.this.constructedObjects.get(var1) : SafeConstructor.this.createDefaultSet(((MappingNode)var1).getValue().size());
         } else {
            return SafeConstructor.this.constructSet((MappingNode)var1);
         }
      }

      public void construct2ndStep(Node var1, Object var2) {
         if (var1.isTwoStepsConstruction()) {
            SafeConstructor.this.constructSet2ndStep((MappingNode)var1, (Set)var2);
         } else {
            throw new YAMLException("Unexpected recursive set structure. Node: " + var1);
         }
      }
   }

   public class ConstructYamlStr extends AbstractConstruct {
      public Object construct(Node var1) {
         return SafeConstructor.this.constructScalar((ScalarNode)var1);
      }
   }

   public class ConstructYamlSeq implements Construct {
      public Object construct(Node var1) {
         SequenceNode var2 = (SequenceNode)var1;
         return var1.isTwoStepsConstruction() ? SafeConstructor.this.newList(var2) : SafeConstructor.this.constructSequence(var2);
      }

      public void construct2ndStep(Node var1, Object var2) {
         if (var1.isTwoStepsConstruction()) {
            SafeConstructor.this.constructSequenceStep2((SequenceNode)var1, (List)var2);
         } else {
            throw new YAMLException("Unexpected recursive sequence structure. Node: " + var1);
         }
      }
   }

   public class ConstructYamlMap implements Construct {
      public Object construct(Node var1) {
         MappingNode var2 = (MappingNode)var1;
         return var1.isTwoStepsConstruction() ? SafeConstructor.this.createDefaultMap(var2.getValue().size()) : SafeConstructor.this.constructMapping(var2);
      }

      public void construct2ndStep(Node var1, Object var2) {
         if (var1.isTwoStepsConstruction()) {
            SafeConstructor.this.constructMapping2ndStep((MappingNode)var1, (Map)var2);
         } else {
            throw new YAMLException("Unexpected recursive mapping structure. Node: " + var1);
         }
      }
   }

   public static final class ConstructUndefined extends AbstractConstruct {
      public Object construct(Node var1) {
         throw new ConstructorException((String)null, (Mark)null, "could not determine a constructor for the tag " + var1.getTag(), var1.getStartMark());
      }
   }
}
