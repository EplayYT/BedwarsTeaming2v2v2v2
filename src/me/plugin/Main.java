package me.plugin;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.HashMap;

public class Main extends JavaPlugin implements Listener {

    ArrayList<Player> sira = new ArrayList<>();
    HashMap<Player, String> takimlar = new HashMap<>();

    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void join(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        if (!sira.contains(p)) sira.add(p);
        if (sira.size() % 2 == 1) {
            if (kac("KIRMIZI") < 2) ver(p, "KIRMIZI", ChatColor.RED);
            else if (kac("MAVI") < 2) ver(p, "MAVI", ChatColor.BLUE);
            else if (kac("MOR") < 2) ver(p, "MOR", ChatColor.DARK_PURPLE);
            else if (kac("SARI") < 2) ver(p, "SARI", ChatColor.YELLOW);
        } else {
            Player onceki = sira.get(sira.size() - 2);
            if (takimlar.containsKey(onceki)) {
                String t = takimlar.get(onceki);
                ChatColor c = renk(t);
                ver(p, t, c);
            }
        }
    }

    int kac(String takim) {
        int x = 0;
        for (String t : takimlar.values()) if (t.equals(takim)) x++;
        return x;
    }

    ChatColor renk(String takim) {
        if (takim.equals("KIRMIZI")) return ChatColor.RED;
        if (takim.equals("MAVI")) return ChatColor.BLUE;
        if (takim.equals("MOR")) return ChatColor.DARK_PURPLE;
        return ChatColor.YELLOW;
    }

    void ver(Player p, String takim, ChatColor color) {
        takimlar.put(p, takim);
        p.sendMessage(color + "Takımınız: " + takim);
    }

    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
        if (l.equalsIgnoreCase("takim")) {
            if (s instanceof Player) {
                Player p = (Player) s;
                if (takimlar.containsKey(p)) {
                    String t = takimlar.get(p);
                    p.sendMessage(ChatColor.GREEN + "Takımın: " + renk(t) + t);
                } else {
                    p.sendMessage(ChatColor.RED + "Takımın henüz belirlenmedi.");
                }
            }
        }
        return true;
    }
}
