package com.ryderbelserion.masher.paper;

import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.ryderbelserion.masher.paper.loader.LibraryManager;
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
        final LibraryManager manager = new LibraryManager(this.plugin.getDataPath(), this);

        manager.init();

        this.logger.warn("This plugin is now loaded!");
    }

    @Override
    public void onEnable() {
        this.plugin.saveResource("config.yml", false);

        this.logger.warn("This plugin is now enabled!");

        this.logger.warn("Example: {}", LaserKey.of("example").name());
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