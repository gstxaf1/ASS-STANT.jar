package com.gstxaf1.assistantmod;

import java.io.File;
import net.minecraftforge.common.config.Configuration;

public final class AssistantConfig {
    public static boolean HORROR_EVENTS_ENABLED=true;
    public static boolean ANGEL_HEALING_ENABLED=true;
    public static int NORMAL_EVENT_CHANCE=520;
    public static int LATE_EVENT_CHANCE=260;
    public static float HORROR_SOUND_VOLUME=0.8F;
    private AssistantConfig() { }
    public static void load(File file) {
        Configuration config=new Configuration(file);
        config.load();
        HORROR_EVENTS_ENABLED=config.getBoolean("horrorEventsEnabled","general",true,"Enable random night events.");
        ANGEL_HEALING_ENABLED=config.getBoolean("angelHealingEnabled","general",true,"Allow nearby angels to heal players.");
        NORMAL_EVENT_CHANCE=config.getInt("normalEventChance","general",520,100,5000,"Lower values make night events more frequent before the third night.");
        LATE_EVENT_CHANCE=config.getInt("lateEventChance","general",260,80,3000,"Lower values make late-game night events more frequent.");
        HORROR_SOUND_VOLUME=config.getFloat("horrorSoundVolume","general",0.8F,0.0F,1.0F,"Volume used by boss transformation sounds.");
        if(config.hasChanged()) config.save();
    }
}
