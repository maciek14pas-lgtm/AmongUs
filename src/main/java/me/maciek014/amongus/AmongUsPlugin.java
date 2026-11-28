package me.maciek014.amongus;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.util.*;

public class AmongUsPlugin extends JavaPlugin implements Listener {

    public static AmongUsPlugin instance;
    public Set<UUID> impostors = new HashSet<>();
    public Set<UUID> crewmates = new HashSet<>();
    public Set<UUID> dead = new HashSet<>();
    public boolean gameStarted = false;
    public Map<UUID, Integer> tasks = new HashMap<>();

    @Override
    public void onEnable() {
        instance = this;
        Bukkit.getPluginManager().registerEvents(this, this);
        Bukkit.broadcastMessage(ChatColor.RED + "[AmongUs] Plugin zaladowany! Wpisz /amongus start");
        getLogger().info("AmongUs v2.4 by maciek14pas zaladowany!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) { sender.sendMessage("Tylko gracze!"); return true; }
        Player p = (Player) sender;

        if (cmd.getName().equalsIgnoreCase("amongus")) {
            if (args.length == 0) { help(p); return true; }
            if (args[0].equalsIgnoreCase("start")) {
                startGame(p);
                return true;
            }
            if (args[0].equalsIgnoreCase("stop")) {
                stopGame();
                return true;
            }
            if (args[0].equalsIgnoreCase("task")) {
                completeTask(p);
                return true;
            }
            if (args[0].equalsIgnoreCase("meeting")) {
                callMeeting(p);
                return true;
            }
        }

        if (cmd.getName().equalsIgnoreCase("impostor")) {
            if (gameStarted && impostors.contains(p.getUniqueId())) {
                p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 200, 1));
                p
