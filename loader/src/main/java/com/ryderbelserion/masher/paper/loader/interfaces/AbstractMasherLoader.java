package com.ryderbelserion.masher.paper.loader.interfaces;

import com.ryderbelserion.masher.paper.loader.enums.PlatformType;
import com.ryderbelserion.masher.paper.loader.objects.reflection.types.ClassPathAppender;

import java.nio.file.Path;

public interface AbstractMasherLoader {

    default void addClassPath(final Object plugin, final Path path) {

    }

    default void addClassPath(final Path path) {
        addClassPath(this, path);
    }

    ClassPathAppender getAppender();

    Path getParent();

    Path getCache();

    String getUserAgent();

    PlatformType getType();

}