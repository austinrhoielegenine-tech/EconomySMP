package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.YamlImplementationCommentable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.LoaderOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.Yaml;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.AnchorNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.SequenceNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.resolver.Resolver;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;

public class SnakeYamlImplementation extends YamlImplementationCommentable {
   protected final SnakeYamlConstructor yamlConstructor;
   protected final SnakeYamlRepresenter yamlRepresenter;
   protected final DumperOptions dumperOptions;
   protected final LoaderOptions loaderOptions;
   protected final Resolver resolver;
   protected final Yaml yaml;

   public SnakeYamlImplementation() {
      this(new LoaderOptions(), new DumperOptions());
   }

   public SnakeYamlImplementation(LoaderOptions var1, DumperOptions var2) {
      this(new SnakeYamlConstructor(var1), new SnakeYamlRepresenter(var2));
   }

   public SnakeYamlImplementation(SnakeYamlRepresenter var1) {
      this(new SnakeYamlConstructor(new LoaderOptions()), var1);
   }

   public SnakeYamlImplementation(SnakeYamlConstructor var1, SnakeYamlRepresenter var2) {
      this(var1, var2, new Resolver());
   }

   public SnakeYamlImplementation(SnakeYamlConstructor var1, SnakeYamlRepresenter var2, Resolver var3) {
      this.yamlConstructor = var1;
      this.yamlRepresenter = var2;
      this.loaderOptions = var1.getLoadingConfig();
      this.dumperOptions = var2.getDumperOptions();
      this.resolver = var3;
      this.yaml = new Yaml(this.yamlConstructor, this.yamlRepresenter, this.dumperOptions, this.loaderOptions, this.resolver);
   }

   public Yaml getYaml() {
      return this.yaml;
   }

   public SnakeYamlConstructor getConstructor() {
      return this.yamlConstructor;
   }

   public SnakeYamlRepresenter getRepresenter() {
      return this.yamlRepresenter;
   }

   public DumperOptions getDumperOptions() {
      return this.dumperOptions;
   }

   public LoaderOptions getLoaderOptions() {
      return this.loaderOptions;
   }

   public Resolver getResolver() {
      return this.resolver;
   }

   public void load(Reader var1, ConfigurationSection var2) throws IOException, InvalidConfigurationException {
      this.configure(this.options);
      if (var1 != null && var2 != null) {
         try {
            SnakeYamlCommentMapper var3 = null;
            KeyTree.Node var4 = null;
            if (this.options.useComments()) {
               this.yamlCommentMapper = var3 = new SnakeYamlCommentMapper(this.options);
               var4 = var3.getKeyTree().getRoot();
            }

            MappingNode var5 = (MappingNode)this.yaml.compose(var1);
            this.trackMapping(var5, var2, var4, var3);
            if (this.yamlCommentMapper != null) {
               ((SnakeYamlCommentMapper)this.yamlCommentMapper).trackFooter(var5);
            }
         } catch (YAMLException var10) {
            throw new InvalidConfigurationException(var10);
         } catch (ClassCastException var11) {
            throw new InvalidConfigurationException("Top level is not a Map.");
         } finally {
            var1.close();
         }
      }

   }

   public void dump(Writer var1, ConfigurationSection var2) throws IOException {
      this.configure(this.options);
      if (this.hasContent(var1, var2)) {
         try {
            SnakeYamlCommentMapper var3 = null;
            KeyTree.Node var4 = null;
            if (this.yamlCommentMapper != null && this.options.useComments()) {
               var3 = (SnakeYamlCommentMapper)this.yamlCommentMapper;
               if (var2.getParent() == null) {
                  var4 = var3.getKeyTree().getRoot();
               } else {
                  var4 = var3.getNode(var2.getCurrentPath());
               }
            }

            MappingNode var5 = this.sectionToMapping(var2, var4, var3);
            if (var3 != null) {
               var3.setFooter(var5);
            }

            this.yaml.serialize(var5, var1);
         } catch (YAMLException var9) {
            throw new IOException(var9);
         } finally {
            var1.close();
         }
      }

   }

   protected void dumpYaml(Writer var1, ConfigurationSection var2) throws IOException {
      try {
         this.yaml.dump(var2, var1);
      } catch (YAMLException var4) {
         throw new IOException(var4);
      }
   }

   protected boolean hasContent(Writer var1, ConfigurationSection var2) throws IOException {
      if (var1 == null) {
         return false;
      } else {
         boolean var3 = false;
         if (var2 == null) {
            var3 = true;
         } else if (var2.isEmpty()) {
            ConfigurationSection var4 = var2.getDefaultSection();
            var3 = var4 == null || var4.isEmpty();
         }

         if (var3) {
            var1.write("");
         }

         return !var3;
      }
   }

   public void configure(YamlConfigurationOptions var1) {
      super.configure(var1);
      this.dumperOptions.setAllowUnicode(var1.isUnicode());
      this.dumperOptions.setIndent(var1.indent());
      this.dumperOptions.setIndicatorIndent(var1.indentList());
      this.dumperOptions.setIndentWithIndicator(true);
      this.dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
      this.yamlRepresenter.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
      this.yamlRepresenter.setDefaultScalarStyle(SnakeYamlQuoteValue.getQuoteScalarStyle(var1.quoteStyleDefaults().getDefaultQuoteStyle()));
      boolean var2 = var1.useComments();
      this.loaderOptions.setProcessComments(var2);
      this.dumperOptions.setProcessComments(var2);
   }

   public void setComment(String var1, String var2, CommentType var3) {
      if (this.yamlCommentMapper == null) {
         this.options.useComments(true);
         this.yamlCommentMapper = new SnakeYamlCommentMapper(this.options);
      }

      this.yamlCommentMapper.setComment(var1, var2, var3);
   }

