package ru.gostsurvival;

import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class GostSurvival extends JavaPlugin {

    private static GostSurvival instance;

    @Override
    public void onEnable() {
        instance = this;

        getLogger().info("GostSurvival успешно запущен!");

        getServer().getPluginManager()
                .registerEvents(new PlayerListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("GostSurvival остановлен!");
    }

    public static GostSurvival getInstance() {
        return instance;
    }
}
