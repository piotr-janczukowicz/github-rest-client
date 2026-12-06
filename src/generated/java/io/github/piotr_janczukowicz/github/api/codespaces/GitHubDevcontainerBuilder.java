package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDevcontainerBuilder {

    private String path;
    private String name;
    private String displayName;

    private GitHubDevcontainerBuilder() {}

    public static GitHubDevcontainerBuilder builder() {
        return new GitHubDevcontainerBuilder();
    }

    public static GitHubDevcontainerBuilder builder(final GitHubDevcontainer from) {
        return new GitHubDevcontainerBuilder()
                .path(from.path())
                .name(from.name())
                .displayName(from.displayName());
    }

    public GitHubDevcontainerBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubDevcontainerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDevcontainerBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubDevcontainer build() {
        return new GitHubDevcontainer(path, name, displayName);
    }
}
