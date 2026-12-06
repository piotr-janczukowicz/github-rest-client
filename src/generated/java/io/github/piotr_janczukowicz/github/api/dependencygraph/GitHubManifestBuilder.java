package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubManifestBuilder {

    private String name;
    private GitHubManifestFile file;
    private Map<String, @Nullable String> metadata;
    private Map<String, GitHubDependency> resolved;

    private GitHubManifestBuilder() {}

    public static GitHubManifestBuilder builder() {
        return new GitHubManifestBuilder();
    }

    public static GitHubManifestBuilder builder(final GitHubManifest from) {
        return new GitHubManifestBuilder()
                .name(from.name())
                .file(from.file())
                .metadata(from.metadata())
                .resolved(from.resolved());
    }

    public GitHubManifestBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubManifestBuilder file(final GitHubManifestFile file) {
        this.file = file;
        return this;
    }

    public GitHubManifestBuilder metadata(final Map<String, @Nullable String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubManifestBuilder resolved(final Map<String, GitHubDependency> resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitHubManifest build() {
        return new GitHubManifest(name, file, metadata, resolved);
    }
}
