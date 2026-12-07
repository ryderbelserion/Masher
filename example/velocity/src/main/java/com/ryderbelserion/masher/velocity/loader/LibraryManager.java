package com.ryderbelserion.masher.velocity.loader;

import com.ryderbelserion.masher.loader.MasherLoader;
import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.ryderbelserion.masher.loader.interfaces.AbstractMasherLoader;
import com.ryderbelserion.masher.loader.objects.RemoteRepository;
import com.ryderbelserion.masher.velocity.loader.enums.LibraryEnum;
import com.velocitypowered.api.plugin.PluginManager;
import java.nio.file.Path;
import java.util.List;

public class LibraryManager implements AbstractMasherLoader {

    private final PluginManager pluginManager;
    private final Object plugin;
    private final Path cache;
    private final Path path;

    public LibraryManager(final PluginManager pluginManager, final Path path, final Object plugin) {
        this.path = path;
        this.cache = this.path.resolve(".libs");

        this.pluginManager = pluginManager;

        this.plugin = plugin;
    }

    public void init() {
        final MasherLoader loader = new MasherLoader(this, this.plugin);

        loader.init();

        loader.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());
        loader.addRepository(RemoteRepository.builder("lucko", "https://libraries.luckperms.net/", "luckperms").build());

        final PlatformType type = getType();

        for (final LibraryEnum index : LibraryEnum.values()) {
            final List<PlatformType> types = index.getTypes();

            if (!types.contains(type)) { // do not load dependencies not meant for a specific platform.
                continue;
            }

            loader.addDependency(index.getDependency());
        }

        loader.load();
    }

    @Override
    public void addClassPath(final Object plugin, final Path path) {
        this.pluginManager.addToClasspath(plugin, path);
    }

    @Override
    public Path getParent() {
        return this.path;
    }

    @Override
    public Path getCache() {
        return this.cache;
    }

    @Override
    public String getUserAgent() {
        return "masher";
    }

    @Override
    public PlatformType getType() {
        return PlatformType.velocity;
    }
}