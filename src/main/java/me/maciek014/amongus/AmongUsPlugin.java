package me.maciek014.amongus;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class AmongUsPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("AmongUs wlaczony!");
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        sender.sendMessage(ChatColor.RED + "AmongUs dziala!");
        return true;
    }
}
