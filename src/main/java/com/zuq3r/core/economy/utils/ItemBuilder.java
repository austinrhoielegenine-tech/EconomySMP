package com.zuq3r.core.economy.utils;

import com.destroystokyo.paper.profile.PlayerProfile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0014\u0010\t\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bJ\u0014\u0010\f\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J,\u0010\f\u001a\u00020\u0000\"\b\b\u0000\u0010\u0012*\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00120\u000bJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0017J\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0017J\u0016\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010$\u001a\u00020\u0000J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0011J\u001f\u0010&\u001a\u00020\u00002\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110'\"\u00020\u0011¢\u0006\u0002\u0010(J\u0014\u0010&\u001a\u00020\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110)J\u001f\u0010*\u001a\u00020\u00002\u0012\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110'\"\u00020\u0011¢\u0006\u0002\u0010(J\u0014\u0010*\u001a\u00020\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110)J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020/J\u0016\u0010,\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u0010%\u001a\u00020\u0011J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0011J\u0018\u00102\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0017J\u000e\u00103\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u00104\u001a\u00020\u0000J\u001f\u00105\u001a\u00020\u00002\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u0002060'\"\u000206¢\u0006\u0002\u00107J\u0006\u00105\u001a\u00020\u0000J\u001f\u00108\u001a\u00020\u00002\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u0002060'\"\u000206¢\u0006\u0002\u00107J\u0006\u00108\u001a\u00020\u0000J\u0006\u00109\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"},
   d2 = {"Lcom/zuq3r/core/economy/utils/ItemBuilder;", "", "item", "Lorg/bukkit/inventory/ItemStack;", "<init>", "(Lorg/bukkit/inventory/ItemStack;)V", "material", "Lorg/bukkit/Material;", "(Lorg/bukkit/Material;)V", "edit", "function", "Ljava/util/function/Consumer;", "meta", "metaConsumer", "Lorg/bukkit/inventory/meta/ItemMeta;", "setLocalizedName", "localizedName", "", "T", "metaClass", "Ljava/lang/Class;", "type", "data", "", "durability", "", "amount", "enchant", "enchantment", "Lorg/bukkit/enchantments/Enchantment;", "level", "upgrade", "pattern", "Lorg/bukkit/inventory/meta/trim/TrimPattern;", "Lorg/bukkit/inventory/meta/trim/TrimMaterial;", "removeEnchant", "removeEnchants", "name", "lore", "", "([Ljava/lang/String;)Lcom/zuq3r/core/economy/utils/ItemBuilder;", "", "addLore", "lines", "owner", "player", "Lorg/bukkit/entity/Player;", "Lorg/bukkit/OfflinePlayer;", "uuid", "Ljava/util/UUID;", "addStoredEnchant", "removeStoredEnchant", "removeStoredEnchants", "flags", "Lorg/bukkit/inventory/ItemFlag;", "([Lorg/bukkit/inventory/ItemFlag;)Lcom/zuq3r/core/economy/utils/ItemBuilder;", "removeFlags", "build", "Companion", "Economy"}
)
@SourceDebugExtension({"SMAP\nItemBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemBuilder.kt\ncom/zuq3r/core/economy/utils/ItemBuilder\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n11561#2:219\n11896#2,3:220\n37#3,2:223\n37#3,2:225\n1869#4,2:227\n1563#4:229\n1634#4,3:230\n1563#4:233\n1634#4,3:234\n1869#4,2:237\n*S KotlinDebug\n*F\n+ 1 ItemBuilder.kt\ncom/zuq3r/core/economy/utils/ItemBuilder\n*L\n129#1:219\n129#1:220,3\n200#1:223,2\n210#1:225,2\n109#1:227,2\n124#1:229\n124#1:230,3\n136#1:233\n136#1:234,3\n189#1:237,2\n*E\n"})
public final class ItemBuilder {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final ItemStack item;

   public ItemBuilder(@NotNull ItemStack item) {
      super();
      Intrinsics.checkNotNullParameter(item, "item");
      this.item = item;
   }

   public ItemBuilder(@NotNull Material material) {
      this(new ItemStack(material));
      Intrinsics.checkNotNullParameter(material, "material");
   }

   @NotNull
   public final ItemBuilder edit(@NotNull Consumer<ItemStack> function) {
      Intrinsics.checkNotNullParameter(function, "function");
      function.accept(this.item);
      return this;
   }

