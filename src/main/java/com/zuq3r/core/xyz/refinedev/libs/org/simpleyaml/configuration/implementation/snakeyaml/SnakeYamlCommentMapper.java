package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentParser;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.CommentFormatterConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatterConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentLine;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.CollectionNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.ScalarNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.SequenceNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public class SnakeYamlCommentMapper extends YamlCommentMapper {
   protected KeyTree.Node currentNode;
   protected String sideCommentPrefix;
   protected boolean headerParsed = false;

   protected SnakeYamlCommentMapper(YamlConfigurationOptions var1) {
      super(var1);
      this.setCommentPrefix(var1);
   }

   protected void setCommentPrefix(YamlConfigurationOptions var1) {
      YamlCommentFormatterConfiguration var2 = var1.commentFormatter().formatterConfiguration(CommentType.SIDE);
      this.sideCommentPrefix = ((CommentFormatterConfiguration)var2).prefixFirst("#");
      if (this.sideCommentPrefix.endsWith(" ")) {
         this.sideCommentPrefix = this.sideCommentPrefix.substring(0, this.sideCommentPrefix.length() - 1);
      }

   }

   protected KeyTree.Node track(KeyTree.Node var1, String var2, Node var3, Node var4) {
      int var5 = var3.getStartMark().getColumn();
      KeyTree.Node var6 = this.track(var1, var5, var2);
      this.trackBlockComment(var6, var3.getBlockComments());
      this.trackSideComment(var6, this.getSideCommentNode(var3, var4).getInLineComments());
      if (var4 instanceof SequenceNode) {
         var6.isList(((SequenceNode)var4).getValue().size());
      }

      return var6;
   }

   protected KeyTree.Node trackElement(KeyTree.Node var1, String var2, Node var3, int var4) {
      KeyTree.Node var5 = this.track(var1, var2, var3, (Node)null);
      if (var4 >= 0) {
         var5.setElementIndex(var4);
      }

      return var5;
   }

   protected KeyTree.Node track(KeyTree.Node var1, int var2, String var3) {
      if (var1 == null) {
         var1 = this.keyTree.findParent(var2);
      }

      this.currentNode = var1.add(var2, var3);
      return this.currentNode;
   }

   protected void trackBlockComment(KeyTree.Node var1, List<CommentLine> var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         String var3 = StringUtils.indentation(var1.getIndentation());
         String var4 = var3 + "#";
         String var5 = this.getComment(var2, var4, var4);
         if (var5 != null) {
            if (!this.headerParsed) {
               var5 = YamlCommentParser.removeHeader(var5, this.options());
               this.headerParsed = true;
            }

            this.setRawComment(var1, var5, CommentType.BLOCK);
         }
      }

   }

   protected void trackSideComment(KeyTree.Node var1, List<CommentLine> var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         String var3 = null;
         if (var2.size() > 1) {
            String var4 = StringUtils.indentation(var1.getIndentation());
            var3 = var4 + "#";
         }

         String var5 = this.getComment(var2, this.sideCommentPrefix, var3);
         if (var5 != null) {
            this.setRawComment(var1, var5, CommentType.SIDE);
         }
      }

   }

   protected void trackFooter(MappingNode var1) {
      if (var1 != null) {
         List var2 = var1.getEndComments();
         if (var2 != null && !var2.isEmpty()) {
            String var3 = "#";
            String var4 = this.getComment(var2, "#", "#");
            if (var4 != null) {
               KeyTree.Node var5 = this.track(this.getKeyTree().getRoot(), 0, (String)null);
               if (var5 != null) {
                  var5.setComment(var4);
               }
            }
         }
      }

   }

   protected String getComment(List<CommentLine> var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      Iterator var5 = var1.iterator();
      boolean var6 = var5.hasNext();
      if (var6) {
         CommentLine var8 = (CommentLine)var5.next();
         var6 = var5.hasNext();
         boolean var7 = !var6;
         this.appendLine(var4, var2, var8, var7);

         while(var6) {
            var8 = (CommentLine)var5.next();
            var6 = var5.hasNext();
            var7 = !var6;
            this.appendLine(var4, var3, var8, var7);
         }
      }

      return var4.toString();
   }

   protected void appendLine(StringBuilder var1, String var2, CommentLine var3, boolean var4) {
      if (var3.getCommentType() != com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.BLANK_LINE) {
         var1.append(var2).append(var3.getValue());
      }

      if (!var4) {
         var1.append('\n');
      }

   }

   protected List<CommentLine> getCommentLines(String var1, com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType var2) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var3 = new ArrayList();
         String[] var4 = StringUtils.lines(var1, false);

         for(int var5 = 0; var5 < var4.length; ++var5) {
            String var6 = StringUtils.stripIndentation(var4[var5]);
            boolean var7 = var6.isEmpty();
            if (var6.startsWith("#")) {
               var6 = var6.substring(1);
            } else if (var7) {
               if (var5 == 0 && var2 == com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.IN_LINE) {
                  continue;
               }

               var6 = "\n";
            }

            com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType var8 = var2;
            if (var7) {
               var8 = com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.BLANK_LINE;
            } else if (var5 > 0 && var2 == com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.IN_LINE) {
               var8 = com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.BLOCK;
            }

            var3.add(new CommentLine((Mark)null, (Mark)null, var6, var8));
         }

         return var3;
      }
   }

   protected void setComments(KeyTree.Node var1, Node var2, Node var3) {
      if (var1 != null) {
         var2.setBlockComments(this.getCommentLines(var1.getComment(), com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.BLOCK));
         this.getSideCommentNode(var2, var3).setInLineComments(this.getCommentLines(var1.getSideComment(), com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.IN_LINE));
      }

   }

   protected void setFooter(MappingNode var1) {
      if (var1 != null) {
         KeyTree.Node var2 = this.getNode((String)null);
         if (var2 != null) {
            var1.setEndComments(this.getCommentLines(var2.getComment(), com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType.BLOCK));
         }
      }

   }

   protected Node getSideCommentNode(Node var1, Node var2) {
      Node var3 = var1;
      if (var2 instanceof ScalarNode) {
         DumperOptions.ScalarStyle var4 = ((ScalarNode)var2).getScalarStyle();
         if (var4 != DumperOptions.ScalarStyle.LITERAL && var4 != DumperOptions.ScalarStyle.FOLDED) {
            var3 = var2;
         }
      } else if (var2 != null && !(var2 instanceof CollectionNode)) {
         var3 = var2;
      }

      return var3;
   }

   protected void clearCurrentNodeIfNoComments() {
      super.clearNodeIfNoComments(this.currentNode);
      this.currentNode = null;
   }

   protected KeyTree.Node getPriorityNode(String var1) {
      return super.getPriorityNode(var1);
   }
}
