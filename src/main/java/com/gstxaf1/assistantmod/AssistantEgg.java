package com.gstxaf1.assistantmod;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AssistantEgg extends Item {
    private final int variant;
    public AssistantEgg(int variant) { this.variant = variant; setMaxStackSize(16); setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC); }
    @Override public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack=player.getHeldItem(hand);
        if (!world.isRemote && !player.isSneaking()) spawn(world, player, player.getPosition().offset(player.getHorizontalFacing()), stack);
        return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
    }
    @Override public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack stack=player.getHeldItem(hand);
        if (!world.isRemote) spawn(world, player, pos.offset(facing), stack);
        return EnumActionResult.SUCCESS;
    }
    private void spawn(World world, EntityPlayer player, BlockPos pos, ItemStack stack) {
        AssistantCreature creature=new AssistantCreature(world);
        creature.setVariant(variant);
        creature.setCustomNameTag(variant < 20 ? AssistantMod.MONSTER_NAMES[variant] : AssistantMod.ANGEL_NAMES[variant-20]);
        creature.setPosition(pos.getX()+0.5D,pos.getY(),pos.getZ()+0.5D);
        if (world.getCollisionBoxes(creature, creature.getEntityBoundingBox()).isEmpty() && world.spawnEntity(creature)) {
            if (!player.capabilities.isCreativeMode) stack.shrink(1);
        }
    }
    @Override public String getItemStackDisplayName(ItemStack stack) {
        return variant < 20 ? "Spawn: " + AssistantMod.MONSTER_NAMES[variant] : "Spawn: " + AssistantMod.ANGEL_NAMES[variant-20];
    }
}
