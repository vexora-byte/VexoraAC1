package net.vexora.ac.listener;

import net.vexora.ac.VexoraAC;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleFlightEvent;

public final class FlightListener implements Listener {
    private final VexoraAC plugin;

    public FlightListener(VexoraAC plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onToggleFlight(PlayerToggleFlightEvent event) {
        if (!plugin.getConfig().getBoolean("flight.enabled", true)) return;

        Player player = event.getPlayer();
        if (player.getGameMode() == GameMode.CREATIVE
                || player.getGameMode() == GameMode.SPECTATOR) return;

        String bypass = plugin.getConfig().getString(
                "flight.bypass-permission", "vexoraac.bypass.flight");
        if (player.hasPermission(bypass)) return;

        if (event.isFlying()) {
            event.setCancelled(true);
            player.setFlying(false);
            player.setAllowFlight(false);
            plugin.alertFlight(player);
        }
    }
}
