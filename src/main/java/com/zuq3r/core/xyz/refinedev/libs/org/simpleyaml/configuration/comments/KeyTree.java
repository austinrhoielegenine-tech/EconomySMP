package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.stream.Collectors;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class KeyTree implements Iterable<Node> {
   protected final Node root;
   protected final ConfigurationOptions options;

   public KeyTree(ConfigurationOptions var1) {
      Validate.notNull(var1);
      this.options = var1;
      this.root = this.createNode((Node)null, 0, "");
   }

   public Node findParent(int var1) {
      return this.findParent(this.root, var1);
   }

   public Node getRoot() {
      return this.root;
   }

   public Node get(String var1) {
      return this.root.get(var1, false, false);
   }

   public Node getPriority(String var1) {
      return this.root.get(var1, false, true);
   }

   public Node getOrAdd(String var1) {
      return this.root.get(var1, true, false);
   }

   public Node add(String var1) {
      return this.root.get(var1, true, true);
   }

   public Set<String> keys() {
      return this.root.keys();
   }

   public List<Node> children() {
      return this.root.children();
   }

   public Set<Map.Entry<String, Node>> entries() {
      return this.root.entries();
   }

   public ConfigurationOptions options() {
      return this.options;
   }

   public String toString() {
      return this.root.toString();
   }

   public Iterator<Node> iterator() {
      return this.root.iterator();
   }

   protected Node findParent(Node var1, int var2) {
      Node var3 = var1.getLast();
      return var3 != null && var3.indent < var2 ? this.findParent(var3, var2) : var1;
   }

   protected Node createNode(Node var1, int var2, String var3) {
      return new Node(var1, var2, var3);
   }

   public class Node implements Iterable<Node> {
      protected final Node parent;
      protected String name;
      protected int indent;
      protected List<Node> children;
      protected Map<String, Node> indexByName;
      protected Map<String, Node> priorityIndex;
      protected Map<Integer, Node> indexByElementIndex;
      protected String comment;
      protected String sideComment;
      protected boolean isList;
      protected Integer listSize;
      protected Integer elementIndex;

      Node(Node var2, int var3, String var4) {
         this.parent = var2;
         this.indent = var3;
         this.name = var4;
      }

      public String getName() {
         return this.name;
      }

      public String getComment() {
         return this.comment;
      }

      public void setComment(String var1) {
         this.comment = var1;
      }

      public String getSideComment() {
         return this.sideComment;
      }

      public void setSideComment(String var1) {
         this.sideComment = var1;
      }

      public Node getParent() {
         return this.parent;
      }

      public boolean isRootNode() {
         return this.parent == null;
      }

      public boolean isFirstNode() {
         if (!this.isRootNode() && this.parent.isRootNode()) {
            Node var1 = this.parent.getFirst();
            if (var1.getName() == null && this.parent.children.size() > 1) {
               var1 = (Node)this.parent.children.get(1);
            }

            if (var1 == this) {
               Iterator var2 = KeyTree.this.options.configuration().getKeys(false).iterator();
               return !var2.hasNext() || ((String)var2.next()).equals(var1.getName());
            }
         }

         return false;
      }

      public int getIndentation() {
         return this.indent;
      }

      protected Node get(String var1, boolean var2, boolean var3) {
         Node var4 = null;
         if (var1 != null && (this.indexByName == null || !this.indexByName.containsKey(var1))) {
            int var5 = StringUtils.firstSeparatorIndex(var1, KeyTree.this.options.pathSeparator());
            if (var5 >= 0) {
               String var9 = var1.substring(0, var5);
               Node var10 = this.get(var9, var2, var3);
               if (var10 == null) {
                  return null;
               }

               return var10.get(var1.substring(var5 + 1), var2, var3);
            }

            Matcher var6 = StringUtils.LIST_INDEX.matcher(var1);
            if (var6.matches()) {
               String var7 = var6.group(1);
               if (var7 != null && !var7.isEmpty()) {
                  var4 = this.get(var7, var2, var3);
                  if (var4 == null) {
                     return null;
                  }
               } else {
                  var4 = this;
               }

               return var4.getElement(Integer.parseInt(var6.group(2)), var2);
            }
         }

         if (var3 && this.isList) {
            var4 = this.priorityIndex != null ? (Node)this.priorityIndex.get(var1) : null;
            if (var2 && var4 == null && this.indexByName != null) {
               var4 = (Node)this.indexByName.get(var1);
               if (var4 != null) {
                  this.setPriority(var1, var4);
               }
            }
         } else if (this.indexByName != null) {
            var4 = (Node)this.indexByName.get(var1);
         }

         if (var4 == null && var2) {
            var4 = this.add(var1, var3);
         }

         return var4;
      }

      public Node get(String var1) {
         return this.get(var1, false, false);
      }

      public Node getPriority(String var1) {
         return this.get(var1, false, true);
      }

      protected Node getElement(int var1, boolean var2) {
         Node var3 = null;
         if (this.isList) {
            if (this.indexByElementIndex != null) {
               var3 = (Node)this.indexByElementIndex.get(var1);
               if (var3 == null && !var2) {
                  if (var1 < 0) {
                     var3 = (Node)this.indexByElementIndex.get(this.listSize + var1);
                  } else {
                     var3 = (Node)this.indexByElementIndex.get(var1 - this.listSize);
                  }
               }
            }
         } else if (!var2) {
            var3 = this.get(var1);
         }

         if (var3 == null && var2) {
            var3 = this.addIndexed(var1);
         }

         return var3;
      }

      public Node getElement(int var1) {
         return this.getElement(var1, false);
      }

      public Node get(int var1) {
         Node var2 = null;
         if (this.hasChildren()) {
            var1 = this.asListIndex(var1, this.children.size());
            if (var1 >= 0 && var1 < this.children.size()) {
               var2 = (Node)this.children.get(var1);
            }
         }

         return var2;
      }

      public Node getFirst() {
         return !this.hasChildren() ? null : (Node)this.children.get(0);
      }

      public Node getLast() {
         return !this.hasChildren() ? null : (Node)this.children.get(this.children.size() - 1);
      }

      public Node add(String var1) {
         return this.add(var1, false);
      }

      public Node add(int var1, String var2) {
         return this.add(var1, var2, false);
      }

      protected Node add(String var1, boolean var2) {
         int var3 = this == KeyTree.this.root ? 0 : this.indent + KeyTree.this.options.indent();
         return this.add(var3, var1, var2);
      }

      protected Node add(int var1, String var2, boolean var3) {
         Node var4 = KeyTree.this.createNode(this, var1, var2);
         if (this.children == null) {
            this.children = new ArrayList();
         }

         this.children.add(var4);
         if (this.indexByName == null) {
            this.indexByName = new LinkedHashMap();
         }

         this.indexByName.putIfAbsent(var2, var4);
         if (var3) {
            this.setPriority(var2, var4);
         }

         var4.checkList();
         return var4;
      }

      protected void setPriority(String var1, Node var2) {
         if (this.priorityIndex == null) {
            this.priorityIndex = new LinkedHashMap();
         }

         this.priorityIndex.putIfAbsent(var1, var2);
      }

      protected void checkList() {
         if (this.name != null || this.elementIndex != null) {
            Object var1 = this.getValue();
            if (var1 instanceof Collection) {
               this.isList(((Collection)var1).size());
            }
         }

      }

      public Object getValue() {
         String var1 = this.getPath();
         return var1 != null ? KeyTree.this.options.configuration().get(var1) : null;
      }

      public boolean hasChildren() {
         return this.children != null && !this.children.isEmpty();
      }

      public List<Node> children() {
         return this.hasChildren() ? Collections.unmodifiableList(this.children) : Collections.emptyList();
      }

      public Set<String> keys() {
         return this.indexByName != null ? Collections.unmodifiableSet(this.indexByName.keySet()) : Collections.emptySet();
      }

      public Set<Map.Entry<String, Node>> entries() {
         return this.indexByName != null ? Collections.unmodifiableSet(this.indexByName.entrySet()) : Collections.emptySet();
      }

      public int size() {
         return this.hasChildren() ? this.children.size() : 0;
      }

      public boolean isList() {
         return this.isList;
      }

      public void isList(int var1) {
         this.isList = true;
         this.listSize = var1;
      }

      public Integer getListSize() {
         return this.listSize;
      }

      public void setElementIndex(int var1) {
         if (this.parent != null) {
            if (this.parent.indexByElementIndex == null) {
               this.parent.indexByElementIndex = new HashMap();
            } else if (this.elementIndex != null) {
               this.parent.indexByElementIndex.remove(this.elementIndex);
            }

            this.elementIndex = var1;
            this.parent.indexByElementIndex.put(this.elementIndex, this);
         }

      }

      public Integer getElementIndex() {
         return this.elementIndex;
      }

      public String getPath() {
         if (this.parent != null && this.parent != KeyTree.this.root) {
            return this.parent.isList && this.elementIndex != null ? this.indexedName(this.parent.getPath(), this.elementIndex) : this.getPathWithNameUnchecked();
         } else {
            return this.name;
         }
      }

      public String getPathWithName() {
         return this.parent != null && this.parent != KeyTree.this.root ? this.getPathWithNameUnchecked() : this.name;
      }

      private String getPathWithNameUnchecked() {
         char var1 = KeyTree.this.options.pathSeparator();
         return this.parent.getPath() + var1 + StringUtils.escape(this.name);
      }

      private String indexedName(String var1, int var2) {
         return var1 + "[" + var2 + "]";
      }

      private Node addIndexed(int var1) {
         Node var2 = null;
         Object var3 = this.getValue();
         if (var3 != null) {
            if (var3 instanceof Collection) {
               int var4 = ((Collection)var3).size();
               if (!this.isList) {
                  this.isList(var4);
               }

               if (var3 instanceof List) {
                  int var5 = this.asListIndex(var1, var4);
                  if (var5 >= 0 && var5 < var4) {
                     Object var6 = ((List)var3).get(var5);
                     String var7 = !(var6 instanceof String) && !(var6 instanceof Number) && !(var6 instanceof Boolean) ? null : String.valueOf(var6);
                     var2 = this.add(var7);
                  }
               }
            } else {
               if (var3 instanceof ConfigurationSection) {
                  var3 = ((ConfigurationSection)var3).getValues(false);
               }

               if (var3 instanceof Map) {
                  int var9 = ((Map)var3).size();
                  int var10 = this.asListIndex(var1, var9);
                  if (var10 >= 0 && var10 < var9) {
                     Object var11 = null;
                     Iterator var12 = ((Map)var3).keySet().iterator();

                     for(int var8 = -1; var12.hasNext(); var11 = var12.next()) {
                        ++var8;
                        if (var8 > var10) {
                           break;
                        }
                     }

                     if (var11 != null) {
                        var2 = this.add(String.valueOf(var11));
                     }
                  }
               }
            }
         }

         if (var2 == null) {
            var2 = this.add((String)null);
         }

         var2.setElementIndex(var1);
         var2.checkList();
         return var2;
      }

      private int asListIndex(int var1, int var2) {
         return var1 < 0 ? var2 + var1 : var1;
      }

      protected void clearNode() {
         if (this.children != null) {
            this.children.clear();
            this.children = null;
         }

         if (this.indexByName != null) {
            this.indexByName.clear();
            this.indexByName = null;
         }

         if (this.priorityIndex != null) {
            this.priorityIndex.clear();
            this.priorityIndex = null;
         }

         if (this.indexByElementIndex != null) {
            this.indexByElementIndex.clear();
            this.indexByElementIndex = null;
         }

         if (this.parent != null && this.parent.indexByName != null && this.parent.indexByName.get(this.name) == this) {
            this.parent.indexByName.remove(this.name);
            if (this.parent.priorityIndex != null) {
               this.parent.priorityIndex.remove(this.name);
            }

            if (this.parent.indexByElementIndex != null && this.elementIndex != null) {
               this.parent.indexByElementIndex.remove(this.elementIndex);
            }
         }

      }

      protected boolean clearIf(Predicate<Node> var1, boolean var2) {
         if (this.children != null) {
            this.children.removeIf((var1x) -> var1x.clearIf(var1, false));
         }

         if (!this.hasChildren() && var1.test(this)) {
            this.clearNode();
            if (var2 && this.parent != null) {
               this.parent.children.remove(this);
            }

            return true;
         } else {
            return false;
         }
      }

      public boolean clearIf(Predicate<Node> var1) {
         return this.clearIf(var1, true);
      }

      public void clear() {
         this.clearNode();
         if (this.parent != null) {
            this.parent.children.remove(this);
         }

      }

      public Iterator<Node> iterator() {
         return this.hasChildren() ? this.children.iterator() : Collections.emptyIterator();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("{");
         var1.append("indent=").append(this.indent).append(", path=").append(StringUtils.wrap(this.getPath())).append(", name=").append(StringUtils.wrap(this.name)).append(", comment=").append(StringUtils.wrap(this.comment)).append(", side=").append(StringUtils.wrap(this.sideComment));
         var1.append(", isList=").append(this.isList);
         if (this.isList) {
            var1.append("(").append(this.listSize).append(")");
         }

         var1.append(", children=");
         if (this.children != null) {
            var1.append('(').append(this.children.size()).append(')');
            var1.append((String)this.children.stream().map(Node::getName).collect(Collectors.joining(", ", "[", "]")));
         } else {
            var1.append("[]");
         }

         return var1.append('}').toString();
      }
   }
}