   @NotNull
   public final ItemBuilder meta(@NotNull Consumer<ItemMeta> metaConsumer) {
      Intrinsics.checkNotNullParameter(metaConsumer, "metaConsumer");
      return this.edit(item -> meta$lambda$0(metaConsumer, item));
   }

   @NotNull
   public final ItemBuilder setLocalizedName(@NotNull String localizedName) {
      Intrinsics.checkNotNullParameter(localizedName, "localizedName");
      return this.meta(meta -> setLocalizedName$lambda$0(localizedName, meta));
   }

   @NotNull
   public final <T extends ItemMeta> ItemBuilder meta(@NotNull Class<T> metaClass, @NotNull Consumer<T> metaConsumer) {
      Intrinsics.checkNotNullParameter(metaClass, "metaClass");
      Intrinsics.checkNotNullParameter(metaConsumer, "metaConsumer");
      return this.meta(itemMeta -> meta$lambda$1(metaClass, metaConsumer, itemMeta));
   }

   @NotNull
   public final ItemBuilder type(@NotNull Material material) {
      Intrinsics.checkNotNullParameter(material, "material");
      return this.edit(it -> type$lambda$0(material, it));
   }

   @NotNull
   public final ItemBuilder data(int data) {
      return this.durability((short)data);
   }

   @NotNull
   public final ItemBuilder durability(short durability) {
      return this.edit(it -> durability$lambda$0(durability, it));
   }

   @NotNull
   public final ItemBuilder amount(int amount) {
      return this.edit(it -> amount$lambda$0(amount, it));
   }

   @NotNull
   public final ItemBuilder enchant(@NotNull Enchantment enchantment, int level) {
      Intrinsics.checkNotNullParameter(enchantment, "enchantment");
      return this.meta(meta -> enchant$lambda$0(enchantment, level, meta));
   }

   // $FF: synthetic method
   public static ItemBuilder enchant$default(ItemBuilder var0, Enchantment var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 1;
      }

