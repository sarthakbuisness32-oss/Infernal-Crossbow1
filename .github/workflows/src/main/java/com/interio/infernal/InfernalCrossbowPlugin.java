
package com.interio.infernal;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.plugin.java.JavaPlugin;

public class InfernalCrossbowPlugin extends JavaPlugin {

    private NamespacedKey infernalKey;

    @Override
    public void onEnable() {
        infernalKey = new NamespacedKey(this, "infernal_crossbow");
        getLogger().info("Infernal Crossbow enabled!");
    }

    private ItemStack createInfernalCrossbow() {
        ItemStack item = new ItemStack(Material.CROSSBOW);
        CrossbowMeta meta = (CrossbowMeta) item.getItemMeta();

        meta.setDisplayName(ChatColor.DARK_RED + "" +
                ChatColor.BOLD + "INFERNAL CROSSBOW");

        meta.setLore(java.util.Arrays.asList(
                ChatColor.GRAY + "A weapon forged in infernal fire.",
                ChatColor.RED + "God-Tier Item"
        ));

        meta.addEnchant(Enchantment.UNBREAKING, 3, true);
        meta.addEnchant(Enchantment.MENDING, 1, true);
        meta.addEnchant(Enchantment.PIERCING, 4, true);
        meta.addEnchant(Enchantment.FLAME, 1, true);

        meta.getPersistentDataContainer().set(
                infernalKey,
                org.bukkit.persistence.PersistentDataType.BYTE,
                (byte) 1
        );

        item.setItemMeta(meta);
        return item;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command,
                             String label, String[] args) {

        if (!command.getName().equalsIgnoreCase("InfernalBow")) {
            return false;
        }

        if (!sender.isOp()) {
            sender.sendMessage(ChatColor.RED + "You need OP to use this command!");
            return true;
        }

        if (args.length != 2 || !args[0].equalsIgnoreCase("give")) {
            sender.sendMessage(ChatColor.RED +
                    "Usage: /InfernalBow give <player>");
            return true;
        }

        Player target = getServer().getPlayerExact(args[1]);

        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Player not found!");
            return true;
        }

        target.getInventory().addItem(createInfernalCrossbow());

        sender.sendMessage(ChatColor.GREEN +
                "Given Infernal Crossbow to " + target.getName());

        return true;
    }
}
