package com.gstxaf1.assistant;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class ItemGuidebook extends Item {
    public ItemGuidebook() {
        setMaxStackSize(1);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        if (!world.isRemote) {
            player.sendMessage(new TextComponentString("§b§lASISTANT.jar - Rehber"));
            player.sendMessage(new TextComponentString("§7Bu kitap modun keşif rehberidir."));
            player.sendMessage(new TextComponentString("§ePlanlanan içerikler:"));
            player.sendMessage(new TextComponentString("§f• 20 canavar ve 20 melek"));
            player.sendMessage(new TextComponentString("§f• Gözetleme kuleleri ve terk edilmiş evler"));
            player.sendMessage(new TextComponentString("§f• 3 gecelik korku ilerlemesi"));
            player.sendMessage(new TextComponentString("§f• Boss arenaları, özel anahtarlar ve sandıklar"));
            player.sendMessage(new TextComponentString("§8Yeni içerikler eklendikçe bu rehber genişleyecek."));
        }
        return new ActionResult<ItemStack>(net.minecraft.util.EnumActionResult.SUCCESS, player.getHeldItem(hand));
    }
}
