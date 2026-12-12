package net.vexora.ac.command;

import net.vexora.ac.VexoraAC;
import org.bukkit.command.*;
import java.util.List;

public final class ACCommand implements CommandExecutor, TabCompleter {
    private final VexoraAC plugin;

    public ACCommand(VexoraAC plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("vexoraac.admin")) {
            sender.sendMessage(plugin.color("&cYetkin yok."));
            return true;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage(plugin.color(plugin.getConfig().getString("alerts.prefix", "")
                    + plugin.getConfig().getString("alerts.reload", "&aYenilendi.")));
            return true;
        }
        sender.sendMessage(plugin.color("&dKullanım: /vexoraac reload"));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return args.length == 1 && sender.hasPermission("vexoraac.admin")
                ? List.of("reload") : List.of();
    }
}
