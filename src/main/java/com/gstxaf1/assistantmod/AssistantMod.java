package com.gstxaf1.assistantmod;

import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod(modid = AssistantMod.MODID, name = AssistantMod.NAME, version = AssistantMod.VERSION)
@Mod.EventBusSubscriber
public class AssistantMod {
    public static final String MODID = "assistantmod";
    public static final String NAME = "ASISTANT.jar";
    public static final String VERSION = "0.3.0";
    public static final String[] MONSTER_NAMES = {
        "Golge", "Fisilti", "Avci", "Sinsi", "Kuklaci", "Yankici", "Kor", "Sis", "Takipci", "Bekci",
        "Parazit", "Kabus", "Curuk", "Gececi", "Kirik", "Solgun", "Hizli", "Devriye", "Kara Muhafiz", "Kadim Korku"
    };
    public static final String[] ANGEL_NAMES = {
        "Isik", "Koruyucu", "Sifa", "Rehber", "Umut", "Kalkan", "Yildiz", "Merhamet", "Bekleyen", "Gokyuzu",
        "Safak", "Parilti", "Muhafiz", "Yol Gosterici", "Dost", "Arinma", "Huzur", "Kanat", "Seraph", "Basmelek"
    };
    public static Item GUIDEBOOK;
    public static final ItemBossKey[] BOSS_KEYS = new ItemBossKey[2];
    public static final BlockBossChest[] BOSS_CHESTS = new BlockBossChest[2];

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<net.minecraft.block.Block> event) {
        BOSS_CHESTS[0] = new BlockBossChest(0);
        BOSS_CHESTS[0].setRegistryName(MODID, "chest_black_guardian");
        BOSS_CHESTS[0].setUnlocalizedName(MODID + ".chest_black_guardian");
        BOSS_CHESTS[1] = new BlockBossChest(1);
        BOSS_CHESTS[1].setRegistryName(MODID, "chest_ancient_horror");
        BOSS_CHESTS[1].setUnlocalizedName(MODID + ".chest_ancient_horror");
        event.getRegistry().registerAll(BOSS_CHESTS);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        GUIDEBOOK = new ItemGuidebook().setRegistryName(MODID, "guidebook").setUnlocalizedName(MODID + ".guidebook").setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        event.getRegistry().register(GUIDEBOOK);
        BOSS_KEYS[0] = new ItemBossKey(0);
        BOSS_KEYS[0].setRegistryName(MODID, "key_black_guardian");
        BOSS_KEYS[0].setUnlocalizedName(MODID + ".key_black_guardian");
        BOSS_KEYS[1] = new ItemBossKey(1);
        BOSS_KEYS[1].setRegistryName(MODID, "key_ancient_horror");
        BOSS_KEYS[1].setUnlocalizedName(MODID + ".key_ancient_horror");
        event.getRegistry().register(BOSS_KEYS[0]);
        event.getRegistry().register(BOSS_KEYS[1]);
        for (BlockBossChest chest : BOSS_CHESTS) event.getRegistry().register(new net.minecraft.item.ItemBlock(chest).setRegistryName(chest.getRegistryName()).setUnlocalizedName(chest.getUnlocalizedName()));
        for (int i=0;i<40;i++) {
            String key = i < 20 ? "egg_" + String.format("%02d", i+1) + "_" + MONSTER_NAMES[i].toLowerCase().replace(' ','_') :
                "egg_" + String.format("%02d", i+1) + "_" + ANGEL_NAMES[i-20].toLowerCase().replace(' ','_');
            event.getRegistry().register(new AssistantEgg(i).setRegistryName(MODID,key).setUnlocalizedName(MODID+"."+key));
        }
    }

    @SubscribeEvent
    public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
        event.getRegistry().register(EntityEntryBuilder.create()
            .entity(AssistantCreature.class)
            .id(new ResourceLocation(MODID, "assistant_creature"), 1)
            .name("assistant_creature")
            .tracker(80, 3, true)
            .build());
    }

    @net.minecraftforge.fml.common.SidedProxy(clientSide = "com.gstxaf1.assistantmod.ClientProxy", serverSide = "com.gstxaf1.assistantmod.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void init(net.minecraftforge.fml.common.event.FMLInitializationEvent event) { proxy.registerRenderers(); }

    @Mod.EventHandler
    public void preInit(net.minecraftforge.fml.common.event.FMLPreInitializationEvent event) {
        AssistantConfig.load(event.getSuggestedConfigurationFile());
        GameRegistry.registerWorldGenerator(new AssistantWorldGen(), 5);
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (GUIDEBOOK != null && !event.player.inventory.hasItemStack(new net.minecraft.item.ItemStack(GUIDEBOOK))) {
            event.player.inventory.addItemStackToInventory(new net.minecraft.item.ItemStack(GUIDEBOOK));
        }
    }
}
