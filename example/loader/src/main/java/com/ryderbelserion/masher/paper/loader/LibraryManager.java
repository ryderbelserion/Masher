package com.ryderbelserion.masher.paper.loader;

import com.ryderbelserion.masher.paper.loader.enums.LibraryEnum;
import com.ryderbelserion.masher.paper.loader.enums.PlatformType;
import com.ryderbelserion.masher.paper.loader.interfaces.AbstractMasherLoader;
import com.ryderbelserion.masher.paper.loader.objects.RemoteRepository;
import com.ryderbelserion.masher.paper.loader.objects.reflection.CustomPathAppender;
import com.ryderbelserion.masher.paper.loader.objects.reflection.types.ClassPathAppender;
import java.nio.file.Path;

public class LibraryManager implements AbstractMasherLoader {

    private final ClassPathAppender appender;
    private final Object plugin;
    private final Path cache;
    private final Path path;

    private MasherLoader loader;

    public LibraryManager(final Path path, final Object plugin) {
        this.path = path;
        this.cache = this.path.resolve(".libs");

        this.appender = new CustomPathAppender(plugin.getClass().getClassLoader());

        this.plugin = plugin;
    }

    public void init() {
        this.loader = new MasherLoader(this, this.plugin);
        this.loader.init();

        this.loader.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());
        this.loader.addRepository(RemoteRepository.builder("lucko", "https://libraries.luckperms.net/", "luckperms").build());

        for (final LibraryEnum index : LibraryEnum.values()) {
            this.loader.addDependency(index.getDependency());
        }

        this.loader.load();
    }

    public void stop() {
        this.appender.close();
    }

    @Override
    public ClassPathAppender getAppender() {
        return this.appender;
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
        return "fusion";
    }

    @Override
    public PlatformType getType() {
        return PlatformType.paper;
    }
}