
package ru.gostsurvival;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public final class PlayerListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {

        event.getPlayer().sendMessage(
                ChatColor.GOLD + "Добро пожаловать на GostSurvival!"
        );

        event.getPlayer().sendMessage(
                ChatColor.GRAY + "Твоё выживание начинается здесь..."
        );
    }
}
