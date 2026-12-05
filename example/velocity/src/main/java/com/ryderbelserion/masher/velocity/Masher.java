package com.ryderbelserion.masher.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.masher.velocity.loader.LibraryManager;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import org.jspecify.annotations.NonNull;
import java.nio.file.Path;

@Plugin(id = "masher", description = "The example plugin", authors = "ryderbelserion", version = "1.0.0")
public class Masher {

    private final ProxyServer server;
    private final Path path;

    @Inject
    public Masher(final ProxyServer server, @DataDirectory final Path path) {
        this.server = server;
        this.path = path;
    }

    private LibraryManager manager;

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        this.manager = new LibraryManager(this.server.getPluginManager(), this.path, this);
        this.manager.init(); // download dependencies, soon to be where the logic for adding to classpaths as soon as I finish it.
    }

    public @NonNull final LibraryManager getManager() {
        return this.manager;
    }
}