package com.ryderbelserion.masher.velocity.loader.enums;

import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.ryderbelserion.masher.loader.objects.RemoteDependency;
import com.ryderbelserion.masher.loader.objects.artifact.DefaultArtifact;
import com.ryderbelserion.masher.loader.utils.ParseUtils;
import me.lucko.jarrelocator.Relocation;
import org.jspecify.annotations.NullMarked;
import java.util.List;

@NullMarked
public enum LibraryEnum {

    laser_velocity(
            "com{}ryderbelserion{}laser",
            "laser-velocity",
            "1.7.0",
            "af1ffcce576740cc536df00b144dcc8a037a21155309ade336474c7a76f55d79",
            "laser-velocity-{version}.jar",
            PlatformType.velocity,
            ParseUtils.of("com{}ryderbelserion{}fusion{}libs{}laser", "com.ryderbelserion.laser")
    ),
    velocity(
            "com.ryderbelserion.fusion",
            "fusion-velocity",
            "4.75.0",
            "8d601e333c19b6ec005e6e7fc1ddda15a6d74071e5478031dc0f780501b6885f",
            "fusion-velocity.jar",
            PlatformType.velocity,
            ParseUtils.of("snakeyaml", "org.yaml"),
            ParseUtils.of("configurate", "org.spongepowered")
    ),
    laser_paper(
            "com{}ryderbelserion{}laser",
            "laser-paper",
            "1.7.0",
            "d07ef8b618b7b8eed46bea05c27013e85426c54a65635d9d488cc8a3b7159cfb",
            "laser-paper-{version}.jar",
            PlatformType.paper
    ),
    hikari(
            "com.zaxxer",
            "HikariCP",
            "7.1.0",
            "2be45c641b841e81df87292e181f2c203500c5f0e9a1676f135927387f3cf40b",
            "hikari-cp-{version}.jar",
            PlatformType.velocity,
            ParseUtils.of("com{}ryderbelserion{}fusion{}libs{}hikari", "com.zaxxer.hikari")
    );

    private final List<Relocation> relocations;
    private final RemoteDependency dependency;
    private final List<PlatformType> types;

    LibraryEnum(final String groupId,
                final String artifactId,
                final String version,
                final String checksum,
                final String artifactName,
                final List<PlatformType> types,
                final Relocation... relocations
    ) {
        this.dependency = new RemoteDependency(new DefaultArtifact(
                artifactName,
                groupId,
                "%s/%s/%s/%s-%s.jar"
                        .formatted(
                                replaceEscapes(groupId).replace(".", "/"),
                                replaceEscapes(artifactId),
                                version,
                                replaceEscapes(artifactId),
                                version
                        ),
                checksum,
                version,
                this.relocations = List.of(relocations)
        ));

        this.types = types;
    }

    LibraryEnum(final String groupId,
                final String artifactId,
                final String version,
                final String checksum,
                final String artifactName,
                final PlatformType type,
                final Relocation... relocations
    ) {
        this(groupId, artifactId, version, checksum, artifactName, List.of(type), relocations);
    }

    public String replaceEscapes(final String value) {
        return value.replace("{}", ".");
    }

    public List<Relocation> getRelocations() {
        return this.relocations;
    }

    public RemoteDependency getDependency() {
        return this.dependency;
    }

    public String getVersion() {
        return this.dependency.getVersion();
    }

    public List<PlatformType> getTypes() {
        return this.types;
    }
}