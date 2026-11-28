package com.gstxaf1.assistantmod;

import java.util.List;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class ItemGuidebook extends Item {
    public ItemGuidebook() {
        setMaxStackSize(1);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (!world.isRemote) {
            player.sendMessage(new TextComponentString("§6§lASISTANT.jar — REHBER"));
            player.sendMessage(new TextComponentString("§eBu dünya sıradan değil. Gece çöktüğünde dikkatli ol."));
            player.sendMessage(new TextComponentString("§7• Gözetleme kuleleri ve terk edilmiş yapıları araştır."));
            player.sendMessage(new TextComponentString("§7• Bulduğun malzemeleri sakla; ileride işine yarayabilir."));
            player.sendMessage(new TextComponentString("§7• Garip seslere ve çevrendeki değişimlere dikkat et."));
            player.sendMessage(new TextComponentString("§bYeni içerikler sonraki sürümlerde eklenecek."));
        }
        return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
    }

    @Override
    public void addInformation(ItemStack stack, World world, List<String> tooltip, net.minecraft.client.util.ITooltipFlag flag) {
        tooltip.add("§7Sağ tıkla: macera rehberini oku");
        tooltip.add("§8ASISTANT.jar");
    }
}
