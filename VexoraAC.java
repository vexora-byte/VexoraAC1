package net.vexora.ac;

import net.vexora.ac.command.ACCommand;
import net.vexora.ac.listener.FlightListener;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class VexoraAC extends JavaPlugin {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new FlightListener(this), this);
        if (getCommand("vexoraac") != null) {
            ACCommand executor = new ACCommand(this);
            getCommand("vexoraac").setExecutor(executor);
            getCommand("vexoraac").setTabCompleter(executor);
        }
        getLogger().info("VexoraAC 1.0.0 enabled.");
    }

    public String color(String value) {
        return ChatColor.translateAlternateColorCodes('&', value == null ? "" : value);
    }

    public void alertFlight(Player player) {
        if (!getConfig().getBoolean("flight.alert-staff", true)) return;
        String msg = getConfig().getString("alerts.flight", "&c{player} izinsiz uçuş denedi.")
                .replace("{player}", player.getName());
        String line = color(getConfig().getString("alerts.prefix", "") + msg);
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.hasPermission("vexoraac.alerts")) online.sendMessage(line);
        }
        getLogger().warning(ChatColor.stripColor(line));
    }
}
