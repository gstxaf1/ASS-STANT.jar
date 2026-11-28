package com.gstxaf1.assistantmod;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
public class ItemBossKey extends Item {
    private final int boss;
    public ItemBossKey(int boss) { this.boss=boss; setMaxStackSize(1); setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC); }
    @Override public String getItemStackDisplayName(ItemStack stack) { return boss==0 ? "Kara Muhafiz Anahtari" : "Kadim Korku Anahtari"; }
}