      return var0.enchant(var1, var2);
   }

   @NotNull
   public final ItemBuilder upgrade(@NotNull TrimPattern pattern, @NotNull TrimMaterial material) {
      Intrinsics.checkNotNullParameter(pattern, "pattern");
      Intrinsics.checkNotNullParameter(material, "material");
      return this.meta(meta -> upgrade$lambda$0(material, pattern, meta));
   }

   @NotNull
   public final ItemBuilder removeEnchant(@NotNull Enchantment enchantment) {
      Intrinsics.checkNotNullParameter(enchantment, "enchantment");
      return this.meta(meta -> removeEnchant$lambda$0(enchantment, meta));
   }

   @NotNull
   public final ItemBuilder removeEnchants() {
      return this.meta(meta -> removeEnchants$lambda$0(meta));
   }

   @NotNull
   public final ItemBuilder name(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      return this.meta(meta -> name$lambda$0(name, meta));
   }

   @NotNull
   public final ItemBuilder lore(@NotNull String... lore) {
      Intrinsics.checkNotNullParameter(lore, "lore");
      return this.lore(ArraysKt.toList(lore));
   }

   @NotNull
   public final ItemBuilder lore(@NotNull List<String> lore) {
      Intrinsics.checkNotNullParameter(lore, "lore");
      return this.meta(meta -> lore$lambda$0(lore, meta));
   }

   @NotNull
   public final ItemBuilder addLore(@NotNull String... lines) {
      Intrinsics.checkNotNullParameter(lines, "lines");
      int $i$f$map = 0;
      String[] $this$mapTo$iv$iv = lines;
      Collection destination$iv$iv = (Collection)(new ArrayList(lines.length));
      int $i$f$mapTo = 0;
      int var7 = 0;

      for(int var8 = lines.length; var7 < var8; ++var7) {
         Object item$iv$iv = $this$mapTo$iv$iv[var7];
         int var11 = 0;
         destination$iv$iv.add(CC.INSTANCE.translate((String)item$iv$iv));
      }

      return this.addLore((List)destination$iv$iv);
   }

   @NotNull
   public final ItemBuilder addLore(@NotNull List<String> lines) {
      Intrinsics.checkNotNullParameter(lines, "lines");
      return this.meta(meta -> addLore$lambda$1(lines, meta));
   }

   @NotNull
   public final ItemBuilder owner(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.meta(SkullMeta.class, meta -> owner$lambda$0(player, meta));
   }

   @NotNull
   public final ItemBuilder owner(@NotNull OfflinePlayer player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.meta(SkullMeta.class, meta -> owner$lambda$1(player, meta));
   }

   @NotNull
   public final ItemBuilder owner(@NotNull UUID uuid, @NotNull String name) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(name, "name");
      return this.meta(SkullMeta.class, meta -> owner$lambda$2(uuid, name, meta));
   }

   @NotNull
   public final ItemBuilder owner(@NotNull String owner) {
      Intrinsics.checkNotNullParameter(owner, "owner");
      return this.meta(SkullMeta.class, meta -> owner$lambda$3(owner, meta));
   }

   @NotNull
   public final ItemBuilder addStoredEnchant(@NotNull Enchantment enchantment, int level) {
      Intrinsics.checkNotNullParameter(enchantment, "enchantment");
      return this.meta(EnchantmentStorageMeta.class, meta -> addStoredEnchant$lambda$0(enchantment, level, meta));
   }

   // $FF: synthetic method
   public static ItemBuilder addStoredEnchant$default(ItemBuilder var0, Enchantment var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 1;
      }

      return var0.addStoredEnchant(var1, var2);
   }

   @NotNull
   public final ItemBuilder removeStoredEnchant(@NotNull Enchantment enchantment) {
      Intrinsics.checkNotNullParameter(enchantment, "enchantment");
      return this.meta(EnchantmentStorageMeta.class, meta -> removeStoredEnchant$lambda$0(enchantment, meta));
   }

   @NotNull
   public final ItemBuilder removeStoredEnchants() {
      return this.meta(EnchantmentStorageMeta.class, meta -> removeStoredEnchants$lambda$0(meta));
   }

   @NotNull
   public final ItemBuilder flags(@NotNull ItemFlag... flags) {
      Intrinsics.checkNotNullParameter(flags, "flags");
      return this.meta(meta -> meta.addItemFlags(flags));
   }

   @NotNull
   public final ItemBuilder flags() {
      Collection $this$toTypedArray$iv = (Collection)ItemBuilder.EntriesMappings.entries$0;
      int $i$f$toTypedArray = 0;
      ItemFlag[] var1 = (ItemFlag[])$this$toTypedArray$iv.toArray(new ItemFlag[0]);
      return this.flags((ItemFlag[])Arrays.copyOf(var1, var1.length));
   }

   @NotNull
   public final ItemBuilder removeFlags(@NotNull ItemFlag... flags) {
      Intrinsics.checkNotNullParameter(flags, "flags");
      return this.meta(meta -> meta.removeItemFlags(flags));
   }

   @NotNull
   public final ItemBuilder removeFlags() {
      Collection $this$toTypedArray$iv = (Collection)ItemBuilder.EntriesMappings.entries$0;
      int $i$f$toTypedArray = 0;
      ItemFlag[] var1 = (ItemFlag[])$this$toTypedArray$iv.toArray(new ItemFlag[0]);
      return this.removeFlags((ItemFlag[])Arrays.copyOf(var1, var1.length));
   }

   @NotNull
   public final ItemStack build() {
      return this.item;
   }

   private static final void meta$lambda$0(Consumer $metaConsumer, ItemStack item) {
      Intrinsics.checkNotNullParameter(item, "item");
      ItemMeta meta = item.getItemMeta();
      if (meta != null) {
         int var4 = 0;
         $metaConsumer.accept(meta);
         item.setItemMeta(meta);
      }

   }

   private static final void setLocalizedName$lambda$0(String $localizedName, ItemMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      meta.setLocalizedName($localizedName);
   }

   private static final void meta$lambda$1(Class $metaClass, Consumer $metaConsumer, ItemMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      if ($metaClass.isInstance(meta)) {
         $metaConsumer.accept($metaClass.cast(meta));
      }

   }

   private static final void type$lambda$0(Material $material, ItemStack it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.setType($material);
   }

   private static final void durability$lambda$0(short $durability, ItemStack it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.setDurability($durability);
   }

   private static final void amount$lambda$0(int $amount, ItemStack it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.setAmount($amount);
   }

   private static final void enchant$lambda$0(Enchantment $enchantment, int $level, ItemMeta it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.addEnchant($enchantment, $level, true);
   }

   private static final void upgrade$lambda$0(TrimMaterial $material, TrimPattern $pattern, ItemMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      if (meta instanceof ArmorMeta) {
         ((ArmorMeta)meta).setTrim(new ArmorTrim($material, $pattern));
      }

   }

   private static final void removeEnchant$lambda$0(Enchantment $enchantment, ItemMeta it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.removeEnchant($enchantment);
   }

   private static final void removeEnchants$lambda$0(ItemMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      Iterable $this$forEach$iv = (Iterable)meta.getEnchants().keySet();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Enchantment it = (Enchantment)element$iv;
         int var6 = 0;
         meta.removeEnchant(it);
      }

   }

   private static final void name$lambda$0(String $name, ItemMeta it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.setDisplayName(CC.INSTANCE.translate($name));
   }

   private static final void lore$lambda$0(List $lore, ItemMeta it) {
      Intrinsics.checkNotNullParameter(it, "it");
      Iterable $this$map$iv = (Iterable)$lore;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String line = (String)item$iv$iv;
         int var10 = 0;
         destination$iv$iv.add(CC.INSTANCE.translate(line));
      }

      it.setLore((List)destination$iv$iv);
   }

   private static final void addLore$lambda$1(List $lines, ItemMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      List var10000 = meta.getLore();
      if (var10000 == null) {
         var10000 = (List)(new ArrayList());
      }

      List lore = var10000;
      Iterable $this$map$iv = (Iterable)$lines;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var11 = 0;
         destination$iv$iv.add(CC.INSTANCE.translate(it));
      }

      lore.addAll((Collection)((List)destination$iv$iv));
      meta.setLore(lore);
   }

   private static final void owner$lambda$0(Player $player, SkullMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      meta.setOwningPlayer((OfflinePlayer)$player);
   }

   private static final void owner$lambda$1(OfflinePlayer $player, SkullMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      meta.setOwningPlayer($player);
   }

   private static final void owner$lambda$2(UUID $uuid, String $name, SkullMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      PlayerProfile var10000 = Bukkit.createProfile($uuid, $name);
      Intrinsics.checkNotNullExpressionValue(var10000, "createProfile(...)");
      PlayerProfile profile = var10000;
      meta.setPlayerProfile(profile);
   }

   private static final void owner$lambda$3(String $owner, SkullMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      OfflinePlayer var10000 = EconomyPlugin.Companion.getINSTANCE().getCUY().getServer().getOfflinePlayer($owner);
      Intrinsics.checkNotNullExpressionValue(var10000, "getOfflinePlayer(...)");
      OfflinePlayer offlinePlayer = var10000;
      meta.setOwningPlayer(offlinePlayer);
   }

   private static final void addStoredEnchant$lambda$0(Enchantment $enchantment, int $level, EnchantmentStorageMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      meta.addStoredEnchant($enchantment, $level, true);
   }

   private static final void removeStoredEnchant$lambda$0(Enchantment $enchantment, EnchantmentStorageMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      meta.removeStoredEnchant($enchantment);
   }

   private static final void removeStoredEnchants$lambda$0(EnchantmentStorageMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      Iterable $this$forEach$iv = (Iterable)meta.getStoredEnchants().keySet();
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Enchantment it = (Enchantment)element$iv;
         int var6 = 0;
         meta.removeStoredEnchant(it);
      }

   }

   private static final void flags$lambda$0(ItemFlag[] $flags, ItemMeta it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.addItemFlags((ItemFlag[])Arrays.copyOf($flags, $flags.length));
   }

   private static final void removeFlags$lambda$0(ItemFlag[] $flags, ItemMeta it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.removeItemFlags((ItemFlag[])Arrays.copyOf($flags, $flags.length));
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"},
      d2 = {"Lcom/zuq3r/core/economy/utils/ItemBuilder$Companion;", "", "<init>", "()V", "copyOf", "Lcom/zuq3r/core/economy/utils/ItemBuilder;", "item", "Lorg/bukkit/inventory/ItemStack;", "Economy"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final ItemBuilder copyOf(@NotNull ItemStack item) {
         Intrinsics.checkNotNullParameter(item, "item");
         ItemStack var10002 = item.clone();
         Intrinsics.checkNotNullExpressionValue(var10002, "clone(...)");
         return new ItemBuilder(var10002);
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class EntriesMappings {
      // $FF: synthetic field
      public static final EnumEntries<ItemFlag> entries$0 = EnumEntriesKt.enumEntries((Enum[])ItemFlag.values());
   }
}
