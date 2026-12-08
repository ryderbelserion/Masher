package com.ryderbelserion.masher.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.masher.velocity.loader.LibraryManager;
import com.ryderbelserion.masher.velocity.test.MasherVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import java.nio.file.Path;

@Plugin(id = "masher", description = "The example plugin", authors = "ryderbelserion", version = "1.0.0")
public class Masher {

    private final ProxyServer server;
    private final ComponentLogger logger;
    private final Path path;

    @Inject
    public Masher(final ProxyServer server, final ComponentLogger logger, @DataDirectory final Path path) {
        this.server = server;
        this.logger = logger;
        this.path = path;
    }

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        final LibraryManager manager = new LibraryManager(this.server.getPluginManager(), this.path, this);

        manager.init();

        new MasherVelocity(this).init(null);
    }

    public ProxyServer getServer() {
        return this.server;
    }

    public ComponentLogger getLogger() {
        return this.logger;
    }

    public Path getPath() {
        return this.path;
    }
}