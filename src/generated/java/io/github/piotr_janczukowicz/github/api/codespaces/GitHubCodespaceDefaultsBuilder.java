package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodespaceDefaultsBuilder {

    private String location;
    private String devcontainerPath;

    private GitHubCodespaceDefaultsBuilder() {}

    public static GitHubCodespaceDefaultsBuilder builder() {
        return new GitHubCodespaceDefaultsBuilder();
    }

    public static GitHubCodespaceDefaultsBuilder builder(final GitHubCodespaceDefaults from) {
        return new GitHubCodespaceDefaultsBuilder()
                .location(from.location())
                .devcontainerPath(from.devcontainerPath());
    }

    public GitHubCodespaceDefaultsBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubCodespaceDefaultsBuilder devcontainerPath(final String devcontainerPath) {
        this.devcontainerPath = devcontainerPath;
        return this;
    }

    public GitHubCodespaceDefaults build() {
        return new GitHubCodespaceDefaults(location, devcontainerPath);
    }
}
