package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.stream.Collectors;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.serialization.ConfigurationSerializable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.NumberConversions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class MemorySection implements ConfigurationSection {
   protected final Map<String, Object> map = new LinkedHashMap();
   private final Configuration root;
   private final ConfigurationSection parent;
   private final String path;
   private final String fullPath;

   protected MemorySection() {
      if (!(this instanceof Configuration)) {
         throw new IllegalStateException("Cannot construct a root MemorySection when not a Configuration");
      } else {
         this.path = "";
         this.fullPath = "";
         this.parent = null;
         this.root = (Configuration)this;
      }
   }

   protected MemorySection(ConfigurationSection var1, String var2) {
      Validate.notNull(var1, "Parent cannot be null");
      Validate.notNull(var2, "Path cannot be null");
      this.path = var2;
      this.parent = var1;
      this.root = var1.getRoot();
      Validate.notNull(this.root, "Path cannot be orphaned");
      this.fullPath = createPath(var1, var2);
   }

   public static String createPath(ConfigurationSection var0, String var1) {
      return createPath(var0, var1, var0 == null ? null : var0.getRoot());
   }

   public static String createPath(ConfigurationSection var0, String var1, ConfigurationSection var2) {
      Validate.notNull(var0, "Cannot create path without a section");
      Configuration var3 = var0.getRoot();
      if (var3 == null) {
         throw new IllegalStateException("Cannot create path without a root");
      } else {
         char var4 = var3.options().pathSeparator();
         StringBuilder var5 = new StringBuilder();

         for(ConfigurationSection var6 = var0; var6 != null && var6 != var2; var6 = var6.getParent()) {
            if (var5.length() > 0) {
               var5.insert(0, var4);
            }

            var5.insert(0, var6.getName());
         }

         if (var1 != null && var1.length() > 0) {
            if (var5.length() > 0) {
               var5.append(var4);
            }

            var5.append(var1);
         }

         return var5.toString();
      }
   }

   public Set<String> getKeys(boolean var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      Configuration var3 = this.getRoot();
      if (var3 != null && var3.options().copyDefaults()) {
         ConfigurationSection var4 = this.getDefaultSection();
         if (var4 != null) {
            var2.addAll(var4.getKeys(var1));
         }
      }

      this.mapChildrenKeys(var2, this, var1);
      return var2;
   }

   public Map<String, Object> getValues(boolean var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      Configuration var3 = this.getRoot();
      if (var3 != null && var3.options().copyDefaults()) {
         ConfigurationSection var4 = this.getDefaultSection();
         if (var4 != null) {
            var2.putAll(var4.getValues(var1));
         }
      }

      this.mapChildrenValues(var2, this, var1);
      return var2;
   }

   public Map<String, Object> getMapValues(boolean var1) {
      return (Map)this.getValues(var1).entrySet().stream().map((var1x) -> {
         String var2 = (String)var1x.getKey();
         Object var3 = var1x.getValue();
         return var3 instanceof ConfigurationSection ? new AbstractMap.SimpleEntry(var2, ((ConfigurationSection)var3).getMapValues(var1)) : new AbstractMap.SimpleEntry(var2, var3);
      }).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
   }

   public boolean contains(String var1) {
      return this.get(var1) != null;
   }

   public boolean isSet(String var1) {
      Configuration var2 = this.getRoot();
      if (var2 == null) {
         return false;
      } else if (var2.options().copyDefaults()) {
         return this.contains(var1);
      } else {
         return this.get(var1, (Object)null) != null;
      }
   }

   public int size() {
      return this.map.size();
   }

   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   public String getCurrentPath() {
      return this.fullPath;
   }

   public String getName() {
      return this.path;
   }

   public Configuration getRoot() {
      return this.root;
   }

   public ConfigurationSection getParent() {
      return this.parent;
   }

   public Object get(String var1) {
      return this.get(var1, this.getDefault(var1));
   }

   public Object get(String var1, Object var2) {
      Validate.notNull(var1, "Path cannot be null");
      if (var1.length() == 0) {
         return this;
      } else {
         Configuration var3 = this.getRoot();
         if (var3 == null) {
            throw new IllegalStateException("Cannot access section without a root");
         } else {
            char var4 = var3.options().pathSeparator();
            int var5 = -1;
            Object var7 = this;

            int var6;
            while((var5 = StringUtils.firstSeparatorIndex(var1, var4, var6 = var5 + 1)) != -1) {
               String var8 = var1.substring(var6, var5);
               var7 = this.getSection(var7, var8);
               if (var7 == null) {
                  return var2;
               }
            }

            String var9 = var1.substring(var6);
            return this.getObject(var7, var9, var2);
         }
      }
   }

   public void set(String var1, Object var2) {
      Validate.notNull(var1, "Path cannot be null");
      Configuration var3 = this.getRoot();
      if (var3 == null) {
         throw new IllegalStateException("Cannot use section without a root");
      } else {
         char var4 = var3.options().pathSeparator();
         int var5 = -1;
         Object var7 = this;

         int var6;
         while((var5 = StringUtils.firstSeparatorIndex(var1, var4, var6 = var5 + 1)) != -1) {
            String var8 = var1.substring(var6, var5);
            Object var9 = this.getSection(var7, var8);
            if (var9 == null) {
               if (!(var7 instanceof ConfigurationSection)) {
                  return;
               }

               var7 = ((ConfigurationSection)var7).createSection(var8);
            } else {
               var7 = var9;
            }
         }

         String var10 = var1.substring(var6);
         this.setObject(var7, var10, var2);
      }
   }

   public ConfigurationSection createSection(String var1) {
      Validate.notEmpty(var1, "Cannot create section at empty path");
      Configuration var2 = this.getRoot();
      if (var2 == null) {
         throw new IllegalStateException("Cannot create section without a root");
      } else {
         char var3 = var2.options().pathSeparator();
         int var4 = -1;
         Object var6 = this;

         int var5;
         while((var4 = StringUtils.firstSeparatorIndex(var1, var3, var5 = var4 + 1)) != -1) {
            String var7 = var1.substring(var5, var4);
            Object var8 = this.getSection(var6, var7);
            if (var8 == null) {
               if (!(var6 instanceof ConfigurationSection)) {
                  return null;
               }

               var6 = ((ConfigurationSection)var6).createSection(var7);
            } else {
               var6 = var8;
            }
         }

         String var9 = var1.substring(var5);
         if (var6 == this) {
            MemorySection var10 = new MemorySection(this, var9);
            this.map.put(var9, var10);
            return var10;
         } else if (var6 instanceof ConfigurationSection) {
            return ((ConfigurationSection)var6).createSection(var9);
         } else {
            return null;
         }
      }
   }

   private Object getObject(Object var1, String var2, Object var3) {
      Matcher var4 = StringUtils.LIST_INDEX.matcher(var2);
      if (!var4.matches()) {
         return this.getObjectRaw(var1, var2, var3);
      } else {
         Object var5 = findIndexed(var1, var4.group(1), Integer.parseInt(var4.group(2)));
         return var5 != null ? var5 : var3;
      }
   }

   private Object getObjectRaw(Object var1, String var2, Object var3) {
      if (var1 == this) {
         var1 = this.map;
      }

      if (var1 instanceof ConfigurationSection) {
         return ((ConfigurationSection)var1).get(var2, var3);
      } else {
         if (var1 instanceof ConfigurationSerializable) {
            var1 = ((ConfigurationSerializable)var1).serialize();
         }

         return var1 instanceof Map ? ((Map)var1).getOrDefault(var2, var3) : var3;
      }
   }

   private <K, V> void setObject(Object var1, K var2, V var3) {
      Matcher var4 = StringUtils.LIST_INDEX.matcher((CharSequence)var2);
      if (!var4.matches()) {
         this.setObjectRaw(var1, var2, var3);
      } else {
         Object var5 = null;
         String var6 = var4.group(1);
         if (var6 != null && !var6.isEmpty()) {
            var5 = find(var1, var6);
         }

         if (var5 instanceof MemorySection) {
            var5 = ((MemorySection)var1).map;
         } else if (var5 instanceof ConfigurationSection) {
            var5 = ((ConfigurationSection)var1).getValues(false);
         }

         if (var5 != null) {
            int var7 = Integer.parseInt(var4.group(2));
            if (var5 instanceof Map) {
               int var8 = ((Map)var5).size();
               var7 = asListIndex(var7, var8);
               if (var7 >= 0 && var7 < var8) {
                  Object var9 = null;
                  Iterator var10 = ((Map)var5).keySet().iterator();

                  for(int var11 = -1; var10.hasNext(); var9 = var10.next()) {
                     ++var11;
                     if (var11 > var7) {
                        break;
                     }
                  }

                  this.setObjectRaw(var1, var9, var3);
               }
            } else if (var5 instanceof List) {
               List var14 = (List)var5;
               int var16 = var14.size();
               if (var3 == null && var7 == -1 && !var14.isEmpty()) {
                  var14.remove(var16 - 1);
               } else if (var3 == null || var7 != -1 && var7 != var16) {
                  var7 = asListIndex(var7, var16);
                  if (var7 >= 0 && var7 < var16) {
                     if (var3 == null) {
                        var14.remove(var7);
                     } else {
                        var14.set(var7, var3);
                     }
                  }
               } else {
                  var14.add(var3);
               }
            } else if (var5 instanceof Collection && var3 != null) {
               Collection var15 = (Collection)var5;
               int var17 = var15.size();
               if (var7 == -1 || var7 == 0 || var7 == var17) {
                  ((Collection)var5).add(var3);
               }
            }
         }
      }

   }

   private <K, V> void setObjectRaw(Object var1, K var2, V var3) {
      if (var2 != null) {
         if (var1 == this) {
            var1 = this.map;
         }

         if (var1 instanceof ConfigurationSection) {
            ((ConfigurationSection)var1).set(String.valueOf(var2), var3);
         } else if (var1 instanceof Map) {
            if (var3 == null) {
               ((Map)var1).remove(var2);
            } else {
               ((Map)var1).put(var2, var3);
            }
         }
      }

   }

   private Object getSection(Object var1, String var2) {
      Matcher var3 = StringUtils.LIST_INDEX.matcher(var2);
      if (!var3.matches()) {
         return findSection(var1, var2);
      } else {
         Object var4 = findIndexed(var1, var3.group(1), Integer.parseInt(var3.group(2)));
         return isSection(var4) ? var4 : null;
      }
   }

   private static boolean isSection(Object var0) {
      return var0 instanceof ConfigurationSection || var0 instanceof ConfigurationSerializable || var0 instanceof Map;
   }

   private static Object findSection(Object var0, String var1) {
      if (var0 instanceof ConfigurationSection) {
         ConfigurationSection var2 = (ConfigurationSection)var0;
         var0 = var2.get(var1, (Object)null);
         if (var0 == null && var2 instanceof MemorySection) {
            var0 = ((MemorySection)var2).getDefault(var1);
            if (var0 instanceof ConfigurationSection) {
               var0 = var2.createSection(var1);
            }
         }
      } else if (var0 instanceof Map) {
         var0 = ((Map)var0).get(var1);
      }

      return isSection(var0) ? var0 : null;
   }

   private static Object find(Object var0, String var1) {
      Object var2 = null;
      if (var0 instanceof ConfigurationSection) {
         ConfigurationSection var3 = (ConfigurationSection)var0;
         var2 = var3.get(var1, (Object)null);
         if (var2 == null && var3 instanceof MemorySection) {
            var2 = ((MemorySection)var3).getDefault(var1);
         }
      } else if (var0 instanceof Map) {
         var2 = ((Map)var0).get(var1);
      }

      return var2;
   }

   private static Iterable<?> getIterable(Object var0, String var1) {
      if (var1 != null && !var1.isEmpty()) {
         var0 = find(var0, var1);
      }

      if (var0 instanceof ConfigurationSection) {
         var0 = ((ConfigurationSection)var0).getValues(false).values();
      }

      return var0 instanceof Iterable ? (Iterable)var0 : null;
   }

   private static Object findIndexed(Object var0, String var1, int var2) {
      return getIndexed(getIterable(var0, var1), var2);
   }

   private static Object getIndexed(Iterable<?> var0, int var1) {
      if (var0 == null) {
         return null;
      } else {
         if (var0 instanceof Collection) {
            int var2 = ((Collection)var0).size();
            var1 = asListIndex(var1, var2);
            if (var1 < 0 || var1 >= var2) {
               return null;
            }
         }

         if (var0 instanceof List) {
            return ((List)var0).get(var1);
         } else {
            Object var7 = null;
            Iterator var3 = var0.iterator();
            if (var1 >= 0) {
               int var4 = -1;

               while(var3.hasNext()) {
                  var7 = var3.next();
                  ++var4;
                  if (var4 == var1) {
                     break;
                  }
               }

               if (var4 != var1) {
                  return null;
               }
            } else {
               LinkedList var8 = new LinkedList();
               int var5 = -var1;
               int var6 = 0;

               while(var3.hasNext()) {
                  var8.add(var3.next());
                  if (var6 == var5) {
                     var8.removeFirst();
                  } else {
                     ++var6;
                  }
               }

               if (var6 < var5) {
                  return null;
               }

               var7 = var8.getFirst();
            }

            return var7;
         }
      }
   }

   private static int asListIndex(int var0, int var1) {
      return var0 < 0 ? var1 + var0 : var0;
   }

   public String getString(String var1) {
      Object var2 = this.getDefault(var1);
      return this.getString(var1, var2 != null ? var2.toString() : null);
   }

   public String getString(String var1, String var2) {
      Object var3 = this.get(var1, var2);
      return var3 != null ? var3.toString() : var2;
   }

   public boolean isString(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof String;
   }

   public int getInt(String var1) {
      Object var2 = this.getDefault(var1);
      return this.getInt(var1, var2 instanceof Number ? NumberConversions.toInt(var2) : 0);
   }

   public int getInt(String var1, int var2) {
      Object var3 = this.get(var1, var2);
      return var3 instanceof Number ? NumberConversions.toInt(var3) : var2;
   }

   public boolean isInt(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof Integer;
   }

   public boolean getBoolean(String var1) {
      Object var2 = this.getDefault(var1);
      return this.getBoolean(var1, var2 instanceof Boolean ? (Boolean)var2 : false);
   }

   public boolean getBoolean(String var1, boolean var2) {
      Object var3 = this.get(var1, var2);
      return var3 instanceof Boolean ? (Boolean)var3 : var2;
   }

   public boolean isBoolean(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof Boolean;
   }

   public double getDouble(String var1) {
      Object var2 = this.getDefault(var1);
      return this.getDouble(var1, var2 instanceof Number ? NumberConversions.toDouble(var2) : (double)0.0F);
   }

   public double getDouble(String var1, double var2) {
      Object var4 = this.get(var1, var2);
      return var4 instanceof Number ? NumberConversions.toDouble(var4) : var2;
   }

   public boolean isDouble(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof Double;
   }

   public long getLong(String var1) {
      Object var2 = this.getDefault(var1);
      return this.getLong(var1, var2 instanceof Number ? NumberConversions.toLong(var2) : 0L);
   }

   public long getLong(String var1, long var2) {
      Object var4 = this.get(var1, var2);
      return var4 instanceof Number ? NumberConversions.toLong(var4) : var2;
   }

   public boolean isLong(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof Long;
   }

   public List<?> getList(String var1) {
      Object var2 = this.getDefault(var1);
      return this.getList(var1, var2 instanceof List ? (List)var2 : null);
   }

   public boolean isList(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof List;
   }

   public List<String> getStringList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof String || this.isPrimitiveWrapper(var5)) {
               var3.add(String.valueOf(var5));
            }
         }

         return var3;
      }
   }

   public List<Integer> getIntegerList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Integer) {
               var3.add((Integer)var5);
            } else if (var5 instanceof String) {
               try {
                  var3.add(Integer.valueOf((String)var5));
               } catch (Exception var7) {
               }
            } else if (var5 instanceof Character) {
               var3.add((Character)var5);
            } else if (var5 instanceof Number) {
               var3.add(((Number)var5).intValue());
            }
         }

         return var3;
      }
   }

   public List<Boolean> getBooleanList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Boolean) {
               var3.add((Boolean)var5);
            } else if (var5 instanceof String) {
               if (Boolean.TRUE.toString().equals(var5)) {
                  var3.add(true);
               } else if (Boolean.FALSE.toString().equals(var5)) {
                  var3.add(false);
               }
            }
         }

         return var3;
      }
   }

   public List<Double> getDoubleList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Double) {
               var3.add((Double)var5);
            } else if (var5 instanceof String) {
               try {
                  var3.add(Double.valueOf((String)var5));
               } catch (Exception var7) {
               }
            } else if (var5 instanceof Character) {
               var3.add((double)(Character)var5);
            } else if (var5 instanceof Number) {
               var3.add(((Number)var5).doubleValue());
            }
         }

         return var3;
      }
   }

   public List<Float> getFloatList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Float) {
               var3.add((Float)var5);
            } else if (var5 instanceof String) {
               try {
                  var3.add(Float.valueOf((String)var5));
               } catch (Exception var7) {
               }
            } else if (var5 instanceof Character) {
               var3.add((float)(Character)var5);
            } else if (var5 instanceof Number) {
               var3.add(((Number)var5).floatValue());
            }
         }

         return var3;
      }
   }

   public List<Long> getLongList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Long) {
               var3.add((Long)var5);
            } else if (var5 instanceof String) {
               try {
                  var3.add(Long.valueOf((String)var5));
               } catch (Exception var7) {
               }
            } else if (var5 instanceof Character) {
               var3.add((long)(Character)var5);
            } else if (var5 instanceof Number) {
               var3.add(((Number)var5).longValue());
            }
         }

         return var3;
      }
   }

   public List<Byte> getByteList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Byte) {
               var3.add((Byte)var5);
            } else if (var5 instanceof String) {
               try {
                  var3.add(Byte.valueOf((String)var5));
               } catch (Exception var7) {
               }
            } else if (var5 instanceof Character) {
               var3.add((byte)(Character)var5);
            } else if (var5 instanceof Number) {
               var3.add(((Number)var5).byteValue());
            }
         }

         return var3;
      }
   }

   public List<Character> getCharacterList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Character) {
               var3.add((Character)var5);
            } else if (var5 instanceof String) {
               String var6 = (String)var5;
               if (var6.length() == 1) {
                  var3.add(var6.charAt(0));
               }
            } else if (var5 instanceof Number) {
               var3.add((char)((Number)var5).intValue());
            }
         }

         return var3;
      }
   }

   public List<Short> getShortList(String var1) {
      List var2 = this.getList(var1);
      if (var2 == null) {
         return new ArrayList(0);
      } else {
         ArrayList var3 = new ArrayList();

         for(Object var5 : var2) {
            if (var5 instanceof Short) {
               var3.add((Short)var5);
            } else if (var5 instanceof String) {
               try {
                  var3.add(Short.valueOf((String)var5));
               } catch (Exception var7) {
               }
            } else if (var5 instanceof Character) {
               var3.add((short)(Character)var5);
            } else if (var5 instanceof Number) {
               var3.add(((Number)var5).shortValue());
            }
         }

         return var3;
      }
   }

   public List<Map<?, ?>> getMapList(String var1) {
      List var2 = this.getList(var1);
      ArrayList var3 = new ArrayList();
      if (var2 == null) {
         return var3;
      } else {
         for(Object var5 : var2) {
            if (var5 instanceof Map) {
               var3.add((Map)var5);
            }
         }

         return var3;
      }
   }

   public ConfigurationSection getConfigurationSection(String var1) {
      Object var2 = this.get(var1, (Object)null);
      if (var2 != null) {
         return var2 instanceof ConfigurationSection ? (ConfigurationSection)var2 : null;
      } else {
         var2 = this.get(var1, this.getDefault(var1));
         return var2 instanceof ConfigurationSection ? this.createSection(var1) : null;
      }
   }

   public boolean isConfigurationSection(String var1) {
      Object var2 = this.get(var1);
      return var2 instanceof ConfigurationSection;
   }

   public ConfigurationSection getDefaultSection() {
      Configuration var1 = this.getRoot();
      Configuration var2 = var1 == null ? null : var1.getDefaults();
      return var2 != null && var2.isConfigurationSection(this.getCurrentPath()) ? var2.getConfigurationSection(this.getCurrentPath()) : null;
   }

   public void addDefault(String var1, Object var2) {
      Validate.notNull(var1, "Path cannot be null");
      Configuration var3 = this.getRoot();
      if (var3 == null) {
         throw new IllegalStateException("Cannot add default without root");
      } else if (var3 == this) {
         throw new UnsupportedOperationException("Unsupported addDefault(String, Object) implementation");
      } else {
         var3.addDefault(createPath(this, var1), var2);
      }
   }

   public ConfigurationSection createSection(String var1, Map<?, ?> var2) {
      ConfigurationSection var3 = this.createSection(var1);

      for(Map.Entry var5 : var2.entrySet()) {
         if (var5.getValue() instanceof Map) {
            var3.createSection(var5.getKey().toString(), (Map)var5.getValue());
         } else {
            var3.set(var5.getKey().toString(), var5.getValue());
         }
      }

      return var3;
   }

   public List<?> getList(String var1, List<?> var2) {
      Object var3 = this.get(var1, var2);
      return (List)(var3 instanceof List ? var3 : var2);
   }

   public String toString() {
      Configuration var1 = this.getRoot();
      return this.getClass().getSimpleName() + "[path='" + this.getCurrentPath() + "', root='" + (var1 == null ? null : var1.getClass().getSimpleName()) + "']";
   }

   protected boolean isPrimitiveWrapper(Object var1) {
      return var1 instanceof Integer || var1 instanceof Boolean || var1 instanceof Character || var1 instanceof Byte || var1 instanceof Short || var1 instanceof Double || var1 instanceof Long || var1 instanceof Float;
   }

   protected Object getDefault(String var1) {
      Validate.notNull(var1, "Path cannot be null");
      Configuration var2 = this.getRoot();
      Configuration var3 = var2 == null ? null : var2.getDefaults();
      return var3 == null ? null : var3.get(createPath(this, var1));
   }

   protected void mapChildrenKeys(Set<String> var1, ConfigurationSection var2, boolean var3) {
      if (var2 instanceof MemorySection) {
         MemorySection var4 = (MemorySection)var2;

         for(Map.Entry var6 : var4.map.entrySet()) {
            var1.add(createPath(var2, (String)var6.getKey(), this));
            if (var3 && var6.getValue() instanceof ConfigurationSection) {
               ConfigurationSection var7 = (ConfigurationSection)var6.getValue();
               this.mapChildrenKeys(var1, var7, var3);
            }
         }
      } else {
         for(String var10 : var2.getKeys(var3)) {
            var1.add(createPath(var2, var10, this));
         }
      }

   }

   protected void mapChildrenValues(Map<String, Object> var1, ConfigurationSection var2, boolean var3) {
      if (var2 instanceof MemorySection) {
         MemorySection var4 = (MemorySection)var2;

         for(Map.Entry var6 : var4.map.entrySet()) {
            var1.put(createPath(var2, (String)var6.getKey(), this), var6.getValue());
            if (var3 && var6.getValue() instanceof ConfigurationSection) {
               this.mapChildrenValues(var1, (ConfigurationSection)var6.getValue(), true);
            }
         }
      } else {
         Map var7 = var2.getValues(var3);

         for(Map.Entry var9 : var7.entrySet()) {
            var1.put(createPath(var2, (String)var9.getKey(), this), var9.getValue());
         }
      }

   }
}
