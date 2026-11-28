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
    public ItemGuidebook() { setMaxStackSize(1); }
    @Override public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack=player.getHeldItem(hand);
        if (!world.isRemote) {
            player.sendMessage(new TextComponentString("§6§lASISTANT.jar — MACERA REHBERİ"));
            player.sendMessage(new TextComponentString("§eÜç gece boyunca dünya giderek tehlikeli hale gelir."));
            player.sendMessage(new TextComponentString("§7• İlk gece: garip sesler ve uzaktan görünen gölgeler."));
            player.sendMessage(new TextComponentString("§7• İkinci gece: yaratıklar daha sık ortaya çıkar."));
            player.sendMessage(new TextComponentString("§7• Üçüncü gece ve sonrası: güçlü bosslarla karşılaşabilirsin."));
            player.sendMessage(new TextComponentString("§b• 20 farklı yaratık ve 20 yardımsever melek için yaratıcı modda yumurtalar bulunur."));
            player.sendMessage(new TextComponentString("§b• Melekler yakında durarak zamanla canını yeniler."));
            player.sendMessage(new TextComponentString("§a• Terk edilmiş sığınakları araştır; sandıklarda yiyecek ve malzeme bulabilirsin."));
            player.sendMessage(new TextComponentString("§6• Bossları yenmek özel anahtar kazandırır."));
            player.sendMessage(new TextComponentString("§8Not: Bu sürümün özellikleri geliştirme aşamasındadır."));
        }
        return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
    }
    @Override public void addInformation(ItemStack stack, World world, List<String> tooltip, net.minecraft.client.util.ITooltipFlag flag) {
        tooltip.add("§7Sağ tıkla: macera rehberini oku");
        tooltip.add("§8ASISTANT.jar");
    }
}
