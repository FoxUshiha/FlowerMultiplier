package com.seunome.flowermultiplier;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.block.Action;
import org.bukkit.block.Block;

public class FlowerMultiplier extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("FlowerMultiplier ativado!");
    }

    @Override
    public void onDisable() {
        getLogger().info("FlowerMultiplier desativado!");
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {

        // Evita executar duas vezes (off-hand)
        if (event.getHand() != EquipmentSlot.HAND) return;

        // Apenas clique direito no bloco
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        if (event.getClickedBlock() == null) return;

        Block block = event.getClickedBlock();

        // Verifica se é uma flor usando Tag.FLOWERS
        if (!Tag.FLOWERS.isTagged(block.getType())) return;

        // Verifica se o item na mão é bone meal
        ItemStack item = event.getPlayer().getInventory().getItemInMainHand();
        if (item.getType() != Material.BONE_MEAL) return;

        // Cancela o uso padrão do bone meal
        event.setCancelled(true);

        // Consome 1 bone meal
        if (item.getAmount() > 1) {
            item.setAmount(item.getAmount() - 1);
        } else {
            event.getPlayer().getInventory().setItemInMainHand(null);
        }

        // Dropa a mesma flor no chão
        block.getWorld().dropItemNaturally(
                block.getLocation().add(0.5, 0.5, 0.5),
                new ItemStack(block.getType(), 1)
        );
    }
}
