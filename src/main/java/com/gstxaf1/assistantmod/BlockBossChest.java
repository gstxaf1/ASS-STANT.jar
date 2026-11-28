package com.gstxaf1.assistantmod;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class BlockBossChest extends Block {
    private final int boss;
    public BlockBossChest(int boss) {
        super(Material.IRON);
        this.boss=boss;
        setHardness(3.0F);
        setResistance(8.0F);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.DECORATIONS);
    }
    @Override public boolean onBlockActivated(World world, BlockPos pos, net.minecraft.block.state.IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        ItemStack held=player.getHeldItem(hand);
        if (held.isEmpty() || held.getItem()!=AssistantMod.BOSS_KEYS[boss]) {
            if (!world.isRemote) player.sendMessage(new TextComponentString("§cBu sandık doğru boss anahtarı olmadan açılmaz."));
            return true;
        }
        if (!world.isRemote) {
            if (boss==0) {
                player.inventory.addItemStackToInventory(new ItemStack(net.minecraft.init.Items.DIAMOND,3));
                player.inventory.addItemStackToInventory(new ItemStack(net.minecraft.init.Items.GOLDEN_APPLE,1));
                player.sendMessage(new TextComponentString("§6Kara Muhafız ganimeti açıldı!"));
            } else {
                player.inventory.addItemStackToInventory(new ItemStack(net.minecraft.init.Items.DIAMOND,6));
                player.inventory.addItemStackToInventory(new ItemStack(net.minecraft.init.Items.GOLDEN_APPLE,2));
                player.sendMessage(new TextComponentString("§5Kadim Korku ganimeti açıldı!"));
            }
            held.shrink(1);
            world.setBlockToAir(pos);
        }
        return true;
    }
}
