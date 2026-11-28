package com.gstxaf1.assistantmod;

import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod(modid = AssistantMod.MODID, name = AssistantMod.NAME, version = AssistantMod.VERSION)
@Mod.EventBusSubscriber
public class AssistantMod {
    public static final String MODID = "assistantmod";
    public static final String NAME = "ASISTANT.jar";
    public static final String VERSION = "0.1.0";

    @GameRegistry.ObjectHolder(MODID)
    public static class Items {
        public static final Item GUIDEBOOK = null;
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(new ItemGuidebook()
                .setRegistryName(MODID, "guidebook")
                .setUnlocalizedName(MODID + ".guidebook")
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC));
    }
}
