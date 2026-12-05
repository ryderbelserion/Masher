package com.ryderbelserion.masher.paper.loader.objects;

import com.ryderbelserion.masher.paper.loader.objects.artifact.DefaultArtifact;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class RemoteDependency {

    private final DefaultArtifact artifact;

    public RemoteDependency(final DefaultArtifact artifact) {
        this.artifact = artifact;
    }

    public DefaultArtifact getArtifact() {
        return this.artifact;
    }

    public String getVersion() {
        return this.artifact.getVersion();
    }
}