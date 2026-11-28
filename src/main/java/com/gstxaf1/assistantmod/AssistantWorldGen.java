package com.gstxaf1.assistantmod;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;

public class AssistantWorldGen implements IWorldGenerator {
    @Override public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.getDimension() != 0 || random.nextInt(18) != 0) return;
        int x=chunkX*16+random.nextInt(16), z=chunkZ*16+random.nextInt(16);
        int y=world.getHeight(x,z);
        if (y<60 || y>120) return;
        new Hut().generate(world,random,new BlockPos(x,y,z));
    }
    private static class Hut extends WorldGenerator {
        @Override public boolean generate(World world, Random random, BlockPos p) {
            for(int x=0;x<7;x++) for(int z=0;z<7;z++) {
                world.setBlockState(p.add(x,0,z), Blocks.COBBLESTONE.getDefaultState(),2);
                for(int y=1;y<4;y++) {
                    boolean wall=x==0||x==6||z==0||z==6;
                    if(wall) world.setBlockState(p.add(x,y,z), (random.nextInt(5)==0?Blocks.MOSSY_COBBLESTONE:Blocks.OAK_PLANKS).getDefaultState(),2);
                }
            }
            for(int x=0;x<7;x++) for(int z=0;z<7;z++) world.setBlockState(p.add(x,4,z),Blocks.OAK_STAIRS.getDefaultState(),2);
            world.setBlockToAir(p.add(3,1,0)); world.setBlockToAir(p.add(3,2,0));
            world.setBlockState(p.add(2,1,2),Blocks.CHEST.getDefaultState(),2);
            net.minecraft.tileentity.TileEntity te=world.getTileEntity(p.add(2,1,2));
            if(te instanceof net.minecraft.tileentity.TileEntityChest) {
                net.minecraft.tileentity.TileEntityChest chest=(net.minecraft.tileentity.TileEntityChest)te;
                chest.setInventorySlotContents(0,new ItemStack(Blocks.TORCH,4));
                chest.setInventorySlotContents(1,new ItemStack(net.minecraft.init.Items.BREAD,2));
                chest.setInventorySlotContents(2,new ItemStack(net.minecraft.init.Items.IRON_INGOT,1));
            }
            return true;
        }
    }
}
