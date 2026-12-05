package com.ryderbelserion.masher.paper;

import com.ryderbelserion.masher.paper.loader.MasherBootstrap;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.bukkit.plugin.java.JavaPlugin;

public class Masher implements MasherBootstrap {

    private final ComponentLogger logger;
    private final JavaPlugin plugin;

    public Masher(final JavaPlugin plugin) {
        this.logger = plugin.getComponentLogger();
        this.plugin = plugin;
    }

    @Override
    public void onLoad() {
        this.logger.warn("This plugin is now loaded!");
    }

    @Override
    public void onEnable() {
        this.plugin.saveResource("config.yml", false);

        this.logger.warn("This plugin is now enabled!");
    }

    @Override
    public void onDisable() {
        this.logger.warn("This plugin is now disabled!");
    }

    @Override
    public JavaPlugin getLoader() {
        return this.plugin;
    }
}