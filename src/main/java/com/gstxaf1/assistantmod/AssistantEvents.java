package com.gstxaf1.assistantmod;

import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber
public class AssistantEvents {
    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote || event.world.provider.getDimension()!=0 || !AssistantConfig.HORROR_EVENTS_ENABLED) return;
        if (event.world.getTotalWorldTime()%40L!=0L) return;
        long day=event.world.getWorldTime()/24000L;
        long time=event.world.getWorldTime()%24000L;
        if (time<13000L || time>23000L) return;
        for (EntityPlayer player : event.world.playerEntities) {
            if (player.isDead || event.world.rand.nextInt(day>=2 ? AssistantConfig.LATE_EVENT_CHANCE : AssistantConfig.NORMAL_EVENT_CHANCE)==0) {
                if (player.isDead) continue;
                int variant;
                if (day>=2 && event.world.rand.nextInt(7)==0) variant=18+event.world.rand.nextInt(2);
                else variant=event.world.rand.nextInt(18);
                double angle=player.rotationYaw*Math.PI/180.0D;
                double x=player.posX-Math.sin(angle)*9.0D;
                double z=player.posZ+Math.cos(angle)*9.0D;
                BlockPos pos=new BlockPos(x,player.posY,z);
                pos=event.world.getTopSolidOrLiquidBlock(pos);
                AssistantCreature creature=new AssistantCreature(event.world);
                creature.setVariant(variant);
                creature.setPosition(pos.getX()+0.5D,pos.getY(),pos.getZ()+0.5D);
                if (variant>=18) {
                    creature.setCustomNameTag(AssistantMod.MONSTER_NAMES[variant]+" — BOSS");
                    creature.setAlwaysRenderNameTag(true);
                    player.sendMessage(new net.minecraft.util.text.TextComponentString("§4§lDİKKAT! §cYakında güçlü bir varlık hissediyorsun..."));
                } else {
                    player.sendMessage(new net.minecraft.util.text.TextComponentString("§8Arkanda bir şey kıpırdadı..."));
                }
                event.world.spawnEntity(creature);
            }
        }
    }
}
