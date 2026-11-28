package com.gstxaf1.assistantmod;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;

public class AssistantWorldGen implements IWorldGenerator {
    @Override public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.getDimension()!=0 || random.nextInt(18)!=0) return;
        int x=chunkX*16+random.nextInt(16), z=chunkZ*16+random.nextInt(16);
        int y=world.getHeight(x,z);
        if(y<60 || y>120) return;
        BlockPos pos=new BlockPos(x,y,z);
        int kind=random.nextInt(3);
        if(kind==0) new AbandonedHut().generate(world,random,pos);
        else if(kind==1) new WatchTower().generate(world,random,pos);
        else new SupplyOutpost().generate(world,random,pos);
    }
    private static void chest(World world, BlockPos p, Random random) {
        world.setBlockState(p,Blocks.CHEST.getDefaultState(),2);
        net.minecraft.tileentity.TileEntity te=world.getTileEntity(p);
        if(te instanceof net.minecraft.tileentity.TileEntityChest) {
            net.minecraft.tileentity.TileEntityChest c=(net.minecraft.tileentity.TileEntityChest)te;
            c.setInventorySlotContents(0,new ItemStack(net.minecraft.init.Items.BREAD,2+random.nextInt(3)));
            c.setInventorySlotContents(1,new ItemStack(net.minecraft.init.Items.TORCH,4+random.nextInt(5)));
            c.setInventorySlotContents(2,new ItemStack(net.minecraft.init.Items.IRON_INGOT,1+random.nextInt(2)));
            if(random.nextBoolean()) c.setInventorySlotContents(3,new ItemStack(net.minecraft.init.Items.COOKED_BEEF,2));
        }
    }
    private static class AbandonedHut extends WorldGenerator {
        @Override public boolean generate(World world,Random random,BlockPos p) {
            for(int x=0;x<7;x++) for(int z=0;z<7;z++) {
                world.setBlockState(p.add(x,0,z),Blocks.COBBLESTONE.getDefaultState(),2);
                for(int y=1;y<4;y++) if(x==0||x==6||z==0||z==6)
                    world.setBlockState(p.add(x,y,z),(random.nextInt(5)==0?Blocks.MOSSY_COBBLESTONE:Blocks.OAK_PLANKS).getDefaultState(),2);
            }
            for(int x=0;x<7;x++) for(int z=0;z<7;z++) if(x==0||x==6||z==0||z==6)
                world.setBlockState(p.add(x,4,z),Blocks.OAK_STAIRS.getDefaultState(),2);
            world.setBlockToAir(p.add(3,1,0)); world.setBlockToAir(p.add(3,2,0));
            chest(world,p.add(2,1,2),random);
            return true;
        }
    }
    private static class WatchTower extends WorldGenerator {
        @Override public boolean generate(World world,Random random,BlockPos p) {
            for(int y=0;y<12;y++) {
                for(int[] corner:new int[][]{{0,0},{4,0},{0,4},{4,4}})
                    world.setBlockState(p.add(corner[0],y,corner[1]),Blocks.OAK_LOG.getDefaultState(),2);
                if(y==0) for(int x=0;x<=4;x++) for(int z=0;z<=4;z++)
                    world.setBlockState(p.add(x,y,z),Blocks.COBBLESTONE.getDefaultState(),2);
                if(y==10) for(int x=0;x<=4;x++) for(int z=0;z<=4;z++)
                    if(x==0||x==4||z==0||z==4) world.setBlockState(p.add(x,y,z),Blocks.OAK_FENCE.getDefaultState(),2);
                if(y==11) for(int x=0;x<=4;x++) for(int z=0;z<=4;z++)
                    world.setBlockState(p.add(x,y,z),Blocks.OAK_PLANKS.getDefaultState(),2);
            }
            chest(world,p.add(2,12,2),random);
            return true;
        }
    }
    private static class SupplyOutpost extends WorldGenerator {
        @Override public boolean generate(World world,Random random,BlockPos p) {
            for(int x=0;x<9;x++) for(int z=0;z<9;z++) {
                world.setBlockState(p.add(x,0,z),Blocks.STONEBRICK.getDefaultState(),2);
                if(x==0||x==8||z==0||z==8) world.setBlockState(p.add(x,1,z),Blocks.OAK_FENCE.getDefaultState(),2);
            }
            for(int x=2;x<7;x++) for(int z=2;z<7;z++) {
                world.setBlockState(p.add(x,1,z),Blocks.OAK_PLANKS.getDefaultState(),2);
                if(x==2||x==6||z==2||z==6) world.setBlockState(p.add(x,2,z),Blocks.COBBLESTONE.getDefaultState(),2);
            }
            world.setBlockToAir(p.add(4,2,2)); world.setBlockToAir(p.add(4,2,6));
            chest(world,p.add(4,2,4),random);
            return true;
        }
    }
}
