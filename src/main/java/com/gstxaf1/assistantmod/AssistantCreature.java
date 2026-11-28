package com.gstxaf1.assistantmod;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class AssistantCreature extends EntityCreature {
    private boolean phaseTwo = false;
    private static final net.minecraft.network.datasync.DataParameter<Integer> VARIANT = net.minecraft.network.datasync.EntityDataManager.createKey(AssistantCreature.class, net.minecraft.network.datasync.DataSerializers.VARINT);
    public AssistantCreature(World world) { super(world); setSize(0.6F, 1.8F); }
    public void setVariant(int value) {
        dataManager.set(VARIANT, Math.max(0, Math.min(39, value)));
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(getVariant() >= 18 && getVariant() < 20 ? 100.0D : 16.0D + (getVariant() % 5) * 3.0D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(getVariant() >= 20 ? 0.28D : 0.22D + (getVariant() % 4) * 0.025D);
        getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(getVariant() >= 18 && getVariant() < 20 ? 10.0D : 2.0D + (getVariant() % 6));
        setHealth(getMaxHealth());
    }
    public int getVariant() { return dataManager.get(VARIANT); }
    @Override protected void entityInit() { super.entityInit(); dataManager.register(VARIANT, 0); }
    @Override protected void initEntityAI() {
        tasks.addTask(0, new EntityAISwimming(this));
        tasks.addTask(1, new EntityAIPanic(this, 1.25D));
        tasks.addTask(2, new EntityAIMeleeAttack(this, 1.0D, true));
        tasks.addTask(3, new EntityAIWander(this, 0.8D));
        tasks.addTask(4, new EntityAIWatchClosest(this, EntityPlayer.class, 12.0F));
        tasks.addTask(5, new EntityAILookIdle(this));
        targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));

    }
    @Override protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getAttributeMap().registerAttribute(SharedMonsterAttributes.ATTACK_DAMAGE);
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(getVariant() >= 18 && getVariant() < 20 ? 100.0D : 16.0D + (getVariant() % 5) * 3.0D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(getVariant() >= 20 ? 0.28D : 0.22D + (getVariant() % 4) * 0.025D);
        getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(getVariant() >= 18 && getVariant() < 20 ? 10.0D : 2.0D + (getVariant() % 6));
    }
    @Override public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!world.isRemote && getVariant() >= 18 && getVariant() < 20 && !phaseTwo && getHealth() <= getMaxHealth()*0.5F) {
            phaseTwo=true;
            getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.42D);
            getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(16.0D);
            setCustomNameTag(AssistantMod.MONSTER_NAMES[getVariant()] + " — 2. AŞAMA");
            world.playSound(null, getPosition(), net.minecraft.init.SoundEvents.ENTITY_ENDERDRAGON_GROWL, net.minecraft.util.SoundCategory.HOSTILE, AssistantConfig.HORROR_SOUND_VOLUME, 0.8F);
            for (EntityPlayer player : world.getEntitiesWithinAABB(EntityPlayer.class, getEntityBoundingBox().grow(32.0D)))
                player.sendMessage(new TextComponentString("§4§lBOSS DÖNÜŞÜM GEÇİRDİ! §cİkinci aşama başladı!"));
        }
        if (!world.isRemote && getVariant() < 20 && getAttackTarget() == null) {
            EntityPlayer target=world.getNearestPlayerToEntity(this, 16.0D);
            if (target!=null) setAttackTarget(target);
        }
        if (!world.isRemote && getVariant() >= 20 && getAttackTarget() instanceof EntityPlayer) setAttackTarget(null);
        if (!world.isRemote && ticksExisted % 240 == 0 && getVariant() >= 20 && AssistantConfig.ANGEL_HEALING_ENABLED) {
            EntityPlayer p = world.getClosestPlayerToEntity(this, 10.0D);
            if (p != null && p.getHealth() < p.getMaxHealth()) p.heal(1.0F);
        }
    }
    @Override public boolean getCanSpawnHere() { return super.getCanSpawnHere() && (getVariant() >= 20 || world.getDifficulty() != net.minecraft.world.EnumDifficulty.PEACEFUL); }
    @Override public void writeEntityToNBT(net.minecraft.nbt.NBTTagCompound tag) { super.writeEntityToNBT(tag); tag.setInteger("AssistantVariant", getVariant()); tag.setBoolean("AssistantPhaseTwo", phaseTwo); }
    @Override public void readEntityFromNBT(net.minecraft.nbt.NBTTagCompound tag) { super.readEntityFromNBT(tag); setVariant(tag.getInteger("AssistantVariant")); phaseTwo=tag.getBoolean("AssistantPhaseTwo"); }
    @Override public void onDeath(net.minecraft.util.DamageSource source) {
        super.onDeath(source);
        if (!world.isRemote && getVariant() >= 18 && getVariant() < 20) {
            int bossIndex=getVariant()-18;
            if (AssistantMod.BOSS_KEYS[bossIndex] != null) entityDropItem(new net.minecraft.item.ItemStack(AssistantMod.BOSS_KEYS[bossIndex]), 0.0F);
            net.minecraft.util.math.BlockPos chestPos=getPosition();
            if (world.isAirBlock(chestPos) && AssistantMod.BOSS_CHESTS[bossIndex] != null) world.setBlockState(chestPos, AssistantMod.BOSS_CHESTS[bossIndex].getDefaultState());
            for (net.minecraft.entity.player.EntityPlayer player : world.getEntitiesWithinAABB(net.minecraft.entity.player.EntityPlayer.class, getEntityBoundingBox().grow(24.0D))) {
                player.sendMessage(new TextComponentString(getVariant() == 18 ? "§6İlk Bossunu Yendin!" : "§cOHA AMA YA!"));
            }
        }
    }
    @Override public boolean isAIDisabled() { return super.isAIDisabled(); }
    @Override public boolean canBeLeashedTo(EntityPlayer player) { return getVariant() >= 20; }
    @Override public boolean processInteract(EntityPlayer player, net.minecraft.util.EnumHand hand) {
        if (getVariant() >= 20 && !world.isRemote) player.sendMessage(new TextComponentString("§b" + AssistantMod.ANGEL_NAMES[getVariant() - 20] + " §7yanında. Sana yardım edecek."));
        return super.processInteract(player, hand);
    }
}
