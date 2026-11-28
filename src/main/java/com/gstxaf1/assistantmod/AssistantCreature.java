package com.gstxaf1.assistantmod;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class AssistantCreature extends EntityCreature {
    private int variant;
    public AssistantCreature(World world) { super(world); setSize(0.6F, 1.8F); }
    public void setVariant(int value) { variant = Math.max(0, Math.min(39, value)); }
    public int getVariant() { return variant; }
    @Override protected void entityInit() { super.entityInit(); dataManager.register(net.minecraft.network.datasync.EntityDataManager.createKey(AssistantCreature.class, net.minecraft.network.datasync.DataSerializers.VARINT), 0); }
    private static final net.minecraft.network.datasync.DataParameter<Integer> VARIANT = net.minecraft.network.datasync.EntityDataManager.createKey(AssistantCreature.class, net.minecraft.network.datasync.DataSerializers.VARINT);
    @Override protected void initEntityAI() {
        tasks.addTask(0, new EntityAISwimming(this));
        tasks.addTask(1, new EntityAIPanic(this, 1.25D));
        tasks.addTask(2, new EntityAIMeleeAttack(this, 1.0D, true));
        tasks.addTask(3, new EntityAIWander(this, 0.8D));
        tasks.addTask(4, new EntityAIWatchClosest(this, EntityPlayer.class, 12.0F));
        tasks.addTask(5, new EntityAILookIdle(this));
        targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
        if (variant < 20) targetTasks.addTask(2, new EntityAINearestAttackableTarget<EntityPlayer>(this, EntityPlayer.class, true));
    }
    @Override protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(variant >= 18 && variant < 20 ? 100.0D : 16.0D + (variant % 5) * 3.0D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(variant >= 20 ? 0.28D : 0.22D + (variant % 4) * 0.025D);
        getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(variant >= 18 && variant < 20 ? 10.0D : 2.0D + (variant % 6));
    }
    @Override public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!world.isRemote && variant >= 20 && getAttackTarget() instanceof EntityPlayer) setAttackTarget(null);
        if (!world.isRemote && ticksExisted % 240 == 0 && variant >= 20) {
            EntityPlayer p = world.getClosestPlayerToEntity(this, 10.0D);
            if (p != null && p.getHealth() < p.getMaxHealth()) p.heal(1.0F);
        }
    }
    @Override public boolean getCanSpawnHere() { return super.getCanSpawnHere() && (variant >= 20 || world.getDifficulty() != net.minecraft.world.EnumDifficulty.PEACEFUL); }
    @Override public void writeEntityToNBT(net.minecraft.nbt.NBTTagCompound tag) { super.writeEntityToNBT(tag); tag.setInteger("AssistantVariant", variant); }
    @Override public void readEntityFromNBT(net.minecraft.nbt.NBTTagCompound tag) { super.readEntityFromNBT(tag); setVariant(tag.getInteger("AssistantVariant")); }
    @Override public boolean isAIDisabled() { return super.isAIDisabled(); }
    @Override public boolean canBeLeashedTo(EntityPlayer player) { return variant >= 20; }
    @Override public boolean processInteract(EntityPlayer player, net.minecraft.util.EnumHand hand) {
        if (variant >= 20 && !world.isRemote) player.sendMessage(new TextComponentString("§b" + AssistantMod.ANGEL_NAMES[variant - 20] + " §7yanında. Sana yardım edecek."));
        return super.processInteract(player, hand);
    }
}