   protected void trackMapping(MappingNode var1, ConfigurationSection var2, KeyTree.Node var3, SnakeYamlCommentMapper var4) {
      if (var1 != null) {
         this.yamlConstructor.flattenMapping(var1);
         boolean var5 = var4 != null;

         for(NodeTuple var7 : var1.getValue()) {
            Node var8 = var7.getKeyNode();
            Node var9 = resolveAnchor(var7.getValueNode());
            String var10 = this.getName(var8, true);
            boolean var11 = var9 instanceof MappingNode && this.yamlConstructor.hasSerializedTypeKey((MappingNode)var9);
            KeyTree.Node var12 = null;
            if (var5) {
               var12 = var4.track(var3, var10, var8, var9);
               if (var9 instanceof SequenceNode) {
                  this.trackSequence((SequenceNode)var9, var12, var4);
               } else if (var11) {
                  this.trackMapping((MappingNode)var9, (ConfigurationSection)null, var12, var4);
               }
            }

            if (var2 != null) {
               if (var9 instanceof MappingNode && !var11) {
                  this.trackMapping((MappingNode)var9, var2.createSection(var10), var12, var4);
               } else {
                  var2.set(var10, this.yamlConstructor.construct(var9));
               }
            }
         }

         if (var5) {
            var4.clearCurrentNodeIfNoComments();
         }
      }

   }

   protected void trackSequence(SequenceNode var1, KeyTree.Node var2, SnakeYamlCommentMapper var3) {
      int var4 = 0;

      for(Node var6 : var1.getValue()) {
         var6 = resolveAnchor(var6);
         KeyTree.Node var7 = var3.trackElement(var2, this.getName(var6, false), var6, var4);
         if (var6 instanceof SequenceNode) {
            this.trackSequence((SequenceNode)var6, var7, var3);
         } else if (var6 instanceof MappingNode) {
            this.trackMapping((MappingNode)var6, (ConfigurationSection)null, var7, var3);
         }

         ++var4;
      }

   }

   protected MappingNode sectionToMapping(ConfigurationSection var1, KeyTree.Node var2, SnakeYamlCommentMapper var3) {
      ArrayList var4 = new ArrayList();
      boolean var5 = var3 != null && var2 != null;

      for(Map.Entry var7 : var1.getValues(false).entrySet()) {
         Node var8 = this.yamlRepresenter.represent(var7.getKey());
         Object var9;
         if (var7.getValue() instanceof ConfigurationSection) {
            ConfigurationSection var10 = (ConfigurationSection)var7.getValue();
            KeyTree.Node var11 = var5 ? var2.getPriority(var10.getName()) : null;
            var9 = this.sectionToMapping(var10, var11, var3);
         } else {
            var9 = this.yamlRepresenter.represent(var7.getValue());
         }

         if (var5) {
            String var12 = this.getName(var8, true);
            KeyTree.Node var13 = var2.getPriority(var12);
            var3.setComments(var13, var8, (Node)var9);
            if (var9 instanceof SequenceNode) {
               this.setCommentsSequence((SequenceNode)var9, var13, var3);
            } else if (var9 instanceof MappingNode) {
               this.setCommentsMapping((MappingNode)var9, var13, var3);
            }
         }

         var4.add(new NodeTuple(var8, (Node)var9));
      }

      return new MappingNode(Tag.MAP, var4, this.dumperOptions.getDefaultFlowStyle());
   }

   protected void setCommentsSequence(SequenceNode var1, KeyTree.Node var2, SnakeYamlCommentMapper var3) {
      if (var2 != null && var2.isList()) {
         int var4 = 0;

         for(Node var6 : var1.getValue()) {
            var6 = resolveAnchor(var6);
            KeyTree.Node var7 = var2.getElement(var4);
            if (var7 == null) {
               String var8 = this.getName(var6, false);
               if (var8 != null) {
                  var7 = var2.getPriority(var8);
               }
            }

            var3.setComments(var7, var6, (Node)null);
            if (var6 instanceof SequenceNode) {
               this.setCommentsSequence((SequenceNode)var6, var7, var3);
            } else if (var6 instanceof MappingNode) {
               this.setCommentsMapping((MappingNode)var6, var7, var3);
            }

            ++var4;
         }
      }

   }

   protected void setCommentsMapping(MappingNode var1, KeyTree.Node var2, SnakeYamlCommentMapper var3) {
      if (var2 != null) {
         this.yamlConstructor.flattenMapping(var1);

         for(NodeTuple var5 : var1.getValue()) {
            Node var6 = var5.getKeyNode();
            Node var7 = resolveAnchor(var5.getValueNode());
            String var8 = this.getName(var6, true);
            KeyTree.Node var9 = var2.getPriority(var8);
            var3.setComments(var9, var6, var7);
            if (var7 instanceof SequenceNode) {
               this.setCommentsSequence((SequenceNode)var7, var9, var3);
            } else if (var7 instanceof MappingNode) {
               this.setCommentsMapping((MappingNode)var7, var9, var3);
            }
         }
      }

   }

   protected String getName(Node var1, boolean var2) {
      String var3 = null;
      Object var4 = this.yamlConstructor.construct(var1);
      if (var2 || var4 instanceof String || var4 instanceof Number || var4 instanceof Boolean) {
         var3 = String.valueOf(var4);
      }

      return var3;
   }

   protected static Node resolveAnchor(Node var0) {
      while(var0 instanceof AnchorNode) {
         var0 = ((AnchorNode)var0).getRealNode();
      }

      return var0;
   }
}
