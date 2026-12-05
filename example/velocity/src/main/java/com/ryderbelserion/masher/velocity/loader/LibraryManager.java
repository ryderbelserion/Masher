package com.ryderbelserion.masher.velocity.loader;

import com.ryderbelserion.masher.paper.loader.MasherLoader;
import com.ryderbelserion.masher.paper.loader.enums.PlatformType;
import com.ryderbelserion.masher.paper.loader.interfaces.AbstractMasherLoader;
import com.ryderbelserion.masher.paper.loader.objects.RemoteRepository;
import com.ryderbelserion.masher.paper.loader.objects.reflection.CustomPathAppender;
import com.ryderbelserion.masher.paper.loader.objects.reflection.types.ClassPathAppender;
import com.ryderbelserion.masher.velocity.enums.LibraryEnum;
import com.velocitypowered.api.plugin.PluginManager;
import java.nio.file.Path;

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

        for (final LibraryEnum index : LibraryEnum.values()) {
            loader.addDependency(index.getDependency());
        }

        loader.load();
    }

    @Override
    public void addClassPath(final Object plugin, final Path path) {
        this.pluginManager.addToClasspath(plugin, path);
    }

    @Override
    public ClassPathAppender getAppender() {
        return new CustomPathAppender(getClass().getClassLoader());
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