package com.ryderbelserion.masher.loader.interfaces;

import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.ryderbelserion.masher.loader.objects.reflection.types.ClassPathAppender;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;

public interface AbstractMasherLoader {

    default void addClassPath(final Object plugin, final Path path) {

    }

    default void addClassPath(final Path path) {
        addClassPath(this, path);
    }

    @Nullable default ClassPathAppender getAppender() { // useless on velocity
        return null;
    }

    Path getParent();

    Path getCache();

    String getUserAgent();

    PlatformType getType();

}