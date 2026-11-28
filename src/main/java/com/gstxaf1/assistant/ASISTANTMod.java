package com.gstxaf1.assistant;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.InstanceFactory;
import net.minecraftforge.fml.common.Mod.Metadata;

import java.io.File;
import java.util.Random;

@Mod(modid = ASISTANTMod.MODID, name = ASISTANTMod.NAME, version = ASISTANTMod.VERSION,
     acceptedMinecraftVersions = "[1.12.2]")
public class ASISTANTMod {
    public static final String MODID = "assistantmod";
    public static final String NAME = "ASISTANT.jar";
    public static final String VERSION = "0.1.0";

    public static Item GUIDEBOOK;
    public static boolean horrorEnabled = true;
    public static boolean randomWarnings = true;
    public static int eventIntervalSeconds = 180;
    public static float horrorVolume = 0.7F;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        loadConfig(event.getSuggestedConfigurationFile());

        GUIDEBOOK = new ItemGuidebook()
                .setRegistryName(MODID, "guidebook")
                .setUnlocalizedName(MODID + ".guidebook")
                .setCreativeTab(CreativeTabs.MISC);
        ForgeRegistries.ITEMS.register(GUIDEBOOK);
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new HorrorEvents());
    }

    private void loadConfig(File file) {
        Configuration config = new Configuration(file);
        config.load();
        horrorEnabled = config.getBoolean("horrorEnabled", "general", true,
                "Enable the mod's horror events.");
        randomWarnings = config.getBoolean("randomWarnings", "general", true,
                "Allow occasional mysterious warning messages.");
        eventIntervalSeconds = config.getInt("eventIntervalSeconds", "general", 180, 30, 1800,
                "Minimum interval between warning events.");
        horrorVolume = (float) config.getFloat("horrorVolume", "general", 0.7D, 0.0D, 1.0D,
                "Horror sound volume (0.0 to 1.0).");
        if (config.hasChanged()) config.save();
    }

    public static class HorrorEvents {
        private final Random random = new Random();
        private int ticks = 0;

        @SubscribeEvent
        public void onWorldTick(TickEvent.WorldTickEvent event) {
            if (event.phase != TickEvent.Phase.END || event.world.isRemote ||
                    !horrorEnabled || !randomWarnings) return;
            ticks++;
            int interval = Math.max(600, eventIntervalSeconds * 20);
            if (ticks >= interval) {
                ticks = 0;
                if (random.nextInt(4) == 0) {
                    for (net.minecraft.entity.player.EntityPlayer player : event.world.playerEntities) {
                        player.sendMessage(new net.minecraft.util.text.TextComponentString(
                                "§8[?] §7Bir şey seni izliyor..."));
                    }
                }
            }
        }
    }
}
