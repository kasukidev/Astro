package cc.insidious.astro.utilities.item;

import cc.insidious.astro.utilities.CC;
import com.cryptomorin.xseries.XMaterial;
import de.tr7zw.changeme.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class ItemBuilder {

  private ItemStack itemStack;
  private ItemMeta itemMeta;

  public ItemBuilder(XMaterial material, int amount) {
    this.itemStack = material.parseItem();
    if (this.itemStack == null) this.itemStack = new ItemStack(Material.STONE);
    this.itemStack.setAmount(Math.max(1, amount));
    this.itemMeta = this.itemStack.getItemMeta();
  }

  public ItemBuilder(XMaterial material) {
    this(material, 1);
  }

  public ItemBuilder setType(Material material) {
    this.itemStack.setType(material);
    return this;
  }

  public ItemBuilder addLoreLines(List<String> lore) {
    List<String> current = this.itemMeta.hasLore()
            ? this.itemMeta.getLore()
            : new java.util.ArrayList<>();

    current.addAll(CC.chat(lore));
    this.itemMeta.setLore(current);
    return this;
  }

  public ItemBuilder setAmount(int amount) {
    this.itemStack.setAmount(Math.max(1, amount));
    return this;
  }

  public ItemBuilder setName(String name) {
    if (name != null) this.itemMeta.setDisplayName(CC.chat(name));
    return this;
  }

  public ItemBuilder setLore(List<String> lore) {
    if (lore != null && !lore.isEmpty()) this.itemMeta.setLore(CC.chat(lore));
    return this;
  }

  public ItemBuilder setUnbreakable(boolean value) {
    this.itemMeta.spigot().setUnbreakable(value);
    return this;
  }

  public ItemBuilder addEnchantment(Enchantment enchantment, int level) {
    if (enchantment != null) this.itemMeta.addEnchant(enchantment, level, true);
    return this;
  }

  public ItemBuilder addNBT(String key, String value) {
    this.itemStack.setItemMeta(this.itemMeta);
    NBTItem nbt = new NBTItem(this.itemStack);
    nbt.setString(key, value);
    this.itemStack = nbt.getItem();
    this.itemMeta = this.itemStack.getItemMeta();
    return this;
  }

  public ItemBuilder addNBT(String key, double value) {
    this.itemStack.setItemMeta(this.itemMeta);
    NBTItem nbt = new NBTItem(this.itemStack);
    nbt.setDouble(key, value);
    this.itemStack = nbt.getItem();
    this.itemMeta = this.itemStack.getItemMeta();
    return this;
  }

  public ItemStack build() {
    this.itemStack.setItemMeta(this.itemMeta);
    return this.itemStack;
  }

  public ItemStack buildWithCustomItemNBT(String id) {
    this.itemStack.setItemMeta(this.itemMeta);
    NBTItem nbt = new NBTItem(this.itemStack);
    nbt.setString("customItem", id);
    return nbt.getItem();
  }
}
